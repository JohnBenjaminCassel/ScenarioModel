package com.johnbenjamincassel.scenariomodel;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Map.Entry;

import org.antlr.runtime.RecognitionException;
import org.junit.Assert;
import org.junit.Ignore;
import org.junit.Test;

import com.johnbenjamincassel.scenariomodel.exceptions.ScenarioModelException;
import com.johnbenjamincassel.scenariomodel.simulation.ScenarioParameters;
import com.johnbenjamincassel.scenariomodel.simulation.ScenarioSimulator;
import com.johnbenjamincassel.scenariomodel.simulation.SimulationHistory;
import com.johnbenjamincassel.taglibs.StructuredTagCloud;
import com.johnbenjamincassel.taglibs.TagCloud;
import com.johnbenjamincassel.utilities.ObjectCounter;
import com.johnbenjamincassel.utilities.RandomNumberManager;
import com.johnbenjamincassel.utilities.exceptions.UndefinedOperatorException;

public class SimpleSimulationTest {

	@Test 
	public void testProbabilisticEvents() {
		try {
			ScenarioModel sm 
				= ScenarioModelExtendedParser.parseScenarioModelFile("toyTestExample1.txt");
			ScenarioParameters sp = new ScenarioParameters(sm);
			sp.setDefaultMaxStepCount();
			ScenarioSimulator sim = new ScenarioSimulator(sp);
			RandomNumberManager rnm = new RandomNumberManager();
			
			//TagCloud average_state = new TagCloud();
			int runs = 1000;
			ObjectCounter<String> oc = new ObjectCounter<String>();
			for(int i = 0;i < runs;i++) {
				SimulationHistory hist 
					= sim.runSampleFromViewpoint(sm.getStakeholder("sk1"), rnm);
				TagCloud end_state = new TagCloud();
				for(StructuredTagCloud stc : hist.getEndStates()) {
					end_state.addIndexedTags(stc.collapse().getIndexedTags());
				}
				//average_state.addTags(end_state.getWeightedTags());
				oc.count(end_state.toString());
			}
			//average_state.scale(1.0/runs);
			StringBuffer sb = new StringBuffer();
			//average_state.getRepresentation(sb);
			//sb.append("\n");
			
			for(Entry<String, Integer> e : oc.getCounts().entrySet()) {
				sb.append(e.getKey());
				sb.append(":");
				sb.append(e.getValue());
				sb.append("  ");
			}
			sb.append("\n");
			
			sim.getPointProfiler().getRepresentation(sb);
			System.out.println(sb);
			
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
	public void testQuantDynamics()  {
		try{
			RandomNumberManager rnm = new RandomNumberManager();
			ScenarioModel sm 
				= ScenarioModelExtendedParser.parseScenarioModelFile("toyQuantDynamicsTest.txt");
			ScenarioParameters sp = new ScenarioParameters(sm);
			sp.setMaxStepCount(20);
			ScenarioSimulator sim = new ScenarioSimulator(sp);
			SimulationHistory hist = sim.runSampleFromViewpoint(sm.getStakeholder("sk1"), rnm);
			for(ArrayList<StructuredTagCloud> stage : hist.getStates()) {
				StringBuffer sb = new StringBuffer();
				for(StructuredTagCloud stc : stage) {
					stc.getRepresentation(sb);
					sb.append("  ");
				}
				System.out.print(sb.toString());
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
	
	public void testTemporalDynamics() {
		RandomNumberManager rnm = new RandomNumberManager();
		try {
			ScenarioModel sm 
				= ScenarioModelExtendedParser.parseScenarioModelFile("toyTemporalDynamicsTest.txt");
		} catch (RecognitionException e) {
			Assert.fail(e.getMessage());
		} catch (IOException e) {
			Assert.fail(e.getMessage());
		}
	}
	
}
