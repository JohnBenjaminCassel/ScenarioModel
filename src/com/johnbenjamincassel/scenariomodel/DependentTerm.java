package com.johnbenjamincassel.scenariomodel;

import java.util.HashSet;
import java.util.Random;

import com.johnbenjamincassel.utilities.RandomNumberManager;

public abstract class DependentTerm extends Observable {
	
	public DependentTerm(String name) {
		super(name);
	}

	protected Likelihood m_likelihood;
	private HashSet<Dependence> m_relevant_dependences 
		= new HashSet<Dependence>();
	
	public void setLikelihood(Likelihood prob) {
		m_likelihood = prob;
	}

	public Likelihood getLikelihood() {
		if(m_likelihood == null) {
			return new CertainLikelihood();
		}
		return m_likelihood;
	}
	
	public boolean hasLikelihood() {
		return m_likelihood != null;
	}

	public boolean runTrial(RandomNumberManager rnm) {
		return getLikelihood().runTrial(rnm.getRandom("DependentTerm("+getName()+")"));
	}

	public void addRevelantDependence(Dependence dependence) {
		m_relevant_dependences.add(dependence);
	}
	
	public HashSet<Dependence> getRelevantDependences() {
		return m_relevant_dependences;
	}
}
