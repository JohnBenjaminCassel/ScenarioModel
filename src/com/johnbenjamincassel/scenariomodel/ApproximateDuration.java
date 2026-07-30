package com.johnbenjamincassel.scenariomodel;

import org.joda.time.base.BaseSingleFieldPeriod;

public class ApproximateDuration implements Duration {

	private SpecificDuration m_duration;

	public ApproximateDuration(CalendarUnit cu) {
		m_duration = new SpecificDuration(3, cu);
	}

	@Override
	public int compareTo(Duration d) {
		return m_duration.compareTo(d);
	}

	@Override
	public BaseSingleFieldPeriod getPeriod() {
		return m_duration.getPeriod();
	}

}
