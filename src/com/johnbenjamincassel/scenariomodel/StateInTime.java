package com.johnbenjamincassel.scenariomodel;

import java.util.ArrayList;

import com.johnbenjamincassel.taglibs.AbsoluteTimeInstant;
import com.johnbenjamincassel.taglibs.StructuredTagCloud;

public class StateInTime {

	private ArrayList<StructuredTagCloud> m_state;
	AbsoluteTimeInstant m_time;
	
	public StateInTime(ArrayList<StructuredTagCloud> state,
			AbsoluteTimeInstant time) {
		m_state=state;
		m_time = time;
	}

	public ArrayList<StructuredTagCloud> getState() {
		
		return m_state;
	}

	public AbsoluteTimeInstant getTime() {
		return m_time;
	}

}
