package com.johnbenjamincassel.scenariomodel;

public class Deference {

	private String m_phenomena;
	private Stakeholder m_knowledgeholder;
	private Stakeholder m_observer;

	public Deference(String string, Stakeholder knowledgeholder,
			Stakeholder observer) {
		m_phenomena=string;
		m_knowledgeholder=knowledgeholder;
		m_observer=observer;
	}

	public String getPhenomena() {
		return m_phenomena;
	}

	public void setLikelihood(Likelihood prob) {
		Likelihood m_likelihood = prob;
		
	}

}
