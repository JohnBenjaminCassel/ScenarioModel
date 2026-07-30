package com.johnbenjamincassel.scenariomodel;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;

import com.johnbenjamincassel.conditionable.Conditionable;
import com.johnbenjamincassel.taglibs.CloudMathExpression;
import com.johnbenjamincassel.taglibs.StructuredCloudInterface;
import com.johnbenjamincassel.taglibs.StructuredTagCloud;
import com.johnbenjamincassel.utilities.exceptions.UndefinedOperatorException;

public class AnticipatedActions implements Conditionable, StructuredCloudInterface {

	private HashSet<Action> m_actions = new HashSet<Action>();
	private Stakeholder m_stakeholder;

	public AnticipatedActions(Action action) {
		m_actions.add(action);
		m_stakeholder = Stakeholder.s_nature_stakeholder;
	}

	public AnticipatedActions(Action action, Stakeholder stakeholder) {
		m_actions.add(action);
		m_stakeholder = stakeholder;
	}
	
	public AnticipatedActions(AnticipatedActions aa) {
		m_stakeholder = (Stakeholder) aa.getStakeholder().copy();
		m_actions.addAll(aa.m_actions);
	}

	public boolean equals(Object o) {
		AnticipatedActions aa = (AnticipatedActions) o;
		if(! m_stakeholder.equals(aa.getStakeholder())) {
			return false;
		}
		Collection<Action> actions = aa.getActions();
		if(m_actions.size() != aa.getActions().size()) {
			return false;
		}
		return m_actions.containsAll(actions)  
			&& actions.containsAll(m_actions); 
	}
	
	public boolean evaluateCondition(String condition,
			ArrayList<Object> arguments) {
		HashSet<String> action_names
			= new HashSet<String>();
		for(Action a : m_actions) {
			action_names.add(a.getName());
		}
		if(condition.equals("does")) {
			for(Object arg : arguments) {
				if(arg instanceof String) {
					if(! action_names.contains(arg)) {
						return false;
					}
				}
				else { return false; }
			}
			return true;
		}
		if(condition.equals("contains")) {
			return m_stakeholder.evaluateCondition(condition, arguments);
		}
		return false;
	}

	public static HashSet<AnticipatedActions> 
	consolidateAnticipations(HashSet<AnticipatedActions> anticipated_actions) {
		HashMap<Stakeholder,AnticipatedActions> stake_set 
			= new HashMap<Stakeholder,AnticipatedActions>();
		for(AnticipatedActions aa : anticipated_actions) {
			Stakeholder sk = aa.getStakeholder();
			AnticipatedActions consolidated = stake_set.get(sk);
			if(consolidated == null) {
				consolidated = new AnticipatedActions(aa);
				
			}else {
				consolidated.addActions(aa.getActions());
			}
			stake_set.put(sk, consolidated);
		}
		return new HashSet<AnticipatedActions>(stake_set.values());
	}

	private void addActions(Collection<Action> actions) {
		m_actions.addAll(actions);
	}

	Collection<Action> getActions() {
		return m_actions;
	}

	Stakeholder getStakeholder() {
		return m_stakeholder;
		
	}

	@Override
	public void addStructuredCloud(StructuredTagCloud add_cloud) {
		m_stakeholder.addStructuredCloud(add_cloud);
		
	}

	@Override
	public StructuredCloudInterface copy() {
		return new AnticipatedActions(this);
	}

	@Override
	public void removeStructuredCloud(StructuredTagCloud remove_cloud) {
		m_stakeholder.removeStructuredCloud(remove_cloud);
	}	
	
	public String toString() {
		StringBuffer sb = new StringBuffer(m_stakeholder.cloudify().toString());
		sb.append(" does ");
		boolean next = false;
		for(Action action : m_actions) {
			if(next) { sb.append(", "); }
			else { next=true; }
			sb.append(action.getName());
		}
		return sb.toString();
	}

	@Override
	public void shiftCloud(CloudMathExpression shift)
			throws UndefinedOperatorException {
		m_stakeholder.shiftCloud(shift);
		
	}
}
