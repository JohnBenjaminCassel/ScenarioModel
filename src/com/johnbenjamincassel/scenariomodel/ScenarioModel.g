grammar ScenarioModel;

model 	: 'model' ('current' absolutetime)?	
	(structure|observation|stakeholder|sense|action|event|impact|deference|anticipate|criteria|dependence)+
	('end model')? EOF;

absolutetime
	: 'absolutetime' '[' integerstring (',' integerstring)* ']';

criteria 
	:	'criteria' stateName=STRING (desc=description)? ('minimize'|'maximize') ('epsilon' weight)? 
	(discountRate)? '.';

discountRate 
	: 'discount-rate' weight ('per' calendarUnits)?;	 

structure	:	'structure' stateName=STRING (structuredcloud)? (description)? 
	( currentStructure)? '.';

currentStructure : 'current' 'according' 'to' stakeholderName=STRING (',' stakeholderName2=STRING)*
	 ('with' prob=likelihood )?;	

observation :	'observation' observationName=STRING (desc=description)?  ('current' observerClause )? '.';

impact 	:	
	'impact' impactName=STRING (desc=description)? magnitude crit=STRING 'to' stakeholderName=STRING 
	'if' ce=cloudexpression ('when' temporalExpression)?
	('according' 'to' observerName=STRING (',' observerName2=STRING)* )? '.';

cloudexpression : '(' (va=var  | child=cloudexpression  | tag=STRING (':' valueExpression)? ) ')';

valueExpression : ('<'|'>'|'='|'<>') weight;

magnitude 
	:	(qualMagnitude|quantMagnitude);

quantMagnitude  : (weight);	 

temporalExpression 
	: STRING  absolutetime;

stakeholder
	: 'stakeholder' stakeholderName=STRING (structuredcloud)? (description)? 
	('current' 'according' 'to' stakeholderName=STRING (',' stakeholderName2=STRING)* )? '.';

action 	:	'action' actionName=STRING  (desc=description)?  ('typically' duration)? '.';
 
sense 	:	
	'observe' name=STRING observationName=STRING 'when' stateName=STRING ('with' prob=likelihood)? 
	'according' 'to' stakeholderName=STRING '.';

event : 
	'event' eventName=STRING  
	'if' orc=orclause  
	'then' var c1=consequence 
	('and'  var c2=consequence )*
	 ('with' prob=likelihood )? 
	observerClause
	'.';
	
dependence 
	: 'depending' name=STRING 'on' 
	(compositeVaryingEvent=jointDependenceTerm | singleVaryingEvent=STRING)  
	 ('mututally')? ('exclusive'|'independent' | likelihood) 
	(compositeVaryingEvent=jointDependenceTerm | singleVaryingEvent=STRING) 
	 observerClause
	'.';

jointDependenceTerm
	: 'joint' '[' varyingEvent=STRING (',' varyingEvent2=STRING)* ']';

consequence :	  
	(('becomes' result=structuredcloud 
		('from' from=structuredcloud )? 
	)
	| 'stops' 'being' result2=structuredcloud
	| 'shifts'  cloudMathExpr (',' cloudMathExpr)*)
	('within' duration)? ; 

cloudMathExpr : STRING '=' STRING ('+'|'-'|'*') weight;	 

duration: (integerstring calendarUnits ('varying' duration)?) | calendarUnits;

calendarUnits : ('nanoseconds'|'milliseconds'|'seconds'|'minutes'|'hours'|'days'|'years'|'decades'|'centuries'|'millenia');

structuredcloud : cloudchild;

cloudchild : '(' (wt)* (cloudchild )*  ')';

wt : STRING (':' weight )? ;

weight : weightstring;

weightstring : 
	('-')? 
	(((INTEGER )+ ('.'  (INTEGER )* )?)
	| ('.'  (INTEGER)+ ));

orclause : andclause ('or' andclause)*;	

andclause : notclause ('and' notclause)*; 

notclause : 'not' notclause | parenclause;

parenclause : '(' orclause ')' | condition 
	| 'True' | 'False'; 

condition  
	: conditionalvariable (STRING|'>'|'<'|'=')  
	'[' (value (',' value)* )? ']';

conditionalvariable  : VARIABLE ;

value : var  | constant  | integerstring;	

constant : STRING ;

var : VARIABLE ;

deference : 'defer' 'to' knowledgeHolder=STRING 'on' phenomena=STRING 'according' 'to' stakeholderName=STRING
	('with' prob=likelihood)? '.';	  	

anticipate :	
	'anticipate' name=STRING anticipatedEvent
		('and' anticipatedEvent)*
		 ('with' prob=likelihood)?
		 ('when' consequence)? 
	observerClause '.';

observerClause 
	: 'according' 'to' stakeholderName=STRING (',' STRING)*;

anticipatedEvent :	
	'event' eventName=STRING   'happens'
	|'stakeholder' stakeholderName=STRING 'will' actionName=STRING;

likelihood : qualProb|quantProb|'unknown';

qualMagnitude :	('no'|'insignificant'|'low'|'moderate'|'high'|'extreme')? ('declining'|'rising');
	
qualProb 
	:	('extremely'|'very'|'somewhat'|'moderately')? 
	('impossible'|'low'|'moderate'|'high'|'certain'|'almost' ('certain'|'impossible'));	

quantProb :	'between' weight 'and' weight | ('about'|'near'|'exactly') weight;	

description :	 '"' (STRING|punct)+ '"';

num 	:	('-')? INTEGER+ ('.' INTEGER+)?;

integerstring : (INTEGER)+;

VARIABLE :'$' ('A'..'Z'|'a'..'z'|'0'..'9')+;

INTEGER	: '0'..'9';

STRING	:	('A'..'Z'|'a'..'z')('A'..'Z'|'a'..'z'|INTEGER|'_')*;

punct 	:	('.' |',' );

WHITESPACE :	(' '|'\t'|'\r'|'\n') {$channel=HIDDEN; };


COMMENT :	 '/*' (options {greedy=false;} : . )* '*/';