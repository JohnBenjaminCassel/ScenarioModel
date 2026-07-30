package com.johnbenjamincassel.scenariomodel;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;

import org.antlr.runtime.RecognitionException;
import org.apache.log4j.BasicConfigurator;
import org.apache.log4j.Level;
import org.apache.log4j.Logger;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import com.johnbenjamincassel.taglibs.StructuredTagCloud;
import com.johnbenjamincassel.utilities.RandomNumberManager;

public class ModelObjectsEqualityAndHashTests {
	
	@Before
	public void setUp() {
		BasicConfigurator.configure();
		Logger.getLogger("com.johnbenjamincassel.conditionable").setLevel(Level.INFO);
	}
	
	@Test
	public void testStateEquality() {
		ScenarioModel sm;
		RandomNumberManager rnm = new RandomNumberManager();
		try {
			sm = ScenarioModelExtendedParser.parseScenarioModelFile("codingRMP3.txt");
			Stakeholder ob = sm.getStakeholder("CanadianCACTechExpert");
			ArrayList<StructuredTagCloud> current 
				= sm.sampleCurrentState(ob, rnm);
			for(StructuredTagCloud sc : current) {
				Assert.assertEquals(sc.copy(),sc);
				Assert.assertEquals(sc.copy().hashCode(),sc.hashCode());
			}
		} catch (RecognitionException e) {
			Assert.fail(e.getMessage());
		} catch (IOException e) {
			Assert.fail(e.getMessage());
		}	
	}
	
	
	
	@Test
	public void testAnticipationEquality() {
		ScenarioModel sm;
		RandomNumberManager rnm = new RandomNumberManager();
		try {
			sm = ScenarioModelExtendedParser.parseScenarioModelFile("codingRMP3.txt");
			Stakeholder ob = sm.getStakeholder("CanadianCACTechExpert");
			ArrayList<StructuredTagCloud> current 
				= sm.sampleCurrentState(ob, rnm);
			HashSet<AnticipatedActions> consolidated_anticipations 
				= sm.sampleAnticipatedActions(ob, current,rnm);
			for(AnticipatedActions aa : consolidated_anticipations) {
				Assert.assertEquals(aa, aa.copy());
			}
		} catch (RecognitionException e) {
			Assert.fail(e.getMessage());
		} catch (IOException e) {
			Assert.fail(e.getMessage());
		}	
	}
	
}
