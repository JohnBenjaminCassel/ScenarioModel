package com.johnbenjamincassel.scenariomodel;

import java.util.Random;

public class CertainLikelihood implements QuantitativeLikelihood {

	@Override
	public boolean runTrial(Random r) {
		return true;
	}

	@Override
	public StringBuffer getRepresentation(StringBuffer sb) {
		sb.append("likelihood: certain");
		return sb;
	}

}
