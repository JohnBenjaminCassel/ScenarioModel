package com.johnbenjamincassel.scenariomodel;

import org.joda.time.DateTime;

import com.johnbenjamincassel.taglibs.AbsoluteTimeInstant;
import com.johnbenjamincassel.utilities.datastructures.DateTimeWrapper;
import com.johnbenjamincassel.utilities.temporal.*;

public class AbsoluteTemporalExpression implements TemporalExpression {

	private AbsoluteTimeInstant m_reference_date;
	private TemporalRelation m_tr;

	public AbsoluteTemporalExpression(TemporalRelation tr, DateTimeWrapper dtw) {
		m_reference_date = new AbsoluteTimeInstant(dtw.getDateTime());
		m_tr=tr;
	}

	
	public boolean satisfiedBy(AbsoluteTimeInstant time) {
		
		return m_reference_date.satisfies(time, m_tr);
		
	}


	@Override
	public boolean satisfiedBy(TemporalInstant time) {
		
		return false;
	}


	

}
