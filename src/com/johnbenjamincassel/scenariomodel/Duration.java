package com.johnbenjamincassel.scenariomodel;


import org.joda.time.base.BaseSingleFieldPeriod;

public interface Duration extends Comparable<Duration>{
	BaseSingleFieldPeriod getPeriod();	

}
