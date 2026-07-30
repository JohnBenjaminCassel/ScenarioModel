grammar ScenarioModelExtended;



@header {
package com.johnbenjamincassel.scenariomodel;

import com.johnbenjamincassel.taglibs.StructuredTagCloud;
import com.johnbenjamincassel.taglibs.CloudExpression;
import com.johnbenjamincassel.utilities.datastructures.WeightedThing;
import com.johnbenjamincassel.utilities.temporal.*;
import com.johnbenjamincassel.conditionable.*;	

import com.johnbenjamincassel.taglibs.CloudMathExpression;
import com.johnbenjamincassel.utilities.simpleMath.MathOperator;
import com.johnbenjamincassel.utilities.simpleMath.ValueExpression;

import com.johnbenjamincassel.utilities.datastructures.DateTimeWrapper;

import java.util.HashMap;
import java.util.ArrayList;
import java.util.HashSet;

import java.io.IOException;
}

@members {
	HashMap<String, Variable> m_variable_hash = new HashMap<String, Variable>(); 

                public static ArrayList<ScenarioModel> parseScenarioModelFile(ArrayList<String> filenames) throws RecognitionException, IOException {
                    ArrayList<ScenarioModel> models=new ArrayList<ScenarioModel>(filenames.size());
                    for(String filename : filenames) {
                       models.add(parseScenarioModelFile(filename));
                    }
                    return models;
                }
                
	public static ScenarioModel parseScenarioModelFile(String filename) throws RecognitionException, IOException {
		ScenarioModelExtendedLexer lexer
			= new ScenarioModelExtendedLexer(new ANTLRFileStream(filename));
		CommonTokenStream tokens = new CommonTokenStream();
		tokens.setTokenSource(lexer);
		ScenarioModelExtendedParser parser
			= new ScenarioModelExtendedParser(tokens);
		return parser.model();
	}

	public static ScenarioModel parseScenarioModel(String script) throws RecognitionException {
		ScenarioModelExtendedLexer lexer
			= new ScenarioModelExtendedLexer(new ANTLRStringStream(script));
		CommonTokenStream tokens = new CommonTokenStream();
		tokens.setTokenSource(lexer);
		ScenarioModelExtendedParser parser
			= new ScenarioModelExtendedParser(tokens);
		return parser.model();
	}
	
	public String getErrorMessage(RecognitionException e, String[] tokenNames) {
		List stack = getRuleInvocationStack(e, this.getClass().getName());
		String msg = null;
		if ( e instanceof NoViableAltException ) {
			NoViableAltException nvae = (NoViableAltException)e;
			msg = " no viable alt; token="+e.token+" (decision="+nvae.decisionNumber+
				" state "+nvae.stateNumber+")"+
				" decision=<<"+nvae.grammarDecisionDescription+">>";
		}
		else {
			msg = super.getErrorMessage(e, tokenNames);
		}
		System.out.println(msg);	
		return stack+" "+msg;
	}
	
	public String getTokenErrorDisplay(Token t) { return t.toString(); }
	
	private Variable getOrCreateVariable(String varname) {
		Variable v = m_variable_hash.get(varname);
		if(v != null) { return v; }
		v = new Variable(varname, Object.class);
		m_variable_hash.put(varname, v);
		return v;
	}
}

model returns [ScenarioModel sm] 	:
	'model'	
	{ $sm= new ScenarioModel(); }
	('current' at=absolutetime {$sm.setCurrentTime($at.dt.getDateTime());  })? 
	(st=structure[$sm] {  } |
	ob=observation[$sm] { $sm.addObservation($ob.o); } |
	sk=stakeholder[$sm] { } |
	sen=sense[$sm] {$sm.addSense($sen.s); } |
	act=action {$sm.addAction($act.a); } |
	ev=event[$sm] {$sm.addEvent($ev.e); } |
	imp=impact[$sm] {$sm.addImpact($imp.im); } |
	def=deference[$sm] { $sm.addDeference($def.d); } |
	anti=anticipate[$sm] {$sm.addAnticipation($anti.ant); } |
	crit=criteria { $sm.addCriteria($crit.c); } |
	dep=dependence[$sm])+
	('end model')? EOF;

absolutetime returns [DateTimeWrapper dt] :
	'absolutetime'  
	'['  (mag=integerstring { $dt = new DateTimeWrapper(Integer.parseInt($mag.is));}) 
	(',' mag2=integerstring { $dt.setNextMagnitude(Integer.parseInt($mag2.is)); })* ']';

