package com.johnbenjamincassel.scenariomodel;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

import org.joda.time.DateTime;



import com.johnbenjamincassel.scenariomodel.exceptions.ScenarioModelException;
import com.johnbenjamincassel.scenariomodel.exceptions.UnimplementedException;
import com.johnbenjamincassel.taglibs.AbsoluteTimeInstant;

import com.johnbenjamincassel.taglibs.InstantInterface;
import com.johnbenjamincassel.taglibs.StructuredCloudInterface;
import com.johnbenjamincassel.taglibs.StructuredTagCloud;
import com.johnbenjamincassel.utilities.RandomNumberManager;
import com.johnbenjamincassel.utilities.datastructures.HashToArrayList;
import com.johnbenjamincassel.utilities.datastructures.HashToHashMap;
import com.johnbenjamincassel.utilities.datastructures.HashToHashSet;
import com.johnbenjamincassel.utilities.datastructures.OneTypeHashToHashSet;
import com.johnbenjamincassel.utilities.datastructures.Pair;
import com.johnbenjamincassel.utilities.datastructures.WeightedThing;
import com.johnbenjamincassel.utilities.exceptions.UndefinedOperatorException;

public class ScenarioModel {
	
	
	
	HashMap<String,Structure> m_structure_map
		= new HashMap<String,Structure>();
	
	HashMap<String, Action> m_action_map
		= new HashMap<String,Action>();
	public HashMap<String, Criteria> m_criteria_map
		= new HashMap<String,Criteria>();
	HashMap<String, Stakeholder> m_stakeholder_map
		= new HashMap<String,Stakeholder>();
	HashSet<Sense> m_sense_set
		= new HashSet<Sense>();
	HashMap<String, Event> m_event_map
		= new HashMap<String,Event>();
	private HashMap<String, Observation> m_observation_map
		= new HashMap<String,Observation>();
	private HashMap<String, Anticipation> m_anticipation_map
		= new HashMap<String, Anticipation>();
	private HashMap<String, Deference> m_deference_map
		= new HashMap<String,Deference>();
	private HashSet<Impact> m_impact_set
		= new HashSet<Impact>();
	private HashToHashSet<DependentTerm, Dependence> m_dependence_hash
		= new HashToHashSet<DependentTerm, Dependence>();

	private AbsoluteTimeInstant m_start_time;
	
	public void addStructure(Structure s) {
		m_structure_map.put(s.getName(),s);
	}
	
	public void addAction(Action act) {
		m_action_map.put(act.getName(),act);
	}
	
	public boolean hasAction(String a) {
		return m_action_map.containsKey(a);
	}

	public void addImpact(Impact imp) {
		m_impact_set.add(imp);
	}

	public void addCriteria(Criteria crit) {
		m_criteria_map.put(crit.getName(),crit);	
	}

	public Object getStructure(String name) {
		return  m_structure_map.get(name);
	}
	
	public Structure getOrAddStructure(String structure_name) {
		Structure s = m_structure_map.get(structure_name);
		if(s == null) {
			s= new Structure(structure_name);
			addStructure(s);
		}
		return s;
	}
	
	public Structure getState(String structure_name) {
		Structure s = m_structure_map.get(structure_name);
		if(s == null) {
			throw new RuntimeException("state "+ structure_name+" not found in model");
		}
		return s;
	}

	public Stakeholder getStakeholder(String name) {
		Stakeholder s = m_stakeholder_map.get(name);
		if(s == null) {
			throw new RuntimeException("stakeholder "+ name+" not found in model");
		}
		return s;
	}
	
	public Sense makeSense(String observation, 
			String state) {
		Sense s = new Sense(m_observation_map.get(observation), 
				m_structure_map.get(state));
		m_sense_set.add(s);
		return s;
	}

	public void addSense(Sense sen) {
		m_sense_set.add(sen);
	}
	
	public HashSet<Sense> getSenses() {
		return m_sense_set;
		
	}

	public Event getEvent(String event) {
		return m_event_map.get(event);
	}

	public void addStakeholder(Stakeholder sk) {
		m_stakeholder_map.put(sk.getName(), sk);	
	}

	public void addEvent(Event ev) {
		m_event_map.put(ev.getName(), ev);	
		ev.checkPreconditions(this);
	}

	public void addObservation(Observation ob) {
		m_observation_map.put(ob.getName(),ob);
	}

	public void addAnticipation(Anticipation anti) {
		m_anticipation_map.put(anti.getName(), anti);
	}

	public void addDeference(Deference def) {
		m_deference_map.put(def.getPhenomena(), def);
	}

	public Action getAction(String name) {
		Action a = m_action_map.get(name);
		if(a == null) {
			throw new RuntimeException("action "+ name+" not found in model");
		}
		return a;
	}

	
	
