// $ANTLR 3.2 Sep 23, 2009 12:02:23 C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g 2012-02-26 18:06:38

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


import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

public class ScenarioModelExtendedParser extends Parser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "STRING", "VARIABLE", "INTEGER", "COMMENT", "WHITESPACE", "'model'", "'current'", "'end model'", "'absolutetime'", "'['", "','", "']'", "'criteria'", "'minimize'", "'maximize'", "'epsilon'", "'.'", "'discount-rate'", "'per'", "'structure'", "'according'", "'to'", "'with'", "'observation'", "'impact'", "'if'", "'when'", "'stakeholder'", "'action'", "'typically'", "'observe'", "'event'", "'then'", "'and'", "'or'", "'not'", "'('", "')'", "'True'", "'False'", "'>'", "'<'", "'='", "'becomes'", "'from'", "'stops'", "'being'", "'shifts'", "'within'", "'+'", "'-'", "'*'", "'varying'", "'nanoseconds'", "'milliseconds'", "'seconds'", "'minutes'", "'hours'", "'days'", "'years'", "'decades'", "'centuries'", "'millenia'", "'defer'", "'on'", "'depending'", "'mutually'", "'exclusive'", "'independent'", "'joint'", "'anticipate'", "'happens'", "'will'", "'unknown'", "'no'", "'insignificant'", "'low'", "'moderate'", "'high'", "'extreme'", "'declining'", "'rising'", "'extremely'", "'very'", "'moderately'", "'somewhat'", "'vaguely'", "'impossible'", "'almost'", "'certain'", "'between'", "'about'", "'near'", "'exactly'", "'\"'", "':'"
    };
    public static final int T__29=29;
    public static final int T__28=28;
    public static final int T__27=27;
    public static final int T__26=26;
    public static final int T__25=25;
    public static final int T__24=24;
    public static final int T__23=23;
    public static final int T__22=22;
    public static final int T__21=21;
    public static final int T__20=20;
    public static final int EOF=-1;
    public static final int T__9=9;
    public static final int T__93=93;
    public static final int T__19=19;
    public static final int T__94=94;
    public static final int T__91=91;
    public static final int T__92=92;
    public static final int T__16=16;
    public static final int T__15=15;
    public static final int T__90=90;
    public static final int T__18=18;
    public static final int T__17=17;
    public static final int T__12=12;
    public static final int T__11=11;
    public static final int T__14=14;
    public static final int T__13=13;
    public static final int T__10=10;
    public static final int COMMENT=7;
    public static final int T__99=99;
    public static final int T__98=98;
    public static final int T__97=97;
    public static final int T__96=96;
    public static final int T__95=95;
    public static final int T__80=80;
    public static final int T__81=81;
    public static final int T__82=82;
    public static final int T__83=83;
    public static final int WHITESPACE=8;
    public static final int T__85=85;
    public static final int T__84=84;
    public static final int T__87=87;
    public static final int T__86=86;
    public static final int T__89=89;
    public static final int T__88=88;
    public static final int T__71=71;
    public static final int T__72=72;
    public static final int VARIABLE=5;
    public static final int T__70=70;
    public static final int T__76=76;
    public static final int T__75=75;
    public static final int T__74=74;
    public static final int T__73=73;
    public static final int T__79=79;
    public static final int T__78=78;
    public static final int T__77=77;
    public static final int T__68=68;
    public static final int T__69=69;
    public static final int T__66=66;
    public static final int T__67=67;
    public static final int T__64=64;
    public static final int T__65=65;
    public static final int T__62=62;
    public static final int T__63=63;
    public static final int T__61=61;
    public static final int T__60=60;
    public static final int T__55=55;
    public static final int T__56=56;
    public static final int T__57=57;
    public static final int T__58=58;
    public static final int T__51=51;
    public static final int T__52=52;
    public static final int T__53=53;
    public static final int T__54=54;
    public static final int T__59=59;
    public static final int T__50=50;
    public static final int INTEGER=6;
    public static final int T__42=42;
    public static final int T__43=43;
    public static final int T__40=40;
    public static final int T__41=41;
    public static final int T__46=46;
    public static final int T__47=47;
    public static final int T__44=44;
    public static final int T__45=45;
    public static final int T__48=48;
    public static final int T__49=49;
    public static final int T__30=30;
    public static final int T__31=31;
    public static final int T__32=32;
    public static final int T__33=33;
    public static final int T__34=34;
    public static final int T__35=35;
    public static final int T__36=36;
    public static final int T__37=37;
    public static final int T__38=38;
    public static final int T__39=39;
    public static final int STRING=4;

    // delegates
    // delegators


        public ScenarioModelExtendedParser(TokenStream input) {
            this(input, new RecognizerSharedState());
        }
        public ScenarioModelExtendedParser(TokenStream input, RecognizerSharedState state) {
            super(input, state);
             
        }
        

    public String[] getTokenNames() { return ScenarioModelExtendedParser.tokenNames; }
    public String getGrammarFileName() { return "C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g"; }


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



    // $ANTLR start "model"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:85:1: model returns [ScenarioModel sm] : 'model' ( 'current' at= absolutetime )? (st= structure[$sm] | ob= observation[$sm] | sk= stakeholder[$sm] | sen= sense[$sm] | act= action | ev= event[$sm] | imp= impact[$sm] | def= deference[$sm] | anti= anticipate[$sm] | crit= criteria | dep= dependence[$sm] )+ ( 'end model' )? EOF ;
    public final ScenarioModel model() throws RecognitionException {
        ScenarioModel sm = null;

        DateTimeWrapper at = null;

        Structure st = null;

        Observation ob = null;

        Stakeholder sk = null;

        Sense sen = null;

        Action act = null;

        Event ev = null;

        Impact imp = null;

        Deference def = null;

        Anticipation anti = null;

        Criteria crit = null;

        Dependence dep = null;


        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:85:35: ( 'model' ( 'current' at= absolutetime )? (st= structure[$sm] | ob= observation[$sm] | sk= stakeholder[$sm] | sen= sense[$sm] | act= action | ev= event[$sm] | imp= impact[$sm] | def= deference[$sm] | anti= anticipate[$sm] | crit= criteria | dep= dependence[$sm] )+ ( 'end model' )? EOF )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:86:2: 'model' ( 'current' at= absolutetime )? (st= structure[$sm] | ob= observation[$sm] | sk= stakeholder[$sm] | sen= sense[$sm] | act= action | ev= event[$sm] | imp= impact[$sm] | def= deference[$sm] | anti= anticipate[$sm] | crit= criteria | dep= dependence[$sm] )+ ( 'end model' )? EOF
            {
            match(input,9,FOLLOW_9_in_model30); 
             sm = new ScenarioModel(); 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:88:2: ( 'current' at= absolutetime )?
            int alt1=2;
            int LA1_0 = input.LA(1);

            if ( (LA1_0==10) ) {
                alt1=1;
            }
            switch (alt1) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:88:3: 'current' at= absolutetime
                    {
                    match(input,10,FOLLOW_10_in_model38); 
                    pushFollow(FOLLOW_absolutetime_in_model42);
                    at=absolutetime();

                    state._fsp--;

                    sm.setCurrentTime(at.getDateTime());  

                    }
                    break;

            }

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:89:2: (st= structure[$sm] | ob= observation[$sm] | sk= stakeholder[$sm] | sen= sense[$sm] | act= action | ev= event[$sm] | imp= impact[$sm] | def= deference[$sm] | anti= anticipate[$sm] | crit= criteria | dep= dependence[$sm] )+
            int cnt2=0;
            loop2:
            do {
                int alt2=12;
                switch ( input.LA(1) ) {
                case 23:
                    {
                    alt2=1;
                    }
                    break;
                case 27:
                    {
                    alt2=2;
                    }
                    break;
                case 31:
                    {
                    alt2=3;
                    }
                    break;
                case 34:
                    {
                    alt2=4;
                    }
                    break;
                case 32:
                    {
                    alt2=5;
                    }
                    break;
                case 35:
                    {
                    alt2=6;
                    }
                    break;
                case 28:
                    {
                    alt2=7;
                    }
                    break;
                case 67:
                    {
                    alt2=8;
                    }
                    break;
                case 74:
                    {
                    alt2=9;
                    }
                    break;
                case 16:
                    {
                    alt2=10;
                    }
                    break;
                case 69:
                    {
                    alt2=11;
                    }
                    break;

                }

                switch (alt2) {
            	case 1 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:89:3: st= structure[$sm]
            	    {
            	    pushFollow(FOLLOW_structure_in_model53);
            	    st=structure(sm);

            	    state._fsp--;

            	      

            	    }
            	    break;
            	case 2 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:90:2: ob= observation[$sm]
            	    {
            	    pushFollow(FOLLOW_observation_in_model63);
            	    ob=observation(sm);

            	    state._fsp--;

            	     sm.addObservation(ob); 

            	    }
            	    break;
            	case 3 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:91:2: sk= stakeholder[$sm]
            	    {
            	    pushFollow(FOLLOW_stakeholder_in_model73);
            	    sk=stakeholder(sm);

            	    state._fsp--;

            	     

            	    }
            	    break;
            	case 4 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:92:2: sen= sense[$sm]
            	    {
            	    pushFollow(FOLLOW_sense_in_model83);
            	    sen=sense(sm);

            	    state._fsp--;

            	    sm.addSense(sen); 

            	    }
            	    break;
            	case 5 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:93:2: act= action
            	    {
            	    pushFollow(FOLLOW_action_in_model93);
            	    act=action();

            	    state._fsp--;

            	    sm.addAction(act); 

            	    }
            	    break;
            	case 6 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:94:2: ev= event[$sm]
            	    {
            	    pushFollow(FOLLOW_event_in_model102);
            	    ev=event(sm);

            	    state._fsp--;

            	    sm.addEvent(ev); 

            	    }
            	    break;
            	case 7 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:95:2: imp= impact[$sm]
            	    {
            	    pushFollow(FOLLOW_impact_in_model112);
            	    imp=impact(sm);

            	    state._fsp--;

            	    sm.addImpact(imp); 

            	    }
            	    break;
            	case 8 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:96:2: def= deference[$sm]
            	    {
            	    pushFollow(FOLLOW_deference_in_model122);
            	    def=deference(sm);

            	    state._fsp--;

            	     sm.addDeference(def); 

            	    }
            	    break;
            	case 9 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:97:2: anti= anticipate[$sm]
            	    {
            	    pushFollow(FOLLOW_anticipate_in_model132);
            	    anti=anticipate(sm);

            	    state._fsp--;

            	    sm.addAnticipation(anti); 

            	    }
            	    break;
            	case 10 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:98:2: crit= criteria
            	    {
            	    pushFollow(FOLLOW_criteria_in_model142);
            	    crit=criteria();

            	    state._fsp--;

            	     sm.addCriteria(crit); 

            	    }
            	    break;
            	case 11 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:99:2: dep= dependence[$sm]
            	    {
            	    pushFollow(FOLLOW_dependence_in_model151);
            	    dep=dependence(sm);

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    if ( cnt2 >= 1 ) break loop2;
                        EarlyExitException eee =
                            new EarlyExitException(2, input);
                        throw eee;
                }
                cnt2++;
            } while (true);

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:100:2: ( 'end model' )?
            int alt3=2;
            int LA3_0 = input.LA(1);

            if ( (LA3_0==11) ) {
                alt3=1;
            }
            switch (alt3) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:100:3: 'end model'
                    {
                    match(input,11,FOLLOW_11_in_model158); 

                    }
                    break;

            }

            match(input,EOF,FOLLOW_EOF_in_model162); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return sm;
    }
    // $ANTLR end "model"


    // $ANTLR start "absolutetime"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:102:1: absolutetime returns [DateTimeWrapper dt] : 'absolutetime' '[' (mag= integerstring ) ( ',' mag2= integerstring )* ']' ;
    public final DateTimeWrapper absolutetime() throws RecognitionException {
        DateTimeWrapper dt = null;

        String mag = null;

        String mag2 = null;


        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:102:43: ( 'absolutetime' '[' (mag= integerstring ) ( ',' mag2= integerstring )* ']' )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:103:2: 'absolutetime' '[' (mag= integerstring ) ( ',' mag2= integerstring )* ']'
            {
            match(input,12,FOLLOW_12_in_absolutetime175); 
            match(input,13,FOLLOW_13_in_absolutetime180); 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:104:7: (mag= integerstring )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:104:8: mag= integerstring
            {
            pushFollow(FOLLOW_integerstring_in_absolutetime186);
            mag=integerstring();

            state._fsp--;

             dt = new DateTimeWrapper(Integer.parseInt(mag));

            }

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:105:2: ( ',' mag2= integerstring )*
            loop4:
            do {
                int alt4=2;
                int LA4_0 = input.LA(1);

                if ( (LA4_0==14) ) {
                    alt4=1;
                }


                switch (alt4) {
            	case 1 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:105:3: ',' mag2= integerstring
            	    {
            	    match(input,14,FOLLOW_14_in_absolutetime194); 
            	    pushFollow(FOLLOW_integerstring_in_absolutetime198);
            	    mag2=integerstring();

            	    state._fsp--;

            	     dt.setNextMagnitude(Integer.parseInt(mag2)); 

            	    }
            	    break;

            	default :
            	    break loop4;
                }
            } while (true);

            match(input,15,FOLLOW_15_in_absolutetime204); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return dt;
    }
    // $ANTLR end "absolutetime"


    // $ANTLR start "criteria"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:107:1: criteria returns [Criteria c] : 'criteria' (critName= STRING ) (desc= description )? ( 'minimize' | 'maximize' ) ( 'epsilon' ep= weight )? (dr= discountRate )? '.' ;
    public final Criteria criteria() throws RecognitionException {
        Criteria c = null;

        Token critName=null;
        String desc = null;

        double ep = 0.0;

        DiscountRate dr = null;


        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:108:2: ( 'criteria' (critName= STRING ) (desc= description )? ( 'minimize' | 'maximize' ) ( 'epsilon' ep= weight )? (dr= discountRate )? '.' )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:108:4: 'criteria' (critName= STRING ) (desc= description )? ( 'minimize' | 'maximize' ) ( 'epsilon' ep= weight )? (dr= discountRate )? '.'
            {
            match(input,16,FOLLOW_16_in_criteria218); 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:108:15: (critName= STRING )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:108:16: critName= STRING
            {
            critName=(Token)match(input,STRING,FOLLOW_STRING_in_criteria223); 
             c = new Criteria((critName!=null?critName.getText():null)); 

            }

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:108:72: (desc= description )?
            int alt5=2;
            int LA5_0 = input.LA(1);

            if ( (LA5_0==98) ) {
                alt5=1;
            }
            switch (alt5) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:108:73: desc= description
                    {
                    pushFollow(FOLLOW_description_in_criteria231);
                    desc=description();

                    state._fsp--;


                    }
                    break;

            }

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:109:2: ( 'minimize' | 'maximize' )
            int alt6=2;
            int LA6_0 = input.LA(1);

            if ( (LA6_0==17) ) {
                alt6=1;
            }
            else if ( (LA6_0==18) ) {
                alt6=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 6, 0, input);

                throw nvae;
            }
            switch (alt6) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:109:3: 'minimize'
                    {
                    match(input,17,FOLLOW_17_in_criteria238); 
                     c.setObjective(Objective.MINIMIZE); 

                    }
                    break;
                case 2 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:109:57: 'maximize'
                    {
                    match(input,18,FOLLOW_18_in_criteria244); 
                    c.setObjective(Objective.MAXIMIZE); 

                    }
                    break;

            }

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:110:2: ( 'epsilon' ep= weight )?
            int alt7=2;
            int LA7_0 = input.LA(1);

            if ( (LA7_0==19) ) {
                alt7=1;
            }
            switch (alt7) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:110:3: 'epsilon' ep= weight
                    {
                    match(input,19,FOLLOW_19_in_criteria251); 
                    pushFollow(FOLLOW_weight_in_criteria256);
                    ep=weight();

                    state._fsp--;

                     c.setEpsilon(ep); 

                    }
                    break;

            }

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:110:53: (dr= discountRate )?
            int alt8=2;
            int LA8_0 = input.LA(1);

            if ( (LA8_0==21) ) {
                alt8=1;
            }
            switch (alt8) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:110:54: dr= discountRate
                    {
                    pushFollow(FOLLOW_discountRate_in_criteria266);
                    dr=discountRate();

                    state._fsp--;

                      c.setDiscountRate(dr); 

                    }
                    break;

            }

            match(input,20,FOLLOW_20_in_criteria272); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return c;
    }
    // $ANTLR end "criteria"


    // $ANTLR start "discountRate"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:112:1: discountRate returns [DiscountRate dr] : 'discount-rate' al= weight 'per' cu= calendarUnits ;
    public final DiscountRate discountRate() throws RecognitionException {
        DiscountRate dr = null;

        double al = 0.0;

        CalendarUnit cu = null;


        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:112:40: ( 'discount-rate' al= weight 'per' cu= calendarUnits )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:113:2: 'discount-rate' al= weight 'per' cu= calendarUnits
            {
            match(input,21,FOLLOW_21_in_discountRate285); 
            pushFollow(FOLLOW_weight_in_discountRate289);
            al=weight();

            state._fsp--;

             dr = new DiscountRate(al); 
            match(input,22,FOLLOW_22_in_discountRate294); 
            pushFollow(FOLLOW_calendarUnits_in_discountRate298);
            cu=calendarUnits();

            state._fsp--;

             dr.setUnit(cu); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return dr;
    }
    // $ANTLR end "discountRate"


    // $ANTLR start "structure"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:115:1: structure[ScenarioModel sm] returns [Structure s] : 'structure' stateName= STRING (sc= structuredcloud )? (desc= description )? ( currentStructure[$sm,$s] )? '.' ;
    public final Structure structure(ScenarioModel sm) throws RecognitionException {
        Structure s = null;

        Token stateName=null;
        StructuredTagCloud sc = null;

        String desc = null;


        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:115:52: ( 'structure' stateName= STRING (sc= structuredcloud )? (desc= description )? ( currentStructure[$sm,$s] )? '.' )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:115:54: 'structure' stateName= STRING (sc= structuredcloud )? (desc= description )? ( currentStructure[$sm,$s] )? '.'
            {
            match(input,23,FOLLOW_23_in_structure314); 
            stateName=(Token)match(input,STRING,FOLLOW_STRING_in_structure320); 
             s =new Structure((stateName!=null?stateName.getText():null)); sm.addStructure(s); 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:117:2: (sc= structuredcloud )?
            int alt9=2;
            int LA9_0 = input.LA(1);

            if ( (LA9_0==40) ) {
                alt9=1;
            }
            switch (alt9) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:117:3: sc= structuredcloud
                    {
                    pushFollow(FOLLOW_structuredcloud_in_structure328);
                    sc=structuredcloud();

                    state._fsp--;

                     s.addCloud(sc,sm); 

                    }
                    break;

            }

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:118:2: (desc= description )?
            int alt10=2;
            int LA10_0 = input.LA(1);

            if ( (LA10_0==98) ) {
                alt10=1;
            }
            switch (alt10) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:118:3: desc= description
                    {
                    pushFollow(FOLLOW_description_in_structure339);
                    desc=description();

                    state._fsp--;


                    }
                    break;

            }

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:119:2: ( currentStructure[$sm,$s] )?
            int alt11=2;
            int LA11_0 = input.LA(1);

            if ( (LA11_0==10) ) {
                alt11=1;
            }
            switch (alt11) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:119:3: currentStructure[$sm,$s]
                    {
                    pushFollow(FOLLOW_currentStructure_in_structure346);
                    currentStructure(sm, s);

                    state._fsp--;


                    }
                    break;

            }

            match(input,20,FOLLOW_20_in_structure356); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return s;
    }
    // $ANTLR end "structure"


    // $ANTLR start "currentStructure"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:123:1: currentStructure[ScenarioModel sm, Structure s] returns [CurrentStructure cs] : 'current' 'according' 'to' stakeholderName= STRING ( ',' stakeholderName2= STRING )* ( 'with' prob= likelihood )? ;
    public final CurrentStructure currentStructure(ScenarioModel sm, Structure s) throws RecognitionException {
        CurrentStructure cs = null;

        Token stakeholderName=null;
        Token stakeholderName2=null;
        Likelihood prob = null;


        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:123:78: ( 'current' 'according' 'to' stakeholderName= STRING ( ',' stakeholderName2= STRING )* ( 'with' prob= likelihood )? )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:124:2: 'current' 'according' 'to' stakeholderName= STRING ( ',' stakeholderName2= STRING )* ( 'with' prob= likelihood )?
            {
            match(input,10,FOLLOW_10_in_currentStructure369); 
            match(input,24,FOLLOW_24_in_currentStructure371); 
            match(input,25,FOLLOW_25_in_currentStructure373); 
            stakeholderName=(Token)match(input,STRING,FOLLOW_STRING_in_currentStructure377); 
             sm.declareCurrent(sm.getStakeholder((stakeholderName!=null?stakeholderName.getText():null)), s); 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:126:3: ( ',' stakeholderName2= STRING )*
            loop12:
            do {
                int alt12=2;
                int LA12_0 = input.LA(1);

                if ( (LA12_0==14) ) {
                    alt12=1;
                }


                switch (alt12) {
            	case 1 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:126:4: ',' stakeholderName2= STRING
            	    {
            	    match(input,14,FOLLOW_14_in_currentStructure387); 
            	    stakeholderName2=(Token)match(input,STRING,FOLLOW_STRING_in_currentStructure391); 
            	    sm.declareCurrent(sm.getStakeholder((stakeholderName2!=null?stakeholderName2.getText():null)), s); 

            	    }
            	    break;

            	default :
            	    break loop12;
                }
            } while (true);

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:127:3: ( 'with' prob= likelihood )?
            int alt13=2;
            int LA13_0 = input.LA(1);

            if ( (LA13_0==26) ) {
                alt13=1;
            }
            switch (alt13) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:127:5: 'with' prob= likelihood
                    {
                    match(input,26,FOLLOW_26_in_currentStructure402); 
                    pushFollow(FOLLOW_likelihood_in_currentStructure406);
                    prob=likelihood();

                    state._fsp--;

                    cs.setLikelihood(prob); 

                    }
                    break;

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return cs;
    }
    // $ANTLR end "currentStructure"


    // $ANTLR start "observation"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:130:1: observation[ScenarioModel sm] returns [Observation o] : 'observation' observationName= STRING (desc= description )? ( 'current' observerClause[$sm, $o] )? '.' ;
    public final Observation observation(ScenarioModel sm) throws RecognitionException {
        Observation o = null;

        Token observationName=null;
        String desc = null;


        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:130:55: ( 'observation' observationName= STRING (desc= description )? ( 'current' observerClause[$sm, $o] )? '.' )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:131:2: 'observation' observationName= STRING (desc= description )? ( 'current' observerClause[$sm, $o] )? '.'
            {
            match(input,27,FOLLOW_27_in_observation429); 
            observationName=(Token)match(input,STRING,FOLLOW_STRING_in_observation433); 
             o =new Observation((observationName!=null?observationName.getText():null)); 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:132:2: (desc= description )?
            int alt14=2;
            int LA14_0 = input.LA(1);

            if ( (LA14_0==98) ) {
                alt14=1;
            }
            switch (alt14) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:132:3: desc= description
                    {
                    pushFollow(FOLLOW_description_in_observation443);
                    desc=description();

                    state._fsp--;


                    }
                    break;

            }

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:133:2: ( 'current' observerClause[$sm, $o] )?
            int alt15=2;
            int LA15_0 = input.LA(1);

            if ( (LA15_0==10) ) {
                alt15=1;
            }
            switch (alt15) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:133:3: 'current' observerClause[$sm, $o]
                    {
                    match(input,10,FOLLOW_10_in_observation451); 
                    pushFollow(FOLLOW_observerClause_in_observation453);
                    observerClause(sm, o);

                    state._fsp--;


                    }
                    break;

            }

            match(input,20,FOLLOW_20_in_observation458); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return o;
    }
    // $ANTLR end "observation"


    // $ANTLR start "impact"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:135:1: impact[ScenarioModel sm] returns [Impact im] : 'impact' impactName= STRING (desc= description )? mag= magnitude crit= STRING 'to' (stakeholderName= STRING | va= var ) 'if' ce= cloudexpression ( 'when' te= temporalExpression )? ( 'according' 'to' observingStakeholderName= STRING ( ',' obsSkName2= STRING )* )? '.' ;
    public final Impact impact(ScenarioModel sm) throws RecognitionException {
        Impact im = null;

        Token impactName=null;
        Token crit=null;
        Token stakeholderName=null;
        Token observingStakeholderName=null;
        Token obsSkName2=null;
        String desc = null;

        Magnitude mag = null;

        Variable va = null;

        CloudExpression ce = null;

        TemporalExpression te = null;


        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:135:46: ( 'impact' impactName= STRING (desc= description )? mag= magnitude crit= STRING 'to' (stakeholderName= STRING | va= var ) 'if' ce= cloudexpression ( 'when' te= temporalExpression )? ( 'according' 'to' observingStakeholderName= STRING ( ',' obsSkName2= STRING )* )? '.' )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:136:2: 'impact' impactName= STRING (desc= description )? mag= magnitude crit= STRING 'to' (stakeholderName= STRING | va= var ) 'if' ce= cloudexpression ( 'when' te= temporalExpression )? ( 'according' 'to' observingStakeholderName= STRING ( ',' obsSkName2= STRING )* )? '.'
            {
            match(input,28,FOLLOW_28_in_impact473); 
            impactName=(Token)match(input,STRING,FOLLOW_STRING_in_impact477); 
             im = new Impact((impactName!=null?impactName.getText():null)); 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:137:2: (desc= description )?
            int alt16=2;
            int LA16_0 = input.LA(1);

            if ( (LA16_0==98) ) {
                alt16=1;
            }
            switch (alt16) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:137:3: desc= description
                    {
                    pushFollow(FOLLOW_description_in_impact486);
                    desc=description();

                    state._fsp--;


                    }
                    break;

            }

            pushFollow(FOLLOW_magnitude_in_impact495);
            mag=magnitude();

            state._fsp--;

             im.setMagnitude(mag); 
            crit=(Token)match(input,STRING,FOLLOW_STRING_in_impact501); 
             im.setCriteria(sm.getCriteria((crit!=null?crit.getText():null))); 
            match(input,25,FOLLOW_25_in_impact508); 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:140:3: (stakeholderName= STRING | va= var )
            int alt17=2;
            int LA17_0 = input.LA(1);

            if ( (LA17_0==STRING) ) {
                alt17=1;
            }
            else if ( (LA17_0==VARIABLE) ) {
                alt17=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 17, 0, input);

                throw nvae;
            }
            switch (alt17) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:140:5: stakeholderName= STRING
                    {
                    stakeholderName=(Token)match(input,STRING,FOLLOW_STRING_in_impact517); 
                     im.setImpactedStakeholder(sm.getStakeholder((stakeholderName!=null?stakeholderName.getText():null))); 

                    }
                    break;
                case 2 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:141:5: va= var
                    {
                    pushFollow(FOLLOW_var_in_impact528);
                    va=var();

                    state._fsp--;

                     im.setImpactedStakeholder(va); 

                    }
                    break;

            }

            match(input,29,FOLLOW_29_in_impact537); 
            pushFollow(FOLLOW_cloudexpression_in_impact541);
            ce=cloudexpression();

            state._fsp--;

             im.setPrecondition(ce); 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:143:3: ( 'when' te= temporalExpression )?
            int alt18=2;
            int LA18_0 = input.LA(1);

            if ( (LA18_0==30) ) {
                alt18=1;
            }
            switch (alt18) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:143:4: 'when' te= temporalExpression
                    {
                    match(input,30,FOLLOW_30_in_impact548); 
                    pushFollow(FOLLOW_temporalExpression_in_impact552);
                    te=temporalExpression();

                    state._fsp--;

                    im.setTemporalExpression(te); 

                    }
                    break;

            }

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:144:3: ( 'according' 'to' observingStakeholderName= STRING ( ',' obsSkName2= STRING )* )?
            int alt20=2;
            int LA20_0 = input.LA(1);

            if ( (LA20_0==24) ) {
                alt20=1;
            }
            switch (alt20) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:144:4: 'according' 'to' observingStakeholderName= STRING ( ',' obsSkName2= STRING )*
                    {
                    match(input,24,FOLLOW_24_in_impact563); 
                    match(input,25,FOLLOW_25_in_impact565); 
                    observingStakeholderName=(Token)match(input,STRING,FOLLOW_STRING_in_impact569); 
                     im.addStakeholder(sm.getStakeholder((observingStakeholderName!=null?observingStakeholderName.getText():null))); 
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:146:3: ( ',' obsSkName2= STRING )*
                    loop19:
                    do {
                        int alt19=2;
                        int LA19_0 = input.LA(1);

                        if ( (LA19_0==14) ) {
                            alt19=1;
                        }


                        switch (alt19) {
                    	case 1 :
                    	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:146:4: ',' obsSkName2= STRING
                    	    {
                    	    match(input,14,FOLLOW_14_in_impact579); 
                    	    obsSkName2=(Token)match(input,STRING,FOLLOW_STRING_in_impact583); 
                    	     im.addStakeholder(sm.getStakeholder((obsSkName2!=null?obsSkName2.getText():null))); 

                    	    }
                    	    break;

                    	default :
                    	    break loop19;
                        }
                    } while (true);


                    }
                    break;

            }

            match(input,20,FOLLOW_20_in_impact595); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return im;
    }
    // $ANTLR end "impact"


    // $ANTLR start "temporalExpression"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:149:1: temporalExpression returns [TemporalExpression te] : tr= STRING at= absolutetime ;
    public final TemporalExpression temporalExpression() throws RecognitionException {
        TemporalExpression te = null;

        Token tr=null;
        DateTimeWrapper at = null;


        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:150:2: (tr= STRING at= absolutetime )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:150:4: tr= STRING at= absolutetime
            {
            tr=(Token)match(input,STRING,FOLLOW_STRING_in_temporalExpression611); 
            pushFollow(FOLLOW_absolutetime_in_temporalExpression615);
            at=absolutetime();

            state._fsp--;

             te =new AbsoluteTemporalExpression(TemporalRelation.parse((tr!=null?tr.getText():null)), at); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return te;
    }
    // $ANTLR end "temporalExpression"


    // $ANTLR start "magnitude"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:152:1: magnitude returns [Magnitude m] : (ql= qualMagnitude | qt= quantMagnitude ) ;
    public final Magnitude magnitude() throws RecognitionException {
        Magnitude m = null;

        QualitativeMagnitude ql = null;

        QuantitativeMagnitude qt = null;


        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:153:2: ( (ql= qualMagnitude | qt= quantMagnitude ) )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:153:4: (ql= qualMagnitude | qt= quantMagnitude )
            {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:153:4: (ql= qualMagnitude | qt= quantMagnitude )
            int alt21=2;
            int LA21_0 = input.LA(1);

            if ( ((LA21_0>=78 && LA21_0<=85)) ) {
                alt21=1;
            }
            else if ( (LA21_0==INTEGER||LA21_0==20||LA21_0==54) ) {
                alt21=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 21, 0, input);

                throw nvae;
            }
            switch (alt21) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:153:5: ql= qualMagnitude
                    {
                    pushFollow(FOLLOW_qualMagnitude_in_magnitude634);
                    ql=qualMagnitude();

                    state._fsp--;

                    m = ql; 

                    }
                    break;
                case 2 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:153:41: qt= quantMagnitude
                    {
                    pushFollow(FOLLOW_quantMagnitude_in_magnitude643);
                    qt=quantMagnitude();

                    state._fsp--;

                    m =qt; 

                    }
                    break;

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return m;
    }
    // $ANTLR end "magnitude"


    // $ANTLR start "quantMagnitude"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:155:1: quantMagnitude returns [QuantitativeMagnitude qm] : (w= weight ) ;
    public final QuantitativeMagnitude quantMagnitude() throws RecognitionException {
        QuantitativeMagnitude qm = null;

        double w = 0.0;


        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:155:51: ( (w= weight ) )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:156:2: (w= weight )
            {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:156:2: (w= weight )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:156:3: w= weight
            {
            pushFollow(FOLLOW_weight_in_quantMagnitude663);
            w=weight();

            state._fsp--;

             qm = new PointQuantitativeMagnitude(w); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return qm;
    }
    // $ANTLR end "quantMagnitude"


    // $ANTLR start "stakeholder"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:159:1: stakeholder[ScenarioModel sm] returns [Stakeholder s] : 'stakeholder' stakeholderName= STRING (sc= structuredcloud )? (desc= description )? ( 'current' 'according' 'to' stakeholderName= STRING ( ',' stakeholderName2= STRING )* )? '.' ;
    public final Stakeholder stakeholder(ScenarioModel sm) throws RecognitionException {
        Stakeholder s = null;

        Token stakeholderName=null;
        Token stakeholderName2=null;
        StructuredTagCloud sc = null;

        String desc = null;


        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:160:2: ( 'stakeholder' stakeholderName= STRING (sc= structuredcloud )? (desc= description )? ( 'current' 'according' 'to' stakeholderName= STRING ( ',' stakeholderName2= STRING )* )? '.' )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:160:4: 'stakeholder' stakeholderName= STRING (sc= structuredcloud )? (desc= description )? ( 'current' 'according' 'to' stakeholderName= STRING ( ',' stakeholderName2= STRING )* )? '.'
            {
            match(input,31,FOLLOW_31_in_stakeholder683); 
            stakeholderName=(Token)match(input,STRING,FOLLOW_STRING_in_stakeholder687); 
             s =new Stakeholder((stakeholderName!=null?stakeholderName.getText():null)); sm.addStakeholder(s); 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:161:2: (sc= structuredcloud )?
            int alt22=2;
            int LA22_0 = input.LA(1);

            if ( (LA22_0==40) ) {
                alt22=1;
            }
            switch (alt22) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:161:3: sc= structuredcloud
                    {
                    pushFollow(FOLLOW_structuredcloud_in_stakeholder696);
                    sc=structuredcloud();

                    state._fsp--;

                     s.addCloud(sc,sm); 

                    }
                    break;

            }

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:162:2: (desc= description )?
            int alt23=2;
            int LA23_0 = input.LA(1);

            if ( (LA23_0==98) ) {
                alt23=1;
            }
            switch (alt23) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:162:3: desc= description
                    {
                    pushFollow(FOLLOW_description_in_stakeholder707);
                    desc=description();

                    state._fsp--;


                    }
                    break;

            }

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:163:2: ( 'current' 'according' 'to' stakeholderName= STRING ( ',' stakeholderName2= STRING )* )?
            int alt25=2;
            int LA25_0 = input.LA(1);

            if ( (LA25_0==10) ) {
                alt25=1;
            }
            switch (alt25) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:163:3: 'current' 'according' 'to' stakeholderName= STRING ( ',' stakeholderName2= STRING )*
                    {
                    match(input,10,FOLLOW_10_in_stakeholder714); 
                    match(input,24,FOLLOW_24_in_stakeholder716); 
                    match(input,25,FOLLOW_25_in_stakeholder718); 
                    stakeholderName=(Token)match(input,STRING,FOLLOW_STRING_in_stakeholder722); 
                     sm.declareCurrent(sm.getStakeholder((stakeholderName!=null?stakeholderName.getText():null)), s); 
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:165:3: ( ',' stakeholderName2= STRING )*
                    loop24:
                    do {
                        int alt24=2;
                        int LA24_0 = input.LA(1);

                        if ( (LA24_0==14) ) {
                            alt24=1;
                        }


                        switch (alt24) {
                    	case 1 :
                    	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:165:4: ',' stakeholderName2= STRING
                    	    {
                    	    match(input,14,FOLLOW_14_in_stakeholder732); 
                    	    stakeholderName2=(Token)match(input,STRING,FOLLOW_STRING_in_stakeholder736); 
                    	    sm.declareCurrent(sm.getStakeholder((stakeholderName2!=null?stakeholderName2.getText():null)), s); 

                    	    }
                    	    break;

                    	default :
                    	    break loop24;
                        }
                    } while (true);


                    }
                    break;

            }

            match(input,20,FOLLOW_20_in_stakeholder750); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return s;
    }
    // $ANTLR end "stakeholder"


    // $ANTLR start "action"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:169:1: action returns [Action a] : 'action' actionName= STRING (desc= description )? ( 'typically' d= duration )? '.' ;
    public final Action action() throws RecognitionException {
        Action a = null;

        Token actionName=null;
        String desc = null;

        Duration d = null;


        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:169:28: ( 'action' actionName= STRING (desc= description )? ( 'typically' d= duration )? '.' )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:170:2: 'action' actionName= STRING (desc= description )? ( 'typically' d= duration )? '.'
            {
            match(input,32,FOLLOW_32_in_action765); 
            actionName=(Token)match(input,STRING,FOLLOW_STRING_in_action770); 
             a =new Action((actionName!=null?actionName.getText():null)); 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:171:2: (desc= description )?
            int alt26=2;
            int LA26_0 = input.LA(1);

            if ( (LA26_0==98) ) {
                alt26=1;
            }
            switch (alt26) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:171:3: desc= description
                    {
                    pushFollow(FOLLOW_description_in_action780);
                    desc=description();

                    state._fsp--;


                    }
                    break;

            }

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:171:23: ( 'typically' d= duration )?
            int alt27=2;
            int LA27_0 = input.LA(1);

            if ( (LA27_0==33) ) {
                alt27=1;
            }
            switch (alt27) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:171:24: 'typically' d= duration
                    {
                    match(input,33,FOLLOW_33_in_action786); 
                    pushFollow(FOLLOW_duration_in_action790);
                    d=duration();

                    state._fsp--;


                    }
                    break;

            }

            match(input,20,FOLLOW_20_in_action794); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return a;
    }
    // $ANTLR end "action"


    // $ANTLR start "sense"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:173:1: sense[ScenarioModel sm] returns [Sense s] : 'observe' observationName= STRING 'when' stateName= STRING ( 'with' prob= likelihood )? 'according' 'to' stakeholderName= STRING '.' ;
    public final Sense sense(ScenarioModel sm) throws RecognitionException {
        Sense s = null;

        Token observationName=null;
        Token stateName=null;
        Token stakeholderName=null;
        Likelihood prob = null;


        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:173:42: ( 'observe' observationName= STRING 'when' stateName= STRING ( 'with' prob= likelihood )? 'according' 'to' stakeholderName= STRING '.' )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:174:2: 'observe' observationName= STRING 'when' stateName= STRING ( 'with' prob= likelihood )? 'according' 'to' stakeholderName= STRING '.'
            {
            match(input,34,FOLLOW_34_in_sense809); 
            observationName=(Token)match(input,STRING,FOLLOW_STRING_in_sense813); 
            match(input,30,FOLLOW_30_in_sense815); 
            stateName=(Token)match(input,STRING,FOLLOW_STRING_in_sense819); 
             s = sm.makeSense((observationName!=null?observationName.getText():null), (stateName!=null?stateName.getText():null)); 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:176:2: ( 'with' prob= likelihood )?
            int alt28=2;
            int LA28_0 = input.LA(1);

            if ( (LA28_0==26) ) {
                alt28=1;
            }
            switch (alt28) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:176:3: 'with' prob= likelihood
                    {
                    match(input,26,FOLLOW_26_in_sense828); 
                    pushFollow(FOLLOW_likelihood_in_sense832);
                    prob=likelihood();

                    state._fsp--;

                    s.setLikelihood(prob);

                    }
                    break;

            }

            match(input,24,FOLLOW_24_in_sense840); 
            match(input,25,FOLLOW_25_in_sense842); 
            stakeholderName=(Token)match(input,STRING,FOLLOW_STRING_in_sense846); 
             s.addStakeholder(sm.getStakeholder((stakeholderName!=null?stakeholderName.getText():null)));  
            match(input,20,FOLLOW_20_in_sense853); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return s;
    }
    // $ANTLR end "sense"


    // $ANTLR start "event"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:181:1: event[ScenarioModel sm] returns [Event e] : 'event' eventName= STRING 'if' orc= orclause 'then' va= var c1= consequence[$sm] ( 'and' va2= var c2= consequence[$sm] )* ( 'with' prob= likelihood )? observerClause[$sm, $e] '.' ;
    public final Event event(ScenarioModel sm) throws RecognitionException {
        Event e = null;

        Token eventName=null;
        AbstractExpression orc = null;

        Variable va = null;

        Consequence c1 = null;

        Variable va2 = null;

        Consequence c2 = null;

        Likelihood prob = null;


        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:181:43: ( 'event' eventName= STRING 'if' orc= orclause 'then' va= var c1= consequence[$sm] ( 'and' va2= var c2= consequence[$sm] )* ( 'with' prob= likelihood )? observerClause[$sm, $e] '.' )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:182:2: 'event' eventName= STRING 'if' orc= orclause 'then' va= var c1= consequence[$sm] ( 'and' va2= var c2= consequence[$sm] )* ( 'with' prob= likelihood )? observerClause[$sm, $e] '.'
            {
            match(input,35,FOLLOW_35_in_event868); 
            eventName=(Token)match(input,STRING,FOLLOW_STRING_in_event872); 
             e = new Event((eventName!=null?eventName.getText():null)); 
            match(input,29,FOLLOW_29_in_event878); 
            pushFollow(FOLLOW_orclause_in_event882);
            orc=orclause();

            state._fsp--;

             e.addPreconditions(orc); 
            match(input,36,FOLLOW_36_in_event888); 
            pushFollow(FOLLOW_var_in_event892);
            va=var();

            state._fsp--;

            pushFollow(FOLLOW_consequence_in_event896);
            c1=consequence(sm);

            state._fsp--;

            e.addConsequence(va, c1); 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:185:2: ( 'and' va2= var c2= consequence[$sm] )*
            loop29:
            do {
                int alt29=2;
                int LA29_0 = input.LA(1);

                if ( (LA29_0==37) ) {
                    alt29=1;
                }


                switch (alt29) {
            	case 1 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:185:3: 'and' va2= var c2= consequence[$sm]
            	    {
            	    match(input,37,FOLLOW_37_in_event903); 
            	    pushFollow(FOLLOW_var_in_event908);
            	    va2=var();

            	    state._fsp--;

            	    pushFollow(FOLLOW_consequence_in_event912);
            	    c2=consequence(sm);

            	    state._fsp--;

            	    e.addConsequence(va2, c2); 

            	    }
            	    break;

            	default :
            	    break loop29;
                }
            } while (true);

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:186:3: ( 'with' prob= likelihood )?
            int alt30=2;
            int LA30_0 = input.LA(1);

            if ( (LA30_0==26) ) {
                alt30=1;
            }
            switch (alt30) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:186:4: 'with' prob= likelihood
                    {
                    match(input,26,FOLLOW_26_in_event922); 
                    pushFollow(FOLLOW_likelihood_in_event926);
                    prob=likelihood();

                    state._fsp--;

                    e.setLikelihood(prob); 

                    }
                    break;

            }

            pushFollow(FOLLOW_observerClause_in_event934);
            observerClause(sm, e);

            state._fsp--;

            match(input,20,FOLLOW_20_in_event938); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return e;
    }
    // $ANTLR end "event"


    // $ANTLR start "orclause"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:190:1: orclause returns [AbstractExpression ae] : c1= andclause ( 'or' c2= andclause )* ;
    public final AbstractExpression orclause() throws RecognitionException {
        AbstractExpression ae = null;

        AbstractExpression c1 = null;

        AbstractExpression c2 = null;


        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:190:41: (c1= andclause ( 'or' c2= andclause )* )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:191:2: c1= andclause ( 'or' c2= andclause )*
            {
            pushFollow(FOLLOW_andclause_in_orclause953);
            c1=andclause();

            state._fsp--;

             ae = c1; 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:192:2: ( 'or' c2= andclause )*
            loop31:
            do {
                int alt31=2;
                int LA31_0 = input.LA(1);

                if ( (LA31_0==38) ) {
                    alt31=1;
                }


                switch (alt31) {
            	case 1 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:192:3: 'or' c2= andclause
            	    {
            	    match(input,38,FOLLOW_38_in_orclause960); 
            	    pushFollow(FOLLOW_andclause_in_orclause964);
            	    c2=andclause();

            	    state._fsp--;

            	      
            	    		AbstractExpression ab_exp = ae;
            	    		ae = new OrExpression(ab_exp, c2);
            	    	

            	    }
            	    break;

            	default :
            	    break loop31;
                }
            } while (true);


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ae;
    }
    // $ANTLR end "orclause"


    // $ANTLR start "andclause"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:197:1: andclause returns [AbstractExpression ae] : nc= notclause ( 'and' nc2= notclause )* ;
    public final AbstractExpression andclause() throws RecognitionException {
        AbstractExpression ae = null;

        AbstractExpression nc = null;

        AbstractExpression nc2 = null;


        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:198:2: (nc= notclause ( 'and' nc2= notclause )* )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:198:4: nc= notclause ( 'and' nc2= notclause )*
            {
            pushFollow(FOLLOW_notclause_in_andclause985);
            nc=notclause();

            state._fsp--;

             ae =nc; 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:199:2: ( 'and' nc2= notclause )*
            loop32:
            do {
                int alt32=2;
                int LA32_0 = input.LA(1);

                if ( (LA32_0==37) ) {
                    alt32=1;
                }


                switch (alt32) {
            	case 1 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:199:3: 'and' nc2= notclause
            	    {
            	    match(input,37,FOLLOW_37_in_andclause992); 
            	    pushFollow(FOLLOW_notclause_in_andclause996);
            	    nc2=notclause();

            	    state._fsp--;

            	     
            	    		AbstractExpression ab_exp = ae;
            	    		ae = new AndExpression(ab_exp, nc2); 

            	    }
            	    break;

            	default :
            	    break loop32;
                }
            } while (true);


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ae;
    }
    // $ANTLR end "andclause"


    // $ANTLR start "notclause"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:203:1: notclause returns [AbstractExpression ae] : ( ( 'not' nc= notclause ) | pc= parenclause );
    public final AbstractExpression notclause() throws RecognitionException {
        AbstractExpression ae = null;

        AbstractExpression nc = null;

        AbstractExpression pc = null;


        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:204:2: ( ( 'not' nc= notclause ) | pc= parenclause )
            int alt33=2;
            int LA33_0 = input.LA(1);

            if ( (LA33_0==39) ) {
                alt33=1;
            }
            else if ( (LA33_0==VARIABLE||LA33_0==40||(LA33_0>=42 && LA33_0<=43)) ) {
                alt33=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 33, 0, input);

                throw nvae;
            }
            switch (alt33) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:204:4: ( 'not' nc= notclause )
                    {
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:204:4: ( 'not' nc= notclause )
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:204:5: 'not' nc= notclause
                    {
                    match(input,39,FOLLOW_39_in_notclause1015); 
                    pushFollow(FOLLOW_notclause_in_notclause1019);
                    nc=notclause();

                    state._fsp--;

                     ae = new NotExpression(nc); 

                    }


                    }
                    break;
                case 2 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:205:4: pc= parenclause
                    {
                    pushFollow(FOLLOW_parenclause_in_notclause1031);
                    pc=parenclause();

                    state._fsp--;

                     ae =pc; 

                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ae;
    }
    // $ANTLR end "notclause"


    // $ANTLR start "parenclause"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:207:1: parenclause returns [AbstractExpression ae] : ( '(' c= orclause ')' | con= condition | 'True' | 'False' );
    public final AbstractExpression parenclause() throws RecognitionException {
        AbstractExpression ae = null;

        AbstractExpression c = null;

        ConditionExpression con = null;


        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:208:2: ( '(' c= orclause ')' | con= condition | 'True' | 'False' )
            int alt34=4;
            switch ( input.LA(1) ) {
            case 40:
                {
                alt34=1;
                }
                break;
            case VARIABLE:
                {
                alt34=2;
                }
                break;
            case 42:
                {
                alt34=3;
                }
                break;
            case 43:
                {
                alt34=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 34, 0, input);

                throw nvae;
            }

            switch (alt34) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:208:4: '(' c= orclause ')'
                    {
                    match(input,40,FOLLOW_40_in_parenclause1047); 
                    pushFollow(FOLLOW_orclause_in_parenclause1051);
                    c=orclause();

                    state._fsp--;

                     ae =c; 
                    match(input,41,FOLLOW_41_in_parenclause1055); 

                    }
                    break;
                case 2 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:209:4: con= condition
                    {
                    pushFollow(FOLLOW_condition_in_parenclause1063);
                    con=condition();

                    state._fsp--;

                     ae = con; 

                    }
                    break;
                case 3 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:210:4: 'True'
                    {
                    match(input,42,FOLLOW_42_in_parenclause1071); 
                     ae = new TrueExpression(); 

                    }
                    break;
                case 4 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:211:4: 'False'
                    {
                    match(input,43,FOLLOW_43_in_parenclause1078); 
                     ae = new FalseExpression(); 

                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ae;
    }
    // $ANTLR end "parenclause"


    // $ANTLR start "condition"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:213:1: condition returns [ConditionExpression ae] : cv= conditionalvariable ( STRING | '>' | '<' | '=' ) '[' (v= value ( ',' v2= value )* )? ']' ;
    public final ConditionExpression condition() throws RecognitionException {
        ConditionExpression ae = null;

        Token STRING1=null;
        ConditionableVariable cv = null;

        Value v = null;

        Value v2 = null;


        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:214:2: (cv= conditionalvariable ( STRING | '>' | '<' | '=' ) '[' (v= value ( ',' v2= value )* )? ']' )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:214:4: cv= conditionalvariable ( STRING | '>' | '<' | '=' ) '[' (v= value ( ',' v2= value )* )? ']'
            {
            pushFollow(FOLLOW_conditionalvariable_in_condition1096);
            cv=conditionalvariable();

            state._fsp--;

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:215:3: ( STRING | '>' | '<' | '=' )
            int alt35=4;
            switch ( input.LA(1) ) {
            case STRING:
                {
                alt35=1;
                }
                break;
            case 44:
                {
                alt35=2;
                }
                break;
            case 45:
                {
                alt35=3;
                }
                break;
            case 46:
                {
                alt35=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 35, 0, input);

                throw nvae;
            }

            switch (alt35) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:215:4: STRING
                    {
                    STRING1=(Token)match(input,STRING,FOLLOW_STRING_in_condition1102); 
                     ae = new ConditionExpression(cv, (STRING1!=null?STRING1.getText():null));

                    }
                    break;
                case 2 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:216:5: '>'
                    {
                    match(input,44,FOLLOW_44_in_condition1110); 
                     ae = new ConditionExpression(cv, ">");

                    }
                    break;
                case 3 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:217:5: '<'
                    {
                    match(input,45,FOLLOW_45_in_condition1119); 
                     ae = new ConditionExpression(cv, "<");

                    }
                    break;
                case 4 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:218:5: '='
                    {
                    match(input,46,FOLLOW_46_in_condition1129); 
                     ae = new ConditionExpression(cv, "=");

                    }
                    break;

            }

            match(input,13,FOLLOW_13_in_condition1137); 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:219:6: (v= value ( ',' v2= value )* )?
            int alt37=2;
            int LA37_0 = input.LA(1);

            if ( ((LA37_0>=STRING && LA37_0<=INTEGER)) ) {
                alt37=1;
            }
            switch (alt37) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:219:7: v= value ( ',' v2= value )*
                    {
                    pushFollow(FOLLOW_value_in_condition1142);
                    v=value();

                    state._fsp--;

                     ae.addArgument(v); 
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:219:43: ( ',' v2= value )*
                    loop36:
                    do {
                        int alt36=2;
                        int LA36_0 = input.LA(1);

                        if ( (LA36_0==14) ) {
                            alt36=1;
                        }


                        switch (alt36) {
                    	case 1 :
                    	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:219:44: ',' v2= value
                    	    {
                    	    match(input,14,FOLLOW_14_in_condition1148); 
                    	    pushFollow(FOLLOW_value_in_condition1153);
                    	    v2=value();

                    	    state._fsp--;

                    	     ae.addArgument(v2); 

                    	    }
                    	    break;

                    	default :
                    	    break loop36;
                        }
                    } while (true);


                    }
                    break;

            }

            match(input,15,FOLLOW_15_in_condition1162); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ae;
    }
    // $ANTLR end "condition"


    // $ANTLR start "conditionalvariable"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:222:1: conditionalvariable returns [ConditionableVariable cv] : VARIABLE ;
    public final ConditionableVariable conditionalvariable() throws RecognitionException {
        ConditionableVariable cv = null;

        Token VARIABLE2=null;

        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:222:56: ( VARIABLE )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:223:2: VARIABLE
            {
            VARIABLE2=(Token)match(input,VARIABLE,FOLLOW_VARIABLE_in_conditionalvariable1176); 
             cv = new ConditionableVariable((VARIABLE2!=null?VARIABLE2.getText():null)); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return cv;
    }
    // $ANTLR end "conditionalvariable"


    // $ANTLR start "value"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:225:1: value returns [Value v] : (va= var | con= constant );
    public final Value value() throws RecognitionException {
        Value v = null;

        Variable va = null;

        Constant con = null;


        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:225:25: (va= var | con= constant )
            int alt38=2;
            int LA38_0 = input.LA(1);

            if ( (LA38_0==VARIABLE) ) {
                alt38=1;
            }
            else if ( (LA38_0==STRING||LA38_0==INTEGER) ) {
                alt38=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 38, 0, input);

                throw nvae;
            }
            switch (alt38) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:225:27: va= var
                    {
                    pushFollow(FOLLOW_var_in_value1192);
                    va=var();

                    state._fsp--;

                     v = va; 

                    }
                    break;
                case 2 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:225:52: con= constant
                    {
                    pushFollow(FOLLOW_constant_in_value1200);
                    con=constant();

                    state._fsp--;

                     v = con; 

                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return v;
    }
    // $ANTLR end "value"


    // $ANTLR start "constant"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:227:1: constant returns [Constant c] : ( STRING | is= integerstring );
    public final Constant constant() throws RecognitionException {
        Constant c = null;

        Token STRING3=null;
        String is = null;


        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:227:31: ( STRING | is= integerstring )
            int alt39=2;
            int LA39_0 = input.LA(1);

            if ( (LA39_0==STRING) ) {
                alt39=1;
            }
            else if ( (LA39_0==INTEGER) ) {
                alt39=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 39, 0, input);

                throw nvae;
            }
            switch (alt39) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:227:33: STRING
                    {
                    STRING3=(Token)match(input,STRING,FOLLOW_STRING_in_constant1215); 
                     c = new Constant((STRING3!=null?STRING3.getText():null)); 

                    }
                    break;
                case 2 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:228:4: is= integerstring
                    {
                    pushFollow(FOLLOW_integerstring_in_constant1224);
                    is=integerstring();

                    state._fsp--;

                     c = new Constant(is); 

                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return c;
    }
    // $ANTLR end "constant"


    // $ANTLR start "var"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:231:1: var returns [Variable v] : VARIABLE ;
    public final Variable var() throws RecognitionException {
        Variable v = null;

        Token VARIABLE4=null;

        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:231:25: ( VARIABLE )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:231:27: VARIABLE
            {
            VARIABLE4=(Token)match(input,VARIABLE,FOLLOW_VARIABLE_in_var1239); 
             v = getOrCreateVariable((VARIABLE4!=null?VARIABLE4.getText():null)); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return v;
    }
    // $ANTLR end "var"


    // $ANTLR start "consequence"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:233:1: consequence[ScenarioModel sm] returns [Consequence c] : ( ( 'becomes' result= structuredcloud ( 'from' from= structuredcloud )? ) | 'stops' 'being' result2= structuredcloud | 'shifts' cme= cloudMathExpr ( ',' cme2= cloudMathExpr )* ) ( 'within' dur= duration )? ;
    public final Consequence consequence(ScenarioModel sm) throws RecognitionException {
        Consequence c = null;

        StructuredTagCloud result = null;

        StructuredTagCloud from = null;

        StructuredTagCloud result2 = null;

        CloudMathExpression cme = null;

        CloudMathExpression cme2 = null;

        Duration dur = null;


        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:234:2: ( ( ( 'becomes' result= structuredcloud ( 'from' from= structuredcloud )? ) | 'stops' 'being' result2= structuredcloud | 'shifts' cme= cloudMathExpr ( ',' cme2= cloudMathExpr )* ) ( 'within' dur= duration )? )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:235:2: ( ( 'becomes' result= structuredcloud ( 'from' from= structuredcloud )? ) | 'stops' 'being' result2= structuredcloud | 'shifts' cme= cloudMathExpr ( ',' cme2= cloudMathExpr )* ) ( 'within' dur= duration )?
            {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:235:2: ( ( 'becomes' result= structuredcloud ( 'from' from= structuredcloud )? ) | 'stops' 'being' result2= structuredcloud | 'shifts' cme= cloudMathExpr ( ',' cme2= cloudMathExpr )* )
            int alt42=3;
            switch ( input.LA(1) ) {
            case 47:
                {
                alt42=1;
                }
                break;
            case 49:
                {
                alt42=2;
                }
                break;
            case 51:
                {
                alt42=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 42, 0, input);

                throw nvae;
            }

            switch (alt42) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:235:3: ( 'becomes' result= structuredcloud ( 'from' from= structuredcloud )? )
                    {
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:235:3: ( 'becomes' result= structuredcloud ( 'from' from= structuredcloud )? )
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:235:4: 'becomes' result= structuredcloud ( 'from' from= structuredcloud )?
                    {
                    match(input,47,FOLLOW_47_in_consequence1261); 
                     c = new Consequence(); 
                    pushFollow(FOLLOW_structuredcloud_in_consequence1268);
                    result=structuredcloud();

                    state._fsp--;

                     c.addBecoming(result); 
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:236:3: ( 'from' from= structuredcloud )?
                    int alt40=2;
                    int LA40_0 = input.LA(1);

                    if ( (LA40_0==48) ) {
                        alt40=1;
                    }
                    switch (alt40) {
                        case 1 :
                            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:236:4: 'from' from= structuredcloud
                            {
                            match(input,48,FOLLOW_48_in_consequence1275); 
                            pushFollow(FOLLOW_structuredcloud_in_consequence1279);
                            from=structuredcloud();

                            state._fsp--;

                             c.addStopBeing(from); 

                            }
                            break;

                    }


                    }


                    }
                    break;
                case 2 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:238:4: 'stops' 'being' result2= structuredcloud
                    {
                    match(input,49,FOLLOW_49_in_consequence1292); 
                    match(input,50,FOLLOW_50_in_consequence1294); 
                     c = new Consequence(); 
                    pushFollow(FOLLOW_structuredcloud_in_consequence1300);
                    result2=structuredcloud();

                    state._fsp--;

                     c.addStopBeing(result2); 

                    }
                    break;
                case 3 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:239:4: 'shifts' cme= cloudMathExpr ( ',' cme2= cloudMathExpr )*
                    {
                    match(input,51,FOLLOW_51_in_consequence1307); 
                     c = new Consequence(); 
                    pushFollow(FOLLOW_cloudMathExpr_in_consequence1314);
                    cme=cloudMathExpr();

                    state._fsp--;

                    c.addShift(cme); 
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:240:3: ( ',' cme2= cloudMathExpr )*
                    loop41:
                    do {
                        int alt41=2;
                        int LA41_0 = input.LA(1);

                        if ( (LA41_0==14) ) {
                            alt41=1;
                        }


                        switch (alt41) {
                    	case 1 :
                    	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:240:4: ',' cme2= cloudMathExpr
                    	    {
                    	    match(input,14,FOLLOW_14_in_consequence1322); 
                    	    pushFollow(FOLLOW_cloudMathExpr_in_consequence1326);
                    	    cme2=cloudMathExpr();

                    	    state._fsp--;

                    	    c.addShift(cme2); 

                    	    }
                    	    break;

                    	default :
                    	    break loop41;
                        }
                    } while (true);


                    }
                    break;

            }

            c.setDuration(sm.getDefaultDuration()); 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:242:2: ( 'within' dur= duration )?
            int alt43=2;
            int LA43_0 = input.LA(1);

            if ( (LA43_0==52) ) {
                alt43=1;
            }
            switch (alt43) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:242:3: 'within' dur= duration
                    {
                    match(input,52,FOLLOW_52_in_consequence1340); 
                    pushFollow(FOLLOW_duration_in_consequence1344);
                    dur=duration();

                    state._fsp--;

                    c.setDuration(dur); 

                    }
                    break;

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return c;
    }
    // $ANTLR end "consequence"


    // $ANTLR start "cloudMathExpr"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:244:1: cloudMathExpr returns [CloudMathExpression cme] : tag= STRING '=' argtag= STRING ( '+' | '-' | '*' ) w= weight ;
    public final CloudMathExpression cloudMathExpr() throws RecognitionException {
        CloudMathExpression cme = null;

        Token tag=null;
        Token argtag=null;
        double w = 0.0;


        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:244:49: (tag= STRING '=' argtag= STRING ( '+' | '-' | '*' ) w= weight )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:245:2: tag= STRING '=' argtag= STRING ( '+' | '-' | '*' ) w= weight
            {
            tag=(Token)match(input,STRING,FOLLOW_STRING_in_cloudMathExpr1365); 
            match(input,46,FOLLOW_46_in_cloudMathExpr1369); 
            argtag=(Token)match(input,STRING,FOLLOW_STRING_in_cloudMathExpr1375); 
            cme = new CloudMathExpression((tag!=null?tag.getText():null), (argtag!=null?argtag.getText():null));  
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:248:3: ( '+' | '-' | '*' )
            int alt44=3;
            switch ( input.LA(1) ) {
            case 53:
                {
                alt44=1;
                }
                break;
            case 54:
                {
                alt44=2;
                }
                break;
            case 55:
                {
                alt44=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 44, 0, input);

                throw nvae;
            }

            switch (alt44) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:248:4: '+'
                    {
                    match(input,53,FOLLOW_53_in_cloudMathExpr1382); 
                      cme.setMathOperator('+'); 

                    }
                    break;
                case 2 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:249:5: '-'
                    {
                    match(input,54,FOLLOW_54_in_cloudMathExpr1391); 
                     cme.setMathOperator('-'); 

                    }
                    break;
                case 3 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:250:4: '*'
                    {
                    match(input,55,FOLLOW_55_in_cloudMathExpr1400); 
                     cme.setMathOperator('*'); 

                    }
                    break;

            }

            pushFollow(FOLLOW_weight_in_cloudMathExpr1413);
            w=weight();

            state._fsp--;

             cme.setValueArg(w);   

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return cme;
    }
    // $ANTLR end "cloudMathExpr"


    // $ANTLR start "duration"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:253:1: duration returns [Duration d] : ( (w= integerstring cu= calendarUnits ( 'varying' vd= duration )? ) | cu2= calendarUnits );
    public final Duration duration() throws RecognitionException {
        Duration d = null;

        String w = null;

        CalendarUnit cu = null;

        Duration vd = null;

        CalendarUnit cu2 = null;


        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:253:30: ( (w= integerstring cu= calendarUnits ( 'varying' vd= duration )? ) | cu2= calendarUnits )
            int alt46=2;
            int LA46_0 = input.LA(1);

            if ( (LA46_0==INTEGER) ) {
                alt46=1;
            }
            else if ( ((LA46_0>=57 && LA46_0<=66)) ) {
                alt46=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 46, 0, input);

                throw nvae;
            }
            switch (alt46) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:254:2: (w= integerstring cu= calendarUnits ( 'varying' vd= duration )? )
                    {
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:254:2: (w= integerstring cu= calendarUnits ( 'varying' vd= duration )? )
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:254:3: w= integerstring cu= calendarUnits ( 'varying' vd= duration )?
                    {
                    pushFollow(FOLLOW_integerstring_in_duration1431);
                    w=integerstring();

                    state._fsp--;

                    pushFollow(FOLLOW_calendarUnits_in_duration1435);
                    cu=calendarUnits();

                    state._fsp--;

                    d = new SpecificDuration(Integer.parseInt(w), cu); 
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:254:99: ( 'varying' vd= duration )?
                    int alt45=2;
                    int LA45_0 = input.LA(1);

                    if ( (LA45_0==56) ) {
                        alt45=1;
                    }
                    switch (alt45) {
                        case 1 :
                            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:254:100: 'varying' vd= duration
                            {
                            match(input,56,FOLLOW_56_in_duration1440); 
                            pushFollow(FOLLOW_duration_in_duration1444);
                            vd=duration();

                            state._fsp--;


                            }
                            break;

                    }


                    }


                    }
                    break;
                case 2 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:255:4: cu2= calendarUnits
                    {
                    pushFollow(FOLLOW_calendarUnits_in_duration1455);
                    cu2=calendarUnits();

                    state._fsp--;

                    d = new ApproximateDuration(cu2); 

                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return d;
    }
    // $ANTLR end "duration"


    // $ANTLR start "calendarUnits"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:257:1: calendarUnits returns [CalendarUnit cu] : ( 'nanoseconds' | 'milliseconds' | 'seconds' | 'minutes' | 'hours' | 'days' | 'years' | 'decades' | 'centuries' | 'millenia' ) ;
    public final CalendarUnit calendarUnits() throws RecognitionException {
        CalendarUnit cu = null;

        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:257:41: ( ( 'nanoseconds' | 'milliseconds' | 'seconds' | 'minutes' | 'hours' | 'days' | 'years' | 'decades' | 'centuries' | 'millenia' ) )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:258:2: ( 'nanoseconds' | 'milliseconds' | 'seconds' | 'minutes' | 'hours' | 'days' | 'years' | 'decades' | 'centuries' | 'millenia' )
            {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:258:2: ( 'nanoseconds' | 'milliseconds' | 'seconds' | 'minutes' | 'hours' | 'days' | 'years' | 'decades' | 'centuries' | 'millenia' )
            int alt47=10;
            switch ( input.LA(1) ) {
            case 57:
                {
                alt47=1;
                }
                break;
            case 58:
                {
                alt47=2;
                }
                break;
            case 59:
                {
                alt47=3;
                }
                break;
            case 60:
                {
                alt47=4;
                }
                break;
            case 61:
                {
                alt47=5;
                }
                break;
            case 62:
                {
                alt47=6;
                }
                break;
            case 63:
                {
                alt47=7;
                }
                break;
            case 64:
                {
                alt47=8;
                }
                break;
            case 65:
                {
                alt47=9;
                }
                break;
            case 66:
                {
                alt47=10;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 47, 0, input);

                throw nvae;
            }

            switch (alt47) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:258:3: 'nanoseconds'
                    {
                    match(input,57,FOLLOW_57_in_calendarUnits1472); 
                     cu =CalendarUnit.NANOSECONDS; 

                    }
                    break;
                case 2 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:258:52: 'milliseconds'
                    {
                    match(input,58,FOLLOW_58_in_calendarUnits1477); 
                     cu =CalendarUnit.MILLISECONDS; 

                    }
                    break;
                case 3 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:259:3: 'seconds'
                    {
                    match(input,59,FOLLOW_59_in_calendarUnits1483); 
                     cu =CalendarUnit.SECONDS; 

                    }
                    break;
                case 4 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:259:43: 'minutes'
                    {
                    match(input,60,FOLLOW_60_in_calendarUnits1487); 
                     cu =CalendarUnit.MINUTES; 

                    }
                    break;
                case 5 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:260:3: 'hours'
                    {
                    match(input,61,FOLLOW_61_in_calendarUnits1493); 
                     cu =CalendarUnit.HOURS; 

                    }
                    break;
                case 6 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:260:40: 'days'
                    {
                    match(input,62,FOLLOW_62_in_calendarUnits1498); 
                     cu =CalendarUnit.DAYS; 

                    }
                    break;
                case 7 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:260:75: 'years'
                    {
                    match(input,63,FOLLOW_63_in_calendarUnits1503); 
                     cu =CalendarUnit.YEARS; 

                    }
                    break;
                case 8 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:261:3: 'decades'
                    {
                    match(input,64,FOLLOW_64_in_calendarUnits1509); 
                     cu =CalendarUnit.DECADES; 

                    }
                    break;
                case 9 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:261:44: 'centuries'
                    {
                    match(input,65,FOLLOW_65_in_calendarUnits1514); 
                     cu =CalendarUnit.CENTURIES; 

                    }
                    break;
                case 10 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:262:3: 'millenia'
                    {
                    match(input,66,FOLLOW_66_in_calendarUnits1521); 
                     cu =CalendarUnit.MILLENIA; 

                    }
                    break;

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return cu;
    }
    // $ANTLR end "calendarUnits"


    // $ANTLR start "deference"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:264:1: deference[ScenarioModel sm] returns [Deference d] : 'defer' 'to' knowledgeHolder= STRING 'on' phenomena= STRING 'according' 'to' stakeholderName= STRING ( 'with' prob= likelihood )? '.' ;
    public final Deference deference(ScenarioModel sm) throws RecognitionException {
        Deference d = null;

        Token knowledgeHolder=null;
        Token phenomena=null;
        Token stakeholderName=null;
        Likelihood prob = null;


        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:264:52: ( 'defer' 'to' knowledgeHolder= STRING 'on' phenomena= STRING 'according' 'to' stakeholderName= STRING ( 'with' prob= likelihood )? '.' )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:264:54: 'defer' 'to' knowledgeHolder= STRING 'on' phenomena= STRING 'according' 'to' stakeholderName= STRING ( 'with' prob= likelihood )? '.'
            {
            match(input,67,FOLLOW_67_in_deference1538); 
            match(input,25,FOLLOW_25_in_deference1540); 
            knowledgeHolder=(Token)match(input,STRING,FOLLOW_STRING_in_deference1544); 
            match(input,68,FOLLOW_68_in_deference1548); 
            phenomena=(Token)match(input,STRING,FOLLOW_STRING_in_deference1552); 
            match(input,24,FOLLOW_24_in_deference1554); 
            match(input,25,FOLLOW_25_in_deference1556); 
            stakeholderName=(Token)match(input,STRING,FOLLOW_STRING_in_deference1560); 
             d = new Deference((phenomena!=null?phenomena.getText():null), sm.getStakeholder((knowledgeHolder!=null?knowledgeHolder.getText():null)),sm.getStakeholder((stakeholderName!=null?stakeholderName.getText():null))); 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:267:2: ( 'with' prob= likelihood )?
            int alt48=2;
            int LA48_0 = input.LA(1);

            if ( (LA48_0==26) ) {
                alt48=1;
            }
            switch (alt48) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:267:3: 'with' prob= likelihood
                    {
                    match(input,26,FOLLOW_26_in_deference1568); 
                    pushFollow(FOLLOW_likelihood_in_deference1572);
                    prob=likelihood();

                    state._fsp--;

                     d.setLikelihood(prob); 

                    }
                    break;

            }

            match(input,20,FOLLOW_20_in_deference1578); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return d;
    }
    // $ANTLR end "deference"


    // $ANTLR start "dependence"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:269:1: dependence[ScenarioModel sm] returns [Dependence d] : 'depending' name= STRING 'on' (cVaryingE= jointDependenceTerm[$sm] | varyingEvent= STRING ) ( 'mutually' )? ( 'exclusive' | 'independent' | lhood= likelihood ) (cDependentE= jointDependenceTerm[$sm] | dependentEvent= STRING ) observerClause[$sm, $d] '.' ;
    public final Dependence dependence(ScenarioModel sm) throws RecognitionException {
        Dependence d = null;

        Token name=null;
        Token varyingEvent=null;
        Token dependentEvent=null;
        HashSet<DependentTerm> cVaryingE = null;

        Likelihood lhood = null;

        HashSet<DependentTerm> cDependentE = null;


        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:270:2: ( 'depending' name= STRING 'on' (cVaryingE= jointDependenceTerm[$sm] | varyingEvent= STRING ) ( 'mutually' )? ( 'exclusive' | 'independent' | lhood= likelihood ) (cDependentE= jointDependenceTerm[$sm] | dependentEvent= STRING ) observerClause[$sm, $d] '.' )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:270:4: 'depending' name= STRING 'on' (cVaryingE= jointDependenceTerm[$sm] | varyingEvent= STRING ) ( 'mutually' )? ( 'exclusive' | 'independent' | lhood= likelihood ) (cDependentE= jointDependenceTerm[$sm] | dependentEvent= STRING ) observerClause[$sm, $d] '.'
            {
            match(input,69,FOLLOW_69_in_dependence1597); 
            name=(Token)match(input,STRING,FOLLOW_STRING_in_dependence1601); 
            d = new Dependence((name!=null?name.getText():null));
            match(input,68,FOLLOW_68_in_dependence1606); 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:271:2: (cVaryingE= jointDependenceTerm[$sm] | varyingEvent= STRING )
            int alt49=2;
            int LA49_0 = input.LA(1);

            if ( (LA49_0==73) ) {
                alt49=1;
            }
            else if ( (LA49_0==STRING) ) {
                alt49=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 49, 0, input);

                throw nvae;
            }
            switch (alt49) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:271:3: cVaryingE= jointDependenceTerm[$sm]
                    {
                    pushFollow(FOLLOW_jointDependenceTerm_in_dependence1613);
                    cVaryingE=jointDependenceTerm(sm);

                    state._fsp--;

                     d.setVarying(cVaryingE); 

                    }
                    break;
                case 2 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:272:5: varyingEvent= STRING
                    {
                    varyingEvent=(Token)match(input,STRING,FOLLOW_STRING_in_dependence1626); 
                     d.setVarying(sm.getDependentTerm((varyingEvent!=null?varyingEvent.getText():null))); 

                    }
                    break;

            }

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:273:2: ( 'mutually' )?
            int alt50=2;
            int LA50_0 = input.LA(1);

            if ( (LA50_0==70) ) {
                alt50=1;
            }
            switch (alt50) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:273:3: 'mutually'
                    {
                    match(input,70,FOLLOW_70_in_dependence1636); 
                     d.setMutually(true); 

                    }
                    break;

            }

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:274:2: ( 'exclusive' | 'independent' | lhood= likelihood )
            int alt51=3;
            switch ( input.LA(1) ) {
            case 71:
                {
                alt51=1;
                }
                break;
            case 72:
                {
                alt51=2;
                }
                break;
            case 77:
            case 80:
            case 81:
            case 82:
            case 86:
            case 87:
            case 88:
            case 89:
            case 90:
            case 91:
            case 92:
            case 93:
            case 94:
            case 95:
            case 96:
            case 97:
                {
                alt51=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 51, 0, input);

                throw nvae;
            }

            switch (alt51) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:274:3: 'exclusive'
                    {
                    match(input,71,FOLLOW_71_in_dependence1644); 
                     d.setLikelihood(new FuzzyPointLikelihood(0.0,0.0)); 

                    }
                    break;
                case 2 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:275:5: 'independent'
                    {
                    match(input,72,FOLLOW_72_in_dependence1653); 
                     d.setIndependent(true); 

                    }
                    break;
                case 3 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:276:5: lhood= likelihood
                    {
                    pushFollow(FOLLOW_likelihood_in_dependence1664);
                    lhood=likelihood();

                    state._fsp--;

                     d.setLikelihood(lhood); 

                    }
                    break;

            }

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:277:2: (cDependentE= jointDependenceTerm[$sm] | dependentEvent= STRING )
            int alt52=2;
            int LA52_0 = input.LA(1);

            if ( (LA52_0==73) ) {
                alt52=1;
            }
            else if ( (LA52_0==STRING) ) {
                alt52=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 52, 0, input);

                throw nvae;
            }
            switch (alt52) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:277:3: cDependentE= jointDependenceTerm[$sm]
                    {
                    pushFollow(FOLLOW_jointDependenceTerm_in_dependence1674);
                    cDependentE=jointDependenceTerm(sm);

                    state._fsp--;

                    d.setDependent(cDependentE); 

                    }
                    break;
                case 2 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:278:4: dependentEvent= STRING
                    {
                    dependentEvent=(Token)match(input,STRING,FOLLOW_STRING_in_dependence1686); 
                    d.setDependent(sm.getDependentTerm((dependentEvent!=null?dependentEvent.getText():null))); 

                    }
                    break;

            }

            pushFollow(FOLLOW_observerClause_in_dependence1693);
            observerClause(sm, d);

            state._fsp--;

            match(input,20,FOLLOW_20_in_dependence1698); 
            sm.addDependence(d); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return d;
    }
    // $ANTLR end "dependence"


    // $ANTLR start "jointDependenceTerm"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:284:1: jointDependenceTerm[ScenarioModel sm] returns [HashSet<DependentTerm> ce] : 'joint' '[' ev= STRING ( ',' event2= STRING )* ']' ;
    public final HashSet<DependentTerm> jointDependenceTerm(ScenarioModel sm) throws RecognitionException {
        HashSet<DependentTerm> ce = null;

        Token ev=null;
        Token event2=null;

        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:285:2: ( 'joint' '[' ev= STRING ( ',' event2= STRING )* ']' )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:285:4: 'joint' '[' ev= STRING ( ',' event2= STRING )* ']'
            {
            match(input,73,FOLLOW_73_in_jointDependenceTerm1718); 
            match(input,13,FOLLOW_13_in_jointDependenceTerm1720); 
            ev=(Token)match(input,STRING,FOLLOW_STRING_in_jointDependenceTerm1724); 
             ce = new HashSet<DependentTerm>(); ce.add(sm.getDependentTerm((ev!=null?ev.getText():null))); 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:286:2: ( ',' event2= STRING )*
            loop53:
            do {
                int alt53=2;
                int LA53_0 = input.LA(1);

                if ( (LA53_0==14) ) {
                    alt53=1;
                }


                switch (alt53) {
            	case 1 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:286:3: ',' event2= STRING
            	    {
            	    match(input,14,FOLLOW_14_in_jointDependenceTerm1731); 
            	    event2=(Token)match(input,STRING,FOLLOW_STRING_in_jointDependenceTerm1735); 
            	     ce.add(sm.getDependentTerm((event2!=null?event2.getText():null))); 

            	    }
            	    break;

            	default :
            	    break loop53;
                }
            } while (true);

            match(input,15,FOLLOW_15_in_jointDependenceTerm1742); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ce;
    }
    // $ANTLR end "jointDependenceTerm"


    // $ANTLR start "anticipate"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:288:1: anticipate[ScenarioModel sm] returns [Anticipation ant] : 'anticipate' name= STRING act= anticipatedEvent[$sm] ( 'and' act2= anticipatedEvent[$sm] )* ( 'with' prob= likelihood )? ( 'when' c= consequence[$sm] )? observerClause[$sm, $ant] '.' ;
    public final Anticipation anticipate(ScenarioModel sm) throws RecognitionException {
        Anticipation ant = null;

        Token name=null;
        AnticipatedActions act = null;

        AnticipatedActions act2 = null;

        Likelihood prob = null;

        Consequence c = null;


        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:288:57: ( 'anticipate' name= STRING act= anticipatedEvent[$sm] ( 'and' act2= anticipatedEvent[$sm] )* ( 'with' prob= likelihood )? ( 'when' c= consequence[$sm] )? observerClause[$sm, $ant] '.' )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:289:2: 'anticipate' name= STRING act= anticipatedEvent[$sm] ( 'and' act2= anticipatedEvent[$sm] )* ( 'with' prob= likelihood )? ( 'when' c= consequence[$sm] )? observerClause[$sm, $ant] '.'
            {
            match(input,74,FOLLOW_74_in_anticipate1758); 
            name=(Token)match(input,STRING,FOLLOW_STRING_in_anticipate1762); 
            ant = new Anticipation((name!=null?name.getText():null)); 
            pushFollow(FOLLOW_anticipatedEvent_in_anticipate1771);
            act=anticipatedEvent(sm);

            state._fsp--;

             ant.addEvent(act); 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:291:3: ( 'and' act2= anticipatedEvent[$sm] )*
            loop54:
            do {
                int alt54=2;
                int LA54_0 = input.LA(1);

                if ( (LA54_0==37) ) {
                    alt54=1;
                }


                switch (alt54) {
            	case 1 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:291:4: 'and' act2= anticipatedEvent[$sm]
            	    {
            	    match(input,37,FOLLOW_37_in_anticipate1779); 
            	    pushFollow(FOLLOW_anticipatedEvent_in_anticipate1783);
            	    act2=anticipatedEvent(sm);

            	    state._fsp--;

            	     ant.addEvent(act2); 

            	    }
            	    break;

            	default :
            	    break loop54;
                }
            } while (true);

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:292:4: ( 'with' prob= likelihood )?
            int alt55=2;
            int LA55_0 = input.LA(1);

            if ( (LA55_0==26) ) {
                alt55=1;
            }
            switch (alt55) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:292:5: 'with' prob= likelihood
                    {
                    match(input,26,FOLLOW_26_in_anticipate1795); 
                    pushFollow(FOLLOW_likelihood_in_anticipate1799);
                    prob=likelihood();

                    state._fsp--;

                    ant.setLikelihood(prob); 

                    }
                    break;

            }

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:293:4: ( 'when' c= consequence[$sm] )?
            int alt56=2;
            int LA56_0 = input.LA(1);

            if ( (LA56_0==30) ) {
                alt56=1;
            }
            switch (alt56) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:293:5: 'when' c= consequence[$sm]
                    {
                    match(input,30,FOLLOW_30_in_anticipate1809); 
                    pushFollow(FOLLOW_consequence_in_anticipate1813);
                    c=consequence(sm);

                    state._fsp--;

                     ant.setCausingConsequence(c); 

                    }
                    break;

            }

            pushFollow(FOLLOW_observerClause_in_anticipate1823);
            observerClause(sm, ant);

            state._fsp--;

            match(input,20,FOLLOW_20_in_anticipate1827); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ant;
    }
    // $ANTLR end "anticipate"


    // $ANTLR start "observerClause"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:297:1: observerClause[ScenarioModel sm, Observable ob] : 'according' 'to' stakeholderName= STRING ( ',' stakeholderName2= STRING )* ;
    public final void observerClause(ScenarioModel sm, Observable ob) throws RecognitionException {
        Token stakeholderName=null;
        Token stakeholderName2=null;

        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:298:2: ( 'according' 'to' stakeholderName= STRING ( ',' stakeholderName2= STRING )* )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:298:4: 'according' 'to' stakeholderName= STRING ( ',' stakeholderName2= STRING )*
            {
            match(input,24,FOLLOW_24_in_observerClause1839); 
            match(input,25,FOLLOW_25_in_observerClause1841); 
            stakeholderName=(Token)match(input,STRING,FOLLOW_STRING_in_observerClause1845); 
             ob.addStakeholder(sm.getStakeholder((stakeholderName!=null?stakeholderName.getText():null)));  
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:300:2: ( ',' stakeholderName2= STRING )*
            loop57:
            do {
                int alt57=2;
                int LA57_0 = input.LA(1);

                if ( (LA57_0==14) ) {
                    alt57=1;
                }


                switch (alt57) {
            	case 1 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:300:3: ',' stakeholderName2= STRING
            	    {
            	    match(input,14,FOLLOW_14_in_observerClause1854); 
            	    stakeholderName2=(Token)match(input,STRING,FOLLOW_STRING_in_observerClause1858); 
            	     ob.addStakeholder(sm.getStakeholder((stakeholderName2!=null?stakeholderName2.getText():null))); 

            	    }
            	    break;

            	default :
            	    break loop57;
                }
            } while (true);


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "observerClause"


    // $ANTLR start "anticipatedEvent"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:303:1: anticipatedEvent[ScenarioModel sm] returns [AnticipatedActions a] : ( 'event' eventName= STRING 'happens' | 'stakeholder' stakeholderName= STRING 'will' actionName= STRING );
    public final AnticipatedActions anticipatedEvent(ScenarioModel sm) throws RecognitionException {
        AnticipatedActions a = null;

        Token eventName=null;
        Token stakeholderName=null;
        Token actionName=null;

        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:303:67: ( 'event' eventName= STRING 'happens' | 'stakeholder' stakeholderName= STRING 'will' actionName= STRING )
            int alt58=2;
            int LA58_0 = input.LA(1);

            if ( (LA58_0==35) ) {
                alt58=1;
            }
            else if ( (LA58_0==31) ) {
                alt58=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 58, 0, input);

                throw nvae;
            }
            switch (alt58) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:304:2: 'event' eventName= STRING 'happens'
                    {
                    match(input,35,FOLLOW_35_in_anticipatedEvent1879); 
                    eventName=(Token)match(input,STRING,FOLLOW_STRING_in_anticipatedEvent1883); 
                     a =new AnticipatedActions(sm.getAction((eventName!=null?eventName.getText():null))); 
                    match(input,75,FOLLOW_75_in_anticipatedEvent1888); 

                    }
                    break;
                case 2 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:305:3: 'stakeholder' stakeholderName= STRING 'will' actionName= STRING
                    {
                    match(input,31,FOLLOW_31_in_anticipatedEvent1892); 
                    stakeholderName=(Token)match(input,STRING,FOLLOW_STRING_in_anticipatedEvent1896); 
                    match(input,76,FOLLOW_76_in_anticipatedEvent1898); 
                    actionName=(Token)match(input,STRING,FOLLOW_STRING_in_anticipatedEvent1902); 
                     a = new AnticipatedActions(sm.getAction((actionName!=null?actionName.getText():null)), sm.getStakeholder((stakeholderName!=null?stakeholderName.getText():null)));  

                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return a;
    }
    // $ANTLR end "anticipatedEvent"


    // $ANTLR start "likelihood"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:310:1: likelihood returns [Likelihood l] : (qual= qualProb | quant= quantProb | 'unknown' );
    public final Likelihood likelihood() throws RecognitionException {
        Likelihood l = null;

        QualitativeLikelihood qual = null;

        QuantitativeLikelihood quant = null;


        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:310:35: (qual= qualProb | quant= quantProb | 'unknown' )
            int alt59=3;
            switch ( input.LA(1) ) {
            case 80:
            case 81:
            case 82:
            case 86:
            case 87:
            case 88:
            case 89:
            case 90:
            case 91:
            case 92:
            case 93:
                {
                alt59=1;
                }
                break;
            case 94:
            case 95:
            case 96:
            case 97:
                {
                alt59=2;
                }
                break;
            case 77:
                {
                alt59=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 59, 0, input);

                throw nvae;
            }

            switch (alt59) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:310:37: qual= qualProb
                    {
                    pushFollow(FOLLOW_qualProb_in_likelihood1926);
                    qual=qualProb();

                    state._fsp--;

                     l = qual; 

                    }
                    break;
                case 2 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:311:4: quant= quantProb
                    {
                    pushFollow(FOLLOW_quantProb_in_likelihood1936);
                    quant=quantProb();

                    state._fsp--;

                     l =quant; 

                    }
                    break;
                case 3 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:312:3: 'unknown'
                    {
                    match(input,77,FOLLOW_77_in_likelihood1942); 
                     l =new QualitativeLikelihood(); 

                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return l;
    }
    // $ANTLR end "likelihood"


    // $ANTLR start "qualMagnitude"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:314:1: qualMagnitude returns [QualitativeMagnitude qm] : ( 'no' | 'insignificant' | 'low' | 'moderate' | 'high' | 'extreme' )? ( 'declining' | 'rising' ) ;
    public final QualitativeMagnitude qualMagnitude() throws RecognitionException {
        QualitativeMagnitude qm = null;

        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:314:49: ( ( 'no' | 'insignificant' | 'low' | 'moderate' | 'high' | 'extreme' )? ( 'declining' | 'rising' ) )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:315:2: ( 'no' | 'insignificant' | 'low' | 'moderate' | 'high' | 'extreme' )? ( 'declining' | 'rising' )
            {
            qm = new QualitativeMagnitude(); 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:316:2: ( 'no' | 'insignificant' | 'low' | 'moderate' | 'high' | 'extreme' )?
            int alt60=7;
            switch ( input.LA(1) ) {
                case 78:
                    {
                    alt60=1;
                    }
                    break;
                case 79:
                    {
                    alt60=2;
                    }
                    break;
                case 80:
                    {
                    alt60=3;
                    }
                    break;
                case 81:
                    {
                    alt60=4;
                    }
                    break;
                case 82:
                    {
                    alt60=5;
                    }
                    break;
                case 83:
                    {
                    alt60=6;
                    }
                    break;
            }

            switch (alt60) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:316:3: 'no'
                    {
                    match(input,78,FOLLOW_78_in_qualMagnitude1962); 
                     qm.setMagnitudeSize(QualitativeMagnitudeSize.NO); 

                    }
                    break;
                case 2 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:317:3: 'insignificant'
                    {
                    match(input,79,FOLLOW_79_in_qualMagnitude1968); 
                     qm.setMagnitudeSize(QualitativeMagnitudeSize.INSIGNIFICANT); 

                    }
                    break;
                case 3 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:318:3: 'low'
                    {
                    match(input,80,FOLLOW_80_in_qualMagnitude1975); 
                     qm.setMagnitudeSize(QualitativeMagnitudeSize.LOW); 

                    }
                    break;
                case 4 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:319:3: 'moderate'
                    {
                    match(input,81,FOLLOW_81_in_qualMagnitude1982); 
                     qm.setMagnitudeSize(QualitativeMagnitudeSize.MODERATE); 

                    }
                    break;
                case 5 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:320:3: 'high'
                    {
                    match(input,82,FOLLOW_82_in_qualMagnitude1989); 
                     qm.setMagnitudeSize(QualitativeMagnitudeSize.HIGH); 

                    }
                    break;
                case 6 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:321:3: 'extreme'
                    {
                    match(input,83,FOLLOW_83_in_qualMagnitude1995); 
                     qm.setMagnitudeSize(QualitativeMagnitudeSize.EXTREME); 

                    }
                    break;

            }

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:323:2: ( 'declining' | 'rising' )
            int alt61=2;
            int LA61_0 = input.LA(1);

            if ( (LA61_0==84) ) {
                alt61=1;
            }
            else if ( (LA61_0==85) ) {
                alt61=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 61, 0, input);

                throw nvae;
            }
            switch (alt61) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:323:3: 'declining'
                    {
                    match(input,84,FOLLOW_84_in_qualMagnitude2006); 
                    qm.causesRise(false); 

                    }
                    break;
                case 2 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:323:42: 'rising'
                    {
                    match(input,85,FOLLOW_85_in_qualMagnitude2011); 
                    qm.causesRise(false); 

                    }
                    break;

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return qm;
    }
    // $ANTLR end "qualMagnitude"


    // $ANTLR start "qualProb"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:325:1: qualProb returns [QualitativeLikelihood ql] : ( 'extremely' | 'very' | 'moderately' | 'somewhat' | 'vaguely' )? ( 'impossible' | 'almost' ( 'impossible' | 'certain' ) | 'low' | 'moderate' | 'high' | 'certain' ) ;
    public final QualitativeLikelihood qualProb() throws RecognitionException {
        QualitativeLikelihood ql = null;

        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:326:2: ( ( 'extremely' | 'very' | 'moderately' | 'somewhat' | 'vaguely' )? ( 'impossible' | 'almost' ( 'impossible' | 'certain' ) | 'low' | 'moderate' | 'high' | 'certain' ) )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:326:4: ( 'extremely' | 'very' | 'moderately' | 'somewhat' | 'vaguely' )? ( 'impossible' | 'almost' ( 'impossible' | 'certain' ) | 'low' | 'moderate' | 'high' | 'certain' )
            {
             ql = new QualitativeLikelihood(); 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:327:2: ( 'extremely' | 'very' | 'moderately' | 'somewhat' | 'vaguely' )?
            int alt62=6;
            switch ( input.LA(1) ) {
                case 86:
                    {
                    alt62=1;
                    }
                    break;
                case 87:
                    {
                    alt62=2;
                    }
                    break;
                case 88:
                    {
                    alt62=3;
                    }
                    break;
                case 89:
                    {
                    alt62=4;
                    }
                    break;
                case 90:
                    {
                    alt62=5;
                    }
                    break;
            }

            switch (alt62) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:327:4: 'extremely'
                    {
                    match(input,86,FOLLOW_86_in_qualProb2034); 
                    ql.setCertainty(QualitativeCertainty.EXTREMELY); 

                    }
                    break;
                case 2 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:328:4: 'very'
                    {
                    match(input,87,FOLLOW_87_in_qualProb2041); 
                    ql.setCertainty(QualitativeCertainty.VERY); 

                    }
                    break;
                case 3 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:329:4: 'moderately'
                    {
                    match(input,88,FOLLOW_88_in_qualProb2049); 
                    ql.setCertainty(QualitativeCertainty.MODERATELY); 

                    }
                    break;
                case 4 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:330:4: 'somewhat'
                    {
                    match(input,89,FOLLOW_89_in_qualProb2057); 
                    ql.setCertainty(QualitativeCertainty.SOMEWHAT); 

                    }
                    break;
                case 5 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:331:4: 'vaguely'
                    {
                    match(input,90,FOLLOW_90_in_qualProb2065); 
                    ql.setCertainty(QualitativeCertainty.VAGUELY); 

                    }
                    break;

            }

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:334:2: ( 'impossible' | 'almost' ( 'impossible' | 'certain' ) | 'low' | 'moderate' | 'high' | 'certain' )
            int alt64=6;
            switch ( input.LA(1) ) {
            case 91:
                {
                alt64=1;
                }
                break;
            case 92:
                {
                alt64=2;
                }
                break;
            case 80:
                {
                alt64=3;
                }
                break;
            case 81:
                {
                alt64=4;
                }
                break;
            case 82:
                {
                alt64=5;
                }
                break;
            case 93:
                {
                alt64=6;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 64, 0, input);

                throw nvae;
            }

            switch (alt64) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:334:4: 'impossible'
                    {
                    match(input,91,FOLLOW_91_in_qualProb2081); 
                    ql.setMagnitude(QualitativeLikelihoodMagnitude.IMPOSSIBLE);  

                    }
                    break;
                case 2 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:335:5: 'almost' ( 'impossible' | 'certain' )
                    {
                    match(input,92,FOLLOW_92_in_qualProb2089); 
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:335:14: ( 'impossible' | 'certain' )
                    int alt63=2;
                    int LA63_0 = input.LA(1);

                    if ( (LA63_0==91) ) {
                        alt63=1;
                    }
                    else if ( (LA63_0==93) ) {
                        alt63=2;
                    }
                    else {
                        NoViableAltException nvae =
                            new NoViableAltException("", 63, 0, input);

                        throw nvae;
                    }
                    switch (alt63) {
                        case 1 :
                            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:335:15: 'impossible'
                            {
                            match(input,91,FOLLOW_91_in_qualProb2092); 
                             ql.setMagnitude(QualitativeLikelihoodMagnitude.ALMOST_IMPOSSIBLE); 

                            }
                            break;
                        case 2 :
                            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:336:6: 'certain'
                            {
                            match(input,93,FOLLOW_93_in_qualProb2102); 
                             ql.setMagnitude(QualitativeLikelihoodMagnitude.ALMOST_CERTAIN); 

                            }
                            break;

                    }


                    }
                    break;
                case 3 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:337:4: 'low'
                    {
                    match(input,80,FOLLOW_80_in_qualProb2113); 
                    ql.setMagnitude(QualitativeLikelihoodMagnitude.LOW);  

                    }
                    break;
                case 4 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:338:4: 'moderate'
                    {
                    match(input,81,FOLLOW_81_in_qualProb2121); 
                    ql.setMagnitude(QualitativeLikelihoodMagnitude.MODERATE);  

                    }
                    break;
                case 5 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:339:4: 'high'
                    {
                    match(input,82,FOLLOW_82_in_qualProb2129); 
                    ql.setMagnitude(QualitativeLikelihoodMagnitude.HIGH);  

                    }
                    break;
                case 6 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:340:4: 'certain'
                    {
                    match(input,93,FOLLOW_93_in_qualProb2136); 
                    ql.setMagnitude(QualitativeLikelihoodMagnitude.CERTAIN);  

                    }
                    break;

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ql;
    }
    // $ANTLR end "qualProb"


    // $ANTLR start "quantProb"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:343:1: quantProb returns [QuantitativeLikelihood ql] : ( 'between' w1= weight 'and' w2= weight | ( 'about' | 'near' | 'exactly' ) w3= weight );
    public final QuantitativeLikelihood quantProb() throws RecognitionException {
        QuantitativeLikelihood ql = null;

        double w1 = 0.0;

        double w2 = 0.0;

        double w3 = 0.0;


        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:343:46: ( 'between' w1= weight 'and' w2= weight | ( 'about' | 'near' | 'exactly' ) w3= weight )
            int alt66=2;
            int LA66_0 = input.LA(1);

            if ( (LA66_0==94) ) {
                alt66=1;
            }
            else if ( ((LA66_0>=95 && LA66_0<=97)) ) {
                alt66=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 66, 0, input);

                throw nvae;
            }
            switch (alt66) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:344:2: 'between' w1= weight 'and' w2= weight
                    {
                    match(input,94,FOLLOW_94_in_quantProb2156); 
                    pushFollow(FOLLOW_weight_in_quantProb2160);
                    w1=weight();

                    state._fsp--;

                    match(input,37,FOLLOW_37_in_quantProb2162); 
                    pushFollow(FOLLOW_weight_in_quantProb2166);
                    w2=weight();

                    state._fsp--;

                     ql = new RangeLikelihood(w1,w2); 

                    }
                    break;
                case 2 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:345:4: ( 'about' | 'near' | 'exactly' ) w3= weight
                    {
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:345:4: ( 'about' | 'near' | 'exactly' )
                    int alt65=3;
                    switch ( input.LA(1) ) {
                    case 95:
                        {
                        alt65=1;
                        }
                        break;
                    case 96:
                        {
                        alt65=2;
                        }
                        break;
                    case 97:
                        {
                        alt65=3;
                        }
                        break;
                    default:
                        NoViableAltException nvae =
                            new NoViableAltException("", 65, 0, input);

                        throw nvae;
                    }

                    switch (alt65) {
                        case 1 :
                            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:345:5: 'about'
                            {
                            match(input,95,FOLLOW_95_in_quantProb2174); 
                            ql = new FuzzyPointLikelihood(0.2); 

                            }
                            break;
                        case 2 :
                            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:346:4: 'near'
                            {
                            match(input,96,FOLLOW_96_in_quantProb2182); 
                            ql = new FuzzyPointLikelihood(0.05); 

                            }
                            break;
                        case 3 :
                            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:347:4: 'exactly'
                            {
                            match(input,97,FOLLOW_97_in_quantProb2190); 
                            ql = new FuzzyPointLikelihood(0);

                            }
                            break;

                    }

                    pushFollow(FOLLOW_weight_in_quantProb2198);
                    w3=weight();

                    state._fsp--;

                     ((FuzzyPointLikelihood) ql).setProbability(w3); 

                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ql;
    }
    // $ANTLR end "quantProb"


    // $ANTLR start "description"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:349:1: description returns [String s] : '\"' (st= STRING | p= punct )+ '\"' ;
    public final String description() throws RecognitionException {
        String s = null;

        Token st=null;
        String p = null;


        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:349:31: ( '\"' (st= STRING | p= punct )+ '\"' )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:349:34: '\"' (st= STRING | p= punct )+ '\"'
            {
            match(input,98,FOLLOW_98_in_description2213); 
             s =""; 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:350:2: (st= STRING | p= punct )+
            int cnt67=0;
            loop67:
            do {
                int alt67=3;
                int LA67_0 = input.LA(1);

                if ( (LA67_0==STRING) ) {
                    alt67=1;
                }
                else if ( (LA67_0==14||LA67_0==20) ) {
                    alt67=2;
                }


                switch (alt67) {
            	case 1 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:350:3: st= STRING
            	    {
            	    st=(Token)match(input,STRING,FOLLOW_STRING_in_description2222); 
            	     s += (st!=null?st.getText():null); 

            	    }
            	    break;
            	case 2 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:350:35: p= punct
            	    {
            	    pushFollow(FOLLOW_punct_in_description2230);
            	    p=punct();

            	    state._fsp--;

            	      s += p; 

            	    }
            	    break;

            	default :
            	    if ( cnt67 >= 1 ) break loop67;
                        EarlyExitException eee =
                            new EarlyExitException(67, input);
                        throw eee;
                }
                cnt67++;
            } while (true);

            match(input,98,FOLLOW_98_in_description2236); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return s;
    }
    // $ANTLR end "description"


    // $ANTLR start "cloudexpression"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:352:1: cloudexpression returns [CloudExpression cex] : '(' (va= var | child= cloudexpression | tag= STRING ( ':' ve= valueExpression )? )* ')' ;
    public final CloudExpression cloudexpression() throws RecognitionException {
        CloudExpression cex = null;

        Token tag=null;
        Variable va = null;

        CloudExpression child = null;

        ValueExpression ve = null;


        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:352:47: ( '(' (va= var | child= cloudexpression | tag= STRING ( ':' ve= valueExpression )? )* ')' )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:352:49: '(' (va= var | child= cloudexpression | tag= STRING ( ':' ve= valueExpression )? )* ')'
            {
            match(input,40,FOLLOW_40_in_cloudexpression2248); 
            cex = new CloudExpression(); 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:353:2: (va= var | child= cloudexpression | tag= STRING ( ':' ve= valueExpression )? )*
            loop69:
            do {
                int alt69=4;
                switch ( input.LA(1) ) {
                case VARIABLE:
                    {
                    alt69=1;
                    }
                    break;
                case 40:
                    {
                    alt69=2;
                    }
                    break;
                case STRING:
                    {
                    alt69=3;
                    }
                    break;

                }

                switch (alt69) {
            	case 1 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:353:3: va= var
            	    {
            	    pushFollow(FOLLOW_var_in_cloudexpression2257);
            	    va=var();

            	    state._fsp--;

            	     cex.addTagVariable(va); 

            	    }
            	    break;
            	case 2 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:353:44: child= cloudexpression
            	    {
            	    pushFollow(FOLLOW_cloudexpression_in_cloudexpression2265);
            	    child=cloudexpression();

            	    state._fsp--;

            	     cex.addChildExpression(child);  

            	    }
            	    break;
            	case 3 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:354:4: tag= STRING ( ':' ve= valueExpression )?
            	    {
            	    tag=(Token)match(input,STRING,FOLLOW_STRING_in_cloudexpression2275); 
            	      cex.addTag((tag!=null?tag.getText():null)); 
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:354:45: ( ':' ve= valueExpression )?
            	    int alt68=2;
            	    int LA68_0 = input.LA(1);

            	    if ( (LA68_0==99) ) {
            	        alt68=1;
            	    }
            	    switch (alt68) {
            	        case 1 :
            	            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:354:46: ':' ve= valueExpression
            	            {
            	            match(input,99,FOLLOW_99_in_cloudexpression2281); 
            	            pushFollow(FOLLOW_valueExpression_in_cloudexpression2285);
            	            ve=valueExpression();

            	            state._fsp--;

            	             cex.setTagValueExpression((tag!=null?tag.getText():null), ve); 

            	            }
            	            break;

            	    }


            	    }
            	    break;

            	default :
            	    break loop69;
                }
            } while (true);

            match(input,41,FOLLOW_41_in_cloudexpression2296); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return cex;
    }
    // $ANTLR end "cloudexpression"


    // $ANTLR start "valueExpression"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:357:1: valueExpression returns [ValueExpression ve] : ( '>' | '<' | '=' ) w= weight ;
    public final ValueExpression valueExpression() throws RecognitionException {
        ValueExpression ve = null;

        double w = 0.0;


        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:358:2: ( ( '>' | '<' | '=' ) w= weight )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:358:4: ( '>' | '<' | '=' ) w= weight
            {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:358:4: ( '>' | '<' | '=' )
            int alt70=3;
            switch ( input.LA(1) ) {
            case 44:
                {
                alt70=1;
                }
                break;
            case 45:
                {
                alt70=2;
                }
                break;
            case 46:
                {
                alt70=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 70, 0, input);

                throw nvae;
            }

            switch (alt70) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:358:5: '>'
                    {
                    match(input,44,FOLLOW_44_in_valueExpression2310); 
                     ve = new ValueExpression('>'); 

                    }
                    break;
                case 2 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:359:3: '<'
                    {
                    match(input,45,FOLLOW_45_in_valueExpression2316); 
                     ve = new ValueExpression('<'); 

                    }
                    break;
                case 3 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:360:3: '='
                    {
                    match(input,46,FOLLOW_46_in_valueExpression2323); 
                     ve = new ValueExpression('='); 

                    }
                    break;

            }

            pushFollow(FOLLOW_weight_in_valueExpression2333);
            w=weight();

            state._fsp--;

             ve.setValue(w); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ve;
    }
    // $ANTLR end "valueExpression"


    // $ANTLR start "structuredcloud"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:363:1: structuredcloud returns [StructuredTagCloud sc] : c= cloudchild[null] ;
    public final StructuredTagCloud structuredcloud() throws RecognitionException {
        StructuredTagCloud sc = null;

        StructuredTagCloud c = null;


        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:364:2: (c= cloudchild[null] )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:364:4: c= cloudchild[null]
            {
            pushFollow(FOLLOW_cloudchild_in_structuredcloud2350);
            c=cloudchild(null);

            state._fsp--;

             sc =c;

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return sc;
    }
    // $ANTLR end "structuredcloud"


    // $ANTLR start "cloudchild"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:366:1: cloudchild[StructuredTagCloud parent] returns [StructuredTagCloud sc] : '(' ( wt )* (cc= cloudchild[sc] )* ')' ;
    public final StructuredTagCloud cloudchild(StructuredTagCloud parent) throws RecognitionException {
        StructuredTagCloud sc = null;

        StructuredTagCloud cc = null;

        WeightedThing wt5 = null;


        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:367:2: ( '(' ( wt )* (cc= cloudchild[sc] )* ')' )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:367:4: '(' ( wt )* (cc= cloudchild[sc] )* ')'
            {
            match(input,40,FOLLOW_40_in_cloudchild2367); 
             sc = new StructuredTagCloud(parent); 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:367:50: ( wt )*
            loop71:
            do {
                int alt71=2;
                int LA71_0 = input.LA(1);

                if ( (LA71_0==STRING) ) {
                    alt71=1;
                }


                switch (alt71) {
            	case 1 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:367:51: wt
            	    {
            	    pushFollow(FOLLOW_wt_in_cloudchild2372);
            	    wt5=wt();

            	    state._fsp--;

            	     sc.addWeightedTag(wt5); 

            	    }
            	    break;

            	default :
            	    break loop71;
                }
            } while (true);

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:368:2: (cc= cloudchild[sc] )*
            loop72:
            do {
                int alt72=2;
                int LA72_0 = input.LA(1);

                if ( (LA72_0==40) ) {
                    alt72=1;
                }


                switch (alt72) {
            	case 1 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:368:3: cc= cloudchild[sc]
            	    {
            	    pushFollow(FOLLOW_cloudchild_in_cloudchild2383);
            	    cc=cloudchild(sc);

            	    state._fsp--;

            	     sc.addChild(cc); 

            	    }
            	    break;

            	default :
            	    break loop72;
                }
            } while (true);

            match(input,41,FOLLOW_41_in_cloudchild2394); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return sc;
    }
    // $ANTLR end "cloudchild"


    // $ANTLR start "wt"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:371:1: wt returns [WeightedThing wt] : STRING ( ':' w= weight )? ;
    public final WeightedThing wt() throws RecognitionException {
        WeightedThing wt = null;

        Token STRING6=null;
        double w = 0.0;


        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:371:31: ( STRING ( ':' w= weight )? )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:371:33: STRING ( ':' w= weight )?
            {
            STRING6=(Token)match(input,STRING,FOLLOW_STRING_in_wt2406); 
             wt = new WeightedThing((STRING6!=null?STRING6.getText():null),1,true); 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:372:2: ( ':' w= weight )?
            int alt73=2;
            int LA73_0 = input.LA(1);

            if ( (LA73_0==99) ) {
                alt73=1;
            }
            switch (alt73) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:372:3: ':' w= weight
                    {
                    match(input,99,FOLLOW_99_in_wt2413); 
                    pushFollow(FOLLOW_weight_in_wt2417);
                    w=weight();

                    state._fsp--;

                     wt.setWeight(w); 

                    }
                    break;

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return wt;
    }
    // $ANTLR end "wt"


    // $ANTLR start "weight"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:374:1: weight returns [double w] : ws= weightstring ;
    public final double weight() throws RecognitionException {
        double w = 0.0;

        String ws = null;


        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:374:27: (ws= weightstring )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:374:29: ws= weightstring
            {
            pushFollow(FOLLOW_weightstring_in_weight2436);
            ws=weightstring();

            state._fsp--;

            w = Double.parseDouble(ws); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return w;
    }
    // $ANTLR end "weight"


    // $ANTLR start "weightstring"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:376:1: weightstring returns [String ws] : ( '-' )? ( ( (i= INTEGER )+ ( '.' (i2= INTEGER )* )? ) | ( '.' (i3= INTEGER )+ ) ) ;
    public final String weightstring() throws RecognitionException {
        String ws = null;

        Token i=null;
        Token i2=null;
        Token i3=null;

        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:376:34: ( ( '-' )? ( ( (i= INTEGER )+ ( '.' (i2= INTEGER )* )? ) | ( '.' (i3= INTEGER )+ ) ) )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:376:36: ( '-' )? ( ( (i= INTEGER )+ ( '.' (i2= INTEGER )* )? ) | ( '.' (i3= INTEGER )+ ) )
            {
            ws =""; 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:377:2: ( '-' )?
            int alt74=2;
            int LA74_0 = input.LA(1);

            if ( (LA74_0==54) ) {
                alt74=1;
            }
            switch (alt74) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:377:3: '-'
                    {
                    match(input,54,FOLLOW_54_in_weightstring2454); 
                     ws += '-'; 

                    }
                    break;

            }

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:378:2: ( ( (i= INTEGER )+ ( '.' (i2= INTEGER )* )? ) | ( '.' (i3= INTEGER )+ ) )
            int alt79=2;
            int LA79_0 = input.LA(1);

            if ( (LA79_0==INTEGER) ) {
                alt79=1;
            }
            else if ( (LA79_0==20) ) {
                alt79=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 79, 0, input);

                throw nvae;
            }
            switch (alt79) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:378:3: ( (i= INTEGER )+ ( '.' (i2= INTEGER )* )? )
                    {
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:378:3: ( (i= INTEGER )+ ( '.' (i2= INTEGER )* )? )
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:378:4: (i= INTEGER )+ ( '.' (i2= INTEGER )* )?
                    {
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:378:4: (i= INTEGER )+
                    int cnt75=0;
                    loop75:
                    do {
                        int alt75=2;
                        int LA75_0 = input.LA(1);

                        if ( (LA75_0==INTEGER) ) {
                            alt75=1;
                        }


                        switch (alt75) {
                    	case 1 :
                    	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:378:5: i= INTEGER
                    	    {
                    	    i=(Token)match(input,INTEGER,FOLLOW_INTEGER_in_weightstring2467); 
                    	     ws += (i!=null?i.getText():null); 

                    	    }
                    	    break;

                    	default :
                    	    if ( cnt75 >= 1 ) break loop75;
                                EarlyExitException eee =
                                    new EarlyExitException(75, input);
                                throw eee;
                        }
                        cnt75++;
                    } while (true);

                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:378:37: ( '.' (i2= INTEGER )* )?
                    int alt77=2;
                    int LA77_0 = input.LA(1);

                    if ( (LA77_0==20) ) {
                        int LA77_1 = input.LA(2);

                        if ( ((LA77_1>=STRING && LA77_1<=INTEGER)||LA77_1==14||(LA77_1>=20 && LA77_1<=22)||LA77_1==24||LA77_1==26||LA77_1==30||LA77_1==37||(LA77_1>=40 && LA77_1<=41)||LA77_1==52||LA77_1==73) ) {
                            alt77=1;
                        }
                    }
                    switch (alt77) {
                        case 1 :
                            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:378:38: '.' (i2= INTEGER )*
                            {
                            match(input,20,FOLLOW_20_in_weightstring2474); 
                             ws += "."; 
                            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:378:58: (i2= INTEGER )*
                            loop76:
                            do {
                                int alt76=2;
                                int LA76_0 = input.LA(1);

                                if ( (LA76_0==INTEGER) ) {
                                    alt76=1;
                                }


                                switch (alt76) {
                            	case 1 :
                            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:378:59: i2= INTEGER
                            	    {
                            	    i2=(Token)match(input,INTEGER,FOLLOW_INTEGER_in_weightstring2481); 
                            	     ws += (i2!=null?i2.getText():null); 

                            	    }
                            	    break;

                            	default :
                            	    break loop76;
                                }
                            } while (true);


                            }
                            break;

                    }


                    }


                    }
                    break;
                case 2 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:379:4: ( '.' (i3= INTEGER )+ )
                    {
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:379:4: ( '.' (i3= INTEGER )+ )
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:379:5: '.' (i3= INTEGER )+
                    {
                    match(input,20,FOLLOW_20_in_weightstring2495); 
                    ws = "."; 
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:379:23: (i3= INTEGER )+
                    int cnt78=0;
                    loop78:
                    do {
                        int alt78=2;
                        int LA78_0 = input.LA(1);

                        if ( (LA78_0==INTEGER) ) {
                            alt78=1;
                        }


                        switch (alt78) {
                    	case 1 :
                    	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:379:24: i3= INTEGER
                    	    {
                    	    i3=(Token)match(input,INTEGER,FOLLOW_INTEGER_in_weightstring2502); 
                    	     ws += (i3!=null?i3.getText():null); 

                    	    }
                    	    break;

                    	default :
                    	    if ( cnt78 >= 1 ) break loop78;
                                EarlyExitException eee =
                                    new EarlyExitException(78, input);
                                throw eee;
                        }
                        cnt78++;
                    } while (true);


                    }


                    }
                    break;

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ws;
    }
    // $ANTLR end "weightstring"


    // $ANTLR start "integerstring"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:381:1: integerstring returns [String is] : (i= INTEGER )+ ;
    public final String integerstring() throws RecognitionException {
        String is = null;

        Token i=null;

        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:381:35: ( (i= INTEGER )+ )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:382:2: (i= INTEGER )+
            {
            is =""; 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:382:14: (i= INTEGER )+
            int cnt80=0;
            loop80:
            do {
                int alt80=2;
                int LA80_0 = input.LA(1);

                if ( (LA80_0==INTEGER) ) {
                    alt80=1;
                }


                switch (alt80) {
            	case 1 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:382:15: i= INTEGER
            	    {
            	    i=(Token)match(input,INTEGER,FOLLOW_INTEGER_in_integerstring2528); 
            	     is += (i!=null?i.getText():null); 

            	    }
            	    break;

            	default :
            	    if ( cnt80 >= 1 ) break loop80;
                        EarlyExitException eee =
                            new EarlyExitException(80, input);
                        throw eee;
                }
                cnt80++;
            } while (true);


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return is;
    }
    // $ANTLR end "integerstring"


    // $ANTLR start "punct"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:384:1: punct returns [String s] : ( '.' | ',' ) ;
    public final String punct() throws RecognitionException {
        String s = null;

        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:384:26: ( ( '.' | ',' ) )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:384:28: ( '.' | ',' )
            {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:384:28: ( '.' | ',' )
            int alt81=2;
            int LA81_0 = input.LA(1);

            if ( (LA81_0==20) ) {
                alt81=1;
            }
            else if ( (LA81_0==14) ) {
                alt81=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 81, 0, input);

                throw nvae;
            }
            switch (alt81) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:384:29: '.'
                    {
                    match(input,20,FOLLOW_20_in_punct2545); 
                     s =".";

                    }
                    break;
                case 2 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModelExtended.g:384:45: ','
                    {
                    match(input,14,FOLLOW_14_in_punct2550); 
                     s =",";

                    }
                    break;

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return s;
    }
    // $ANTLR end "punct"

    // Delegated rules


 

    public static final BitSet FOLLOW_9_in_model30 = new BitSet(new long[]{0x0000000D98810400L,0x0000000000000428L});
    public static final BitSet FOLLOW_10_in_model38 = new BitSet(new long[]{0x0000000000001000L});
    public static final BitSet FOLLOW_absolutetime_in_model42 = new BitSet(new long[]{0x0000000D98810400L,0x0000000000000428L});
    public static final BitSet FOLLOW_structure_in_model53 = new BitSet(new long[]{0x0000000D98810C00L,0x0000000000000428L});
    public static final BitSet FOLLOW_observation_in_model63 = new BitSet(new long[]{0x0000000D98810C00L,0x0000000000000428L});
    public static final BitSet FOLLOW_stakeholder_in_model73 = new BitSet(new long[]{0x0000000D98810C00L,0x0000000000000428L});
    public static final BitSet FOLLOW_sense_in_model83 = new BitSet(new long[]{0x0000000D98810C00L,0x0000000000000428L});
    public static final BitSet FOLLOW_action_in_model93 = new BitSet(new long[]{0x0000000D98810C00L,0x0000000000000428L});
    public static final BitSet FOLLOW_event_in_model102 = new BitSet(new long[]{0x0000000D98810C00L,0x0000000000000428L});
    public static final BitSet FOLLOW_impact_in_model112 = new BitSet(new long[]{0x0000000D98810C00L,0x0000000000000428L});
    public static final BitSet FOLLOW_deference_in_model122 = new BitSet(new long[]{0x0000000D98810C00L,0x0000000000000428L});
    public static final BitSet FOLLOW_anticipate_in_model132 = new BitSet(new long[]{0x0000000D98810C00L,0x0000000000000428L});
    public static final BitSet FOLLOW_criteria_in_model142 = new BitSet(new long[]{0x0000000D98810C00L,0x0000000000000428L});
    public static final BitSet FOLLOW_dependence_in_model151 = new BitSet(new long[]{0x0000000D98810C00L,0x0000000000000428L});
    public static final BitSet FOLLOW_11_in_model158 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_EOF_in_model162 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_12_in_absolutetime175 = new BitSet(new long[]{0x0000000000002000L});
    public static final BitSet FOLLOW_13_in_absolutetime180 = new BitSet(new long[]{0x0000000000000040L});
    public static final BitSet FOLLOW_integerstring_in_absolutetime186 = new BitSet(new long[]{0x000000000000C000L});
    public static final BitSet FOLLOW_14_in_absolutetime194 = new BitSet(new long[]{0x0000000000000040L});
    public static final BitSet FOLLOW_integerstring_in_absolutetime198 = new BitSet(new long[]{0x000000000000C000L});
    public static final BitSet FOLLOW_15_in_absolutetime204 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_16_in_criteria218 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_criteria223 = new BitSet(new long[]{0x0000000000060000L,0x0000000400000000L});
    public static final BitSet FOLLOW_description_in_criteria231 = new BitSet(new long[]{0x0000000000060000L});
    public static final BitSet FOLLOW_17_in_criteria238 = new BitSet(new long[]{0x0000000000380000L});
    public static final BitSet FOLLOW_18_in_criteria244 = new BitSet(new long[]{0x0000000000380000L});
    public static final BitSet FOLLOW_19_in_criteria251 = new BitSet(new long[]{0x0040000000100040L});
    public static final BitSet FOLLOW_weight_in_criteria256 = new BitSet(new long[]{0x0000000000300000L});
    public static final BitSet FOLLOW_discountRate_in_criteria266 = new BitSet(new long[]{0x0000000000100000L});
    public static final BitSet FOLLOW_20_in_criteria272 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_21_in_discountRate285 = new BitSet(new long[]{0x0040000000100040L});
    public static final BitSet FOLLOW_weight_in_discountRate289 = new BitSet(new long[]{0x0000000000400000L});
    public static final BitSet FOLLOW_22_in_discountRate294 = new BitSet(new long[]{0xFE00000000000000L,0x0000000000000007L});
    public static final BitSet FOLLOW_calendarUnits_in_discountRate298 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_23_in_structure314 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_structure320 = new BitSet(new long[]{0x0000010000100400L,0x0000000400000000L});
    public static final BitSet FOLLOW_structuredcloud_in_structure328 = new BitSet(new long[]{0x0000000000100400L,0x0000000400000000L});
    public static final BitSet FOLLOW_description_in_structure339 = new BitSet(new long[]{0x0000000000100400L});
    public static final BitSet FOLLOW_currentStructure_in_structure346 = new BitSet(new long[]{0x0000000000100000L});
    public static final BitSet FOLLOW_20_in_structure356 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_10_in_currentStructure369 = new BitSet(new long[]{0x0000000001000000L});
    public static final BitSet FOLLOW_24_in_currentStructure371 = new BitSet(new long[]{0x0000000002000000L});
    public static final BitSet FOLLOW_25_in_currentStructure373 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_currentStructure377 = new BitSet(new long[]{0x0000000004004002L});
    public static final BitSet FOLLOW_14_in_currentStructure387 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_currentStructure391 = new BitSet(new long[]{0x0000000004004002L});
    public static final BitSet FOLLOW_26_in_currentStructure402 = new BitSet(new long[]{0x0000000000000000L,0x00000003FFC72000L});
    public static final BitSet FOLLOW_likelihood_in_currentStructure406 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_27_in_observation429 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_observation433 = new BitSet(new long[]{0x0000000000100400L,0x0000000400000000L});
    public static final BitSet FOLLOW_description_in_observation443 = new BitSet(new long[]{0x0000000000100400L});
    public static final BitSet FOLLOW_10_in_observation451 = new BitSet(new long[]{0x0000000001000000L});
    public static final BitSet FOLLOW_observerClause_in_observation453 = new BitSet(new long[]{0x0000000000100000L});
    public static final BitSet FOLLOW_20_in_observation458 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_28_in_impact473 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_impact477 = new BitSet(new long[]{0x0040000000100040L,0x00000004003FC000L});
    public static final BitSet FOLLOW_description_in_impact486 = new BitSet(new long[]{0x0040000000100040L,0x00000004003FC000L});
    public static final BitSet FOLLOW_magnitude_in_impact495 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_impact501 = new BitSet(new long[]{0x0000000002000000L});
    public static final BitSet FOLLOW_25_in_impact508 = new BitSet(new long[]{0x0000000000000030L});
    public static final BitSet FOLLOW_STRING_in_impact517 = new BitSet(new long[]{0x0000000020000000L});
    public static final BitSet FOLLOW_var_in_impact528 = new BitSet(new long[]{0x0000000020000000L});
    public static final BitSet FOLLOW_29_in_impact537 = new BitSet(new long[]{0x0000010000000000L});
    public static final BitSet FOLLOW_cloudexpression_in_impact541 = new BitSet(new long[]{0x0000000041100000L});
    public static final BitSet FOLLOW_30_in_impact548 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_temporalExpression_in_impact552 = new BitSet(new long[]{0x0000000001100000L});
    public static final BitSet FOLLOW_24_in_impact563 = new BitSet(new long[]{0x0000000002000000L});
    public static final BitSet FOLLOW_25_in_impact565 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_impact569 = new BitSet(new long[]{0x0000000000104000L});
    public static final BitSet FOLLOW_14_in_impact579 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_impact583 = new BitSet(new long[]{0x0000000000104000L});
    public static final BitSet FOLLOW_20_in_impact595 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_STRING_in_temporalExpression611 = new BitSet(new long[]{0x0000000000001000L});
    public static final BitSet FOLLOW_absolutetime_in_temporalExpression615 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_qualMagnitude_in_magnitude634 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_quantMagnitude_in_magnitude643 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_weight_in_quantMagnitude663 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_31_in_stakeholder683 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_stakeholder687 = new BitSet(new long[]{0x0000010000100400L,0x0000000400000000L});
    public static final BitSet FOLLOW_structuredcloud_in_stakeholder696 = new BitSet(new long[]{0x0000000000100400L,0x0000000400000000L});
    public static final BitSet FOLLOW_description_in_stakeholder707 = new BitSet(new long[]{0x0000000000100400L});
    public static final BitSet FOLLOW_10_in_stakeholder714 = new BitSet(new long[]{0x0000000001000000L});
    public static final BitSet FOLLOW_24_in_stakeholder716 = new BitSet(new long[]{0x0000000002000000L});
    public static final BitSet FOLLOW_25_in_stakeholder718 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_stakeholder722 = new BitSet(new long[]{0x0000000000104000L});
    public static final BitSet FOLLOW_14_in_stakeholder732 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_stakeholder736 = new BitSet(new long[]{0x0000000000104000L});
    public static final BitSet FOLLOW_20_in_stakeholder750 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_32_in_action765 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_action770 = new BitSet(new long[]{0x0000000200100000L,0x0000000400000000L});
    public static final BitSet FOLLOW_description_in_action780 = new BitSet(new long[]{0x0000000200100000L});
    public static final BitSet FOLLOW_33_in_action786 = new BitSet(new long[]{0xFE00000000000040L,0x0000000000000007L});
    public static final BitSet FOLLOW_duration_in_action790 = new BitSet(new long[]{0x0000000000100000L});
    public static final BitSet FOLLOW_20_in_action794 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_34_in_sense809 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_sense813 = new BitSet(new long[]{0x0000000040000000L});
    public static final BitSet FOLLOW_30_in_sense815 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_sense819 = new BitSet(new long[]{0x0000000005000000L});
    public static final BitSet FOLLOW_26_in_sense828 = new BitSet(new long[]{0x0000000000000000L,0x00000003FFC72000L});
    public static final BitSet FOLLOW_likelihood_in_sense832 = new BitSet(new long[]{0x0000000001000000L});
    public static final BitSet FOLLOW_24_in_sense840 = new BitSet(new long[]{0x0000000002000000L});
    public static final BitSet FOLLOW_25_in_sense842 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_sense846 = new BitSet(new long[]{0x0000000000100000L});
    public static final BitSet FOLLOW_20_in_sense853 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_35_in_event868 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_event872 = new BitSet(new long[]{0x0000000020000000L});
    public static final BitSet FOLLOW_29_in_event878 = new BitSet(new long[]{0x00000D8000000020L});
    public static final BitSet FOLLOW_orclause_in_event882 = new BitSet(new long[]{0x0000001000000000L});
    public static final BitSet FOLLOW_36_in_event888 = new BitSet(new long[]{0x0000000000000030L});
    public static final BitSet FOLLOW_var_in_event892 = new BitSet(new long[]{0x000A800000000000L});
    public static final BitSet FOLLOW_consequence_in_event896 = new BitSet(new long[]{0x0000002005000000L});
    public static final BitSet FOLLOW_37_in_event903 = new BitSet(new long[]{0x0000000000000030L});
    public static final BitSet FOLLOW_var_in_event908 = new BitSet(new long[]{0x000A800000000000L});
    public static final BitSet FOLLOW_consequence_in_event912 = new BitSet(new long[]{0x0000002005000000L});
    public static final BitSet FOLLOW_26_in_event922 = new BitSet(new long[]{0x0000000000000000L,0x00000003FFC72000L});
    public static final BitSet FOLLOW_likelihood_in_event926 = new BitSet(new long[]{0x0000000001000000L});
    public static final BitSet FOLLOW_observerClause_in_event934 = new BitSet(new long[]{0x0000000000100000L});
    public static final BitSet FOLLOW_20_in_event938 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_andclause_in_orclause953 = new BitSet(new long[]{0x0000004000000002L});
    public static final BitSet FOLLOW_38_in_orclause960 = new BitSet(new long[]{0x00000D8000000020L});
    public static final BitSet FOLLOW_andclause_in_orclause964 = new BitSet(new long[]{0x0000004000000002L});
    public static final BitSet FOLLOW_notclause_in_andclause985 = new BitSet(new long[]{0x0000002000000002L});
    public static final BitSet FOLLOW_37_in_andclause992 = new BitSet(new long[]{0x00000D8000000020L});
    public static final BitSet FOLLOW_notclause_in_andclause996 = new BitSet(new long[]{0x0000002000000002L});
    public static final BitSet FOLLOW_39_in_notclause1015 = new BitSet(new long[]{0x00000D8000000020L});
    public static final BitSet FOLLOW_notclause_in_notclause1019 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_parenclause_in_notclause1031 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_40_in_parenclause1047 = new BitSet(new long[]{0x00000D8000000020L});
    public static final BitSet FOLLOW_orclause_in_parenclause1051 = new BitSet(new long[]{0x0000020000000000L});
    public static final BitSet FOLLOW_41_in_parenclause1055 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_condition_in_parenclause1063 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_42_in_parenclause1071 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_43_in_parenclause1078 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_conditionalvariable_in_condition1096 = new BitSet(new long[]{0x0000700000000010L});
    public static final BitSet FOLLOW_STRING_in_condition1102 = new BitSet(new long[]{0x0000000000002000L});
    public static final BitSet FOLLOW_44_in_condition1110 = new BitSet(new long[]{0x0000000000002000L});
    public static final BitSet FOLLOW_45_in_condition1119 = new BitSet(new long[]{0x0000000000002000L});
    public static final BitSet FOLLOW_46_in_condition1129 = new BitSet(new long[]{0x0000000000002000L});
    public static final BitSet FOLLOW_13_in_condition1137 = new BitSet(new long[]{0x0000000000008070L});
    public static final BitSet FOLLOW_value_in_condition1142 = new BitSet(new long[]{0x000000000000C000L});
    public static final BitSet FOLLOW_14_in_condition1148 = new BitSet(new long[]{0x0000000000000070L});
    public static final BitSet FOLLOW_value_in_condition1153 = new BitSet(new long[]{0x000000000000C000L});
    public static final BitSet FOLLOW_15_in_condition1162 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_VARIABLE_in_conditionalvariable1176 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_var_in_value1192 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_constant_in_value1200 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_STRING_in_constant1215 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_integerstring_in_constant1224 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_VARIABLE_in_var1239 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_47_in_consequence1261 = new BitSet(new long[]{0x0000010000000000L});
    public static final BitSet FOLLOW_structuredcloud_in_consequence1268 = new BitSet(new long[]{0x0011000000000002L});
    public static final BitSet FOLLOW_48_in_consequence1275 = new BitSet(new long[]{0x0000010000000000L});
    public static final BitSet FOLLOW_structuredcloud_in_consequence1279 = new BitSet(new long[]{0x0010000000000002L});
    public static final BitSet FOLLOW_49_in_consequence1292 = new BitSet(new long[]{0x0004000000000000L});
    public static final BitSet FOLLOW_50_in_consequence1294 = new BitSet(new long[]{0x0000010000000000L});
    public static final BitSet FOLLOW_structuredcloud_in_consequence1300 = new BitSet(new long[]{0x0010000000000002L});
    public static final BitSet FOLLOW_51_in_consequence1307 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_cloudMathExpr_in_consequence1314 = new BitSet(new long[]{0x0010000000004002L});
    public static final BitSet FOLLOW_14_in_consequence1322 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_cloudMathExpr_in_consequence1326 = new BitSet(new long[]{0x0010000000004002L});
    public static final BitSet FOLLOW_52_in_consequence1340 = new BitSet(new long[]{0xFE00000000000040L,0x0000000000000007L});
    public static final BitSet FOLLOW_duration_in_consequence1344 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_STRING_in_cloudMathExpr1365 = new BitSet(new long[]{0x0000400000000000L});
    public static final BitSet FOLLOW_46_in_cloudMathExpr1369 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_cloudMathExpr1375 = new BitSet(new long[]{0x00E0000000000000L});
    public static final BitSet FOLLOW_53_in_cloudMathExpr1382 = new BitSet(new long[]{0x0040000000100040L});
    public static final BitSet FOLLOW_54_in_cloudMathExpr1391 = new BitSet(new long[]{0x0040000000100040L});
    public static final BitSet FOLLOW_55_in_cloudMathExpr1400 = new BitSet(new long[]{0x0040000000100040L});
    public static final BitSet FOLLOW_weight_in_cloudMathExpr1413 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_integerstring_in_duration1431 = new BitSet(new long[]{0xFE00000000000000L,0x0000000000000007L});
    public static final BitSet FOLLOW_calendarUnits_in_duration1435 = new BitSet(new long[]{0x0100000000000002L});
    public static final BitSet FOLLOW_56_in_duration1440 = new BitSet(new long[]{0xFE00000000000040L,0x0000000000000007L});
    public static final BitSet FOLLOW_duration_in_duration1444 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_calendarUnits_in_duration1455 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_57_in_calendarUnits1472 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_58_in_calendarUnits1477 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_59_in_calendarUnits1483 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_60_in_calendarUnits1487 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_61_in_calendarUnits1493 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_62_in_calendarUnits1498 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_63_in_calendarUnits1503 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_64_in_calendarUnits1509 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_65_in_calendarUnits1514 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_66_in_calendarUnits1521 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_67_in_deference1538 = new BitSet(new long[]{0x0000000002000000L});
    public static final BitSet FOLLOW_25_in_deference1540 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_deference1544 = new BitSet(new long[]{0x0000000000000000L,0x0000000000000010L});
    public static final BitSet FOLLOW_68_in_deference1548 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_deference1552 = new BitSet(new long[]{0x0000000001000000L});
    public static final BitSet FOLLOW_24_in_deference1554 = new BitSet(new long[]{0x0000000002000000L});
    public static final BitSet FOLLOW_25_in_deference1556 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_deference1560 = new BitSet(new long[]{0x0000000004100000L});
    public static final BitSet FOLLOW_26_in_deference1568 = new BitSet(new long[]{0x0000000000000000L,0x00000003FFC72000L});
    public static final BitSet FOLLOW_likelihood_in_deference1572 = new BitSet(new long[]{0x0000000000100000L});
    public static final BitSet FOLLOW_20_in_deference1578 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_69_in_dependence1597 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_dependence1601 = new BitSet(new long[]{0x0000000000000000L,0x0000000000000010L});
    public static final BitSet FOLLOW_68_in_dependence1606 = new BitSet(new long[]{0x0000000000000010L,0x0000000000000200L});
    public static final BitSet FOLLOW_jointDependenceTerm_in_dependence1613 = new BitSet(new long[]{0x0000000000000000L,0x00000003FFC721C0L});
    public static final BitSet FOLLOW_STRING_in_dependence1626 = new BitSet(new long[]{0x0000000000000000L,0x00000003FFC721C0L});
    public static final BitSet FOLLOW_70_in_dependence1636 = new BitSet(new long[]{0x0000000000000000L,0x00000003FFC72180L});
    public static final BitSet FOLLOW_71_in_dependence1644 = new BitSet(new long[]{0x0000000000000010L,0x0000000000000200L});
    public static final BitSet FOLLOW_72_in_dependence1653 = new BitSet(new long[]{0x0000000000000010L,0x0000000000000200L});
    public static final BitSet FOLLOW_likelihood_in_dependence1664 = new BitSet(new long[]{0x0000000000000010L,0x0000000000000200L});
    public static final BitSet FOLLOW_jointDependenceTerm_in_dependence1674 = new BitSet(new long[]{0x0000000001000000L});
    public static final BitSet FOLLOW_STRING_in_dependence1686 = new BitSet(new long[]{0x0000000001000000L});
    public static final BitSet FOLLOW_observerClause_in_dependence1693 = new BitSet(new long[]{0x0000000000100000L});
    public static final BitSet FOLLOW_20_in_dependence1698 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_73_in_jointDependenceTerm1718 = new BitSet(new long[]{0x0000000000002000L});
    public static final BitSet FOLLOW_13_in_jointDependenceTerm1720 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_jointDependenceTerm1724 = new BitSet(new long[]{0x000000000000C000L});
    public static final BitSet FOLLOW_14_in_jointDependenceTerm1731 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_jointDependenceTerm1735 = new BitSet(new long[]{0x000000000000C000L});
    public static final BitSet FOLLOW_15_in_jointDependenceTerm1742 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_74_in_anticipate1758 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_anticipate1762 = new BitSet(new long[]{0x0000000880000000L});
    public static final BitSet FOLLOW_anticipatedEvent_in_anticipate1771 = new BitSet(new long[]{0x0000002045000000L});
    public static final BitSet FOLLOW_37_in_anticipate1779 = new BitSet(new long[]{0x0000000880000000L});
    public static final BitSet FOLLOW_anticipatedEvent_in_anticipate1783 = new BitSet(new long[]{0x0000002045000000L});
    public static final BitSet FOLLOW_26_in_anticipate1795 = new BitSet(new long[]{0x0000000000000000L,0x00000003FFC72000L});
    public static final BitSet FOLLOW_likelihood_in_anticipate1799 = new BitSet(new long[]{0x0000000041000000L});
    public static final BitSet FOLLOW_30_in_anticipate1809 = new BitSet(new long[]{0x000A800000000000L});
    public static final BitSet FOLLOW_consequence_in_anticipate1813 = new BitSet(new long[]{0x0000000001000000L});
    public static final BitSet FOLLOW_observerClause_in_anticipate1823 = new BitSet(new long[]{0x0000000000100000L});
    public static final BitSet FOLLOW_20_in_anticipate1827 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_24_in_observerClause1839 = new BitSet(new long[]{0x0000000002000000L});
    public static final BitSet FOLLOW_25_in_observerClause1841 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_observerClause1845 = new BitSet(new long[]{0x0000000000004002L});
    public static final BitSet FOLLOW_14_in_observerClause1854 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_observerClause1858 = new BitSet(new long[]{0x0000000000004002L});
    public static final BitSet FOLLOW_35_in_anticipatedEvent1879 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_anticipatedEvent1883 = new BitSet(new long[]{0x0000000000000000L,0x0000000000000800L});
    public static final BitSet FOLLOW_75_in_anticipatedEvent1888 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_31_in_anticipatedEvent1892 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_anticipatedEvent1896 = new BitSet(new long[]{0x0000000000000000L,0x0000000000001000L});
    public static final BitSet FOLLOW_76_in_anticipatedEvent1898 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_anticipatedEvent1902 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_qualProb_in_likelihood1926 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_quantProb_in_likelihood1936 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_77_in_likelihood1942 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_78_in_qualMagnitude1962 = new BitSet(new long[]{0x0000000000000000L,0x0000000000300000L});
    public static final BitSet FOLLOW_79_in_qualMagnitude1968 = new BitSet(new long[]{0x0000000000000000L,0x0000000000300000L});
    public static final BitSet FOLLOW_80_in_qualMagnitude1975 = new BitSet(new long[]{0x0000000000000000L,0x0000000000300000L});
    public static final BitSet FOLLOW_81_in_qualMagnitude1982 = new BitSet(new long[]{0x0000000000000000L,0x0000000000300000L});
    public static final BitSet FOLLOW_82_in_qualMagnitude1989 = new BitSet(new long[]{0x0000000000000000L,0x0000000000300000L});
    public static final BitSet FOLLOW_83_in_qualMagnitude1995 = new BitSet(new long[]{0x0000000000000000L,0x0000000000300000L});
    public static final BitSet FOLLOW_84_in_qualMagnitude2006 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_85_in_qualMagnitude2011 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_86_in_qualProb2034 = new BitSet(new long[]{0x0000000000000000L,0x0000000038070000L});
    public static final BitSet FOLLOW_87_in_qualProb2041 = new BitSet(new long[]{0x0000000000000000L,0x0000000038070000L});
    public static final BitSet FOLLOW_88_in_qualProb2049 = new BitSet(new long[]{0x0000000000000000L,0x0000000038070000L});
    public static final BitSet FOLLOW_89_in_qualProb2057 = new BitSet(new long[]{0x0000000000000000L,0x0000000038070000L});
    public static final BitSet FOLLOW_90_in_qualProb2065 = new BitSet(new long[]{0x0000000000000000L,0x0000000038070000L});
    public static final BitSet FOLLOW_91_in_qualProb2081 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_92_in_qualProb2089 = new BitSet(new long[]{0x0000000000000000L,0x0000000028000000L});
    public static final BitSet FOLLOW_91_in_qualProb2092 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_93_in_qualProb2102 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_80_in_qualProb2113 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_81_in_qualProb2121 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_82_in_qualProb2129 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_93_in_qualProb2136 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_94_in_quantProb2156 = new BitSet(new long[]{0x0040000000100040L});
    public static final BitSet FOLLOW_weight_in_quantProb2160 = new BitSet(new long[]{0x0000002000000000L});
    public static final BitSet FOLLOW_37_in_quantProb2162 = new BitSet(new long[]{0x0040000000100040L});
    public static final BitSet FOLLOW_weight_in_quantProb2166 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_95_in_quantProb2174 = new BitSet(new long[]{0x0040000000100040L});
    public static final BitSet FOLLOW_96_in_quantProb2182 = new BitSet(new long[]{0x0040000000100040L});
    public static final BitSet FOLLOW_97_in_quantProb2190 = new BitSet(new long[]{0x0040000000100040L});
    public static final BitSet FOLLOW_weight_in_quantProb2198 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_98_in_description2213 = new BitSet(new long[]{0x0000000000104010L});
    public static final BitSet FOLLOW_STRING_in_description2222 = new BitSet(new long[]{0x0000000000104010L,0x0000000400000000L});
    public static final BitSet FOLLOW_punct_in_description2230 = new BitSet(new long[]{0x0000000000104010L,0x0000000400000000L});
    public static final BitSet FOLLOW_98_in_description2236 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_40_in_cloudexpression2248 = new BitSet(new long[]{0x0000030000000030L});
    public static final BitSet FOLLOW_var_in_cloudexpression2257 = new BitSet(new long[]{0x0000030000000030L});
    public static final BitSet FOLLOW_cloudexpression_in_cloudexpression2265 = new BitSet(new long[]{0x0000030000000030L});
    public static final BitSet FOLLOW_STRING_in_cloudexpression2275 = new BitSet(new long[]{0x0000030000000030L,0x0000000800000000L});
    public static final BitSet FOLLOW_99_in_cloudexpression2281 = new BitSet(new long[]{0x0000700000000000L});
    public static final BitSet FOLLOW_valueExpression_in_cloudexpression2285 = new BitSet(new long[]{0x0000030000000030L});
    public static final BitSet FOLLOW_41_in_cloudexpression2296 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_44_in_valueExpression2310 = new BitSet(new long[]{0x0040000000100040L});
    public static final BitSet FOLLOW_45_in_valueExpression2316 = new BitSet(new long[]{0x0040000000100040L});
    public static final BitSet FOLLOW_46_in_valueExpression2323 = new BitSet(new long[]{0x0040000000100040L});
    public static final BitSet FOLLOW_weight_in_valueExpression2333 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_cloudchild_in_structuredcloud2350 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_40_in_cloudchild2367 = new BitSet(new long[]{0x0000030000000010L});
    public static final BitSet FOLLOW_wt_in_cloudchild2372 = new BitSet(new long[]{0x0000030000000010L});
    public static final BitSet FOLLOW_cloudchild_in_cloudchild2383 = new BitSet(new long[]{0x0000030000000000L});
    public static final BitSet FOLLOW_41_in_cloudchild2394 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_STRING_in_wt2406 = new BitSet(new long[]{0x0000000000000002L,0x0000000800000000L});
    public static final BitSet FOLLOW_99_in_wt2413 = new BitSet(new long[]{0x0040000000100040L});
    public static final BitSet FOLLOW_weight_in_wt2417 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_weightstring_in_weight2436 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_54_in_weightstring2454 = new BitSet(new long[]{0x0000000000100040L});
    public static final BitSet FOLLOW_INTEGER_in_weightstring2467 = new BitSet(new long[]{0x0000000000100042L});
    public static final BitSet FOLLOW_20_in_weightstring2474 = new BitSet(new long[]{0x0000000000000042L});
    public static final BitSet FOLLOW_INTEGER_in_weightstring2481 = new BitSet(new long[]{0x0000000000000042L});
    public static final BitSet FOLLOW_20_in_weightstring2495 = new BitSet(new long[]{0x0000000000000040L});
    public static final BitSet FOLLOW_INTEGER_in_weightstring2502 = new BitSet(new long[]{0x0000000000000042L});
    public static final BitSet FOLLOW_INTEGER_in_integerstring2528 = new BitSet(new long[]{0x0000000000000042L});
    public static final BitSet FOLLOW_20_in_punct2545 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_14_in_punct2550 = new BitSet(new long[]{0x0000000000000002L});

}