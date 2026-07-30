package com.johnbenjamincassel.scenariomodel;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;

import com.johnbenjamincassel.conditionable.Conditionable;
import com.johnbenjamincassel.taglibs.CloudMathExpression;
import com.johnbenjamincassel.taglibs.Cloudable;
import com.johnbenjamincassel.taglibs.StructuredTagCloud;
import com.johnbenjamincassel.taglibs.TagCloud;
import com.johnbenjamincassel.taglibs.StructuredCloudInterface;
import com.johnbenjamincassel.utilities.exceptions.UndefinedOperatorException;

public class Structure implements Named, StructuredCloudInterface, Conditionable  {

	protected String m_name;
	protected StructuredTagCloud m_cloud;
	private HashSet<Sense> m_senses
		= new HashSet<Sense>();

	public Structure(String name) {
		m_name = name;
		if(name == null) { 
			throw new RuntimeException("null state name reached here"); 
		}
	}

	public Structure(String name, StructuredTagCloud cloud) {
		m_name = name;
		m_cloud = cloud;
		if(name == null) { 
			throw new RuntimeException("null state name reached here"); 
		}
	}

	public boolean equals(Object o) {
		Structure s = (Structure) o;
		if(! m_name.equals(s.getName())) {
			return false;
		}
		return cloudify().equals(s.cloudify());
	}
	
	public int hashCode() {
		return (m_name.hashCode() * 7) + cloudify().hashCode();
	}
	
	public String getName() {
		return m_name;
	}

	public void addCloud(StructuredTagCloud sc, ScenarioModel model) {		
		m_cloud = sc;
		for(String tag : m_cloud.getTags()) {
			if(! model.isStakeholder(tag)) {
				model.getOrAddStructure(tag);
			}
		}
	}

	public Cloudable cloudify() {
		return cloudifyStructured();
	}
	
	public StructuredTagCloud cloudifyStructured() {
		if(m_cloud != null) { return m_cloud; }
		StructuredTagCloud tc = new StructuredTagCloud();
		tc.addTag(m_name);
		m_cloud = tc;
		return tc;
	}

	@Override
	public void addStructuredCloud(StructuredTagCloud add_cloud) {
		cloudify();
		m_cloud.addStructuredCloud(add_cloud);
	}

	@Override
	public void removeStructuredCloud(StructuredTagCloud remove_cloud) {
		cloudify();
		m_cloud.removeStructuredCloud(remove_cloud);
	}

	@Override
	public StructuredCloudInterface copy() {
		cloudify();
		return new Structure(m_name, m_cloud.copy());
	}

	@Override
	public boolean evaluateCondition(String condition,
			ArrayList<Object> arguments) {
		cloudify();
		return m_cloud.evaluateCondition(condition, arguments);
	}

	public void addSense(Sense sense) {
		m_senses.add(sense);
	}

	
	public HashSet<Sense> getSenses() {
		return m_senses;
	}

	@Override
	public void shiftCloud(CloudMathExpression shift)
			throws UndefinedOperatorException {
		cloudify();
		m_cloud.shiftCloud(shift);
	}

	
}