	public Criteria getCriteria(String name) {
		Criteria c = m_criteria_map.get(name);
		if(c == null) {
			throw new RuntimeException("criteria "+ name+" not found in model");
		}
		return c;
	}
	
	public Collection<Stakeholder> getAllStakeholders() {
		return m_stakeholder_map.values();
	}

	public Set<String> getStakeholderNames() {
		return m_stakeholder_map.keySet();
	}
	/*
	private ArrayList<WeightedThing<StructuredTagCloud>> getCurrentState(Stakeholder ob) {
		ArrayList<WeightedThing<StructuredTagCloud>> state_clouds 
			= new ArrayList<WeightedThing<StructuredTagCloud>>();
		StringBuffer sb = new StringBuffer();
		for(CurrentStructure cs :  ob.getCurrentStructures()) {
			WeightedThing<Structure> st = cs.getWeightedThing();
			Structure s = st.getThing();
			StructuredTagCloud cloud = s.cloudifyStructured();
			if(cloud == null) { 
				throw new RuntimeException("cloud for state " 
					+ s.getName() + "was null"); 
			}
			state_clouds.add(new WeightedThing<StructuredTagCloud>(cloud.copy(), st.getWeight()));
		}	
		return state_clouds;
	}
	*/
	
	public HashToHashSet<Stakeholder, Impact> getCurrentImpacts(String ob, RandomNumberManager rnm) throws UndefinedOperatorException {
		return  getCurrentImpacts(m_stakeholder_map.get(ob),rnm);
	}
	
	public HashSet<Anticipation> getStakeholderAnticipations(Stakeholder ob ) {
		return new HashSet<Anticipation>(ob.m_anticipations);
	}
	
	public HashToHashSet<Stakeholder,Action> getImpliedAvailableActions() {
		HashToHashSet<Stakeholder, Action> implied_available_actions
			= new HashToHashSet<Stakeholder, Action>();
		
		HashToHashSet<String, Action> actions_per_tag
			= new HashToHashSet<String, Action>();
		for(Anticipation a : m_anticipation_map.values()) {
			for(AnticipatedActions aa : a.getAnticipatedActions()) {
				implied_available_actions.putAll(aa.getStakeholder(), 
					aa.getActions());
			}
		}
		OneTypeHashToHashSet<String> tag_transition_map
			= new OneTypeHashToHashSet<String>();
		for(Event event : m_event_map.values()) {
			event.buildTagTransitionMap(tag_transition_map);
			actions_per_tag.putAll(event.getActionsPerTag(m_action_map));
		}
		for(String stakeholder_tag : m_stakeholder_map.keySet()) {
			Stakeholder sk = m_stakeholder_map.get(stakeholder_tag);
			if(actions_per_tag.containsKey(stakeholder_tag)) {
				implied_available_actions.putAll(sk, actions_per_tag.get(stakeholder_tag));
			}
			for(String tag :  tag_transition_map.getTransitively(stakeholder_tag)) {
				if(actions_per_tag.containsKey(tag)) {
					implied_available_actions.putAll(sk, actions_per_tag.get(tag));
				}
			}			
		}
		return implied_available_actions;
		
	}
	
	
	
	public HashSet<AnticipatedActions> sampleAnticipatedActions(Stakeholder ob, 
			ArrayList<StructuredTagCloud> current_state_clouds, RandomNumberManager rnm) {
		HashToHashSet<DependentTerm, AnticipatedActions> projections 
			= new HashToHashSet<DependentTerm, AnticipatedActions>();
		for(Anticipation an : getStakeholderAnticipations(ob)) {
			an.projectAnticipatedActions(current_state_clouds,
					projections);
		}	
		HashSet<AnticipatedActions> anticipated_actions
			= new HashSet<AnticipatedActions>();
		for(DependentTerm dt : projections.keySet()) {
			if(dt.runTrial(rnm)) {
				 anticipated_actions.addAll(projections.get(dt));
			}
		}
		return AnticipatedActions.consolidateAnticipations(anticipated_actions);
	}
	
	public HashToHashMap<Event, String, Object> gatherEventsUnsampled(Stakeholder ob,
			ArrayList<StructuredCloudInterface> current) {
		HashToHashMap<Event,String,Object> candidate_events 
			= new HashToHashMap<Event,String,Object>();
		for(Event e : getStakeholderEvents(ob)) {
			HashMap<String, Object> results 
				= e.evaluatePreconditions(current);
			if(results != null) {
				candidate_events.putAll(e, results);
			}
		}
		return candidate_events;
	}
	
