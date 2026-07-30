package com.johnbenjamincassel.scenariomodel;

import java.util.ArrayList;
import java.util.HashSet;

import com.johnbenjamincassel.conditionable.Conditionable;
import com.johnbenjamincassel.taglibs.StructuredCloudInterface;
import com.johnbenjamincassel.taglibs.StructuredTagCloud;
import com.johnbenjamincassel.utilities.datastructures.HashToHashSet;
import com.johnbenjamincassel.utilities.datastructures.WeightedThing;

public class Stakeholder extends Structure implements Named {

	static Stakeholder s_nature_stakeholder;
	
	static {
		s_nature_stakeholder = new Stakeholder("nature");
	}

	HashSet<CurrentStructure> m_current_structures
		= new HashSet<CurrentStructure>();
	protected HashSet<Anticipation> m_anticipations
		= new HashSet<Anticipation>();
	
	public Stakeholder(String name) {
		super(name);
	}
	
	public Stakeholder(String name, StructuredTagCloud copy) {
		super(name, copy);
	}

	@Override
	public StructuredCloudInterface copy() {
		cloudify();
		return new Stakeholder(m_name, m_cloud.copy());
	}
	
	public boolean equals(Object o) {
		Stakeholder s = (Stakeholder) o;
		if(! m_name.equals(s.getName())) {
			return false;
		}
		return cloudify().equals(s.cloudify());
	}
	
	public String toString() {
		StringBuffer sb = new StringBuffer("Stakeholder(");
		sb.append(m_name);
		sb.append(" | ");
		m_cloud.getRepresentation(sb);
		sb.append(")");
		return sb.toString();
	}

	public HashSet<CurrentStructure> getCurrentStructures() {
		return m_current_structures;
	}

	public void addCurrentStructure(CurrentStructure wt) {
		m_current_structures.add(wt);
	}

	public void addAnticipation(Anticipation anticipation) {
		m_anticipations.add(anticipation);
		
	}
	
}
