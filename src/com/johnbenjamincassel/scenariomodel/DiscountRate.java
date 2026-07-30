package com.johnbenjamincassel.scenariomodel;

public class DiscountRate {

	private double m_rate;
	private CalendarUnit m_unit;
	
	
	public DiscountRate(double rate) {
		m_rate = rate;
	}

	public void setUnit(CalendarUnit cu) {
		m_unit = cu;
	}

}
