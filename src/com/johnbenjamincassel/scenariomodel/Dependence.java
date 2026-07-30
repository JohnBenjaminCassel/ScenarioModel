package com.johnbenjamincassel.scenariomodel;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map.Entry;
import java.util.Set;

import com.johnbenjamincassel.utilities.CollectionPrinter;
import com.johnbenjamincassel.utilities.ObjectCounter;
import com.johnbenjamincassel.utilities.RandomNumberManager;

public class Dependence extends Observable {
	
	public static HashSet<DependentTerm> sampleFromGraph(Set<DependentTerm> terms, 
			RandomNumberManager rnm) {
		
		HashSet<Dependence> relevant_dependences 
			= new HashSet<Dependence>();		
		
		HashMap<DependentTerm, Boolean> sampling_outcomes 
			= new HashMap<DependentTerm, Boolean>();
		
		LinkedList<DependentTerm> resolved_term_queue
			= new LinkedList<DependentTerm>(manageIndepdentTerms(terms,
					relevant_dependences, sampling_outcomes,rnm) );
		
		while(! relevant_dependences.isEmpty()) {
			boolean popped_any = false;
			while(! resolved_term_queue.isEmpty()) {
				DependentTerm term = resolved_term_queue.poll();
				HashSet<Dependence> my_deps 
					= new HashSet<Dependence>(term.getRelevantDependences());
				my_deps.retainAll(relevant_dependences);
				for(Dependence dep : my_deps) {	
					if(dep.termsContainVarying(sampling_outcomes.keySet())) {
						Boolean dependence_trial 
							= dep.runTrial(rnm, sampling_outcomes);
						if(dependence_trial != null) {
							HashSet<DependentTerm> dependents = dep.getDependents();
							for(DependentTerm dependent : dependents) {
								sampling_outcomes.put(dependent, dependence_trial);
								resolved_term_queue.add(dependent);
							}
						}
						if(! relevant_dependences.remove(dep)) {
							throw new RuntimeException("failed to remove");
						}
						popped_any =true;
					}
					else if(dep.m_mutually && sampling_outcomes.keySet().containsAll(dep.getDependents())) {
						Boolean dependence_trial = dep.runTrial(rnm, sampling_outcomes);
						if(dependence_trial != null) {
							HashSet<DependentTerm> dependents = dep.getVarying();
							for(DependentTerm dependent : dependents) {
								sampling_outcomes.put(dependent, dependence_trial);
								resolved_term_queue.add(dependent);
							}
						}
						if(! relevant_dependences.remove(dep)) {
							throw new RuntimeException("failed to remove");
						}
						popped_any =true;
					}
				}
			}
			if(relevant_dependences.isEmpty()){
				break;
			}
			if(! popped_any) {
				// all dependencies are now circular, remove a max dependency
				ObjectCounter<DependentTerm> oc 
					= new ObjectCounter<DependentTerm>();
				Iterator<Dependence> iter = relevant_dependences.iterator();
				while(iter.hasNext()) {
					Dependence dep = iter.next();
					HashSet<DependentTerm> prec 
						= new HashSet<DependentTerm>(dep.getPrecedents());
					prec.removeAll(sampling_outcomes.keySet());
					oc.count(prec);
				}
				ArrayList<DependentTerm> max_terms = oc.getObjectsWithMaxCount();
				if(max_terms.isEmpty()) {
					throw new RuntimeException("this shouldn't happen");
				}
				else {
					DependentTerm term = max_terms.get(0);
					sampling_outcomes.put(term, term.runTrial(rnm));
					resolved_term_queue.add(term);
				}
			}
		}
		HashSet<DependentTerm> successful_terms 
			= new HashSet<DependentTerm>(terms.size());
		for(DependentTerm term : terms) {
			if(! sampling_outcomes.containsKey(term)) {
				throw new RuntimeException("this should never happen, didn't find "+term.getName());
			}
			if(sampling_outcomes.get(term)) { successful_terms.add(term); }
		}
		return successful_terms;
	}
	
