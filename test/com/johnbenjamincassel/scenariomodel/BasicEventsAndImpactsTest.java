package com.johnbenjamincassel.scenariomodel;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import org.antlr.runtime.RecognitionException;
import org.apache.log4j.Level;
import org.apache.log4j.Logger;

import com.johnbenjamincassel.scenariomodel.exceptions.ScenarioModelException;
import com.johnbenjamincassel.scenariomodel.exceptions.UnimplementedException;
import com.johnbenjamincassel.taglibs.StructuredCloudInterface;
import com.johnbenjamincassel.taglibs.StructuredTagCloud;
import com.johnbenjamincassel.utilities.CollectionPrinter;
import com.johnbenjamincassel.utilities.RandomNumberManager;
import com.johnbenjamincassel.utilities.datastructures.HashToHashMap;
import com.johnbenjamincassel.utilities.datastructures.HashToHashSet;
import com.johnbenjamincassel.utilities.exceptions.UndefinedOperatorException;

import org.apache.log4j.BasicConfigurator;

public class BasicEventsAndImpactsTest {
	
	@Before
	public void setUp() {
		BasicConfigurator.configure();
		Logger.getLogger("com.johnbenjamincassel.conditionable").setLevel(Level.ERROR);
	}
	
	@Test
	public void testCurrentAnticipations() {
		ScenarioModel sm;
		RandomNumberManager rnm = new RandomNumberManager();
		try {
			sm = ScenarioModelExtendedParser.parseScenarioModelFile("codingRMP3.txt");
			Stakeholder ob = sm.getStakeholder("CanadianCACTechExpert");
			ArrayList<StructuredTagCloud> current_state_clouds 
				= sm.sampleCurrentState(ob, rnm);
			HashSet<AnticipatedActions> consolidated_anticipations 
				= sm.sampleAnticipatedActions(ob, current_state_clouds, rnm);
			Assert.assertFalse(consolidated_anticipations.isEmpty());
		} catch (RecognitionException e) {
			Assert.fail(e.getMessage());
		} catch (IOException e) {
			Assert.fail(e.getMessage());
		}
		
	}
	
	@Test
	public void testCurrentImpacts() {
		try {
			RandomNumberManager rnm = new RandomNumberManager();
			ScenarioModel sm = ScenarioModelExtendedParser.parseScenarioModelFile("codingRMP3.txt");
			HashToHashSet<Stakeholder, Impact> current_impacts 
				= sm.getCurrentImpacts("CanadianCACTechExpert",rnm);
			/*
			System.out.println("current impacts");
			for(Stakeholder stakeholder : current_impacts.keySet()) {
				System.out.println(stakeholder.getName());
				for(Impact i : current_impacts.get(stakeholder)) {
					System.out.println("\t" + i.getName());
				}
			} */
		} catch (RecognitionException e) {
			Assert.fail(e.getMessage());
		} catch (IOException e) {
			Assert.fail(e.getMessage());
		} catch (UndefinedOperatorException e) {
			Assert.fail(e.getMessage());
		}
	}
	
	@Test
	public void testAnticipatedEvents() {
		ScenarioModel sm;
		RandomNumberManager rnm = new RandomNumberManager();
		try {
			sm = ScenarioModelExtendedParser.parseScenarioModelFile("codingRMP3.txt");
			Stakeholder ob = sm.m_stakeholder_map.get("CanadianCACTechExpert");
			ArrayList<StructuredTagCloud> current_state_clouds 
				= sm.sampleCurrentState(ob,rnm);
			ArrayList<StructuredCloudInterface> current 
				= new ArrayList<StructuredCloudInterface>(
					sm.sampleAnticipatedActions(ob, current_state_clouds, rnm));
			current.addAll(current_state_clouds);
			HashToHashMap<Event, String, Object> anticipated_events 
				= sm.sampleEvents(ob, current, rnm);
			/*System.out.println("-- anticipated events --");
			for(Event e : anticipated_events.keySet()) {
				System.out.println(e.getName());
			}*/
		} catch (RecognitionException e) {
			Assert.fail(e.getMessage());
		} catch (IOException e) {
			Assert.fail(e.getMessage());
		}
	}
	