criteria  returns [Criteria c]
	:	'criteria' (critName=STRING { $c = new Criteria($critName.text); }) (desc=description)? 
	('minimize' { $c.setObjective(Objective.MINIMIZE); } | 'maximize' {$c.setObjective(Objective.MAXIMIZE); })
	('epsilon'  ep=weight { $c.setEpsilon($ep.w); })?  (dr=discountRate {  $c.setDiscountRate($dr.dr); })? '.';

discountRate returns [DiscountRate dr] :
	'discount-rate' al=weight { $dr = new DiscountRate($al.w); }  ('per' cu=calendarUnits { $dr.setUnit($cu.cu); })?;

structure [ScenarioModel sm] returns [Structure s] : 'structure' 
	stateName=STRING { $s=new Structure($stateName.text); $sm.addStructure($s); }
	(sc=structuredcloud { $s.addCloud($sc.sc,$sm); })? 
	(desc=description)? 
	(currentStructure[$sm,$s]
	)?
 	 '.';

currentStructure[ScenarioModel sm, Structure s] returns [CurrentStructure cs]:
	'current' 'according' 'to' stakeholderName=STRING 
		{ $sm.declareCurrent($sm.getStakeholder($stakeholderName.text), $s); }
		(',' stakeholderName2=STRING  {$sm.declareCurrent($sm.getStakeholder($stakeholderName2.text), $s); })*
		( 'with' prob=likelihood {$cs.setLikelihood($prob.l); })?  
	;

observation[ScenarioModel sm] returns [Observation o] :	
	'observation' observationName=STRING { $o=new Observation($observationName.text); }  
	(desc=description)?  
	('current' observerClause[$sm, $o])? '.';

impact[ScenarioModel sm] returns [Impact im]	:	
	'impact' impactName=STRING { $im = new Impact($impactName.text); } 
	(desc=description)? 
	 mag=magnitude { $im.setMagnitude($mag.m); } crit=STRING { $im.setCriteria($sm.getCriteria($crit.text)); } 
	 'to' 
	 ( stakeholderName=STRING { $im.setImpactedStakeholder($sm.getStakeholder($stakeholderName.text)); } 
	 | va=var  { $im.setImpactedStakeholder($va.v); })	
	 'if' ce=cloudexpression { $im.setPrecondition($ce.cex); }
	 ('when' te=temporalExpression {$im.setTemporalExpression($te.te); })?  
	 ('according' 'to' observingStakeholderName=STRING 
	 { $im.addStakeholder($sm.getStakeholder($observingStakeholderName.text)); }
	 (',' obsSkName2=STRING { $im.addStakeholder($sm.getStakeholder($obsSkName2.text)); } )*
	 )? '.';

temporalExpression returns [TemporalExpression te] 
	: tr=STRING at=absolutetime { $te=new AbsoluteTemporalExpression(TemporalRelation.parse($tr.text), $at.dt); };

magnitude returns [Magnitude m] 
	: (ql=qualMagnitude {$m = $ql.qm; }  | qt=quantMagnitude {$m=$qt.qm; });

quantMagnitude returns [QuantitativeMagnitude qm] : 
	(w=weight { $qm = new PointQuantitativeMagnitude($w.w); });
		

stakeholder[ScenarioModel sm] returns [Stakeholder s]
	: 'stakeholder' stakeholderName=STRING { $s=new Stakeholder($stakeholderName.text); $sm.addStakeholder($s); } 
	(sc=structuredcloud { $s.addCloud($sc.sc,$sm); })? 
	(desc=description)? 
	('current' 'according' 'to' stakeholderName=STRING 
		{ $sm.declareCurrent($sm.getStakeholder($stakeholderName.text), $s); }
		(',' stakeholderName2=STRING  {$sm.declareCurrent($sm.getStakeholder($stakeholderName2.text), $s); })*
	)?
 	 '.';

action 	returns [Action a] :	
	'action' 	actionName=STRING  { $a=new Action($actionName.text); } 
	(desc=description)?  ('typically' d=duration)? '.';
 
sense[ScenarioModel sm] returns [Sense s]:	
	'observe' observationName=STRING 'when' stateName=STRING 
	{ $s = $sm.makeSense($observationName.text, $stateName.text); } 
	('with' prob=likelihood {$s.setLikelihood($prob.l);})? 
	'according' 'to' stakeholderName=STRING 
	{ $s.addStakeholder($sm.getStakeholder($stakeholderName.text));  }
	'.';

