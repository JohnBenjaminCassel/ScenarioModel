package com.johnbenjamincassel.scenariomodel.acquisition;

import java.util.HashSet;

import com.johnbenjamincassel.scenariomodel.acquisition.treecomponents.TreeComponentRules;

public class ScenarioAcquisitionTreeNode {

	public String m_component_text;
	public int m_component;
	public String m_type;
	private static int s_component = 0;
	boolean m_no_more_answers = false;
	
	static final TreeComponentRules s_tree_component_rules 
		= new TreeComponentRules();
	private HashSet<ScenarioAcquisitionTreeNode> m_children 
		= new HashSet<ScenarioAcquisitionTreeNode>();
	private ScenarioAcquisitionTreeNode m_parent = null;
	

	public ScenarioAcquisitionTreeNode(String type, int component) {
		m_type = type;
		m_component = component;
		m_component_text = "";
		if(s_component <= component) {
			s_component = component+1;
		}
	}
	
	public ScenarioAcquisitionTreeNode(String type, String component_text) {
		m_type = type;
		m_component = s_component++;
		m_component_text = component_text;
	}
	
	public ScenarioAcquisitionTreeNode(String type) {
		m_type = type;
		m_component = s_component++;
		m_component_text = "";
	}
	
	public String toString() {
		return m_type + " " + m_component;
	}

	public String getText() {
		return m_component_text;
	}

	public boolean hasNoMoreAnswers() {
		return m_no_more_answers;
	}

	public void setNoAnswer(boolean no_answers) {
		m_no_more_answers = no_answers;
	}

	public HashSet<String> getRemainingTypes() {
		HashSet<String> remaining_types 
			= new HashSet<String>(s_tree_component_rules.get(m_type));
		remaining_types.removeAll(getNoAnswerChildTypes());
		if(remaining_types.isEmpty()) { 
			m_no_more_answers = true;
		}
		return remaining_types;
	}

	public void addChild(ScenarioAcquisitionTreeNode saq) {
		m_children.add(saq);
		saq.setParent(this);
	}
	
	private void setParent(
			ScenarioAcquisitionTreeNode parent) {
		m_parent = parent;
	}

	public HashSet<String> getNoAnswerChildTypes() {
		HashSet<String> no_answer_child_types 
			= new HashSet<String>();
		for(ScenarioAcquisitionTreeNode child : m_children) {
			if(child.hasNoMoreAnswers()) {
				no_answer_child_types.add(child.m_type);
			}
		}
		return no_answer_child_types;
	}
	
	public ScenarioAcquisitionTreeNode getNearestNodeNeedingAnswers() {
		if(hasNoMoreAnswers()) {
			if(m_parent == null) { return null; }
			return m_parent.getNearestNodeNeedingAnswers();
		}
		for(ScenarioAcquisitionTreeNode child : m_children) {
			if(! child.hasNoMoreAnswers()) {
				return child.getNearestNodeNeedingAnswers();
			}
		}
		return this;
	}
}
