package com.johnbenjamincassel.scenariomodel;

import java.util.HashSet;

import com.johnbenjamincassel.taglibs.StructuredTagCloud;

public class Sense extends Observable {

	private Observation m_observation;
	private Structure m_structure;
	private Likelihood m_likelihood;

	public Sense(Observation observation,
			Structure structure) {
		super("observe"+ observation.getName()+"when"+structure.toString());
		m_observation = observation;
		m_structure=structure;
		m_structure.addSense(this);
	}

	public void setLikelihood(Likelihood prob) {
		m_likelihood = prob;	
	}

	public Observation getObservation() {
		return m_observation;
	}


}
