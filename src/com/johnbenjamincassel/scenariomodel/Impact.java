package com.johnbenjamincassel.scenariomodel;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;

import org.joda.time.DateTime;

import com.johnbenjamincassel.conditionable.AndExpression;
import com.johnbenjamincassel.conditionable.BacktrackingEvaluator;
import com.johnbenjamincassel.conditionable.Conditionable;
import com.johnbenjamincassel.conditionable.Variable;
import com.johnbenjamincassel.taglibs.AbsoluteTimeInstant;
import com.johnbenjamincassel.taglibs.CloudExpression;
import com.johnbenjamincassel.taglibs.Cloudable;
import com.johnbenjamincassel.taglibs.InstantInterface;
import com.johnbenjamincassel.taglibs.StructuredTagCloud;
import com.johnbenjamincassel.utilities.CollectionPrinter;
import com.johnbenjamincassel.utilities.exceptions.UndefinedOperatorException;
import com.johnbenjamincassel.utilities.temporal.TemporalExpression;

public class Impact extends Observable implements Named {

	private Criteria m_criteria;
	private Stakeholder m_impacted_stakeholder;
	private Magnitude m_magnitude;
	private Variable m_stakeholder_variable;
	private LinkedList<CloudExpression> m_preconditions
		= new LinkedList<CloudExpression>();
	private TemporalExpression m_te;
	
	public Impact(String name) {
		super(name);
	}

	

	public void setCriteria(Criteria criteria) {
		m_criteria = criteria;
	}

	public void setPrecondition(CloudExpression state_expression) {
		m_preconditions.add(state_expression);
	}

	public void setImpactedStakeholder(Stakeholder stakeholder) {
		m_impacted_stakeholder = stakeholder;
	}

	public void setMagnitude(Magnitude mag) {
		m_magnitude = mag;
		
	}

	public void setImpactedStakeholder(Variable va) {
		m_stakeholder_variable = va;
	}

	public HashSet<String> getImpactedStakeholders(
			ArrayList<? extends Cloudable> current_state_clouds, 
			HashMap<String, Stakeholder> model_stakeholder_map,
			AbsoluteTimeInstant current_time) throws UndefinedOperatorException {
		HashSet<String> impacted_stakeholders = new HashSet<String>();
		if(m_te != null && !(m_te.satisfiedBy(current_time))) {
			return impacted_stakeholders;
		}
		BacktrackingEvaluator b_eval 
			= new BacktrackingEvaluator(AndExpression.formAndChain(m_preconditions));
		HashMap results = b_eval.evaluate(current_state_clouds);
		if(results != null) {
			
			if(m_impacted_stakeholder != null) {
				impacted_stakeholders.add(m_impacted_stakeholder.getName());
			}
			else {
				try {
					Object stakeholder_value 
						= results.get(m_stakeholder_variable.getName());
					if(stakeholder_value instanceof String) {
						String stakeholder_name = (String) stakeholder_value; 
						impacted_stakeholders.add(stakeholder_name);
					}
					else if(stakeholder_value instanceof StructuredTagCloud){
						StructuredTagCloud stakeholder_cloud 
							= (StructuredTagCloud) stakeholder_value;
						for(String tag : stakeholder_cloud.getTags()) {
							if(model_stakeholder_map.containsKey(tag)) {
								impacted_stakeholders.add(tag);
							}
						}
					}
					else {
						throw new RuntimeException("Unexpected stakeholder type: "
							+ stakeholder_value);
					}
				} 
				catch(ClassCastException ce) {
					System.out.println(ce.getMessage());
					ce.printStackTrace();
					CollectionPrinter.printMap(results);
				}
			}
		}
		return impacted_stakeholders;	
	}
	
	public String toString() {
		return "Impact("+getName()+")";
	}
	
	public int hashCode() {
		return toString().hashCode();
	}
	
	public boolean equals(Object o) {
		if(o instanceof Impact) {
			return ((Impact) o).getName().equals(getName());
		}
		return false;
	}

	public StringBuffer getRepresentation(StringBuffer sb) {
		sb.append(toString());
		return sb;
	}

	public void setTemporalExpression(TemporalExpression te) {
		m_te = te;
	}

	public Criteria getCriteria() {
		return m_criteria;
		
	}

	public Magnitude getMagnitude() {
		return m_magnitude;
	}
}
