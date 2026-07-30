package com.johnbenjamincassel.scenariomodel;

import java.util.Random;

public class RangeLikelihood implements QuantitativeLikelihood {

	private double m_low;
	private double m_high;
	

	public RangeLikelihood(double w1, double w2) {
		if(w1<w2) { m_low =w1; m_high=w2;}
		else { m_low =w2; m_high=w1; }
	}


	@Override
	public boolean runTrial(Random r) {
		double sample = m_low + (r.nextDouble() * (m_high-m_low));
		return sample>=r.nextDouble();
	}
	
	@Override
	public StringBuffer getRepresentation(StringBuffer sb) {
		sb.append("likelihood low: ");
		sb.append(m_low);
		sb.append(", high: ");
		sb.append(m_high);
		return sb;
	}

}
