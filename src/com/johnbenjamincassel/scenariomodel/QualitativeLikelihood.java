package com.johnbenjamincassel.scenariomodel;

import java.util.Random;

public class QualitativeLikelihood implements Likelihood {

	private QualitativeLikelihoodMagnitude m_magnitude;
	private QualitativeCertainty m_certainty;

	public void setMagnitude(QualitativeLikelihoodMagnitude magnitude) {
		m_magnitude = magnitude;		
	}

	public void setCertainty(QualitativeCertainty certainty) {
		m_certainty = certainty;
	}

	
	public boolean runTrial(Random r) {
		throw new RuntimeException("FIX THIS");
	}

	@Override
	public StringBuffer getRepresentation(StringBuffer sb) {
		throw new RuntimeException("FIX THIS");
	}
}
