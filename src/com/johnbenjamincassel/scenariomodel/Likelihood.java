package com.johnbenjamincassel.scenariomodel;

import java.util.Random;

public interface Likelihood {

	boolean runTrial(Random r);

	StringBuffer getRepresentation(StringBuffer stringBuffer);

}
