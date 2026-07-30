package com.johnbenjamincassel.scenariomodel.acquisition.gui;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JEditorPane;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.UIManager;

import javax.swing.JTree;
import javax.swing.text.BadLocationException;
import javax.swing.text.Document;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreePath;
import javax.swing.tree.TreeSelectionModel;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.event.TreeSelectionEvent;
import javax.swing.event.TreeSelectionListener;


import com.johnbenjamincassel.scenariomodel.acquisition.ScenarioAcquisitionTreeNode;
import com.johnbenjamincassel.scenariomodel.acquisition.ScenarioAcqusitionTreeReader;
import com.johnbenjamincassel.scenariomodel.acquisition.treecomponents.TreeComponentRules;
import com.johnbenjamincassel.utilities.datastructures.HashToHashSet;

import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;

public class ScenarioAcquisitionGUI extends JPanel implements
		TreeSelectionListener,ActionListener, DocumentListener {

	private JEditorPane m_active_element_pane;
	private JTree m_tree;
	private JPanel m_button_panel;
	private JMenuItem m_open;
	private JFileChooser fc = new JFileChooser(); 

	// Possible values are "Angled" (the default), "Horizontal", and "None".
	private static final String sf_line_style = "Horizontal";
	
	private DefaultTreeModel m_tree_model;
	private JMenuItem m_save;
	private JCheckBox m_no_answer_box;
	
	private JButton m_go_to_nearest;
	private HashMap<Integer, DefaultMutableTreeNode> m_node_map;
	
	private String m_filename = null;
	private String m_last_autosave = "";
	private boolean m_autosave = true;
	
	
	public ScenarioAcquisitionGUI() {
		super(new GridLayout(1, 0));

		// Create the nodes.
		ScenarioAcquisitionTreeNode root = new ScenarioAcquisitionTreeNode("Root","");
		DefaultMutableTreeNode top = new DefaultMutableTreeNode(root);

		m_node_map = new HashMap<Integer, DefaultMutableTreeNode>();
		m_node_map.put(root.m_component, top);
		
		// Create a tree that allows one selection at a time.
		m_tree_model = new DefaultTreeModel(top);	
		m_tree = new JTree(m_tree_model);
		m_tree.setEditable(true);
		m_tree.getSelectionModel().setSelectionMode(
				TreeSelectionModel.SINGLE_TREE_SELECTION);
		
		// Listen for when the selection changes.
		m_tree.addTreeSelectionListener(this);
		m_tree.putClientProperty("JTree.lineStyle", sf_line_style);
		
		// Create the scroll pane and add the tree to it.
		JScrollPane tree_view = new JScrollPane(m_tree);

		// Create the HTML viewing pane.
		m_active_element_pane = new JEditorPane();
		m_active_element_pane.setEditable(true);
		m_active_element_pane.getDocument().addDocumentListener(this);

		JScrollPane text_pane = new JScrollPane(m_active_element_pane);

		m_button_panel = new JPanel();
		addButtons(root);
		
		
		JSplitPane textButtonsSplitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT);	
		textButtonsSplitPane.setTopComponent(text_pane);
		textButtonsSplitPane.setBottomComponent(m_button_panel);
		textButtonsSplitPane.setDividerLocation(200);
		
		// Add the scroll panes to a split pane.
		JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
		splitPane.setTopComponent(tree_view);
		splitPane.setBottomComponent(textButtonsSplitPane);

		Dimension minimumSize = new Dimension(250, 50);
		text_pane.setMinimumSize(minimumSize);
		tree_view.setMinimumSize(minimumSize);
		splitPane.setDividerLocation(250);
		splitPane.setPreferredSize(new Dimension(800, 300));

		// Add the split pane to this panel.
		add(splitPane);
	}
	
	private void addButtons(ScenarioAcquisitionTreeNode saq) {
		m_button_panel.removeAll();
		boolean has_no_more_answers = saq.hasNoMoreAnswers();
		m_no_answer_box = new JCheckBox("Has No Answer");
		m_no_answer_box.setSelected(has_no_more_answers);
		m_no_answer_box.addActionListener(this);
		m_button_panel.add(m_no_answer_box);
		if(! has_no_more_answers) {
			if(saq != null) {
				for(String type : saq.getRemainingTypes()) {
					String s = "Add "+type;
					JButton type_creation_button 
						= new JButton(s);
					type_creation_button.setActionCommand(s);
					type_creation_button.addActionListener(this);
					m_button_panel.add(type_creation_button);
				}		
			}
		}
		else {
			m_go_to_nearest = new JButton("Go to Nearest");
			m_go_to_nearest.setActionCommand("Go to Nearest");
			m_go_to_nearest.addActionListener(this);
			m_button_panel.add(m_go_to_nearest);
		}
		
		m_button_panel.revalidate();
		m_button_panel.repaint();
	}

	/** Required by TreeSelectionListener interface. */
	public void valueChanged(TreeSelectionEvent e) {
		DefaultMutableTreeNode node 
			= (DefaultMutableTreeNode) m_tree.getLastSelectedPathComponent();
		if (node == null) {
			setActiveElement("node was null");
			return;
		}
	
		ScenarioAcquisitionTreeNode sc = (ScenarioAcquisitionTreeNode) node.getUserObject();
		if (sc != null) {
			setActiveElement(sc.getText());
			addButtons(sc);
		}
		else {
			setActiveElement("wrapper was null");
		}
	}

	public void actionPerformed(ActionEvent e) {
		Object source = e.getSource();
		if(source == m_no_answer_box) {
			DefaultMutableTreeNode node 
				= (DefaultMutableTreeNode) m_tree.getLastSelectedPathComponent();
			ScenarioAcquisitionTreeNode saq = ((ScenarioAcquisitionTreeNode) node.getUserObject());
			saq.setNoAnswer(m_no_answer_box.isSelected());
			addButtons(saq);
			return;
		}
		else if(source == m_open) {
			int returnVal = fc.showOpenDialog(ScenarioAcquisitionGUI.this);
			if (returnVal == JFileChooser.APPROVE_OPTION) {
				File file = fc.getSelectedFile();
	
				if(loadFromFile(file)) {
					m_filename = file.getAbsolutePath(); 
				}
			}	
			return;
		}
		else if(source == m_save) {
			int returnVal = fc.showSaveDialog(ScenarioAcquisitionGUI.this);
			if (returnVal == JFileChooser.APPROVE_OPTION) {
				File file = fc.getSelectedFile();
			    if(saveToFile(file)) { m_filename = file.getAbsolutePath(); }
			}
			return;
		}
		else if(source == m_go_to_nearest) {
			DefaultMutableTreeNode node 
				= (DefaultMutableTreeNode) m_tree.getLastSelectedPathComponent();
			ScenarioAcquisitionTreeNode saq = getSAQForNode(node);
			ScenarioAcquisitionTreeNode nearest = saq.getNearestNodeNeedingAnswers();
			m_tree.setSelectionPath(new TreePath(m_node_map.get(nearest.m_component).getPath()));
			
		}
		DefaultMutableTreeNode node 
			= (DefaultMutableTreeNode) m_tree.getLastSelectedPathComponent();
		if(node == null) {
			node = (DefaultMutableTreeNode) m_tree_model.getRoot();
		}
		String action_performed = e.getActionCommand();
		if(action_performed.startsWith("Add ")) {			
			DefaultMutableTreeNode child 
				= new DefaultMutableTreeNode(new ScenarioAcquisitionTreeNode(action_performed.substring(4)));
			TreePath path = insertChild(node, child);
			m_tree.setSelectionPath(path);
		}
	}

	private TreePath insertChild(DefaultMutableTreeNode node, DefaultMutableTreeNode child) {
		m_tree_model.insertNodeInto(child, node, node.getChildCount());
		ScenarioAcquisitionTreeNode child_saq = getSAQForNode(child);
		m_node_map.put(child_saq.m_component, child);
		getSAQForNode(node).addChild(child_saq);
		TreePath path = new TreePath(child.getPath());
		m_tree.scrollPathToVisible(path);
		m_tree.revalidate();
		return path;
		
	}
	
	private ScenarioAcquisitionTreeNode getSAQForNode(DefaultMutableTreeNode node) {
		return (ScenarioAcquisitionTreeNode) node.getUserObject();
	}
	
	private boolean loadFromFile(File file) {
		ScenarioAcqusitionTreeReader tree = ScenarioAcqusitionTreeReader.readFromFile(file);
		if(tree == null) {return false;}
		buildTree(tree.m_component_map,tree.m_child_map);
		return true;
	}

	private void buildTree(
			HashMap<Integer, ScenarioAcquisitionTreeNode> component_map,
			HashToHashSet<Integer, Integer> child_map) {
		m_node_map
			= new HashMap<Integer, DefaultMutableTreeNode>();
		DefaultMutableTreeNode root = new DefaultMutableTreeNode(component_map.get(0));
		m_node_map.put(0, root);
		m_tree_model.setRoot(root);
		LinkedList<Integer> node_stack = new LinkedList<Integer>();
		node_stack.add(0);
		while(! node_stack.isEmpty()) {
			int node_index = node_stack.poll();
			DefaultMutableTreeNode node = m_node_map.get(node_index);
			for(int child_index : child_map.get(node_index)) {
				DefaultMutableTreeNode child_node = m_node_map.get(child_index);
				if(child_node == null) {
					child_node = new DefaultMutableTreeNode(component_map.get(child_index));
					m_node_map.put(child_index, child_node);
				}
				insertChild(node, child_node);
				node_stack.add(child_index);
			}
		}
	}

	private boolean saveToFile(File file) {
		try {
			BufferedWriter bw = new BufferedWriter(new FileWriter(file));
			bw.write(getRepresentation(new StringBuffer()).toString());
			bw.close();
		} catch (IOException e) {
			return false;
		}
		return true;
	}

	public StringBuffer getRepresentation(StringBuffer sb) {
		Enumeration dfe = ((DefaultMutableTreeNode) m_tree_model.getRoot()).preorderEnumeration();
		while(dfe.hasMoreElements()) {
			sb.append("(element \n");
			DefaultMutableTreeNode node = (DefaultMutableTreeNode) dfe.nextElement();
			ScenarioAcquisitionTreeNode saq = (ScenarioAcquisitionTreeNode) node.getUserObject();
			sb.append(saq.toString());
			sb.append(" ");
			sb.append(saq.hasNoMoreAnswers());
			sb.append("\ntext begin:\n");
			sb.append(saq.getText());
			sb.append("\ntext ends\n");
			sb.append("children: ");
			int child_count = node.getChildCount();
			for(int i = 0;i < child_count;i++) {
				DefaultMutableTreeNode child = (DefaultMutableTreeNode) node.getChildAt(i);
				sb.append(((ScenarioAcquisitionTreeNode) child.getUserObject()).m_component);
				sb.append(" ");
			}
			sb.append("\n)\n\n");
		}
		return sb;
	}

	private void setActiveElement(String text) {
		if (text != null) {
			m_active_element_pane.setText(text);
		} 
	}
	
	/**
	 * Create the GUI and show it. For thread safety, this method should be
	 * invoked from the event dispatch thread.
	 */
	private static void createAndShowGUI() {

		try {
			UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
		} catch (Exception e) {
			System.err.println("Couldn't use system look and feel.");
		}

		// Create and set up the window.
		JFrame frame = new JFrame("Scenario Acquisition");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	
		ScenarioAcquisitionGUI main_gui = new ScenarioAcquisitionGUI();
		// Add content to the window.
		frame.setJMenuBar(main_gui.getMenuBar());
		frame.setContentPane(main_gui);
	
		// Display the window.
		frame.pack();
		frame.setVisible(true);
	}

	private JMenuBar getMenuBar() {
		JMenuBar menu_bar = new JMenuBar();
		JMenu file_menu = new JMenu("File");
		menu_bar.add(file_menu);
		m_open = new JMenuItem("Open");
		m_open.addActionListener(this);
		file_menu.add(m_open);
		m_save = new JMenuItem("Save");
		m_save.addActionListener(this);
		file_menu.add(m_save);
		return menu_bar;
	}

	public static void main(String[] args) {
		javax.swing.SwingUtilities.invokeLater(new Runnable() {
			public void run() {
				createAndShowGUI();
			}
		});
	}

	@Override
	public void changedUpdate(DocumentEvent arg0) {
		updateDocument(arg0);
	}

	@Override
	public void insertUpdate(DocumentEvent arg0) {
		updateDocument(arg0);
	}

	@Override
	public void removeUpdate(DocumentEvent arg0) {
		updateDocument(arg0);
	}
	
	
	
	private void updateDocument(DocumentEvent arg0) {
		Document doc = arg0.getDocument();
		try {
			String text = doc.getText(0, doc.getLength());
			DefaultMutableTreeNode node 
				= (DefaultMutableTreeNode) m_tree.getLastSelectedPathComponent();
			if(node != null) {
				ScenarioAcquisitionTreeNode saq = (ScenarioAcquisitionTreeNode) node.getUserObject();
				saq.m_component_text = text;
			}
		} catch (BadLocationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	private class AutoSaveRunnable implements Runnable {

		@Override
		public void run() {
			try {
				while(m_autosave) {
					//Pause for 5 minutes
					Thread.sleep(1000 * 60 * 5);
					if(m_filename != null) {
						String autosave = getRepresentation(new StringBuffer()).toString();
						if(! m_last_autosave.equals(autosave)) {
							File f = new File(m_filename+System.currentTimeMillis());
							saveToFile(f); 
							m_last_autosave = autosave;
						} 
					}
				} 
			}catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
			}
			
			
		}
		
	}
}
