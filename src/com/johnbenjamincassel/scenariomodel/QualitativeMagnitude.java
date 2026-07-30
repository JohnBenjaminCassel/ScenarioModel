package com.johnbenjamincassel.scenariomodel;

public class QualitativeMagnitude implements Magnitude {

	private QualitativeMagnitudeSize m_size;
	private boolean m_rising;

	public void setMagnitudeSize(QualitativeMagnitudeSize size) {
		m_size = size;
		
	}

	public void causesRise(boolean rising) {
		m_rising = rising;
		
	}

}
