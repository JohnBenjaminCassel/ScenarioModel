package com.johnbenjamincassel.scenariomodel.simulation;

import java.util.HashMap;

import org.joda.time.Duration;

import com.johnbenjamincassel.scenariomodel.Criteria;
import com.johnbenjamincassel.scenariomodel.DiscountRate;
import com.johnbenjamincassel.scenariomodel.Impact;
import com.johnbenjamincassel.scenariomodel.Magnitude;
import com.johnbenjamincassel.scenariomodel.ScenarioModel;
import com.johnbenjamincassel.utilities.datastructures.HashToArrayList;

public class ScenarioParameters {

	private ScenarioModel m_sm;
	HashToArrayList<Criteria, Magnitude> m_critera_to_magnitudes
		= new HashToArrayList<Criteria, Magnitude>();
	
	HashMap<Criteria, Double> m_criteria_to_epsilon
		= new HashMap<Criteria, Double>();

	HashMap<Criteria, DiscountRate> m_criteria_to_discount_rate
		= new HashMap<Criteria, DiscountRate>();	
	
	boolean m_has_max_steps = false;
	long m_max_steps = 0;
	private Duration m_max_duration =null;
	boolean m_has_max_duration = false;
	
	public ScenarioParameters(ScenarioModel sm) {
		m_sm=sm;
		for(Criteria c : sm.getAllCriteria()) {
			m_criteria_to_epsilon.put(c, c.getEpsilon());
			m_criteria_to_discount_rate.put(c, c.getDiscountRate());
		}
		for(Impact im : sm.getAllImpacts()) {
			m_critera_to_magnitudes.put(im.getCriteria(), 
				im.getMagnitude());
		}
	}
	
	public void setMaxStepCount(long max_steps) {
		m_has_max_steps = true;
		m_max_steps = max_steps;
	}
	
	public void setDefaultMaxStepCount() {
		setMaxStepCount(100000);
	}
	
	public boolean continueSimulation(int steps, Duration elapsed_duration) {
		if(m_has_max_steps) {
			if(steps > m_max_steps) {
				return false;
			}
		}
		if(m_has_max_duration) {
			if(m_max_duration.isShorterThan(elapsed_duration)) {
				return false;
			}
		}
		return true;
	}

	public ScenarioModel getModel() {
		return m_sm;
	}
}
