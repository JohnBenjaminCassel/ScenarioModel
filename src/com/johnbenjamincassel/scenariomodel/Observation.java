package com.johnbenjamincassel.scenariomodel;

import java.util.HashSet;

public class Observation extends Observable {

	
	private HashSet<Sense> m_senses;

	
	public Observation(String name) {
		super(name);
	}

	public void addSense(Sense sense) {
		m_senses.add(sense);
	}

	public HashSet<Sense> getSenses() {
		return m_senses;
	}
}
