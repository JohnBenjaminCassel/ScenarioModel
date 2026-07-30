package com.johnbenjamincassel.scenariomodel;

import com.johnbenjamincassel.taglibs.StructuredCloudInterface;


public class CurrentStructure extends DependentTerm {

	Structure m_structure;
	public CurrentStructure(Structure s) {
		super("current"+s.toString());
		m_structure = s;
	}
	

	public Structure getStructure() {
		return m_structure;
	}

}
