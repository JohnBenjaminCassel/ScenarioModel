package com.johnbenjamincassel.scenariomodel.acquisition;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;

import com.johnbenjamincassel.utilities.datastructures.HashToHashSet;

public class ScenarioAcqusitionTreeReader {
	public HashMap<Integer, ScenarioAcquisitionTreeNode> m_component_map 
		= new HashMap<Integer, ScenarioAcquisitionTreeNode>();
	public HashToHashSet<Integer, Integer> m_child_map = new HashToHashSet<Integer,Integer>();
	
	public static ScenarioAcqusitionTreeReader readFromFile(File file) {
		ScenarioAcqusitionTreeReader tree = new ScenarioAcqusitionTreeReader();
		if(tree.loadFromFile(file)) {return tree; }
		return null;
	}
	
	private boolean loadFromFile(File file) {	
		final int between = 0, header = 1, text = 2, children=3;
		try {	
			BufferedReader reader = new BufferedReader(new FileReader(file));
			int state = between;
			String input;
			StringBuffer current_text = null;
			ScenarioAcquisitionTreeNode saq_node = null;
			while((input = reader.readLine()) != null) {
				switch(state) {
				case between:
					if(input.startsWith("(element")) {
						state=header;
					}
					break;
				case header:
					String[] type_and_component = input.split("\\s");
					saq_node = new ScenarioAcquisitionTreeNode(type_and_component[0],
							Integer.parseInt(type_and_component[1]));
					if(type_and_component.length > 2) {
						boolean no_more_answers = Boolean.parseBoolean(type_and_component[2]);
						saq_node.setNoAnswer(no_more_answers);
					}
					state = text;
					break;
				case text:
					if(input.startsWith("text begin")) { 
						current_text = new StringBuffer("");
					}
					else if(input.startsWith("text ends")) {
						saq_node.m_component_text = current_text.toString();
						state = children;
					}
					else {
						current_text.append(input);
						current_text.append("\n");
					}
					break;
				case children:
					String[] children_string = input.split("\\s");
					for(int i =1;i < children_string.length;i++) {
						m_child_map.put(saq_node.m_component, 
							Integer.parseInt(children_string[i]));
					}
					m_component_map.put(saq_node.m_component, saq_node);
					state=between;
					break;
				}
			}
			reader.close();
		} catch (FileNotFoundException e) {
			return false;
		} catch (IOException e) {
			return false;
		}
		return true;
	}
}