event[ScenarioModel sm] returns [Event e]	: 
	'event' eventName=STRING { $e= new Event($eventName.text); } 
	'if' orc=orclause { $e.addPreconditions($orc.ae); } 
	'then' va=var c1=consequence[$sm] {$e.addConsequence($va.v, $c1.c); }
	('and'  va2=var c2=consequence[$sm] {$e.addConsequence($va2.v, $c2.c); })*
	 ('with' prob=likelihood {$e.setLikelihood($prob.l); })? 
	observerClause[$sm, $e]
	'.';

orclause returns [AbstractExpression ae]: 
	c1=andclause { $ae = $c1.ae; } 
	('or' c2=andclause {  
		AbstractExpression ab_exp = $ae;
		$ae = new OrExpression(ab_exp, $c2.ae);
	})* ;	

andclause returns [AbstractExpression ae]
	: nc=notclause { $ae=$nc.ae; } 
	('and' nc2=notclause { 
		AbstractExpression ab_exp = $ae;
		$ae = new AndExpression(ab_exp, $nc2.ae); })*; 

notclause returns [AbstractExpression ae]
	:	('not' nc=notclause { $ae = new NotExpression($nc.ae); } ) 
	| pc=parenclause { $ae=$pc.ae; };

parenclause returns [AbstractExpression ae] 
	: '(' c=orclause { $ae=$c.ae; } ')' 
	| con=condition { $ae = $con.ae; } 
	| 'True' { $ae = new TrueExpression(); }
	| 'False' { $ae = new FalseExpression(); };

condition returns [ConditionExpression ae] 
	: cv=conditionalvariable 
		(STRING { $ae = new ConditionExpression($cv.cv, $STRING.text);}
		| '>'  { $ae = new ConditionExpression($cv.cv, ">");}
		| '<'  { $ae = new ConditionExpression($cv.cv, "<");} 
		| '='  { $ae = new ConditionExpression($cv.cv, "=");}) 
	'[' (v=value  { $ae.addArgument($v.v); } (','  v2=value { $ae.addArgument($v2.v); })* )? ']';


conditionalvariable returns [ConditionableVariable cv] :
	VARIABLE { $cv = new ConditionableVariable($VARIABLE.text); };

value returns [Value v]	: va=var { $v = $va.v; } | con=constant { $v = $con.c; } ;

constant returns [Constant c] : STRING { $c = new Constant($STRING.text); }
	| is=integerstring { $c = new Constant($is.is); }
	;

var returns [Variable v]: VARIABLE { $v = getOrCreateVariable($VARIABLE.text); };

consequence[ScenarioModel sm] returns [Consequence c]
	:	  
	(('becomes'  { $c = new Consequence(); } result=structuredcloud { $c.addBecoming($result.sc); }
		('from' from=structuredcloud { $c.addStopBeing($from.sc); })? 
	)
	| 'stops' 'being' { $c = new Consequence(); } result2=structuredcloud { $c.addStopBeing($result2.sc); }
	| 'shifts'  { $c = new Consequence(); } cme=cloudMathExpr {$c.addShift($cme.cme); } 
		(',' cme2=cloudMathExpr {$c.addShift($cme2.cme); })*
	)  {$c.setDuration($sm.getDefaultDuration()); }
	('within' dur=duration {$c.setDuration($dur.d); } )?; 

cloudMathExpr returns [CloudMathExpression cme] :
	tag=STRING 
	'=' 
	argtag=STRING {$cme = new CloudMathExpression($tag.text, $argtag.text);  }
	 ('+' {  $cme.setMathOperator('+'); } 
	 | '-'  { $cme.setMathOperator('-'); } 
	 |'*'  { $cme.setMathOperator('*'); }  ) 
	 w=weight { $cme.setValueArg($w.w);   };

duration returns [Duration d]: 
	(w=integerstring cu=calendarUnits {$d = new SpecificDuration(Integer.parseInt($w.is), $cu.cu); } ('varying' vd=duration)?) 
	| cu2=calendarUnits {$d = new ApproximateDuration($cu2.cu); };

calendarUnits returns [CalendarUnit cu] : 
	('nanoseconds' { $cu=CalendarUnit.NANOSECONDS; } |'milliseconds' { $cu=CalendarUnit.MILLISECONDS; }
	|'seconds'{ $cu=CalendarUnit.SECONDS; } |'minutes' { $cu=CalendarUnit.MINUTES; }
	|'hours' { $cu=CalendarUnit.HOURS; } |'days' { $cu=CalendarUnit.DAYS; } |'years' { $cu=CalendarUnit.YEARS; }
	|'decades' { $cu=CalendarUnit.DECADES; } |'centuries' { $cu=CalendarUnit.CENTURIES; } 
	|'millenia' { $cu=CalendarUnit.MILLENIA; });

