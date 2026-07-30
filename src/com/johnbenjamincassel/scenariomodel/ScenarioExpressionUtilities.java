package com.johnbenjamincassel.scenariomodel;

import java.util.HashSet;

import com.johnbenjamincassel.conditionable.AbstractExpression;
import com.johnbenjamincassel.conditionable.ConditionExpression;
import com.johnbenjamincassel.conditionable.ConditionalExpressionInterface;
import com.johnbenjamincassel.conditionable.Constant;
import com.johnbenjamincassel.conditionable.Value;
import com.johnbenjamincassel.utilities.datastructures.HashToHashSet;

public class ScenarioExpressionUtilities {
	
	public static HashSet<ConditionExpression> 
			getConditionalExpressions(AbstractExpression ae) { 
		HashSet<ConditionalExpressionInterface> set 
			= ae.getConditions(new HashSet<ConditionalExpressionInterface>());
		HashSet<ConditionExpression> conditional_expressions
			= new HashSet<ConditionExpression>();
		for(ConditionalExpressionInterface ci : set) {
			if(ci instanceof ConditionExpression) {
				conditional_expressions.add((ConditionExpression) ci);
			}
		}
		return conditional_expressions;
	}
	
	public static HashToHashSet<String, String> getContainsTagsPerVariable(AbstractExpression ae) {
		HashToHashSet<String, String> tags_per_variable
			= new HashToHashSet<String, String> ();
		for(ConditionExpression cond_exp : 
			getConditionalExpressions(ae)) {
			String var_name = cond_exp.getConditionVariable().getName();
			if(cond_exp.getCondition().equals("contains")) {
				for(Value arg : cond_exp.getArguments()) {
					if(arg instanceof Constant) {
						String tag = (String) ((Constant) arg).getValue();
						tags_per_variable.put(var_name, tag);
					}
				}
			}
		}
		return tags_per_variable;
	}
	
	public static HashSet<String> getContainsTags(AbstractExpression ae,
			HashSet<String> tags) {
		tags.addAll(getContainsTagsPerVariable(ae).getCombinedValues());
		return tags;
	}

	public static HashToHashSet<String, String> getActionsPerVariable(AbstractExpression ae) {
		HashToHashSet<String, String> actions_per_variable
			= new HashToHashSet<String, String>();
		for(ConditionExpression cond_exp : 
			getConditionalExpressions(ae)) {
			if(cond_exp.getCondition().equals("does")) {
				String var_name = cond_exp.getConditionVariable().getName();
				for(Value arg : cond_exp.getArguments()) {
					if(arg instanceof Constant) {
						String tag = (String) ((Constant) arg).getValue();
						actions_per_variable.put(var_name,tag);
					}
				}
			}
		}
		return actions_per_variable;
	}
	
	public static HashSet<String> getActionsFromExpression(AbstractExpression ae,
			HashSet<String> action_names) {
		action_names.addAll(getActionsPerVariable(ae).getCombinedValues());
		return action_names;	
	}
}