package com.johnbenjamincassel.scenariomodel;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

import com.johnbenjamincassel.conditionable.AbstractExpression;
import com.johnbenjamincassel.conditionable.BacktrackingEvaluator;
import com.johnbenjamincassel.conditionable.Variable;
import com.johnbenjamincassel.scenariomodel.exceptions.ScenarioModelException;
import com.johnbenjamincassel.taglibs.StructuredCloudInterface;
import com.johnbenjamincassel.utilities.CollectionPrinter;
import com.johnbenjamincassel.utilities.CollectionsUtilities;
import com.johnbenjamincassel.utilities.datastructures.HashToHashMap;
import com.johnbenjamincassel.utilities.datastructures.HashToHashSet;
import com.johnbenjamincassel.utilities.datastructures.Pair;
import com.johnbenjamincassel.utilities.exceptions.UndefinedOperatorException;

public class Event extends DependentTerm   {

	
	private AbstractExpression m_preconditions;	
	private HashMap<String, Consequence> m_consequences
		=new HashMap<String,Consequence>();
	
	
	public Event(String name) {
		super(name);
	}

	public void addPreconditions(AbstractExpression preconditions) {
		m_preconditions=preconditions;
	}

	public boolean checkPreconditions(ScenarioModel sm) {
		HashSet<String> tags = ScenarioExpressionUtilities.getContainsTags(m_preconditions, new HashSet<String>());

		tags.removeAll(sm.m_structure_map.keySet());
		tags.removeAll(sm.getStakeholderNames());
		if(! tags.isEmpty()) {
			System.out.println("Undefined states: ");
			CollectionPrinter.printCollection(tags);
			return false;
		}
		HashSet<String> action_names 
			= ScenarioExpressionUtilities.getActionsFromExpression(m_preconditions, new HashSet<String>());
		action_names.removeAll(sm.m_action_map.keySet());
		action_names.removeAll(sm.getStakeholderNames());
		if(! action_names.isEmpty()) {
			System.out.println("Undefined actions: ");
			CollectionPrinter.printCollection(action_names);
			return false;
		}
		return true;
	}

	public void addConsequence(Variable v, Consequence c) {
		HashSet<String> vars = new HashSet<String>();
		m_preconditions.collectVariables(vars);
		String varname = v.getName();
		if(! vars.contains(varname)) {
			throw new RuntimeException("Unknown variable: "+varname 
					+ " in " 
					+ CollectionPrinter.getCollectionString(vars));
		}
		m_consequences.put(varname,c);
	}

	public HashMap<String, Object> evaluatePreconditions(ArrayList values) {
		BacktrackingEvaluator be = new BacktrackingEvaluator(m_preconditions);
		return be.evaluate(values);
	}
	
	public HashToHashSet<StructuredCloudInterface, Consequence>
		getConsequences(HashMap<String, Object> satisfied_variables) throws UndefinedOperatorException {
		HashToHashSet<StructuredCloudInterface, Consequence> transition
			= new HashToHashSet<StructuredCloudInterface, Consequence>();
		for(String var : m_consequences.keySet()) {
			StructuredCloudInterface sc 
				= (StructuredCloudInterface) satisfied_variables.get(var);
			Consequence c = m_consequences.get(var);
			transition.put(sc, c);
		}
		return transition;
	}
	
	public HashMap<StructuredCloudInterface, Pair<Duration, StructuredCloudInterface>> 
		applyConsequences(HashMap<String, Object> satisfied_variables) throws UndefinedOperatorException, ScenarioModelException {
		HashMap<StructuredCloudInterface, Pair<Duration, StructuredCloudInterface>> transition
			= new HashMap<StructuredCloudInterface, Pair<Duration, StructuredCloudInterface>>();
		for(String var : m_consequences.keySet()) {
			StructuredCloudInterface sc 
				= (StructuredCloudInterface) satisfied_variables.get(var);
			Consequence c = m_consequences.get(var);
			
			transition.put(sc, 
					new Pair<Duration, StructuredCloudInterface>
						(c.getDuration(), c.applyConsequence(sc)));
		}
		return transition;
	}
	
	public ArrayList<HashSet<String>[]> buildTagSetTransitionSets() {
		ArrayList<HashSet<String>[]> sets = new ArrayList<HashSet<String>[]>();
		HashToHashSet<String, String> tags_per_variable 
			= ScenarioExpressionUtilities.getContainsTagsPerVariable(m_preconditions);
		for(String c_var : m_consequences.keySet()) {
			Consequence c = m_consequences.get(c_var);		
			sets.add( new HashSet[]{
					tags_per_variable.get(c_var), 
					new HashSet<String>(c.getAddCloud().getTags()), 
					new HashSet<String>(c.getRemoveCloud().getTags())});
		}
		return sets;
	}
	
	public HashToHashSet<String, String> buildTagTransitionMap(
			HashToHashSet<String, String> tag_transition_map) {
		HashToHashSet<String, String> tags_per_variable 
			= ScenarioExpressionUtilities.getContainsTagsPerVariable(m_preconditions);
		for(String c_var : m_consequences.keySet()) {
			Consequence c = m_consequences.get(c_var);
			HashSet<String> from_tags = tags_per_variable.get(c_var);
			HashSet<String> to_tags = c.getAddCloud().getTags();
			for(String from_tag : from_tags) {
				tag_transition_map.putAll(from_tag, to_tags);
			}
		}
		return tag_transition_map;
	}
	
	public HashToHashSet<String, Action> getActionsPerTag(
			HashMap<String, Action> model_action_map) {
		HashToHashSet<String, Action> actions_per_tag
			= new HashToHashSet<String, Action>();
		HashToHashSet<String, String> actions_per_variable 
			= ScenarioExpressionUtilities.getActionsPerVariable(m_preconditions);
		HashToHashSet<String, String> tags_per_variable 
			= ScenarioExpressionUtilities.getContainsTagsPerVariable(m_preconditions);
		CollectionsUtilities<String, Action> cu 
			= new CollectionsUtilities<String,Action>();
		for(String var : actions_per_variable.keySet()) {
			HashSet<Action> actions 
				= cu.mapSetToSet(actions_per_variable.get(var), 
						model_action_map, 
						false);
			for(String tag : tags_per_variable.get(var)) {
				actions_per_tag.putAll(tag, actions);
			}
		}
		return actions_per_tag;
	}
	
	public HashToHashSet<Stakeholder, Action> 
		collectKnownStakeholderActions(HashMap<String, Stakeholder> model_stakeholder_map,
			HashMap<String, Action> model_action_map) {
		
		HashToHashSet<String, Action> actions_per_tag
			= getActionsPerTag(model_action_map);
		
		HashToHashSet<Stakeholder, Action> known_stakeholder_actions
			= new HashToHashSet<Stakeholder, Action>();
		for(String tag : actions_per_tag.keySet()) {
			Stakeholder sk = model_stakeholder_map.get(tag);
			if(sk != null) {
				known_stakeholder_actions.putAll(sk, 
					actions_per_tag.get(tag));
			}
		}	
		return known_stakeholder_actions;
	}
}