	@SuppressWarnings("unchecked")
	public HashToHashMap<Event, String, Object> sampleEvents(Stakeholder ob,
			ArrayList<StructuredCloudInterface> current, 
			RandomNumberManager rnm) {
		HashToHashMap<Event,String,Object> candidate_events 
			= gatherEventsUnsampled(ob, current);
		@SuppressWarnings("rawtypes")
		HashSet triggered_events 
			= Dependence.sampleFromGraph(new HashSet<DependentTerm>(candidate_events.keySet()), rnm);
		candidate_events.retainKeys(new HashSet<Event>(triggered_events));
		return candidate_events;
	}
	
	/*
	public static String getStateString(ArrayList<WeightedThing<StructuredTagCloud>> state) {
		StringBuffer sb = new StringBuffer();
		for(WeightedThing<StructuredTagCloud> wstc : state) {
			wstc.getThing().getRepresentation(sb);
			sb.append(", ");
			sb.append(wstc.getWeight());
			sb.append("\t");
		}
		return sb.toString();
	} */
	
	public HashToArrayList<StructuredTagCloud, Consequence> 
	getProjectedConsequences(
			HashToHashMap<Event, String, Object> triggered_events) 
			throws UndefinedOperatorException {
		HashToArrayList<StructuredTagCloud, Consequence> transition 
			= new HashToArrayList<StructuredTagCloud, Consequence>();
		for(Event e : triggered_events.keySet()) {
			HashToHashSet<StructuredCloudInterface, Consequence> trans 
				= e.getConsequences(triggered_events.get(e));
		
			for(StructuredCloudInterface key : trans.keySet()) {
				if(key instanceof StructuredTagCloud) {
					transition.putAll((StructuredTagCloud) key, 
							trans.get(key));
				}
			}	 
		}
		
		return transition;
	}
	
	
	
	public StateInTime transitionToResultingFromConsequences(
			HashToArrayList<StructuredTagCloud, Consequence> transition, 
			ArrayList<StructuredCloudInterface> current,
			AbsoluteTimeInstant current_time) throws UndefinedOperatorException, ScenarioModelException {
		ArrayList<StructuredTagCloud> projected 
			= new ArrayList<StructuredTagCloud>();
		for(StructuredCloudInterface current_cloud : current) {
			if(current_time==null) { throw new RuntimeException("current time was null?"); }
			if(! (current_cloud instanceof StructuredTagCloud)) {	
				continue;
			}
			StructuredTagCloud current_stc = (StructuredTagCloud) current_cloud;
			
			if(transition.containsKey(current_stc)) {
				
				ArrayList<Consequence> consequences 
					= new ArrayList<Consequence>(transition.get(current_stc));
				
				Collections.sort(consequences, new ConsequenceDurationComparator());
							
				StructuredTagCloud projected_stc = current_stc.copy();
				for(Consequence c : consequences) {
					current_time.addPeriod(c.getDuration().getPeriod());
					projected_stc = (StructuredTagCloud) c.applyConsequence(projected_stc);
				}
				projected.add(projected_stc);
			}
			else {
				projected.add((StructuredTagCloud) current_cloud);
			}								
		}
		return new StateInTime(projected,current_time);
	}
	
	public StateInTime transitionToProjectedState(HashToHashMap<Event, String, Object> triggered_events, 
			ArrayList<StructuredCloudInterface> current, 
			AbsoluteTimeInstant current_time) throws UndefinedOperatorException, ScenarioModelException {
		HashToArrayList<StructuredTagCloud, Consequence> transitions 
			= getProjectedConsequences(triggered_events);
		return transitionToResultingFromConsequences(transitions, current, current_time);
	}
	
	public HashToHashSet<Stakeholder, Impact> 
	getAnticipatedImpacts(Stakeholder ob, RandomNumberManager rnm) 
			throws UndefinedOperatorException, ScenarioModelException {
		return getAnticipatedImpacts(ob, rnm, getStartInstant());
	}
	
	public HashToHashSet<Stakeholder, Impact> 
	getAnticipatedImpacts(Stakeholder ob, RandomNumberManager rnm, 
				AbsoluteTimeInstant current_time) throws UndefinedOperatorException, ScenarioModelException {
		ArrayList<StructuredTagCloud> current_state_clouds 
			= sampleCurrentState(ob,rnm);		
		ArrayList<StructuredCloudInterface> current 
			= new ArrayList<StructuredCloudInterface>(sampleAnticipatedActions(ob, current_state_clouds, rnm));
		current.addAll(current_state_clouds); 
		StateInTime resulting_state = transitionToProjectedState(sampleEvents(ob, current, rnm), 
				current, current_time);
		return getImpacts(ob, 
			resulting_state.getState(), resulting_state.getTime());
	}
	
