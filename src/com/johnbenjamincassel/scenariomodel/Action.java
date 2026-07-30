package com.johnbenjamincassel.scenariomodel;

import java.util.ArrayList;
import java.util.Collection;

public class Action implements Named {

	public static ArrayList<String> getSortedNameList(Collection<Action> actions) {
		ArrayList<String> list = new ArrayList<String>();
		for(Action a : actions) {
			list.add(a.m_name);
		}
		return list;

	}
	
	private String m_name;

	public Action(String name) {
		m_name=name;
	}

	public String getName() {
		return m_name;	
	}

	public String toString() {
		return "Action(" + m_name + ")";
	}
}
