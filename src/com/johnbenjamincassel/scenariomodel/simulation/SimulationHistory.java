package com.johnbenjamincassel.scenariomodel.simulation;

import java.util.ArrayList;
import java.util.Collection;

import com.johnbenjamincassel.scenariomodel.Impact;
import com.johnbenjamincassel.scenariomodel.Stakeholder;
import com.johnbenjamincassel.taglibs.AbsoluteTimeInstant;
import com.johnbenjamincassel.taglibs.InstantInterface;
import com.johnbenjamincassel.taglibs.StructuredTagCloud;
import com.johnbenjamincassel.utilities.datastructures.HashToHashSet;

public class SimulationHistory {
	private  AbsoluteTimeInstant m_instant;

	ArrayList<ArrayList<StructuredTagCloud>> m_state_list 
		= new ArrayList<ArrayList<StructuredTagCloud>>();
	ArrayList<HashToHashSet<Stakeholder, Impact>> impact_list
		= new ArrayList<HashToHashSet<Stakeholder, Impact>>();
	ArrayList<InstantInterface> m_instant_list
		= new ArrayList<InstantInterface>();
	
	public SimulationHistory(AbsoluteTimeInstant start_instance) {
		m_instant = start_instance;
		m_instant_list.add(m_instant);
	}
	
	public void advanceSimulation(AbsoluteTimeInstant current_instance) {
		m_instant_list.add(current_instance);
		m_instant = current_instance;
	}

	public void addImpacts(HashToHashSet<Stakeholder, Impact> impacts) {
		impact_list.add(impacts);
	}

	public void addState(ArrayList<StructuredTagCloud> current_state) {
		m_state_list.add(current_state);
		
	}

	public void getRepresentation(StringBuffer sb) {
		for(int i = 0;i < m_instant_list.size();i++) {
			m_instant_list.get(i).getRepresentation(sb);
			sb.append("\nstates:\n");
			StructuredTagCloud.getRepresentation(m_state_list.get(i),sb);
			sb.append("impacts: \n");
			HashToHashSet<Stakeholder, Impact> sk_i = impact_list.get(i);
			for(Stakeholder sk : sk_i.keySet()) {
				sb.append(sk.getName());
				for(Impact im : sk_i.get(sk)) {
					sb.append("\n\t");
					im.getRepresentation(sb);
				}
			}
			sb.append("\n\n");
			
		}
	}
	
	public ArrayList<ArrayList<StructuredTagCloud>> getStates() {
		return m_state_list;
	}

	public ArrayList<StructuredTagCloud> getEndStates() {
		return m_state_list.get(m_state_list.size()-1);	
	}
	
	
	

}
