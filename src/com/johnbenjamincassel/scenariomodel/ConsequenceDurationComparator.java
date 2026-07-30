package com.johnbenjamincassel.scenariomodel;

import java.util.Comparator;

import com.johnbenjamincassel.scenariomodel.exceptions.ScenarioModelException;

public class ConsequenceDurationComparator implements
		Comparator<Consequence> {

	@Override
	public int compare(Consequence o1, Consequence o2) {
		try {
			return o1.getDuration().compareTo(o2.getDuration());
		} catch (ScenarioModelException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return 0;
		}
	}

}
