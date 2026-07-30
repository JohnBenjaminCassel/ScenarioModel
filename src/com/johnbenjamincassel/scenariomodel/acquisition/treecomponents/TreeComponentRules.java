package com.johnbenjamincassel.scenariomodel.acquisition.treecomponents;

import java.util.HashMap;
import java.util.HashSet;
import java.util.regex.Pattern;

import com.johnbenjamincassel.dotart.DotEdgeDirector;
import com.johnbenjamincassel.utilities.datastructures.HashToHashSet;

public class TreeComponentRules {

	HashToHashSet<String,String> m_tree_links;
	
	public TreeComponentRules() { 
		m_tree_links = new HashToHashSet<String, String>();
		HashToHashSet<String,String> parent_links = new HashToHashSet<String, String>();
		HashToHashSet<String,String> inheritance_links 
			= new HashToHashSet<String, String>();
		m_tree_links.put("Root","Prompt");
		m_tree_links.put("Prompt","Structure");
		m_tree_links.put("Prompt", "Impact");
		m_tree_links.put("Prompt", "Observable");
		m_tree_links.put("Prompt", "Deference");
		
		m_tree_links.put("Structure", "Impact");
		m_tree_links.put("Structure", "Sense");
		m_tree_links.put("Structure", "Event");
		m_tree_links.put("Structure", "Deference");
		
		m_tree_links.put("Impact", "Criteria");
		m_tree_links.put("Impact", "Stakeholder");
		m_tree_links.put("Impact", "Magnitude");
		m_tree_links.put("Impact", "Structure");
		m_tree_links.put("Impact", "Observable");
		m_tree_links.put("Impact", "Anticipation");
		m_tree_links.put("Impact", "Deference");
		
		m_tree_links.put("Stakeholder", "Anticipation");
		m_tree_links.put("Stakeholder", "Deference");
		
		m_tree_links.put("Sense", "Structure");
		m_tree_links.put("Sense", "Observable");
		m_tree_links.put("Sense", "Likelihood");
		m_tree_links.put("Sense", "Deference");
		
		m_tree_links.put("Likelihood", "Deference");
		
		m_tree_links.put("Magnitude", "Deference");
		
		m_tree_links.put("Duration", "Deference");
		
		m_tree_links.put("Observable", "Sense");
		m_tree_links.put("Observable", "Deference");
			
		m_tree_links.put("Event", "Consequence (Structure)");
		m_tree_links.put("Event", "Precondition (Structure)");
		m_tree_links.put("Event", "Anticipation");
		m_tree_links.put("Event", "Likelihood");
		m_tree_links.put("Event", "Duration");
		m_tree_links.put("Event", "Event Dependence");
	
		
		inheritance_links.put("Event Dependence","Dependence");
		inheritance_links.put("Consequence (Structure)", "Structure");
		inheritance_links.put("Precondition (Structure)", "Structure");
		
		m_tree_links.put("Anticipation","Action");
		m_tree_links.put("Anticipation", "Anticipation Dependence");
		m_tree_links.put("Anticipation","Stakeholder");
		m_tree_links.put("Anticipation","Structure");
		
		m_tree_links.put("Action","Event");
		m_tree_links.put("Action", "Deference");
		
		parent_links.put("Dependence", "Likelihood");
		parent_links.put("Dependence", "Deference");
		
		for(String dependence_kind : new String[]{"Anticipation", "Event"}) {
			m_tree_links.put(dependence_kind, "Deference");
			
			m_tree_links.put(dependence_kind+" Dependence", "Dependent "+dependence_kind);
			m_tree_links.put(dependence_kind+" Dependence", "Indepdendent "+dependence_kind);
			m_tree_links.put(dependence_kind+" Dependence", "Mutually Dependent "+dependence_kind);
			for(String s : new String[]{"Dependent "+dependence_kind, 
					"Indepdendent "+dependence_kind,"Mutually Dependent "+dependence_kind}) {
				inheritance_links.put(s, dependence_kind);
			}
		}
		
		for(String inheriting_type : inheritance_links.keySet()) {
			for(String inherited_type : inheritance_links.get(inheriting_type)) {
				m_tree_links.putAll(inheriting_type, parent_links.get(inherited_type));
				m_tree_links.putAll(inheriting_type, m_tree_links.get(inherited_type));
			}
		}
		
	}

	public HashSet<String> get(String type) {
		return m_tree_links.get(type);
	}
	
	public StringBuffer generateDotEdges() {
		StringBuffer sb = new StringBuffer();
		DotEdgeDirector edge_director = new DotEdgeDirector(m_tree_links,"Root");
		HashMap<String, String> label_to_name 
			= new HashMap<String, String>();
		for(String key : m_tree_links.keySet()) {
			for(String type : get(key)) {
				if(type.equals("Deference")) { continue; }
				sb.append("\t");
				boolean two_way = m_tree_links.keyContainsValue(type, key);
				if(edge_director.isBackEdge(key, type)) {
					if(! two_way) {
						sb.append(labelize(label_to_name, type));
						sb.append("->");
						sb.append(labelize(label_to_name, key));
						sb.append(" [dir=\"back\"];\n");
					}
				}
				else {
					sb.append(labelize(label_to_name, key));
					sb.append("->");
					sb.append(labelize(label_to_name, type));
					if(two_way) { sb.append("[dir=\"both\"]"); }
					sb.append(";\n");
				}
			}
		}
		HashSet<String> all_nodes = m_tree_links.getCombinedValues();
		all_nodes.addAll(m_tree_links.keySet());
		
		for(String label : all_nodes) {
			if(label.equals("Deference")) { continue; }
			if(label_to_name.containsKey(label)) {
				sb.append(label_to_name.get(label));
				sb.append(" [style=\"filled\", fillcolor=\"lightgray\", label=\"");
				sb.append(label.replaceAll("\\s", "\\\\n"));
				sb.append("\"];\n");
			}
			else {
				sb.append(label);
				sb.append(" [style=\"filled\", fillcolor=\"lightgray\"];\n");
			}
		}
		return sb;
	}
	
	private String labelize(HashMap<String, String> label_to_name, String label) {
		if(label_to_name.containsKey(label)) {
			return label_to_name.get(label);
		}
		if(label.matches(".*\\W.*")) {
			String name = label.replaceAll("\\W", "");
			label_to_name.put(label, name);
			return name;
		}
		return label;
	}
	
	public static void main(String[] args) {
		TreeComponentRules rules = new TreeComponentRules();
		
		System.out.println(rules.generateDotEdges());
		
	}
	
}
