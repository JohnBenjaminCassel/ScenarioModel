package com.johnbenjamincassel.scenariomodel;

import java.util.Collection;
import java.util.HashSet;

public abstract class Observable implements Named {
	protected HashSet<Stakeholder> m_observers = new HashSet<Stakeholder>();
	private String m_name;
	
	public Observable(String name) {
		m_name=name;
	}
	
	public String getName() {
		return m_name;
	}
	
	public void addStakeholder(Stakeholder observer) {
		m_observers.add(observer);
	}
	
	public HashSet<Stakeholder> getStakeholders() {
		return m_observers;
	}
	
	public static HashSet<Observable> filterObservables(Collection<? extends Observable> observables,
			Stakeholder observer) {
		HashSet<Observable> filtered = new HashSet<Observable>();
		for(Observable ob : observables) {
			if(ob.m_observers.contains(observer)) {
				filtered.add(ob);
			}
		}
		return filtered;
	}
}