deference [ScenarioModel sm] returns [Deference d] : 'defer' 'to' knowledgeHolder=STRING 
	'on' phenomena=STRING 'according' 'to' stakeholderName=STRING 
	{ $d = new Deference($phenomena.text, $sm.getStakeholder($knowledgeHolder.text),$sm.getStakeholder($stakeholderName.text)); }
	('with' prob=likelihood { $d.setLikelihood($prob.l); })? '.';	  	

dependence [ScenarioModel sm] returns [Dependence d]
	: 'depending' name=STRING  {$d = new Dependence($name.text);} 'on' 
	(cVaryingE=jointDependenceTerm [$sm] { $d.setVarying($cVaryingE.ce); } 
		| varyingEvent=STRING { $d.setVarying($sm.getDependentTerm($varyingEvent.text)); } )  
	('mutually' { $d.setMutually(true); })?
	('exclusive' { $d.setLikelihood(new FuzzyPointLikelihood(0.0,0.0)); } 
		| 'independent' { $d.setIndependent(true); } 
		| lhood=likelihood { $d.setLikelihood($lhood.l); }) 
	(cDependentE=jointDependenceTerm [$sm]  {$d.setDependent($cDependentE.ce); }
	| dependentEvent=STRING {$d.setDependent($sm.getDependentTerm($dependentEvent.text)); })
	 observerClause[$sm, $d]
	 '.'  {$sm.addDependence($d); };



jointDependenceTerm [ScenarioModel sm] returns [HashSet<DependentTerm> ce]
	: 'joint' '[' ev=STRING { $ce = new HashSet<DependentTerm>(); $ce.add($sm.getDependentTerm($ev.text)); } 
	(',' event2=STRING { $ce.add(sm.getDependentTerm($event2.text)); } )* ']' ;

anticipate[ScenarioModel sm] returns [Anticipation ant] :	
	'anticipate' name=STRING {$ant = new Anticipation($name.text); } 
		act=anticipatedEvent[$sm] { $ant.addEvent($act.a); }
		('and' act2=anticipatedEvent[$sm] { $ant.addEvent($act2.a); } )*
		 ('with' prob=likelihood {$ant.setLikelihood($prob.l); })?
		 ('when' c=consequence[$sm] { $ant.setCausingConsequence($c.c); } )? 
	observerClause[$sm, $ant]
	'.';

observerClause [ScenarioModel sm, Observable ob] 
	:	'according' 'to' stakeholderName=STRING 
	{ $ob.addStakeholder($sm.getStakeholder($stakeholderName.text));  } 
	(',' stakeholderName2=STRING  { $ob.addStakeholder($sm.getStakeholder($stakeholderName2.text)); })*;


anticipatedEvent[ScenarioModel sm] returns [AnticipatedActions a] :	
	'event' eventName=STRING  { $a=new AnticipatedActions($sm.getAction($eventName.text)); } 'happens'
	|'stakeholder' stakeholderName=STRING 'will' actionName=STRING
	 { $a = new AnticipatedActions($sm.getAction($actionName.text), $sm.getStakeholder($stakeholderName.text));  };
	 
	 

likelihood returns [Likelihood l] : qual=qualProb { $l = $qual.ql; } 
	| quant=quantProb { $l=$quant.ql; }
	|'unknown' { $l=new QualitativeLikelihood(); };

qualMagnitude returns [QualitativeMagnitude qm] :
	{$qm = new QualitativeMagnitude(); }	
	('no' { $qm.setMagnitudeSize(QualitativeMagnitudeSize.NO); }
	|'insignificant'  { $qm.setMagnitudeSize(QualitativeMagnitudeSize.INSIGNIFICANT); }
	|'low'  { $qm.setMagnitudeSize(QualitativeMagnitudeSize.LOW); }
	|'moderate'  { $qm.setMagnitudeSize(QualitativeMagnitudeSize.MODERATE); }
	|'high' { $qm.setMagnitudeSize(QualitativeMagnitudeSize.HIGH); }
	|'extreme' { $qm.setMagnitudeSize(QualitativeMagnitudeSize.EXTREME); }
	)? 
	('declining' {$qm.causesRise(false); } |'rising'  {$qm.causesRise(false); });
	
