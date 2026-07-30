package com.johnbenjamincassel.scenariomodel.simulation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;

import org.joda.time.Duration;

import com.johnbenjamincassel.scenariomodel.AnticipatedActions;
import com.johnbenjamincassel.scenariomodel.Criteria;
import com.johnbenjamincassel.scenariomodel.Event;
import com.johnbenjamincassel.scenariomodel.Impact;
import com.johnbenjamincassel.scenariomodel.ScenarioModel;
import com.johnbenjamincassel.scenariomodel.Stakeholder;
import com.johnbenjamincassel.scenariomodel.StateInTime;
import com.johnbenjamincassel.scenariomodel.exceptions.ScenarioModelException;
import com.johnbenjamincassel.taglibs.AbsoluteTimeInstant;
import com.johnbenjamincassel.taglibs.InstantInterface;
import com.johnbenjamincassel.taglibs.LongInstant;
import com.johnbenjamincassel.taglibs.Sequence;
import com.johnbenjamincassel.taglibs.StructuredCloudInterface;
import com.johnbenjamincassel.taglibs.StructuredTagCloud;
import com.johnbenjamincassel.utilities.PointProfiler;
import com.johnbenjamincassel.utilities.RandomNumberManager;
import com.johnbenjamincassel.utilities.datastructures.HashToHashMap;
import com.johnbenjamincassel.utilities.datastructures.HashToHashSet;
import com.johnbenjamincassel.utilities.datastructures.WeightedThing;
import com.johnbenjamincassel.utilities.exceptions.UndefinedOperatorException;

public class ScenarioSimulator {
	ScenarioModel m_sm;
	ScenarioParameters m_sp;
	PointProfiler m_pp = new PointProfiler();
	
	public ScenarioSimulator(ScenarioParameters sp) {
		m_sp = sp;
		m_sm = sp.getModel();
	}
	
	public void runSimulationFromViewpoint(Stakeholder ob, RandomNumberManager rnm) {
		throw new RuntimeException("fix this");
	}
	
	public SimulationHistory runSampleFromViewpoint(Stakeholder ob, 
			RandomNumberManager rnm) throws UndefinedOperatorException, ScenarioModelException {
		
		ArrayList<StructuredTagCloud> current_state 
			= m_sm.sampleCurrentState(ob, rnm);
		ArrayList<StructuredCloudInterface> current
			= new ArrayList<StructuredCloudInterface>();
		boolean different = true;
		AbsoluteTimeInstant current_time = m_sm.getStartInstant();
		AbsoluteTimeInstant start_time = current_time;
		SimulationHistory sim_hist = new  SimulationHistory(current_time);
	
		StateInTime resulting =null;
		int step = 0;
		Duration elapsed_duration = null;
		do {
			m_pp.givePoint("get impacts");
			sim_hist.addImpacts(m_sm.getImpacts(ob, current_state, current_time));
			sim_hist.addState(current_state);
			current.clear();
			current.addAll(current_state);
			m_pp.givePoint("sample antipations");
			current.addAll(m_sm.sampleAnticipatedActions(ob, current_state, rnm));
			m_pp.givePoint("sample events");
			HashToHashMap<Event, String, Object> anticipated_events 
				= m_sm.sampleEvents(ob, current, rnm);
			m_pp.givePoint("transition");
			resulting = m_sm.transitionToResultingFromConsequences(
					m_sm.getProjectedConsequences(anticipated_events), current,
					current_time);
			
			m_pp.givePoint("compare");
			different = (StructuredTagCloud.compareSTCLists(current_state, resulting.getState()) != 0);
			m_pp.givePoint("resulting becomes current");
			current_state=resulting.getState();
			current_time=resulting.getTime();
			elapsed_duration = start_time.getDurationBetween(current_time);
			step++;
		} while(different && m_sp.continueSimulation(step, elapsed_duration));
		m_pp.giveEndPoint("end");
		
		return sim_hist;
	}
	
	public PointProfiler getPointProfiler() {
		return m_pp;
	}
	
	
}
