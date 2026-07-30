package com.johnbenjamincassel.scenariomodel;

import java.util.ArrayList;
import java.util.HashSet;

import com.johnbenjamincassel.conditionable.AbstractExpression;
import com.johnbenjamincassel.conditionable.AndExpression;
import com.johnbenjamincassel.conditionable.NotExpression;
import com.johnbenjamincassel.conditionable.Variable;
import com.johnbenjamincassel.scenariomodel.exceptions.ScenarioModelException;
import com.johnbenjamincassel.scenariomodel.exceptions.UnimplementedException;
import com.johnbenjamincassel.taglibs.CloudExpression;
import com.johnbenjamincassel.taglibs.CloudMathExpression;
import com.johnbenjamincassel.taglibs.StructuredTagCloud;
import com.johnbenjamincassel.taglibs.StructuredCloudInterface;
import com.johnbenjamincassel.utilities.datastructures.Pair;
import com.johnbenjamincassel.utilities.exceptions.UndefinedOperatorException;

public class Consequence {
	
	private StructuredTagCloud m_add_cloud = null;
	StructuredTagCloud m_remove_tags = null;
	private Duration m_duration = new SpecificDuration(1, CalendarUnit.DAYS);
	private ArrayList<CloudMathExpression> m_shifts
		= new ArrayList<CloudMathExpression>();
	
	
	
	public void addBecoming(StructuredTagCloud result) {
		m_add_cloud = result;		
	}

	public void addStopBeing(StructuredTagCloud from) {
		m_remove_tags = from;
	}

	public AbstractExpression getCurrentExpression() {
		CloudExpression add_expression 
			= m_add_cloud.generateCloudExpression();
		if(m_remove_tags == null) {
			return add_expression;
		}
		return new AndExpression(add_expression,
			new NotExpression(m_remove_tags.generateCloudExpression()));
		
	}

	public StructuredCloudInterface applyConsequence(StructuredCloudInterface sc) throws UndefinedOperatorException {
		StructuredCloudInterface sc_clone 
			= (StructuredCloudInterface) sc.copy();
		if(m_add_cloud != null) {
			sc_clone.addStructuredCloud(m_add_cloud); 
		}
		if(m_remove_tags != null) {
			sc_clone.removeStructuredCloud(m_remove_tags);
		}
		for(CloudMathExpression shift : m_shifts) {
			sc_clone.shiftCloud(shift);
		}
		return sc_clone;
	}

	public StructuredTagCloud getAddCloud() {
		return m_add_cloud;	
	}

	public StructuredTagCloud getRemoveCloud() {
		return m_remove_tags;	
	}
	
	public void setDuration(Duration dur) {
		m_duration = dur;
	}
	
	public Duration getDuration() throws ScenarioModelException { 
		if(m_duration == null) {
			throw new UnimplementedException("Should at least have a default duration");
		}
		return m_duration; 
	}

	public void addShift(CloudMathExpression cme) {
		m_shifts.add(cme);
		
	}
}
