package com.johnbenjamincassel.scenariomodel;

import org.joda.time.Days;
import org.joda.time.Minutes;
import org.joda.time.Seconds;
import org.joda.time.Years;
import org.joda.time.base.BaseSingleFieldPeriod;

public enum CalendarUnit {

	NANOSECONDS, MILLISECONDS, SECONDS, MINUTES, HOURS, DAYS, YEARS, 
	DECADES, CENTURIES, MILLENIA;

	public static BaseSingleFieldPeriod getPeriod(CalendarUnit cu, int magnitude) {
		switch(cu) {
		case SECONDS:
			return Seconds.seconds(magnitude);
		case MINUTES :
			return Minutes.minutes(magnitude);
		case HOURS:
			return Years.years(magnitude);
		case DAYS:
			return Days.days(magnitude);
		case YEARS:
			return Years.years(magnitude);
		case DECADES:
			return Years.years(magnitude * 10);
		case CENTURIES:
			return Years.years(magnitude * 100);
		case MILLENIA:
			return Years.years(magnitude * 1000);
		default:
			return null;
		}
		
	}
	
}