	@Test
	public void stateCorruptionTest() {
		try {
			ScenarioModel sm = ScenarioModelExtendedParser.parseScenarioModelFile("codingRMP3.txt");
			Stakeholder ob = sm.getStakeholder("CanadianCACTechExpert");
			RandomNumberManager rnm = new RandomNumberManager();
			ArrayList<StructuredTagCloud> current_state_clouds 
				= sm.sampleCurrentState(ob, rnm);
			sm.getAnticipatedImpacts("CanadianCACTechExpert", rnm);
			ArrayList<StructuredTagCloud> current_state_clouds_two = sm.sampleCurrentState(ob, rnm);
			Assert.assertEquals(current_state_clouds, current_state_clouds_two);
		} catch (RecognitionException e) {
			Assert.fail(e.getMessage());
		} catch (IOException e) {
			Assert.fail(e.getMessage());
		} catch (UndefinedOperatorException e) {
			Assert.fail(e.getMessage());
		} catch (ScenarioModelException e) {
			Assert.fail(e.getMessage());
		}
	}
	
	@Test
	public void stakeholderCorruptionTest()  {
		RandomNumberManager rnm = new RandomNumberManager();
		try {
			ScenarioModel sm = ScenarioModelExtendedParser.parseScenarioModelFile("codingRMP3.txt");
			Stakeholder ob = sm.getStakeholder("CanadianCACTechExpert");
			Collection<Stakeholder> stakeholders = sm.getAllStakeholders();
			sm.getAnticipatedImpacts(ob, rnm);
			Collection<Stakeholder> stakeholders_two =  sm.getAllStakeholders();
			Assert.assertEquals(stakeholders, stakeholders_two);
		} catch (RecognitionException e) {
			Assert.fail(e.getMessage());
		} catch (IOException e) {
			Assert.fail(e.getMessage());
		} catch (UndefinedOperatorException e) {
			Assert.fail(e.getMessage());
		} catch (UnimplementedException e) {
			Assert.fail(e.getMessage());
		} catch (ScenarioModelException e) {
			Assert.fail(e.getMessage());
		}
	}
	
	
	
	@Test
	public void impactsCorruptionTest() {
		RandomNumberManager rnm = new RandomNumberManager();
		try {
			ScenarioModel sm = ScenarioModelExtendedParser.parseScenarioModelFile("codingRMP3.txt");
			HashToHashSet<Stakeholder, Impact> current_impacts 
				= sm.getCurrentImpacts("CanadianCACTechExpert",rnm);
			sm.getAnticipatedImpacts("CanadianCACTechExpert", rnm);
			HashToHashSet<Stakeholder, Impact> current_impacts_two 
				= sm.getCurrentImpacts("CanadianCACTechExpert",rnm);
			Assert.assertEquals(current_impacts, current_impacts_two);
		} catch (RecognitionException e) {
			Assert.fail(e.getMessage());
		} catch (IOException e) {
			Assert.fail(e.getMessage());
		} catch (UndefinedOperatorException e) {
			Assert.fail(e.getMessage());
		} catch (ScenarioModelException e) {
			Assert.fail(e.getMessage());
		}
	}
	
	
	
	@Test
	public void testAnticipatedImpacts() {
		RandomNumberManager rnm = new RandomNumberManager();
		try {
			ScenarioModel sm = ScenarioModelExtendedParser.parseScenarioModelFile("codingRMP3.txt");
			HashToHashSet<Stakeholder, Impact> current_impacts 
				= sm.getCurrentImpacts("CanadianCACTechExpert", rnm);
			HashToHashSet<Stakeholder, Impact> anticipated_impacts 
				= sm.getAnticipatedImpacts("CanadianCACTechExpert", rnm);
			anticipated_impacts.removeAll(current_impacts);
			anticipated_impacts.clearEmptyKeys();
			System.out.println("anticipated impacts");
			for(Stakeholder stakeholder : anticipated_impacts.keySet()) {
				System.out.println(stakeholder.getName());
				for(Impact i : anticipated_impacts.get(stakeholder)) {
					System.out.println("\t" + i.getName());
				}
			}
		} catch (RecognitionException e) {
			Assert.fail(e.getMessage());
		} catch (IOException e) {
			Assert.fail(e.getMessage());
		} catch (UndefinedOperatorException e) {
			Assert.fail(e.getMessage());
		} catch (ScenarioModelException e) {
			Assert.fail(e.getMessage());
		}
	}

	@Test
	public void testImpliedAvailableActions() {
		System.out.println("Testing implied available actions");
		try {
			ScenarioModel sm 
				= ScenarioModelExtendedParser.parseScenarioModelFile("codingRMP3.txt");
			HashToHashSet<Stakeholder, Action> iaa 
				= sm.getImpliedAvailableActions();
			iaa.printContent();
		} catch (RecognitionException e) {
			Assert.fail(e.getMessage());
		} catch (IOException e) {
			Assert.fail(e.getMessage());
		}
	}
	

}
