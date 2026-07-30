package com.johnbenjamincassel.scenariomodel;

import java.util.Random;

public class FuzzyPointLikelihood implements QuantitativeLikelihood {

	private double m_standard_deviation;
	private double m_probability;

	public FuzzyPointLikelihood(double standard_deviation) {
		m_standard_deviation = standard_deviation;
	}

	public FuzzyPointLikelihood(double standard_deviation, double probability) {
		m_standard_deviation = standard_deviation;
		m_probability = probability;
	}
	
	public void setProbability(double p) {
		m_probability = p;
	}

	
	public boolean runTrial(Random r) {
		double sample=m_probability+(r.nextGaussian()*m_standard_deviation);
		return sample>=r.nextDouble();
	}

	@Override
	public StringBuffer getRepresentation(StringBuffer sb) {
		sb.append("likelihood prob: ");
		sb.append(m_probability);
		sb.append(", std dev: ");
		sb.append(m_standard_deviation);
		return sb;
	}

	
	
}
