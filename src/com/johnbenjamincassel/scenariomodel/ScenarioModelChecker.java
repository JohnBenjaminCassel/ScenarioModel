package com.johnbenjamincassel.scenariomodel;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

import com.johnbenjamincassel.utilities.datastructures.HashToArrayList;
import com.johnbenjamincassel.utilities.datastructures.HashToHashMap;
import com.johnbenjamincassel.utilities.datastructures.HashToHashSet;

public class ScenarioModelChecker {

	
	
	//
	public StringBuffer assessScenarioModel(ScenarioModel sm, StringBuffer sb) {

		sb.append("structures without observations: ");
		representNameList(findStructuresWithoutObservations(sm), sb);
		sb.append("\nobservations without structures: ");
		representNameList(findObservationsWithoutStructures(sm), sb);
		return sb;
	}

	private StringBuffer representNameList(Set<? extends Named> set_of_named,
			StringBuffer sb) {
		Iterator<? extends Named> name_iter = set_of_named.iterator();
		if (name_iter.hasNext()) {
			sb.append(name_iter.next().getName());
			while (name_iter.hasNext()) {
				sb.append(" ");
				sb.append(name_iter.next().getName());
			}
		}
		return sb;
	}

	// s->o
	public HashSet<Structure> findStructuresWithoutObservations(ScenarioModel sm) {
		HashSet<Structure> structs_wo_o = new HashSet<Structure>();
		for (Structure s : sm.m_structure_map.values()) {
			if (s.getSenses().isEmpty()
					&& (sm.getObservation(s.m_name)) == null) {
				structs_wo_o.add(s);
			}
		}
		return structs_wo_o;
	}

	public HashSet<Observation> findObservationsWithoutStructures(
			ScenarioModel sm) {
		HashSet<Observation> structs_wo_o = new HashSet<Observation>();
		for (Observation o : sm.getObservations().values()) {
			if (o.getSenses().isEmpty()
					&& (sm.getStructure(o.getName())) == null) {
				structs_wo_o.add(o);
			}
		}
		return structs_wo_o;
	}
	

	
	/* I might not have to do a fancy reachability check
	private void getAllReachableStructureTagSets(ScenarioModel sm, int size) {
		ArrayList<HashSet<String>> reachable_tag_sets 
			= new ArrayList<HashSet<String>>(size);
		for (CurrentStructure cs : sm.getAllCurrentStructures()) {
			HashSet<String> current_tag_set 
				= cs.getThing().cloudify().getTags();
			reachable_tag_sets.add(current_tag_set);
		}

		Collection<Event> events = sm.m_event_map.values();

		ArrayList<ArrayList<HashSet<String>[]>> event_tsts_sets 
			= new ArrayList<ArrayList<HashSet<String>[]>>(events.size());
		for (Event e : events) {
			ArrayList<HashSet<String>[]> tsts = e.buildTagSetTransitionSets();
			event_tsts_sets.add(tsts);
		}

		boolean found_more_reachable_structures = true;
		int event_tsts_sets_size = event_tsts_sets.size();

		int reachable_index = 0;

		HashMap<Integer, HashToHashSet<Integer, Integer>> satisfied_mappings_per_event 
			= new HashMap<Integer, HashToHashSet<Integer, Integer>>();
		while (found_more_reachable_structures) {
			found_more_reachable_structures = false;
			LinkedList<Integer> satisfiyable_event_queue = new LinkedList<Integer>();
			while (reachable_index < reachable_tag_sets.size()) {
				for (int event_tsts_set_index = 0; event_tsts_set_index < event_tsts_sets_size; event_tsts_set_index++) {
					ArrayList<HashSet<String>[]> tsts = event_tsts_sets
							.get(event_tsts_set_index);
					for (int tsts_index = 0; tsts_index < tsts.size(); tsts_index++) {
						if (reachable_tag_sets
								.containsAll(tsts.get(tsts_index)[0])) {

							HashToHashSet<Integer, Integer> reachable_index_set = satisfied_mappings_per_event
									.get(event_tsts_set_index);
							if (reachable_index_set == null) {
								reachable_index_set = new HashToHashSet<Integer, Integer>();
							}
							satisfied_mappings_per_event.put(
									event_tsts_set_index, reachable_index_set);
							satisfiyable_event_queue.add(event_tsts_set_index);
						}
					}
				}
				reachable_index++;
			}
			while (!satisfiyable_event_queue.isEmpty()) {
				int event_tsts_set_index = satisfiyable_event_queue.poll();
				HashToHashSet<Integer, Integer> mappings = satisfied_mappings_per_event
						.get(event_tsts_set_index);
				ArrayList<HashSet<String>[]> tsts = event_tsts_sets
						.get(event_tsts_set_index);
				for (int[] sat_mapping : getAllSatisfyingMappings(mappings,
						tsts.size())) {

				}
			}
		}
	}

	public void findGlobalUnreachableStates(ScenarioModel sm) {
		HashSet<Structure> all_structures = new HashSet<Structure>(
				sm.m_structure_map.values());

	}

	private ArrayList<int[]> getAllSatisfyingMappings(
			HashToHashSet<Integer, Integer> mappings, int size) {
		ArrayList<int[]> sat_mappings = new ArrayList<int[]>();
		HashSet<Integer> used_terms = new HashSet<Integer>();
		int[] mapping = new int[size];
		
		return sat_mappings;
	}
	*/
}