	private HashSet<Event> getStakeholderEvents(Stakeholder ob) {
		HashSet<Event> events = new HashSet<Event>();
		for(Event e : m_event_map.values()) {
			if(e.getStakeholders().contains(ob)) {
				events.add(e);
			}
		}
		return events;
	}

	public HashToHashSet<Stakeholder, Impact> getImpacts(Stakeholder ob, 
			ArrayList state, AbsoluteTimeInstant current_time) throws UndefinedOperatorException {
		HashToHashSet<Stakeholder, Impact> impacts 
			= new HashToHashSet<Stakeholder, Impact>();
		for(Impact impact : m_impact_set) {
			if(! impact.getStakeholders().contains(ob)) { continue; }
			HashSet<String> impacted_stakeholders 
				= impact.getImpactedStakeholders(state,
						m_stakeholder_map, current_time);
			for(String sk : impacted_stakeholders) {
				impacts.put(getStakeholder(sk), impact);
			}
		}
		return impacts;
	}
	
	public HashToHashSet<Stakeholder, Impact> getCurrentImpacts(Stakeholder ob, RandomNumberManager rnm) throws UndefinedOperatorException {
		return getImpacts(ob, sampleCurrentState(ob,rnm), getStartInstant());
	}

	public boolean isStakeholder(String tag) {
		return m_stakeholder_map.containsKey(tag);
	}

	public void declareCurrent(Stakeholder observer, Structure st) {
		if(st == null) {
			throw new RuntimeException("state was null");
		}
		observer.addCurrentStructure(new CurrentStructure(st));
	}
	
	public HashToHashSet<Stakeholder, Impact> 
	getAnticipatedImpacts(String anticipating_observer, 
			RandomNumberManager rnm) throws UndefinedOperatorException, ScenarioModelException {
		return getAnticipatedImpacts(m_stakeholder_map.get(anticipating_observer),
				rnm, getStartInstant());
	}
	
	
	public HashToHashSet<Stakeholder, Impact> 
			getAnticipatedImpacts(String anticipating_observer, 
					RandomNumberManager rnm, AbsoluteTimeInstant current_time) throws UndefinedOperatorException, ScenarioModelException {
		return getAnticipatedImpacts(m_stakeholder_map.get(anticipating_observer),
				rnm, current_time);
	}
	

	public void addDependence(Dependence dep) {
		for(DependentTerm variant : dep.getVarying()) {
			m_dependence_hash.put(variant, dep);
		}
		if(dep.getMutually()) {
			for(DependentTerm dependent : dep.getDependents()) { 
				m_dependence_hash.put(dependent, dep);
			}
		}
	}

	public DependentTerm getDependentTerm(String dt) {
		DependentTerm term = m_event_map.get(dt);
		if(term == null) {
			term= m_anticipation_map.get(dt);
		}
		if(term == null) {
			throw new RuntimeException("No event or anticipation for "+dt);
		}
		return term;
	}

	public ArrayList<StructuredTagCloud> sampleCurrentState(Stakeholder ob, RandomNumberManager rnm) {
		Random r = rnm.getRandom("currentStateAccordingTo" + ob.getName());

		HashSet<DependentTerm> sampled_structures = Dependence.sampleFromGraph(new HashSet<DependentTerm>(ob.getCurrentStructures()), rnm);
		ArrayList<StructuredTagCloud> sampled_state 
			= new ArrayList<StructuredTagCloud>();
		for(DependentTerm dt  : sampled_structures) {
			CurrentStructure current = ((CurrentStructure) dt);
			sampled_state.add(current.getStructure().cloudifyStructured().copy());
		}
		return sampled_state;
	}

	public Observation getObservation(Object name) {
		return m_observation_map.get(name);
		
	}

	public HashMap<String, Observation> getObservations() {
		return m_observation_map;
	}

	public HashSet<CurrentStructure> getAllCurrentStructures() {
		HashSet<CurrentStructure> all_cs = new HashSet<CurrentStructure>();
		for(Stakeholder sk : getAllStakeholders()) {
			all_cs.addAll(sk.getCurrentStructures());
		}
		return all_cs;
	}

	public void setCurrentTime(DateTime current_time) {
		m_start_time = new AbsoluteTimeInstant(current_time);
	}

	public AbsoluteTimeInstant getStartInstant() {
		if(m_start_time == null) {
			m_start_time = new AbsoluteTimeInstant();
		}
		return m_start_time;
	}

	public Duration getDefaultDuration() {
		return new SpecificDuration(7, CalendarUnit.DAYS);
	}

	public HashSet<Impact> getAllImpacts() {
		return m_impact_set;
		
	}

	public Collection<Criteria> getAllCriteria() {
		return  m_criteria_map.values();
	}
}
