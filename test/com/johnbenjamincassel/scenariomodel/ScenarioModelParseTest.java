package com.johnbenjamincassel.scenariomodel;

import java.io.IOException;

import org.junit.Assert;

import org.antlr.runtime.RecognitionException;
import org.junit.Test;




public class ScenarioModelParseTest {

	@Test 
	public void testParse()  {
		
		ScenarioModel sm;
		try {
			sm = ScenarioModelExtendedParser.parseScenarioModelFile("codingRMP3.txt");
			Assert.assertNotNull(sm);
		} catch (RecognitionException e) {
			Assert.fail(e.getMessage());
		} catch (IOException e) {
			Assert.fail(e.getMessage());
		}
	}
	
	@Test
	public void testParseWithTime() {
		ScenarioModel sm;
		try {
			sm = ScenarioModelExtendedParser.parseScenarioModelFile("codingCarbonSequestration.txt");
			Assert.assertNotNull(sm);
		} catch (RecognitionException e) {
			Assert.fail(e.getMessage());
		} catch (IOException e) {
			Assert.fail(e.getMessage());
		}
		
	}
	
	
}
