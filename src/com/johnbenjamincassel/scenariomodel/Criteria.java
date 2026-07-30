package com.johnbenjamincassel.scenariomodel;

public class Criteria implements Named {
	String m_name;
	Objective m_objective;
	private double m_epsilon;
	private DiscountRate m_alpha;
	public Criteria(String name) {
		m_name = name;
	}
	
	@Override
	public String getName() {
		return m_name;
	}

	public void setObjective(Objective objective) {
		m_objective = objective;
	}

	public void setEpsilon(double ep) { m_epsilon=ep; }

	public double getEpsilon() { return m_epsilon; }
	
	public void setDiscountRate(DiscountRate dr) { m_alpha = dr; }

	public DiscountRate getDiscountRate() { return m_alpha; }
}
