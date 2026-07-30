package com.johnbenjamincassel.scenariomodel;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;

import com.johnbenjamincassel.conditionable.AbstractExpression;
import com.johnbenjamincassel.conditionable.BacktrackingEvaluator;
import com.johnbenjamincassel.taglibs.Cloudable;
import com.johnbenjamincassel.utilities.datastructures.HashToHashSet;

public class Anticipation extends DependentTerm {

	
	public Anticipation(String name) {
		super(name);
	}

	private HashSet<AnticipatedActions> m_anticipated_actions
		= new HashSet<AnticipatedActions>();
	private Consequence m_causing_consequence;

	
	public void addStakeholder(Stakeholder observer) {
		super.addStakeholder(observer);
		observer.addAnticipation(this);
	}

	public void addEvent(AnticipatedActions evt) {
		m_anticipated_actions.add(evt);
	}

	public HashSet<AnticipatedActions> getAnticipatedActions() {
		return m_anticipated_actions;
	}

	public void setCausingConsequence(Consequence c) {
		m_causing_consequence = c;
	}

	public Consequence getCausingConsequence() {
		return m_causing_consequence;
	}

	public HashToHashSet<DependentTerm, AnticipatedActions> projectAnticipatedActions(
			ArrayList<? extends Cloudable> current_state_clouds, 
			HashToHashSet<DependentTerm, AnticipatedActions> set) {
		Consequence cause = getCausingConsequence();
		if(cause == null) {
			set.putAll(this, m_anticipated_actions);
			return set;
		}
		AbstractExpression exp = cause.getCurrentExpression();
		BacktrackingEvaluator b_eval 
			= new BacktrackingEvaluator(exp);
		if(b_eval.evaluate(current_state_clouds) != null) {
			set.putAll(this,m_anticipated_actions);
		}
		return set;
	}


}