qualProb returns [QualitativeLikelihood ql]
	:	{ $ql = new QualitativeLikelihood(); }
	(	'extremely' {$ql.setCertainty(QualitativeCertainty.EXTREMELY); }
		|'very'  {$ql.setCertainty(QualitativeCertainty.VERY); }
		|'moderately'  {$ql.setCertainty(QualitativeCertainty.MODERATELY); }
		|'somewhat'  {$ql.setCertainty(QualitativeCertainty.SOMEWHAT); }
		|'vaguely'  {$ql.setCertainty(QualitativeCertainty.VAGUELY); }
		
	)? 
	(	'impossible' {$ql.setMagnitude(QualitativeLikelihoodMagnitude.IMPOSSIBLE);  }
		| 'almost' ('impossible' { $ql.setMagnitude(QualitativeLikelihoodMagnitude.ALMOST_IMPOSSIBLE); } 
			| 'certain'  { $ql.setMagnitude(QualitativeLikelihoodMagnitude.ALMOST_CERTAIN); } ) 
		|'low' {$ql.setMagnitude(QualitativeLikelihoodMagnitude.LOW);  } 
		|'moderate' {$ql.setMagnitude(QualitativeLikelihoodMagnitude.MODERATE);  } 
		|'high' {$ql.setMagnitude(QualitativeLikelihoodMagnitude.HIGH);  }
		|'certain' {$ql.setMagnitude(QualitativeLikelihoodMagnitude.CERTAIN);  } 
	);	

quantProb returns [QuantitativeLikelihood ql]:	
	'between' w1=weight 'and' w2=weight { $ql = new RangeLikelihood($w1.w,$w2.w); }
	| ('about' {$ql = new FuzzyPointLikelihood(0.2); } 
	| 'near' {$ql = new FuzzyPointLikelihood(0.05); } 
	| 'exactly' {$ql = new FuzzyPointLikelihood(0);} ) w3=weight { ((FuzzyPointLikelihood) $ql).setProbability($w3.w); };	

description returns [String s]:	 '"' { $s=""; } 
	(st=STRING { $s += $st.text; } | p=punct {  $s += $p.s; })+ '"';

cloudexpression returns [CloudExpression cex] : '(' {$cex = new CloudExpression(); } 
	(va=var { $cex.addTagVariable($va.v); } | child=cloudexpression { $cex.addChildExpression($child.cex);  } 
	| tag=STRING {  $cex.addTag($tag.text); }  (':' ve=valueExpression  { $cex.setTagValueExpression($tag.text, $ve.ve); })? )*
	')';

valueExpression returns [ValueExpression ve]
	: ('>' { $ve = new ValueExpression('>'); }
	|'<'  { $ve = new ValueExpression('<'); }
	|'='  { $ve = new ValueExpression('='); }) 
	w=weight { $ve.setValue($w.w); };

structuredcloud returns [StructuredTagCloud sc]
	: c=cloudchild[null] { $sc=$c.sc;};

cloudchild[StructuredTagCloud parent] returns [StructuredTagCloud sc]
	: '(' { $sc = new StructuredTagCloud(parent); } (wt { $sc.addWeightedTag($wt.wt); })* 
	(cc=cloudchild[sc] { $sc.addChild($cc.sc); } )*  
	')';

wt returns [WeightedThing wt] :	STRING { $wt = new WeightedThing($STRING.text,1,true); } 
	(':' w=weight { $wt.setWeight($w.w); })? ;

weight returns [double w] : ws=weightstring {$w = Double.parseDouble($ws.ws); };

weightstring returns [String ws] : {$ws =""; }
	('-' { $ws += '-'; })? 
	(((i=INTEGER { $ws += $i.text; })+ ('.' { $ws += "."; } (i2=INTEGER { $ws += $i2.text; })* )?)
	| ('.' {$ws = "."; } (i3=INTEGER { $ws += $i3.text; })+ ));

integerstring returns [String is] :
	{$is=""; }  (i=INTEGER { $is += $i.text; })+;

punct returns [String s]	:	('.' { $s=".";} |','  { $s=",";});

VARIABLE :'$' ('A'..'Z'|'a'..'z'|'0'..'9')+;

INTEGER	: '0'..'9';

STRING	:	('A'..'Z'|'a'..'z')('A'..'Z'|'a'..'z'|INTEGER|'_')*;

COMMENT :	 '/*' (options {greedy=false;} : . )* '*/';


WHITESPACE :	(' '|'\t'|'\r'|'\n') {$channel=HIDDEN; };