	private static HashSet<DependentTerm> 
		manageIndepdentTerms(Set<DependentTerm> terms, 
				HashSet<Dependence> relevant_dependences, 
				HashMap<DependentTerm, Boolean> sampling_outcomes, 
				RandomNumberManager rnm) {
		HashSet<DependentTerm> independent_terms 
			= new HashSet<DependentTerm>(terms);
		
		for(DependentTerm term : terms) {
			for(Dependence d : term.getRelevantDependences()) {
				if(terms.containsAll(d.getVarying())
					&& terms.containsAll(d.getDependents())) {
					// dependence_graph.put(term, )
					independent_terms.removeAll(d.getDependents());
					if(d.getMutually()) {
						independent_terms.removeAll(d.getVarying());
					}
					relevant_dependences.add(d);
				}
			}
		}
		for(DependentTerm independent_term : independent_terms) {	
			sampling_outcomes.put(independent_term, 
				independent_term.runTrial(rnm));
			
		}
		return independent_terms;
	}

	public Dependence(String name) {
		super(name);
	}

	private HashSet<DependentTerm> m_varying
		= new HashSet<DependentTerm>();
	private HashSet<DependentTerm> m_dependents
		= new HashSet<DependentTerm>();
	private Likelihood m_likelihood = null;
	private boolean m_mutually = false;
	private boolean m_independent= false;

	public void setVarying(DependentTerm event) {
		m_varying.add(event);
		event.addRevelantDependence(this);
	}
	
	public void setVarying(HashSet<DependentTerm> variants) {
		m_varying.addAll(variants);
	}

	public void setDependent(DependentTerm event) {
		m_dependents.add(event);
	}

	public void setDependent(HashSet<DependentTerm> dependents) {
		m_dependents.addAll(dependents);
	}

	public void setLikelihood(Likelihood lhood) {
		m_likelihood = lhood;
	}
	
	public Likelihood getLikelihood() {
		return m_likelihood;
	}

	public void setMutually(boolean mutually) {
		m_mutually = mutually;
	}

	public void setIndependent(boolean independent) {
		m_independent = independent;
		m_mutually = true;  // independence always mutual
	}

	public HashSet<DependentTerm> getVarying() {
		return m_varying;
	}
	
	public boolean termsContainVarying(Set<DependentTerm> terms) {
		return terms.containsAll(m_varying);
	}

	public HashSet<DependentTerm> getDependents() {
		return m_dependents;
	}
	
	public HashSet<DependentTerm> getPrecedents() {
		if(m_mutually) {
			HashSet<DependentTerm> precedents
				 = new HashSet<DependentTerm>(getVarying());
			precedents.addAll(getDependents());
			return precedents;
		}
		return getVarying();
	}

	public boolean getMutually() { return m_mutually; }

	public Boolean runTrial(RandomNumberManager rnm, 
			HashMap<DependentTerm, Boolean> sampling_outcomes) {
		boolean satisfied_precedents = satisfiedPrecedents(sampling_outcomes);
		
		if(m_mutually) {
			boolean trial = m_likelihood.runTrial(rnm.getRandom("DependentTerm("+getName()+")"));
			// if precidents not satisfied, flip outcome
			return (satisfied_precedents) ? trial : (!trial);
		}
		else if(satisfied_precedents){
			return m_likelihood.runTrial(rnm.getRandom("DependentTerm("+getName()+")"));
		}
		// anticedents not satisfied, so no implication
		return null;
	}

	private boolean satisfiedPrecedents(
			HashMap<DependentTerm, Boolean> sampling_outcomes) {
		for(DependentTerm varying : m_varying) {
			if(sampling_outcomes.get(varying) == null) {
				throw new RuntimeException("semantic error");
			}
			if(! sampling_outcomes.get(varying)) {
				return false;
			}
		}
		return true;
	}

	
}
