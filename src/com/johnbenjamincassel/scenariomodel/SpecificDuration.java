package com.johnbenjamincassel.scenariomodel;


import org.joda.time.Period;
import org.joda.time.base.BaseSingleFieldPeriod;



public class SpecificDuration implements Duration {

	BaseSingleFieldPeriod m_period;
	
	public SpecificDuration(int w, CalendarUnit cu) {
		m_period=CalendarUnit.getPeriod(cu, w);
	}

	public int compareTo(Duration o) {
		return m_period.compareTo(o.getPeriod());
	}

	@Override
	public BaseSingleFieldPeriod getPeriod() {
		return m_period;
	}

}
