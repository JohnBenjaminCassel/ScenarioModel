package com.johnbenjamincassel.scenariomodel;

// $ANTLR 3.2 Sep 23, 2009 12:02:23 C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g 2012-02-26 10:44:38

import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

public class ScenarioModelParser extends Parser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "STRING", "INTEGER", "VARIABLE", "WHITESPACE", "COMMENT", "'model'", "'current'", "'end model'", "'absolutetime'", "'['", "','", "']'", "'criteria'", "'minimize'", "'maximize'", "'epsilon'", "'alpha'", "'.'", "'structure'", "'according'", "'to'", "'with'", "'observation'", "'impact'", "'if'", "'when'", "'('", "':'", "')'", "'<'", "'>'", "'='", "'<>'", "'stakeholder'", "'action'", "'typically'", "'observe'", "'event'", "'then'", "'and'", "'depending'", "'on'", "'mututally'", "'exclusive'", "'independent'", "'joint'", "'becomes'", "'from'", "'stops'", "'being'", "'shifts'", "'within'", "'+'", "'-'", "'*'", "'varying'", "'nanoseconds'", "'milliseconds'", "'seconds'", "'minutes'", "'hours'", "'days'", "'years'", "'decades'", "'centuries'", "'millenia'", "'or'", "'not'", "'True'", "'False'", "'defer'", "'anticipate'", "'happens'", "'will'", "'unknown'", "'no'", "'insignificant'", "'low'", "'moderate'", "'high'", "'extreme'", "'declining'", "'rising'", "'extremely'", "'very'", "'somewhat'", "'moderately'", "'impossible'", "'certain'", "'almost'", "'between'", "'about'", "'near'", "'exactly'", "'\"'"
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
    public static final int COMMENT=8;
    public static final int T__98=98;
    public static final int T__97=97;
    public static final int T__96=96;
    public static final int T__95=95;
    public static final int T__80=80;
    public static final int T__81=81;
    public static final int T__82=82;
    public static final int T__83=83;
    public static final int WHITESPACE=7;
    public static final int T__85=85;
    public static final int T__84=84;
    public static final int T__87=87;
    public static final int T__86=86;
    public static final int T__89=89;
    public static final int T__88=88;
    public static final int T__71=71;
    public static final int T__72=72;
    public static final int VARIABLE=6;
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
    public static final int INTEGER=5;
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


        public ScenarioModelParser(TokenStream input) {
            this(input, new RecognizerSharedState());
        }
        public ScenarioModelParser(TokenStream input, RecognizerSharedState state) {
            super(input, state);
             
        }
        

    public String[] getTokenNames() { return ScenarioModelParser.tokenNames; }
    public String getGrammarFileName() { return "C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g"; }



    // $ANTLR start "model"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:3:1: model : 'model' ( 'current' absolutetime )? ( structure | observation | stakeholder | sense | action | event | impact | deference | anticipate | criteria | dependence )+ ( 'end model' )? EOF ;
    public final void model() throws RecognitionException {
        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:3:8: ( 'model' ( 'current' absolutetime )? ( structure | observation | stakeholder | sense | action | event | impact | deference | anticipate | criteria | dependence )+ ( 'end model' )? EOF )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:3:10: 'model' ( 'current' absolutetime )? ( structure | observation | stakeholder | sense | action | event | impact | deference | anticipate | criteria | dependence )+ ( 'end model' )? EOF
            {
            match(input,9,FOLLOW_9_in_model11); 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:3:18: ( 'current' absolutetime )?
            int alt1=2;
            int LA1_0 = input.LA(1);

            if ( (LA1_0==10) ) {
                alt1=1;
            }
            switch (alt1) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:3:19: 'current' absolutetime
                    {
                    match(input,10,FOLLOW_10_in_model14); 
                    pushFollow(FOLLOW_absolutetime_in_model16);
                    absolutetime();

                    state._fsp--;


                    }
                    break;

            }

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:4:2: ( structure | observation | stakeholder | sense | action | event | impact | deference | anticipate | criteria | dependence )+
            int cnt2=0;
            loop2:
            do {
                int alt2=12;
                switch ( input.LA(1) ) {
                case 22:
                    {
                    alt2=1;
                    }
                    break;
                case 26:
                    {
                    alt2=2;
                    }
                    break;
                case 37:
                    {
                    alt2=3;
                    }
                    break;
                case 40:
                    {
                    alt2=4;
                    }
                    break;
                case 38:
                    {
                    alt2=5;
                    }
                    break;
                case 41:
                    {
                    alt2=6;
                    }
                    break;
                case 27:
                    {
                    alt2=7;
                    }
                    break;
                case 74:
                    {
                    alt2=8;
                    }
                    break;
                case 75:
                    {
                    alt2=9;
                    }
                    break;
                case 16:
                    {
                    alt2=10;
                    }
                    break;
                case 44:
                    {
                    alt2=11;
                    }
                    break;

                }

                switch (alt2) {
            	case 1 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:4:3: structure
            	    {
            	    pushFollow(FOLLOW_structure_in_model23);
            	    structure();

            	    state._fsp--;


            	    }
            	    break;
            	case 2 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:4:13: observation
            	    {
            	    pushFollow(FOLLOW_observation_in_model25);
            	    observation();

            	    state._fsp--;


            	    }
            	    break;
            	case 3 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:4:25: stakeholder
            	    {
            	    pushFollow(FOLLOW_stakeholder_in_model27);
            	    stakeholder();

            	    state._fsp--;


            	    }
            	    break;
            	case 4 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:4:37: sense
            	    {
            	    pushFollow(FOLLOW_sense_in_model29);
            	    sense();

            	    state._fsp--;


            	    }
            	    break;
            	case 5 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:4:43: action
            	    {
            	    pushFollow(FOLLOW_action_in_model31);
            	    action();

            	    state._fsp--;


            	    }
            	    break;
            	case 6 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:4:50: event
            	    {
            	    pushFollow(FOLLOW_event_in_model33);
            	    event();

            	    state._fsp--;


            	    }
            	    break;
            	case 7 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:4:56: impact
            	    {
            	    pushFollow(FOLLOW_impact_in_model35);
            	    impact();

            	    state._fsp--;


            	    }
            	    break;
            	case 8 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:4:63: deference
            	    {
            	    pushFollow(FOLLOW_deference_in_model37);
            	    deference();

            	    state._fsp--;


            	    }
            	    break;
            	case 9 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:4:73: anticipate
            	    {
            	    pushFollow(FOLLOW_anticipate_in_model39);
            	    anticipate();

            	    state._fsp--;


            	    }
            	    break;
            	case 10 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:4:84: criteria
            	    {
            	    pushFollow(FOLLOW_criteria_in_model41);
            	    criteria();

            	    state._fsp--;


            	    }
            	    break;
            	case 11 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:4:93: dependence
            	    {
            	    pushFollow(FOLLOW_dependence_in_model43);
            	    dependence();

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

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:5:2: ( 'end model' )?
            int alt3=2;
            int LA3_0 = input.LA(1);

            if ( (LA3_0==11) ) {
                alt3=1;
            }
            switch (alt3) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:5:3: 'end model'
                    {
                    match(input,11,FOLLOW_11_in_model49); 

                    }
                    break;

            }

            match(input,EOF,FOLLOW_EOF_in_model53); 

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
    // $ANTLR end "model"


    // $ANTLR start "absolutetime"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:7:1: absolutetime : 'absolutetime' '[' integerstring ( ',' integerstring )* ']' ;
    public final void absolutetime() throws RecognitionException {
        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:8:2: ( 'absolutetime' '[' integerstring ( ',' integerstring )* ']' )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:8:4: 'absolutetime' '[' integerstring ( ',' integerstring )* ']'
            {
            match(input,12,FOLLOW_12_in_absolutetime62); 
            match(input,13,FOLLOW_13_in_absolutetime64); 
            pushFollow(FOLLOW_integerstring_in_absolutetime66);
            integerstring();

            state._fsp--;

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:8:37: ( ',' integerstring )*
            loop4:
            do {
                int alt4=2;
                int LA4_0 = input.LA(1);

                if ( (LA4_0==14) ) {
                    alt4=1;
                }


                switch (alt4) {
            	case 1 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:8:38: ',' integerstring
            	    {
            	    match(input,14,FOLLOW_14_in_absolutetime69); 
            	    pushFollow(FOLLOW_integerstring_in_absolutetime71);
            	    integerstring();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop4;
                }
            } while (true);

            match(input,15,FOLLOW_15_in_absolutetime75); 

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
    // $ANTLR end "absolutetime"


    // $ANTLR start "criteria"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:10:1: criteria : 'criteria' stateName= STRING (desc= description )? ( 'minimize' | 'maximize' ) ( 'epsilon' weight )? ( 'alpha' weight )? '.' ;
    public final void criteria() throws RecognitionException {
        Token stateName=null;

        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:11:2: ( 'criteria' stateName= STRING (desc= description )? ( 'minimize' | 'maximize' ) ( 'epsilon' weight )? ( 'alpha' weight )? '.' )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:11:4: 'criteria' stateName= STRING (desc= description )? ( 'minimize' | 'maximize' ) ( 'epsilon' weight )? ( 'alpha' weight )? '.'
            {
            match(input,16,FOLLOW_16_in_criteria85); 
            stateName=(Token)match(input,STRING,FOLLOW_STRING_in_criteria89); 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:11:32: (desc= description )?
            int alt5=2;
            int LA5_0 = input.LA(1);

            if ( (LA5_0==98) ) {
                alt5=1;
            }
            switch (alt5) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:11:33: desc= description
                    {
                    pushFollow(FOLLOW_description_in_criteria94);
                    description();

                    state._fsp--;


                    }
                    break;

            }

            if ( (input.LA(1)>=17 && input.LA(1)<=18) ) {
                input.consume();
                state.errorRecovery=false;
            }
            else {
                MismatchedSetException mse = new MismatchedSetException(null,input);
                throw mse;
            }

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:11:76: ( 'epsilon' weight )?
            int alt6=2;
            int LA6_0 = input.LA(1);

            if ( (LA6_0==19) ) {
                alt6=1;
            }
            switch (alt6) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:11:77: 'epsilon' weight
                    {
                    match(input,19,FOLLOW_19_in_criteria105); 
                    pushFollow(FOLLOW_weight_in_criteria107);
                    weight();

                    state._fsp--;


                    }
                    break;

            }

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:11:96: ( 'alpha' weight )?
            int alt7=2;
            int LA7_0 = input.LA(1);

            if ( (LA7_0==20) ) {
                alt7=1;
            }
            switch (alt7) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:11:97: 'alpha' weight
                    {
                    match(input,20,FOLLOW_20_in_criteria112); 
                    pushFollow(FOLLOW_weight_in_criteria114);
                    weight();

                    state._fsp--;


                    }
                    break;

            }

            match(input,21,FOLLOW_21_in_criteria118); 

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
    // $ANTLR end "criteria"


    // $ANTLR start "structure"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:13:1: structure : 'structure' stateName= STRING ( structuredcloud )? ( description )? ( currentStructure )? '.' ;
    public final void structure() throws RecognitionException {
        Token stateName=null;

        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:13:11: ( 'structure' stateName= STRING ( structuredcloud )? ( description )? ( currentStructure )? '.' )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:13:13: 'structure' stateName= STRING ( structuredcloud )? ( description )? ( currentStructure )? '.'
            {
            match(input,22,FOLLOW_22_in_structure126); 
            stateName=(Token)match(input,STRING,FOLLOW_STRING_in_structure130); 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:13:42: ( structuredcloud )?
            int alt8=2;
            int LA8_0 = input.LA(1);

            if ( (LA8_0==30) ) {
                alt8=1;
            }
            switch (alt8) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:13:43: structuredcloud
                    {
                    pushFollow(FOLLOW_structuredcloud_in_structure133);
                    structuredcloud();

                    state._fsp--;


                    }
                    break;

            }

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:13:61: ( description )?
            int alt9=2;
            int LA9_0 = input.LA(1);

            if ( (LA9_0==98) ) {
                alt9=1;
            }
            switch (alt9) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:13:62: description
                    {
                    pushFollow(FOLLOW_description_in_structure138);
                    description();

                    state._fsp--;


                    }
                    break;

            }

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:14:2: ( currentStructure )?
            int alt10=2;
            int LA10_0 = input.LA(1);

            if ( (LA10_0==10) ) {
                alt10=1;
            }
            switch (alt10) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:14:4: currentStructure
                    {
                    pushFollow(FOLLOW_currentStructure_in_structure146);
                    currentStructure();

                    state._fsp--;


                    }
                    break;

            }

            match(input,21,FOLLOW_21_in_structure150); 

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
    // $ANTLR end "structure"


    // $ANTLR start "currentStructure"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:16:1: currentStructure : 'current' 'according' 'to' stakeholderName= STRING ( ',' stakeholderName2= STRING )* ( 'with' prob= likelihood )? ;
    public final void currentStructure() throws RecognitionException {
        Token stakeholderName=null;
        Token stakeholderName2=null;

        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:16:18: ( 'current' 'according' 'to' stakeholderName= STRING ( ',' stakeholderName2= STRING )* ( 'with' prob= likelihood )? )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:16:20: 'current' 'according' 'to' stakeholderName= STRING ( ',' stakeholderName2= STRING )* ( 'with' prob= likelihood )?
            {
            match(input,10,FOLLOW_10_in_currentStructure158); 
            match(input,23,FOLLOW_23_in_currentStructure160); 
            match(input,24,FOLLOW_24_in_currentStructure162); 
            stakeholderName=(Token)match(input,STRING,FOLLOW_STRING_in_currentStructure166); 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:16:70: ( ',' stakeholderName2= STRING )*
            loop11:
            do {
                int alt11=2;
                int LA11_0 = input.LA(1);

                if ( (LA11_0==14) ) {
                    alt11=1;
                }


                switch (alt11) {
            	case 1 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:16:71: ',' stakeholderName2= STRING
            	    {
            	    match(input,14,FOLLOW_14_in_currentStructure169); 
            	    stakeholderName2=(Token)match(input,STRING,FOLLOW_STRING_in_currentStructure173); 

            	    }
            	    break;

            	default :
            	    break loop11;
                }
            } while (true);

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:17:3: ( 'with' prob= likelihood )?
            int alt12=2;
            int LA12_0 = input.LA(1);

            if ( (LA12_0==25) ) {
                alt12=1;
            }
            switch (alt12) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:17:4: 'with' prob= likelihood
                    {
                    match(input,25,FOLLOW_25_in_currentStructure180); 
                    pushFollow(FOLLOW_likelihood_in_currentStructure184);
                    likelihood();

                    state._fsp--;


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
        return ;
    }
    // $ANTLR end "currentStructure"


    // $ANTLR start "observation"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:19:1: observation : 'observation' observationName= STRING (desc= description )? ( 'current' observerClause )? '.' ;
    public final void observation() throws RecognitionException {
        Token observationName=null;

        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:19:13: ( 'observation' observationName= STRING (desc= description )? ( 'current' observerClause )? '.' )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:19:15: 'observation' observationName= STRING (desc= description )? ( 'current' observerClause )? '.'
            {
            match(input,26,FOLLOW_26_in_observation196); 
            observationName=(Token)match(input,STRING,FOLLOW_STRING_in_observation200); 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:19:52: (desc= description )?
            int alt13=2;
            int LA13_0 = input.LA(1);

            if ( (LA13_0==98) ) {
                alt13=1;
            }
            switch (alt13) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:19:53: desc= description
                    {
                    pushFollow(FOLLOW_description_in_observation205);
                    description();

                    state._fsp--;


                    }
                    break;

            }

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:19:73: ( 'current' observerClause )?
            int alt14=2;
            int LA14_0 = input.LA(1);

            if ( (LA14_0==10) ) {
                alt14=1;
            }
            switch (alt14) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:19:74: 'current' observerClause
                    {
                    match(input,10,FOLLOW_10_in_observation211); 
                    pushFollow(FOLLOW_observerClause_in_observation213);
                    observerClause();

                    state._fsp--;


                    }
                    break;

            }

            match(input,21,FOLLOW_21_in_observation218); 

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
    // $ANTLR end "observation"


    // $ANTLR start "impact"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:21:1: impact : 'impact' impactName= STRING (desc= description )? magnitude crit= STRING 'to' stakeholderName= STRING 'if' ce= cloudexpression ( 'when' temporalExpression )? ( 'according' 'to' observerName= STRING ( ',' observerName2= STRING )* )? '.' ;
    public final void impact() throws RecognitionException {
        Token impactName=null;
        Token crit=null;
        Token stakeholderName=null;
        Token observerName=null;
        Token observerName2=null;

        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:21:9: ( 'impact' impactName= STRING (desc= description )? magnitude crit= STRING 'to' stakeholderName= STRING 'if' ce= cloudexpression ( 'when' temporalExpression )? ( 'according' 'to' observerName= STRING ( ',' observerName2= STRING )* )? '.' )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:22:2: 'impact' impactName= STRING (desc= description )? magnitude crit= STRING 'to' stakeholderName= STRING 'if' ce= cloudexpression ( 'when' temporalExpression )? ( 'according' 'to' observerName= STRING ( ',' observerName2= STRING )* )? '.'
            {
            match(input,27,FOLLOW_27_in_impact229); 
            impactName=(Token)match(input,STRING,FOLLOW_STRING_in_impact233); 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:22:29: (desc= description )?
            int alt15=2;
            int LA15_0 = input.LA(1);

            if ( (LA15_0==98) ) {
                alt15=1;
            }
            switch (alt15) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:22:30: desc= description
                    {
                    pushFollow(FOLLOW_description_in_impact238);
                    description();

                    state._fsp--;


                    }
                    break;

            }

            pushFollow(FOLLOW_magnitude_in_impact242);
            magnitude();

            state._fsp--;

            crit=(Token)match(input,STRING,FOLLOW_STRING_in_impact246); 
            match(input,24,FOLLOW_24_in_impact248); 
            stakeholderName=(Token)match(input,STRING,FOLLOW_STRING_in_impact252); 
            match(input,28,FOLLOW_28_in_impact256); 
            pushFollow(FOLLOW_cloudexpression_in_impact260);
            cloudexpression();

            state._fsp--;

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:23:26: ( 'when' temporalExpression )?
            int alt16=2;
            int LA16_0 = input.LA(1);

            if ( (LA16_0==29) ) {
                alt16=1;
            }
            switch (alt16) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:23:27: 'when' temporalExpression
                    {
                    match(input,29,FOLLOW_29_in_impact263); 
                    pushFollow(FOLLOW_temporalExpression_in_impact265);
                    temporalExpression();

                    state._fsp--;


                    }
                    break;

            }

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:24:2: ( 'according' 'to' observerName= STRING ( ',' observerName2= STRING )* )?
            int alt18=2;
            int LA18_0 = input.LA(1);

            if ( (LA18_0==23) ) {
                alt18=1;
            }
            switch (alt18) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:24:3: 'according' 'to' observerName= STRING ( ',' observerName2= STRING )*
                    {
                    match(input,23,FOLLOW_23_in_impact271); 
                    match(input,24,FOLLOW_24_in_impact273); 
                    observerName=(Token)match(input,STRING,FOLLOW_STRING_in_impact277); 
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:24:40: ( ',' observerName2= STRING )*
                    loop17:
                    do {
                        int alt17=2;
                        int LA17_0 = input.LA(1);

                        if ( (LA17_0==14) ) {
                            alt17=1;
                        }


                        switch (alt17) {
                    	case 1 :
                    	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:24:41: ',' observerName2= STRING
                    	    {
                    	    match(input,14,FOLLOW_14_in_impact280); 
                    	    observerName2=(Token)match(input,STRING,FOLLOW_STRING_in_impact284); 

                    	    }
                    	    break;

                    	default :
                    	    break loop17;
                        }
                    } while (true);


                    }
                    break;

            }

            match(input,21,FOLLOW_21_in_impact291); 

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
    // $ANTLR end "impact"


    // $ANTLR start "cloudexpression"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:26:1: cloudexpression : '(' (va= var | child= cloudexpression | tag= STRING ( ':' valueExpression )? ) ')' ;
    public final void cloudexpression() throws RecognitionException {
        Token tag=null;

        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:26:17: ( '(' (va= var | child= cloudexpression | tag= STRING ( ':' valueExpression )? ) ')' )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:26:19: '(' (va= var | child= cloudexpression | tag= STRING ( ':' valueExpression )? ) ')'
            {
            match(input,30,FOLLOW_30_in_cloudexpression299); 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:26:23: (va= var | child= cloudexpression | tag= STRING ( ':' valueExpression )? )
            int alt20=3;
            switch ( input.LA(1) ) {
            case VARIABLE:
                {
                alt20=1;
                }
                break;
            case 30:
                {
                alt20=2;
                }
                break;
            case STRING:
                {
                alt20=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 20, 0, input);

                throw nvae;
            }

            switch (alt20) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:26:24: va= var
                    {
                    pushFollow(FOLLOW_var_in_cloudexpression304);
                    var();

                    state._fsp--;


                    }
                    break;
                case 2 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:26:34: child= cloudexpression
                    {
                    pushFollow(FOLLOW_cloudexpression_in_cloudexpression311);
                    cloudexpression();

                    state._fsp--;


                    }
                    break;
                case 3 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:26:59: tag= STRING ( ':' valueExpression )?
                    {
                    tag=(Token)match(input,STRING,FOLLOW_STRING_in_cloudexpression318); 
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:26:70: ( ':' valueExpression )?
                    int alt19=2;
                    int LA19_0 = input.LA(1);

                    if ( (LA19_0==31) ) {
                        alt19=1;
                    }
                    switch (alt19) {
                        case 1 :
                            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:26:71: ':' valueExpression
                            {
                            match(input,31,FOLLOW_31_in_cloudexpression321); 
                            pushFollow(FOLLOW_valueExpression_in_cloudexpression323);
                            valueExpression();

                            state._fsp--;


                            }
                            break;

                    }


                    }
                    break;

            }

            match(input,32,FOLLOW_32_in_cloudexpression329); 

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
    // $ANTLR end "cloudexpression"


    // $ANTLR start "valueExpression"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:28:1: valueExpression : ( '<' | '>' | '=' | '<>' ) weight ;
    public final void valueExpression() throws RecognitionException {
        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:28:17: ( ( '<' | '>' | '=' | '<>' ) weight )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:28:19: ( '<' | '>' | '=' | '<>' ) weight
            {
            if ( (input.LA(1)>=33 && input.LA(1)<=36) ) {
                input.consume();
                state.errorRecovery=false;
            }
            else {
                MismatchedSetException mse = new MismatchedSetException(null,input);
                throw mse;
            }

            pushFollow(FOLLOW_weight_in_valueExpression347);
            weight();

            state._fsp--;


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
    // $ANTLR end "valueExpression"


    // $ANTLR start "magnitude"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:30:1: magnitude : ( qualMagnitude | quantMagnitude ) ;
    public final void magnitude() throws RecognitionException {
        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:31:2: ( ( qualMagnitude | quantMagnitude ) )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:31:4: ( qualMagnitude | quantMagnitude )
            {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:31:4: ( qualMagnitude | quantMagnitude )
            int alt21=2;
            int LA21_0 = input.LA(1);

            if ( ((LA21_0>=79 && LA21_0<=86)) ) {
                alt21=1;
            }
            else if ( (LA21_0==INTEGER||LA21_0==21||LA21_0==57) ) {
                alt21=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 21, 0, input);

                throw nvae;
            }
            switch (alt21) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:31:5: qualMagnitude
                    {
                    pushFollow(FOLLOW_qualMagnitude_in_magnitude358);
                    qualMagnitude();

                    state._fsp--;


                    }
                    break;
                case 2 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:31:19: quantMagnitude
                    {
                    pushFollow(FOLLOW_quantMagnitude_in_magnitude360);
                    quantMagnitude();

                    state._fsp--;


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
        return ;
    }
    // $ANTLR end "magnitude"


    // $ANTLR start "quantMagnitude"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:33:1: quantMagnitude : ( weight ) ;
    public final void quantMagnitude() throws RecognitionException {
        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:33:17: ( ( weight ) )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:33:19: ( weight )
            {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:33:19: ( weight )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:33:20: weight
            {
            pushFollow(FOLLOW_weight_in_quantMagnitude371);
            weight();

            state._fsp--;


            }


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
    // $ANTLR end "quantMagnitude"


    // $ANTLR start "temporalExpression"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:35:1: temporalExpression : STRING absolutetime ;
    public final void temporalExpression() throws RecognitionException {
        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:36:2: ( STRING absolutetime )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:36:4: STRING absolutetime
            {
            match(input,STRING,FOLLOW_STRING_in_temporalExpression384); 
            pushFollow(FOLLOW_absolutetime_in_temporalExpression387);
            absolutetime();

            state._fsp--;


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
    // $ANTLR end "temporalExpression"


    // $ANTLR start "stakeholder"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:38:1: stakeholder : 'stakeholder' stakeholderName= STRING ( structuredcloud )? ( description )? ( 'current' 'according' 'to' stakeholderName= STRING ( ',' stakeholderName2= STRING )* )? '.' ;
    public final void stakeholder() throws RecognitionException {
        Token stakeholderName=null;
        Token stakeholderName2=null;

        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:39:2: ( 'stakeholder' stakeholderName= STRING ( structuredcloud )? ( description )? ( 'current' 'according' 'to' stakeholderName= STRING ( ',' stakeholderName2= STRING )* )? '.' )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:39:4: 'stakeholder' stakeholderName= STRING ( structuredcloud )? ( description )? ( 'current' 'according' 'to' stakeholderName= STRING ( ',' stakeholderName2= STRING )* )? '.'
            {
            match(input,37,FOLLOW_37_in_stakeholder396); 
            stakeholderName=(Token)match(input,STRING,FOLLOW_STRING_in_stakeholder400); 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:39:41: ( structuredcloud )?
            int alt22=2;
            int LA22_0 = input.LA(1);

            if ( (LA22_0==30) ) {
                alt22=1;
            }
            switch (alt22) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:39:42: structuredcloud
                    {
                    pushFollow(FOLLOW_structuredcloud_in_stakeholder403);
                    structuredcloud();

                    state._fsp--;


                    }
                    break;

            }

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:39:60: ( description )?
            int alt23=2;
            int LA23_0 = input.LA(1);

            if ( (LA23_0==98) ) {
                alt23=1;
            }
            switch (alt23) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:39:61: description
                    {
                    pushFollow(FOLLOW_description_in_stakeholder408);
                    description();

                    state._fsp--;


                    }
                    break;

            }

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:40:2: ( 'current' 'according' 'to' stakeholderName= STRING ( ',' stakeholderName2= STRING )* )?
            int alt25=2;
            int LA25_0 = input.LA(1);

            if ( (LA25_0==10) ) {
                alt25=1;
            }
            switch (alt25) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:40:3: 'current' 'according' 'to' stakeholderName= STRING ( ',' stakeholderName2= STRING )*
                    {
                    match(input,10,FOLLOW_10_in_stakeholder415); 
                    match(input,23,FOLLOW_23_in_stakeholder417); 
                    match(input,24,FOLLOW_24_in_stakeholder419); 
                    stakeholderName=(Token)match(input,STRING,FOLLOW_STRING_in_stakeholder423); 
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:40:53: ( ',' stakeholderName2= STRING )*
                    loop24:
                    do {
                        int alt24=2;
                        int LA24_0 = input.LA(1);

                        if ( (LA24_0==14) ) {
                            alt24=1;
                        }


                        switch (alt24) {
                    	case 1 :
                    	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:40:54: ',' stakeholderName2= STRING
                    	    {
                    	    match(input,14,FOLLOW_14_in_stakeholder426); 
                    	    stakeholderName2=(Token)match(input,STRING,FOLLOW_STRING_in_stakeholder430); 

                    	    }
                    	    break;

                    	default :
                    	    break loop24;
                        }
                    } while (true);


                    }
                    break;

            }

            match(input,21,FOLLOW_21_in_stakeholder437); 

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
    // $ANTLR end "stakeholder"


    // $ANTLR start "action"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:42:1: action : 'action' actionName= STRING (desc= description )? ( 'typically' duration )? '.' ;
    public final void action() throws RecognitionException {
        Token actionName=null;

        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:42:9: ( 'action' actionName= STRING (desc= description )? ( 'typically' duration )? '.' )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:42:11: 'action' actionName= STRING (desc= description )? ( 'typically' duration )? '.'
            {
            match(input,38,FOLLOW_38_in_action446); 
            actionName=(Token)match(input,STRING,FOLLOW_STRING_in_action450); 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:42:39: (desc= description )?
            int alt26=2;
            int LA26_0 = input.LA(1);

            if ( (LA26_0==98) ) {
                alt26=1;
            }
            switch (alt26) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:42:40: desc= description
                    {
                    pushFollow(FOLLOW_description_in_action456);
                    description();

                    state._fsp--;


                    }
                    break;

            }

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:42:60: ( 'typically' duration )?
            int alt27=2;
            int LA27_0 = input.LA(1);

            if ( (LA27_0==39) ) {
                alt27=1;
            }
            switch (alt27) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:42:61: 'typically' duration
                    {
                    match(input,39,FOLLOW_39_in_action462); 
                    pushFollow(FOLLOW_duration_in_action464);
                    duration();

                    state._fsp--;


                    }
                    break;

            }

            match(input,21,FOLLOW_21_in_action468); 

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
    // $ANTLR end "action"


    // $ANTLR start "sense"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:44:1: sense : 'observe' name= STRING observationName= STRING 'when' stateName= STRING ( 'with' prob= likelihood )? 'according' 'to' stakeholderName= STRING '.' ;
    public final void sense() throws RecognitionException {
        Token name=null;
        Token observationName=null;
        Token stateName=null;
        Token stakeholderName=null;

        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:44:8: ( 'observe' name= STRING observationName= STRING 'when' stateName= STRING ( 'with' prob= likelihood )? 'according' 'to' stakeholderName= STRING '.' )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:45:2: 'observe' name= STRING observationName= STRING 'when' stateName= STRING ( 'with' prob= likelihood )? 'according' 'to' stakeholderName= STRING '.'
            {
            match(input,40,FOLLOW_40_in_sense480); 
            name=(Token)match(input,STRING,FOLLOW_STRING_in_sense484); 
            observationName=(Token)match(input,STRING,FOLLOW_STRING_in_sense488); 
            match(input,29,FOLLOW_29_in_sense490); 
            stateName=(Token)match(input,STRING,FOLLOW_STRING_in_sense494); 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:45:71: ( 'with' prob= likelihood )?
            int alt28=2;
            int LA28_0 = input.LA(1);

            if ( (LA28_0==25) ) {
                alt28=1;
            }
            switch (alt28) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:45:72: 'with' prob= likelihood
                    {
                    match(input,25,FOLLOW_25_in_sense497); 
                    pushFollow(FOLLOW_likelihood_in_sense501);
                    likelihood();

                    state._fsp--;


                    }
                    break;

            }

            match(input,23,FOLLOW_23_in_sense507); 
            match(input,24,FOLLOW_24_in_sense509); 
            stakeholderName=(Token)match(input,STRING,FOLLOW_STRING_in_sense513); 
            match(input,21,FOLLOW_21_in_sense515); 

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
    // $ANTLR end "sense"


    // $ANTLR start "event"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:48:1: event : 'event' eventName= STRING 'if' orc= orclause 'then' var c1= consequence ( 'and' var c2= consequence )* ( 'with' prob= likelihood )? observerClause '.' ;
    public final void event() throws RecognitionException {
        Token eventName=null;

        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:48:7: ( 'event' eventName= STRING 'if' orc= orclause 'then' var c1= consequence ( 'and' var c2= consequence )* ( 'with' prob= likelihood )? observerClause '.' )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:49:2: 'event' eventName= STRING 'if' orc= orclause 'then' var c1= consequence ( 'and' var c2= consequence )* ( 'with' prob= likelihood )? observerClause '.'
            {
            match(input,41,FOLLOW_41_in_event525); 
            eventName=(Token)match(input,STRING,FOLLOW_STRING_in_event529); 
            match(input,28,FOLLOW_28_in_event534); 
            pushFollow(FOLLOW_orclause_in_event538);
            orclause();

            state._fsp--;

            match(input,42,FOLLOW_42_in_event543); 
            pushFollow(FOLLOW_var_in_event545);
            var();

            state._fsp--;

            pushFollow(FOLLOW_consequence_in_event549);
            consequence();

            state._fsp--;

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:52:2: ( 'and' var c2= consequence )*
            loop29:
            do {
                int alt29=2;
                int LA29_0 = input.LA(1);

                if ( (LA29_0==43) ) {
                    alt29=1;
                }


                switch (alt29) {
            	case 1 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:52:3: 'and' var c2= consequence
            	    {
            	    match(input,43,FOLLOW_43_in_event554); 
            	    pushFollow(FOLLOW_var_in_event557);
            	    var();

            	    state._fsp--;

            	    pushFollow(FOLLOW_consequence_in_event561);
            	    consequence();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop29;
                }
            } while (true);

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:53:3: ( 'with' prob= likelihood )?
            int alt30=2;
            int LA30_0 = input.LA(1);

            if ( (LA30_0==25) ) {
                alt30=1;
            }
            switch (alt30) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:53:4: 'with' prob= likelihood
                    {
                    match(input,25,FOLLOW_25_in_event569); 
                    pushFollow(FOLLOW_likelihood_in_event573);
                    likelihood();

                    state._fsp--;


                    }
                    break;

            }

            pushFollow(FOLLOW_observerClause_in_event580);
            observerClause();

            state._fsp--;

            match(input,21,FOLLOW_21_in_event583); 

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
    // $ANTLR end "event"


    // $ANTLR start "dependence"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:57:1: dependence : 'depending' name= STRING 'on' (compositeVaryingEvent= jointDependenceTerm | singleVaryingEvent= STRING ) ( 'mututally' )? ( 'exclusive' | 'independent' | likelihood ) (compositeVaryingEvent= jointDependenceTerm | singleVaryingEvent= STRING ) observerClause '.' ;
    public final void dependence() throws RecognitionException {
        Token name=null;
        Token singleVaryingEvent=null;

        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:58:2: ( 'depending' name= STRING 'on' (compositeVaryingEvent= jointDependenceTerm | singleVaryingEvent= STRING ) ( 'mututally' )? ( 'exclusive' | 'independent' | likelihood ) (compositeVaryingEvent= jointDependenceTerm | singleVaryingEvent= STRING ) observerClause '.' )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:58:4: 'depending' name= STRING 'on' (compositeVaryingEvent= jointDependenceTerm | singleVaryingEvent= STRING ) ( 'mututally' )? ( 'exclusive' | 'independent' | likelihood ) (compositeVaryingEvent= jointDependenceTerm | singleVaryingEvent= STRING ) observerClause '.'
            {
            match(input,44,FOLLOW_44_in_dependence594); 
            name=(Token)match(input,STRING,FOLLOW_STRING_in_dependence598); 
            match(input,45,FOLLOW_45_in_dependence600); 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:59:2: (compositeVaryingEvent= jointDependenceTerm | singleVaryingEvent= STRING )
            int alt31=2;
            int LA31_0 = input.LA(1);

            if ( (LA31_0==49) ) {
                alt31=1;
            }
            else if ( (LA31_0==STRING) ) {
                alt31=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 31, 0, input);

                throw nvae;
            }
            switch (alt31) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:59:3: compositeVaryingEvent= jointDependenceTerm
                    {
                    pushFollow(FOLLOW_jointDependenceTerm_in_dependence607);
                    jointDependenceTerm();

                    state._fsp--;


                    }
                    break;
                case 2 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:59:47: singleVaryingEvent= STRING
                    {
                    singleVaryingEvent=(Token)match(input,STRING,FOLLOW_STRING_in_dependence613); 

                    }
                    break;

            }

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:60:3: ( 'mututally' )?
            int alt32=2;
            int LA32_0 = input.LA(1);

            if ( (LA32_0==46) ) {
                alt32=1;
            }
            switch (alt32) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:60:4: 'mututally'
                    {
                    match(input,46,FOLLOW_46_in_dependence621); 

                    }
                    break;

            }

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:60:18: ( 'exclusive' | 'independent' | likelihood )
            int alt33=3;
            switch ( input.LA(1) ) {
            case 47:
                {
                alt33=1;
                }
                break;
            case 48:
                {
                alt33=2;
                }
                break;
            case 78:
            case 81:
            case 82:
            case 83:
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
                alt33=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 33, 0, input);

                throw nvae;
            }

            switch (alt33) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:60:19: 'exclusive'
                    {
                    match(input,47,FOLLOW_47_in_dependence626); 

                    }
                    break;
                case 2 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:60:31: 'independent'
                    {
                    match(input,48,FOLLOW_48_in_dependence628); 

                    }
                    break;
                case 3 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:60:47: likelihood
                    {
                    pushFollow(FOLLOW_likelihood_in_dependence632);
                    likelihood();

                    state._fsp--;


                    }
                    break;

            }

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:61:2: (compositeVaryingEvent= jointDependenceTerm | singleVaryingEvent= STRING )
            int alt34=2;
            int LA34_0 = input.LA(1);

            if ( (LA34_0==49) ) {
                alt34=1;
            }
            else if ( (LA34_0==STRING) ) {
                alt34=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 34, 0, input);

                throw nvae;
            }
            switch (alt34) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:61:3: compositeVaryingEvent= jointDependenceTerm
                    {
                    pushFollow(FOLLOW_jointDependenceTerm_in_dependence640);
                    jointDependenceTerm();

                    state._fsp--;


                    }
                    break;
                case 2 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:61:47: singleVaryingEvent= STRING
                    {
                    singleVaryingEvent=(Token)match(input,STRING,FOLLOW_STRING_in_dependence646); 

                    }
                    break;

            }

            pushFollow(FOLLOW_observerClause_in_dependence652);
            observerClause();

            state._fsp--;

            match(input,21,FOLLOW_21_in_dependence655); 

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
    // $ANTLR end "dependence"


    // $ANTLR start "jointDependenceTerm"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:65:1: jointDependenceTerm : 'joint' '[' varyingEvent= STRING ( ',' varyingEvent2= STRING )* ']' ;
    public final void jointDependenceTerm() throws RecognitionException {
        Token varyingEvent=null;
        Token varyingEvent2=null;

        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:66:2: ( 'joint' '[' varyingEvent= STRING ( ',' varyingEvent2= STRING )* ']' )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:66:4: 'joint' '[' varyingEvent= STRING ( ',' varyingEvent2= STRING )* ']'
            {
            match(input,49,FOLLOW_49_in_jointDependenceTerm664); 
            match(input,13,FOLLOW_13_in_jointDependenceTerm666); 
            varyingEvent=(Token)match(input,STRING,FOLLOW_STRING_in_jointDependenceTerm670); 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:66:36: ( ',' varyingEvent2= STRING )*
            loop35:
            do {
                int alt35=2;
                int LA35_0 = input.LA(1);

                if ( (LA35_0==14) ) {
                    alt35=1;
                }


                switch (alt35) {
            	case 1 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:66:37: ',' varyingEvent2= STRING
            	    {
            	    match(input,14,FOLLOW_14_in_jointDependenceTerm673); 
            	    varyingEvent2=(Token)match(input,STRING,FOLLOW_STRING_in_jointDependenceTerm677); 

            	    }
            	    break;

            	default :
            	    break loop35;
                }
            } while (true);

            match(input,15,FOLLOW_15_in_jointDependenceTerm681); 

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
    // $ANTLR end "jointDependenceTerm"


    // $ANTLR start "consequence"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:68:1: consequence : ( ( 'becomes' result= structuredcloud ( 'from' from= structuredcloud )? ) | 'stops' 'being' result2= structuredcloud | 'shifts' cloudMathExpr ( ',' cloudMathExpr )* ) ( 'within' duration )? ;
    public final void consequence() throws RecognitionException {
        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:68:13: ( ( ( 'becomes' result= structuredcloud ( 'from' from= structuredcloud )? ) | 'stops' 'being' result2= structuredcloud | 'shifts' cloudMathExpr ( ',' cloudMathExpr )* ) ( 'within' duration )? )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:69:2: ( ( 'becomes' result= structuredcloud ( 'from' from= structuredcloud )? ) | 'stops' 'being' result2= structuredcloud | 'shifts' cloudMathExpr ( ',' cloudMathExpr )* ) ( 'within' duration )?
            {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:69:2: ( ( 'becomes' result= structuredcloud ( 'from' from= structuredcloud )? ) | 'stops' 'being' result2= structuredcloud | 'shifts' cloudMathExpr ( ',' cloudMathExpr )* )
            int alt38=3;
            switch ( input.LA(1) ) {
            case 50:
                {
                alt38=1;
                }
                break;
            case 52:
                {
                alt38=2;
                }
                break;
            case 54:
                {
                alt38=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 38, 0, input);

                throw nvae;
            }

            switch (alt38) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:69:3: ( 'becomes' result= structuredcloud ( 'from' from= structuredcloud )? )
                    {
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:69:3: ( 'becomes' result= structuredcloud ( 'from' from= structuredcloud )? )
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:69:4: 'becomes' result= structuredcloud ( 'from' from= structuredcloud )?
                    {
                    match(input,50,FOLLOW_50_in_consequence695); 
                    pushFollow(FOLLOW_structuredcloud_in_consequence699);
                    structuredcloud();

                    state._fsp--;

                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:70:3: ( 'from' from= structuredcloud )?
                    int alt36=2;
                    int LA36_0 = input.LA(1);

                    if ( (LA36_0==51) ) {
                        alt36=1;
                    }
                    switch (alt36) {
                        case 1 :
                            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:70:4: 'from' from= structuredcloud
                            {
                            match(input,51,FOLLOW_51_in_consequence705); 
                            pushFollow(FOLLOW_structuredcloud_in_consequence709);
                            structuredcloud();

                            state._fsp--;


                            }
                            break;

                    }


                    }


                    }
                    break;
                case 2 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:72:4: 'stops' 'being' result2= structuredcloud
                    {
                    match(input,52,FOLLOW_52_in_consequence721); 
                    match(input,53,FOLLOW_53_in_consequence723); 
                    pushFollow(FOLLOW_structuredcloud_in_consequence727);
                    structuredcloud();

                    state._fsp--;


                    }
                    break;
                case 3 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:73:4: 'shifts' cloudMathExpr ( ',' cloudMathExpr )*
                    {
                    match(input,54,FOLLOW_54_in_consequence732); 
                    pushFollow(FOLLOW_cloudMathExpr_in_consequence735);
                    cloudMathExpr();

                    state._fsp--;

                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:73:28: ( ',' cloudMathExpr )*
                    loop37:
                    do {
                        int alt37=2;
                        int LA37_0 = input.LA(1);

                        if ( (LA37_0==14) ) {
                            alt37=1;
                        }


                        switch (alt37) {
                    	case 1 :
                    	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:73:29: ',' cloudMathExpr
                    	    {
                    	    match(input,14,FOLLOW_14_in_consequence738); 
                    	    pushFollow(FOLLOW_cloudMathExpr_in_consequence740);
                    	    cloudMathExpr();

                    	    state._fsp--;


                    	    }
                    	    break;

                    	default :
                    	    break loop37;
                        }
                    } while (true);


                    }
                    break;

            }

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:74:2: ( 'within' duration )?
            int alt39=2;
            int LA39_0 = input.LA(1);

            if ( (LA39_0==55) ) {
                alt39=1;
            }
            switch (alt39) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:74:3: 'within' duration
                    {
                    match(input,55,FOLLOW_55_in_consequence747); 
                    pushFollow(FOLLOW_duration_in_consequence749);
                    duration();

                    state._fsp--;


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
        return ;
    }
    // $ANTLR end "consequence"


    // $ANTLR start "cloudMathExpr"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:76:1: cloudMathExpr : STRING '=' STRING ( '+' | '-' | '*' ) weight ;
    public final void cloudMathExpr() throws RecognitionException {
        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:76:15: ( STRING '=' STRING ( '+' | '-' | '*' ) weight )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:76:17: STRING '=' STRING ( '+' | '-' | '*' ) weight
            {
            match(input,STRING,FOLLOW_STRING_in_cloudMathExpr761); 
            match(input,35,FOLLOW_35_in_cloudMathExpr763); 
            match(input,STRING,FOLLOW_STRING_in_cloudMathExpr765); 
            if ( (input.LA(1)>=56 && input.LA(1)<=58) ) {
                input.consume();
                state.errorRecovery=false;
            }
            else {
                MismatchedSetException mse = new MismatchedSetException(null,input);
                throw mse;
            }

            pushFollow(FOLLOW_weight_in_cloudMathExpr775);
            weight();

            state._fsp--;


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
    // $ANTLR end "cloudMathExpr"


    // $ANTLR start "duration"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:78:1: duration : ( ( integerstring calendarUnits ( 'varying' duration )? ) | calendarUnits );
    public final void duration() throws RecognitionException {
        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:78:9: ( ( integerstring calendarUnits ( 'varying' duration )? ) | calendarUnits )
            int alt41=2;
            int LA41_0 = input.LA(1);

            if ( (LA41_0==INTEGER) ) {
                alt41=1;
            }
            else if ( ((LA41_0>=60 && LA41_0<=69)) ) {
                alt41=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 41, 0, input);

                throw nvae;
            }
            switch (alt41) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:78:11: ( integerstring calendarUnits ( 'varying' duration )? )
                    {
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:78:11: ( integerstring calendarUnits ( 'varying' duration )? )
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:78:12: integerstring calendarUnits ( 'varying' duration )?
                    {
                    pushFollow(FOLLOW_integerstring_in_duration785);
                    integerstring();

                    state._fsp--;

                    pushFollow(FOLLOW_calendarUnits_in_duration787);
                    calendarUnits();

                    state._fsp--;

                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:78:40: ( 'varying' duration )?
                    int alt40=2;
                    int LA40_0 = input.LA(1);

                    if ( (LA40_0==59) ) {
                        alt40=1;
                    }
                    switch (alt40) {
                        case 1 :
                            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:78:41: 'varying' duration
                            {
                            match(input,59,FOLLOW_59_in_duration790); 
                            pushFollow(FOLLOW_duration_in_duration792);
                            duration();

                            state._fsp--;


                            }
                            break;

                    }


                    }


                    }
                    break;
                case 2 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:78:65: calendarUnits
                    {
                    pushFollow(FOLLOW_calendarUnits_in_duration799);
                    calendarUnits();

                    state._fsp--;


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
        return ;
    }
    // $ANTLR end "duration"


    // $ANTLR start "calendarUnits"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:80:1: calendarUnits : ( 'nanoseconds' | 'milliseconds' | 'seconds' | 'minutes' | 'hours' | 'days' | 'years' | 'decades' | 'centuries' | 'millenia' ) ;
    public final void calendarUnits() throws RecognitionException {
        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:80:15: ( ( 'nanoseconds' | 'milliseconds' | 'seconds' | 'minutes' | 'hours' | 'days' | 'years' | 'decades' | 'centuries' | 'millenia' ) )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:80:17: ( 'nanoseconds' | 'milliseconds' | 'seconds' | 'minutes' | 'hours' | 'days' | 'years' | 'decades' | 'centuries' | 'millenia' )
            {
            if ( (input.LA(1)>=60 && input.LA(1)<=69) ) {
                input.consume();
                state.errorRecovery=false;
            }
            else {
                MismatchedSetException mse = new MismatchedSetException(null,input);
                throw mse;
            }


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
    // $ANTLR end "calendarUnits"


    // $ANTLR start "structuredcloud"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:82:1: structuredcloud : cloudchild ;
    public final void structuredcloud() throws RecognitionException {
        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:82:17: ( cloudchild )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:82:19: cloudchild
            {
            pushFollow(FOLLOW_cloudchild_in_structuredcloud835);
            cloudchild();

            state._fsp--;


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
    // $ANTLR end "structuredcloud"


    // $ANTLR start "cloudchild"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:84:1: cloudchild : '(' ( wt )* ( cloudchild )* ')' ;
    public final void cloudchild() throws RecognitionException {
        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:84:12: ( '(' ( wt )* ( cloudchild )* ')' )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:84:14: '(' ( wt )* ( cloudchild )* ')'
            {
            match(input,30,FOLLOW_30_in_cloudchild843); 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:84:18: ( wt )*
            loop42:
            do {
                int alt42=2;
                int LA42_0 = input.LA(1);

                if ( (LA42_0==STRING) ) {
                    alt42=1;
                }


                switch (alt42) {
            	case 1 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:84:19: wt
            	    {
            	    pushFollow(FOLLOW_wt_in_cloudchild846);
            	    wt();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop42;
                }
            } while (true);

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:84:24: ( cloudchild )*
            loop43:
            do {
                int alt43=2;
                int LA43_0 = input.LA(1);

                if ( (LA43_0==30) ) {
                    alt43=1;
                }


                switch (alt43) {
            	case 1 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:84:25: cloudchild
            	    {
            	    pushFollow(FOLLOW_cloudchild_in_cloudchild851);
            	    cloudchild();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop43;
                }
            } while (true);

            match(input,32,FOLLOW_32_in_cloudchild857); 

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
    // $ANTLR end "cloudchild"


    // $ANTLR start "wt"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:86:1: wt : STRING ( ':' weight )? ;
    public final void wt() throws RecognitionException {
        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:86:4: ( STRING ( ':' weight )? )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:86:6: STRING ( ':' weight )?
            {
            match(input,STRING,FOLLOW_STRING_in_wt865); 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:86:13: ( ':' weight )?
            int alt44=2;
            int LA44_0 = input.LA(1);

            if ( (LA44_0==31) ) {
                alt44=1;
            }
            switch (alt44) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:86:14: ':' weight
                    {
                    match(input,31,FOLLOW_31_in_wt868); 
                    pushFollow(FOLLOW_weight_in_wt870);
                    weight();

                    state._fsp--;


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
        return ;
    }
    // $ANTLR end "wt"


    // $ANTLR start "weight"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:88:1: weight : weightstring ;
    public final void weight() throws RecognitionException {
        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:88:8: ( weightstring )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:88:10: weightstring
            {
            pushFollow(FOLLOW_weightstring_in_weight882);
            weightstring();

            state._fsp--;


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
    // $ANTLR end "weight"


    // $ANTLR start "weightstring"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:90:1: weightstring : ( '-' )? ( ( ( INTEGER )+ ( '.' ( INTEGER )* )? ) | ( '.' ( INTEGER )+ ) ) ;
    public final void weightstring() throws RecognitionException {
        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:90:14: ( ( '-' )? ( ( ( INTEGER )+ ( '.' ( INTEGER )* )? ) | ( '.' ( INTEGER )+ ) ) )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:91:2: ( '-' )? ( ( ( INTEGER )+ ( '.' ( INTEGER )* )? ) | ( '.' ( INTEGER )+ ) )
            {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:91:2: ( '-' )?
            int alt45=2;
            int LA45_0 = input.LA(1);

            if ( (LA45_0==57) ) {
                alt45=1;
            }
            switch (alt45) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:91:3: '-'
                    {
                    match(input,57,FOLLOW_57_in_weightstring893); 

                    }
                    break;

            }

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:92:2: ( ( ( INTEGER )+ ( '.' ( INTEGER )* )? ) | ( '.' ( INTEGER )+ ) )
            int alt50=2;
            int LA50_0 = input.LA(1);

            if ( (LA50_0==INTEGER) ) {
                alt50=1;
            }
            else if ( (LA50_0==21) ) {
                alt50=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 50, 0, input);

                throw nvae;
            }
            switch (alt50) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:92:3: ( ( INTEGER )+ ( '.' ( INTEGER )* )? )
                    {
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:92:3: ( ( INTEGER )+ ( '.' ( INTEGER )* )? )
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:92:4: ( INTEGER )+ ( '.' ( INTEGER )* )?
                    {
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:92:4: ( INTEGER )+
                    int cnt46=0;
                    loop46:
                    do {
                        int alt46=2;
                        int LA46_0 = input.LA(1);

                        if ( (LA46_0==INTEGER) ) {
                            alt46=1;
                        }


                        switch (alt46) {
                    	case 1 :
                    	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:92:5: INTEGER
                    	    {
                    	    match(input,INTEGER,FOLLOW_INTEGER_in_weightstring902); 

                    	    }
                    	    break;

                    	default :
                    	    if ( cnt46 >= 1 ) break loop46;
                                EarlyExitException eee =
                                    new EarlyExitException(46, input);
                                throw eee;
                        }
                        cnt46++;
                    } while (true);

                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:92:16: ( '.' ( INTEGER )* )?
                    int alt48=2;
                    int LA48_0 = input.LA(1);

                    if ( (LA48_0==21) ) {
                        int LA48_1 = input.LA(2);

                        if ( ((LA48_1>=STRING && LA48_1<=INTEGER)||LA48_1==14||(LA48_1>=20 && LA48_1<=21)||LA48_1==23||LA48_1==25||(LA48_1>=29 && LA48_1<=30)||LA48_1==32||LA48_1==43||LA48_1==49||LA48_1==55) ) {
                            alt48=1;
                        }
                    }
                    switch (alt48) {
                        case 1 :
                            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:92:17: '.' ( INTEGER )*
                            {
                            match(input,21,FOLLOW_21_in_weightstring908); 
                            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:92:22: ( INTEGER )*
                            loop47:
                            do {
                                int alt47=2;
                                int LA47_0 = input.LA(1);

                                if ( (LA47_0==INTEGER) ) {
                                    alt47=1;
                                }


                                switch (alt47) {
                            	case 1 :
                            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:92:23: INTEGER
                            	    {
                            	    match(input,INTEGER,FOLLOW_INTEGER_in_weightstring912); 

                            	    }
                            	    break;

                            	default :
                            	    break loop47;
                                }
                            } while (true);


                            }
                            break;

                    }


                    }


                    }
                    break;
                case 2 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:93:4: ( '.' ( INTEGER )+ )
                    {
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:93:4: ( '.' ( INTEGER )+ )
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:93:5: '.' ( INTEGER )+
                    {
                    match(input,21,FOLLOW_21_in_weightstring925); 
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:93:10: ( INTEGER )+
                    int cnt49=0;
                    loop49:
                    do {
                        int alt49=2;
                        int LA49_0 = input.LA(1);

                        if ( (LA49_0==INTEGER) ) {
                            alt49=1;
                        }


                        switch (alt49) {
                    	case 1 :
                    	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:93:11: INTEGER
                    	    {
                    	    match(input,INTEGER,FOLLOW_INTEGER_in_weightstring929); 

                    	    }
                    	    break;

                    	default :
                    	    if ( cnt49 >= 1 ) break loop49;
                                EarlyExitException eee =
                                    new EarlyExitException(49, input);
                                throw eee;
                        }
                        cnt49++;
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
        return ;
    }
    // $ANTLR end "weightstring"


    // $ANTLR start "orclause"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:95:1: orclause : andclause ( 'or' andclause )* ;
    public final void orclause() throws RecognitionException {
        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:95:10: ( andclause ( 'or' andclause )* )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:95:12: andclause ( 'or' andclause )*
            {
            pushFollow(FOLLOW_andclause_in_orclause942);
            andclause();

            state._fsp--;

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:95:22: ( 'or' andclause )*
            loop51:
            do {
                int alt51=2;
                int LA51_0 = input.LA(1);

                if ( (LA51_0==70) ) {
                    alt51=1;
                }


                switch (alt51) {
            	case 1 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:95:23: 'or' andclause
            	    {
            	    match(input,70,FOLLOW_70_in_orclause945); 
            	    pushFollow(FOLLOW_andclause_in_orclause947);
            	    andclause();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop51;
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
    // $ANTLR end "orclause"


    // $ANTLR start "andclause"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:97:1: andclause : notclause ( 'and' notclause )* ;
    public final void andclause() throws RecognitionException {
        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:97:11: ( notclause ( 'and' notclause )* )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:97:13: notclause ( 'and' notclause )*
            {
            pushFollow(FOLLOW_notclause_in_andclause958);
            notclause();

            state._fsp--;

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:97:23: ( 'and' notclause )*
            loop52:
            do {
                int alt52=2;
                int LA52_0 = input.LA(1);

                if ( (LA52_0==43) ) {
                    alt52=1;
                }


                switch (alt52) {
            	case 1 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:97:24: 'and' notclause
            	    {
            	    match(input,43,FOLLOW_43_in_andclause961); 
            	    pushFollow(FOLLOW_notclause_in_andclause963);
            	    notclause();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop52;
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
    // $ANTLR end "andclause"


    // $ANTLR start "notclause"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:99:1: notclause : ( 'not' notclause | parenclause );
    public final void notclause() throws RecognitionException {
        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:99:11: ( 'not' notclause | parenclause )
            int alt53=2;
            int LA53_0 = input.LA(1);

            if ( (LA53_0==71) ) {
                alt53=1;
            }
            else if ( (LA53_0==VARIABLE||LA53_0==30||(LA53_0>=72 && LA53_0<=73)) ) {
                alt53=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 53, 0, input);

                throw nvae;
            }
            switch (alt53) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:99:13: 'not' notclause
                    {
                    match(input,71,FOLLOW_71_in_notclause974); 
                    pushFollow(FOLLOW_notclause_in_notclause976);
                    notclause();

                    state._fsp--;


                    }
                    break;
                case 2 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:99:31: parenclause
                    {
                    pushFollow(FOLLOW_parenclause_in_notclause980);
                    parenclause();

                    state._fsp--;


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
        return ;
    }
    // $ANTLR end "notclause"


    // $ANTLR start "parenclause"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:101:1: parenclause : ( '(' orclause ')' | condition | 'True' | 'False' );
    public final void parenclause() throws RecognitionException {
        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:101:13: ( '(' orclause ')' | condition | 'True' | 'False' )
            int alt54=4;
            switch ( input.LA(1) ) {
            case 30:
                {
                alt54=1;
                }
                break;
            case VARIABLE:
                {
                alt54=2;
                }
                break;
            case 72:
                {
                alt54=3;
                }
                break;
            case 73:
                {
                alt54=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 54, 0, input);

                throw nvae;
            }

            switch (alt54) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:101:15: '(' orclause ')'
                    {
                    match(input,30,FOLLOW_30_in_parenclause988); 
                    pushFollow(FOLLOW_orclause_in_parenclause990);
                    orclause();

                    state._fsp--;

                    match(input,32,FOLLOW_32_in_parenclause992); 

                    }
                    break;
                case 2 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:101:34: condition
                    {
                    pushFollow(FOLLOW_condition_in_parenclause996);
                    condition();

                    state._fsp--;


                    }
                    break;
                case 3 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:102:4: 'True'
                    {
                    match(input,72,FOLLOW_72_in_parenclause1002); 

                    }
                    break;
                case 4 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:102:13: 'False'
                    {
                    match(input,73,FOLLOW_73_in_parenclause1006); 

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
        return ;
    }
    // $ANTLR end "parenclause"


    // $ANTLR start "condition"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:104:1: condition : conditionalvariable ( STRING | '>' | '<' | '=' ) '[' ( value ( ',' value )* )? ']' ;
    public final void condition() throws RecognitionException {
        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:105:2: ( conditionalvariable ( STRING | '>' | '<' | '=' ) '[' ( value ( ',' value )* )? ']' )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:105:4: conditionalvariable ( STRING | '>' | '<' | '=' ) '[' ( value ( ',' value )* )? ']'
            {
            pushFollow(FOLLOW_conditionalvariable_in_condition1018);
            conditionalvariable();

            state._fsp--;

            if ( input.LA(1)==STRING||(input.LA(1)>=33 && input.LA(1)<=35) ) {
                input.consume();
                state.errorRecovery=false;
            }
            else {
                MismatchedSetException mse = new MismatchedSetException(null,input);
                throw mse;
            }

            match(input,13,FOLLOW_13_in_condition1033); 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:106:6: ( value ( ',' value )* )?
            int alt56=2;
            int LA56_0 = input.LA(1);

            if ( ((LA56_0>=STRING && LA56_0<=VARIABLE)) ) {
                alt56=1;
            }
            switch (alt56) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:106:7: value ( ',' value )*
                    {
                    pushFollow(FOLLOW_value_in_condition1036);
                    value();

                    state._fsp--;

                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:106:13: ( ',' value )*
                    loop55:
                    do {
                        int alt55=2;
                        int LA55_0 = input.LA(1);

                        if ( (LA55_0==14) ) {
                            alt55=1;
                        }


                        switch (alt55) {
                    	case 1 :
                    	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:106:14: ',' value
                    	    {
                    	    match(input,14,FOLLOW_14_in_condition1039); 
                    	    pushFollow(FOLLOW_value_in_condition1041);
                    	    value();

                    	    state._fsp--;


                    	    }
                    	    break;

                    	default :
                    	    break loop55;
                        }
                    } while (true);


                    }
                    break;

            }

            match(input,15,FOLLOW_15_in_condition1048); 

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
    // $ANTLR end "condition"


    // $ANTLR start "conditionalvariable"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:108:1: conditionalvariable : VARIABLE ;
    public final void conditionalvariable() throws RecognitionException {
        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:108:22: ( VARIABLE )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:108:24: VARIABLE
            {
            match(input,VARIABLE,FOLLOW_VARIABLE_in_conditionalvariable1057); 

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
    // $ANTLR end "conditionalvariable"


    // $ANTLR start "value"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:110:1: value : ( var | constant | integerstring );
    public final void value() throws RecognitionException {
        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:110:7: ( var | constant | integerstring )
            int alt57=3;
            switch ( input.LA(1) ) {
            case VARIABLE:
                {
                alt57=1;
                }
                break;
            case STRING:
                {
                alt57=2;
                }
                break;
            case INTEGER:
                {
                alt57=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 57, 0, input);

                throw nvae;
            }

            switch (alt57) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:110:9: var
                    {
                    pushFollow(FOLLOW_var_in_value1066);
                    var();

                    state._fsp--;


                    }
                    break;
                case 2 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:110:16: constant
                    {
                    pushFollow(FOLLOW_constant_in_value1071);
                    constant();

                    state._fsp--;


                    }
                    break;
                case 3 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:110:28: integerstring
                    {
                    pushFollow(FOLLOW_integerstring_in_value1076);
                    integerstring();

                    state._fsp--;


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
        return ;
    }
    // $ANTLR end "value"


    // $ANTLR start "constant"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:112:1: constant : STRING ;
    public final void constant() throws RecognitionException {
        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:112:10: ( STRING )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:112:12: STRING
            {
            match(input,STRING,FOLLOW_STRING_in_constant1085); 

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
    // $ANTLR end "constant"


    // $ANTLR start "var"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:114:1: var : VARIABLE ;
    public final void var() throws RecognitionException {
        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:114:5: ( VARIABLE )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:114:7: VARIABLE
            {
            match(input,VARIABLE,FOLLOW_VARIABLE_in_var1094); 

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
    // $ANTLR end "var"


    // $ANTLR start "deference"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:116:1: deference : 'defer' 'to' knowledgeHolder= STRING 'on' phenomena= STRING 'according' 'to' stakeholderName= STRING ( 'with' prob= likelihood )? '.' ;
    public final void deference() throws RecognitionException {
        Token knowledgeHolder=null;
        Token phenomena=null;
        Token stakeholderName=null;

        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:116:11: ( 'defer' 'to' knowledgeHolder= STRING 'on' phenomena= STRING 'according' 'to' stakeholderName= STRING ( 'with' prob= likelihood )? '.' )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:116:13: 'defer' 'to' knowledgeHolder= STRING 'on' phenomena= STRING 'according' 'to' stakeholderName= STRING ( 'with' prob= likelihood )? '.'
            {
            match(input,74,FOLLOW_74_in_deference1103); 
            match(input,24,FOLLOW_24_in_deference1105); 
            knowledgeHolder=(Token)match(input,STRING,FOLLOW_STRING_in_deference1109); 
            match(input,45,FOLLOW_45_in_deference1111); 
            phenomena=(Token)match(input,STRING,FOLLOW_STRING_in_deference1115); 
            match(input,23,FOLLOW_23_in_deference1117); 
            match(input,24,FOLLOW_24_in_deference1119); 
            stakeholderName=(Token)match(input,STRING,FOLLOW_STRING_in_deference1123); 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:117:2: ( 'with' prob= likelihood )?
            int alt58=2;
            int LA58_0 = input.LA(1);

            if ( (LA58_0==25) ) {
                alt58=1;
            }
            switch (alt58) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:117:3: 'with' prob= likelihood
                    {
                    match(input,25,FOLLOW_25_in_deference1127); 
                    pushFollow(FOLLOW_likelihood_in_deference1131);
                    likelihood();

                    state._fsp--;


                    }
                    break;

            }

            match(input,21,FOLLOW_21_in_deference1135); 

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
    // $ANTLR end "deference"


    // $ANTLR start "anticipate"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:119:1: anticipate : 'anticipate' name= STRING anticipatedEvent ( 'and' anticipatedEvent )* ( 'with' prob= likelihood )? ( 'when' consequence )? observerClause '.' ;
    public final void anticipate() throws RecognitionException {
        Token name=null;

        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:119:12: ( 'anticipate' name= STRING anticipatedEvent ( 'and' anticipatedEvent )* ( 'with' prob= likelihood )? ( 'when' consequence )? observerClause '.' )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:120:2: 'anticipate' name= STRING anticipatedEvent ( 'and' anticipatedEvent )* ( 'with' prob= likelihood )? ( 'when' consequence )? observerClause '.'
            {
            match(input,75,FOLLOW_75_in_anticipate1149); 
            name=(Token)match(input,STRING,FOLLOW_STRING_in_anticipate1153); 
            pushFollow(FOLLOW_anticipatedEvent_in_anticipate1155);
            anticipatedEvent();

            state._fsp--;

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:121:3: ( 'and' anticipatedEvent )*
            loop59:
            do {
                int alt59=2;
                int LA59_0 = input.LA(1);

                if ( (LA59_0==43) ) {
                    alt59=1;
                }


                switch (alt59) {
            	case 1 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:121:4: 'and' anticipatedEvent
            	    {
            	    match(input,43,FOLLOW_43_in_anticipate1160); 
            	    pushFollow(FOLLOW_anticipatedEvent_in_anticipate1162);
            	    anticipatedEvent();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop59;
                }
            } while (true);

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:122:4: ( 'with' prob= likelihood )?
            int alt60=2;
            int LA60_0 = input.LA(1);

            if ( (LA60_0==25) ) {
                alt60=1;
            }
            switch (alt60) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:122:5: 'with' prob= likelihood
                    {
                    match(input,25,FOLLOW_25_in_anticipate1170); 
                    pushFollow(FOLLOW_likelihood_in_anticipate1174);
                    likelihood();

                    state._fsp--;


                    }
                    break;

            }

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:123:4: ( 'when' consequence )?
            int alt61=2;
            int LA61_0 = input.LA(1);

            if ( (LA61_0==29) ) {
                alt61=1;
            }
            switch (alt61) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:123:5: 'when' consequence
                    {
                    match(input,29,FOLLOW_29_in_anticipate1182); 
                    pushFollow(FOLLOW_consequence_in_anticipate1184);
                    consequence();

                    state._fsp--;


                    }
                    break;

            }

            pushFollow(FOLLOW_observerClause_in_anticipate1190);
            observerClause();

            state._fsp--;

            match(input,21,FOLLOW_21_in_anticipate1192); 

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
    // $ANTLR end "anticipate"


    // $ANTLR start "observerClause"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:126:1: observerClause : 'according' 'to' stakeholderName= STRING ( ',' STRING )* ;
    public final void observerClause() throws RecognitionException {
        Token stakeholderName=null;

        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:127:2: ( 'according' 'to' stakeholderName= STRING ( ',' STRING )* )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:127:4: 'according' 'to' stakeholderName= STRING ( ',' STRING )*
            {
            match(input,23,FOLLOW_23_in_observerClause1202); 
            match(input,24,FOLLOW_24_in_observerClause1204); 
            stakeholderName=(Token)match(input,STRING,FOLLOW_STRING_in_observerClause1208); 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:127:44: ( ',' STRING )*
            loop62:
            do {
                int alt62=2;
                int LA62_0 = input.LA(1);

                if ( (LA62_0==14) ) {
                    alt62=1;
                }


                switch (alt62) {
            	case 1 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:127:45: ',' STRING
            	    {
            	    match(input,14,FOLLOW_14_in_observerClause1211); 
            	    match(input,STRING,FOLLOW_STRING_in_observerClause1213); 

            	    }
            	    break;

            	default :
            	    break loop62;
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
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:129:1: anticipatedEvent : ( 'event' eventName= STRING 'happens' | 'stakeholder' stakeholderName= STRING 'will' actionName= STRING );
    public final void anticipatedEvent() throws RecognitionException {
        Token eventName=null;
        Token stakeholderName=null;
        Token actionName=null;

        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:129:18: ( 'event' eventName= STRING 'happens' | 'stakeholder' stakeholderName= STRING 'will' actionName= STRING )
            int alt63=2;
            int LA63_0 = input.LA(1);

            if ( (LA63_0==41) ) {
                alt63=1;
            }
            else if ( (LA63_0==37) ) {
                alt63=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 63, 0, input);

                throw nvae;
            }
            switch (alt63) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:130:2: 'event' eventName= STRING 'happens'
                    {
                    match(input,41,FOLLOW_41_in_anticipatedEvent1225); 
                    eventName=(Token)match(input,STRING,FOLLOW_STRING_in_anticipatedEvent1229); 
                    match(input,76,FOLLOW_76_in_anticipatedEvent1233); 

                    }
                    break;
                case 2 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:131:3: 'stakeholder' stakeholderName= STRING 'will' actionName= STRING
                    {
                    match(input,37,FOLLOW_37_in_anticipatedEvent1237); 
                    stakeholderName=(Token)match(input,STRING,FOLLOW_STRING_in_anticipatedEvent1241); 
                    match(input,77,FOLLOW_77_in_anticipatedEvent1243); 
                    actionName=(Token)match(input,STRING,FOLLOW_STRING_in_anticipatedEvent1247); 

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
        return ;
    }
    // $ANTLR end "anticipatedEvent"


    // $ANTLR start "likelihood"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:133:1: likelihood : ( qualProb | quantProb | 'unknown' );
    public final void likelihood() throws RecognitionException {
        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:133:12: ( qualProb | quantProb | 'unknown' )
            int alt64=3;
            switch ( input.LA(1) ) {
            case 81:
            case 82:
            case 83:
            case 87:
            case 88:
            case 89:
            case 90:
            case 91:
            case 92:
            case 93:
                {
                alt64=1;
                }
                break;
            case 94:
            case 95:
            case 96:
            case 97:
                {
                alt64=2;
                }
                break;
            case 78:
                {
                alt64=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 64, 0, input);

                throw nvae;
            }

            switch (alt64) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:133:14: qualProb
                    {
                    pushFollow(FOLLOW_qualProb_in_likelihood1255);
                    qualProb();

                    state._fsp--;


                    }
                    break;
                case 2 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:133:23: quantProb
                    {
                    pushFollow(FOLLOW_quantProb_in_likelihood1257);
                    quantProb();

                    state._fsp--;


                    }
                    break;
                case 3 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:133:33: 'unknown'
                    {
                    match(input,78,FOLLOW_78_in_likelihood1259); 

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
        return ;
    }
    // $ANTLR end "likelihood"


    // $ANTLR start "qualMagnitude"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:135:1: qualMagnitude : ( 'no' | 'insignificant' | 'low' | 'moderate' | 'high' | 'extreme' )? ( 'declining' | 'rising' ) ;
    public final void qualMagnitude() throws RecognitionException {
        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:135:15: ( ( 'no' | 'insignificant' | 'low' | 'moderate' | 'high' | 'extreme' )? ( 'declining' | 'rising' ) )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:135:17: ( 'no' | 'insignificant' | 'low' | 'moderate' | 'high' | 'extreme' )? ( 'declining' | 'rising' )
            {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:135:17: ( 'no' | 'insignificant' | 'low' | 'moderate' | 'high' | 'extreme' )?
            int alt65=2;
            int LA65_0 = input.LA(1);

            if ( ((LA65_0>=79 && LA65_0<=84)) ) {
                alt65=1;
            }
            switch (alt65) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:
                    {
                    if ( (input.LA(1)>=79 && input.LA(1)<=84) ) {
                        input.consume();
                        state.errorRecovery=false;
                    }
                    else {
                        MismatchedSetException mse = new MismatchedSetException(null,input);
                        throw mse;
                    }


                    }
                    break;

            }

            if ( (input.LA(1)>=85 && input.LA(1)<=86) ) {
                input.consume();
                state.errorRecovery=false;
            }
            else {
                MismatchedSetException mse = new MismatchedSetException(null,input);
                throw mse;
            }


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
    // $ANTLR end "qualMagnitude"


    // $ANTLR start "qualProb"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:137:1: qualProb : ( 'extremely' | 'very' | 'somewhat' | 'moderately' )? ( 'impossible' | 'low' | 'moderate' | 'high' | 'certain' | 'almost' ( 'certain' | 'impossible' ) ) ;
    public final void qualProb() throws RecognitionException {
        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:138:2: ( ( 'extremely' | 'very' | 'somewhat' | 'moderately' )? ( 'impossible' | 'low' | 'moderate' | 'high' | 'certain' | 'almost' ( 'certain' | 'impossible' ) ) )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:138:4: ( 'extremely' | 'very' | 'somewhat' | 'moderately' )? ( 'impossible' | 'low' | 'moderate' | 'high' | 'certain' | 'almost' ( 'certain' | 'impossible' ) )
            {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:138:4: ( 'extremely' | 'very' | 'somewhat' | 'moderately' )?
            int alt66=2;
            int LA66_0 = input.LA(1);

            if ( ((LA66_0>=87 && LA66_0<=90)) ) {
                alt66=1;
            }
            switch (alt66) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:
                    {
                    if ( (input.LA(1)>=87 && input.LA(1)<=90) ) {
                        input.consume();
                        state.errorRecovery=false;
                    }
                    else {
                        MismatchedSetException mse = new MismatchedSetException(null,input);
                        throw mse;
                    }


                    }
                    break;

            }

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:139:2: ( 'impossible' | 'low' | 'moderate' | 'high' | 'certain' | 'almost' ( 'certain' | 'impossible' ) )
            int alt67=6;
            switch ( input.LA(1) ) {
            case 91:
                {
                alt67=1;
                }
                break;
            case 81:
                {
                alt67=2;
                }
                break;
            case 82:
                {
                alt67=3;
                }
                break;
            case 83:
                {
                alt67=4;
                }
                break;
            case 92:
                {
                alt67=5;
                }
                break;
            case 93:
                {
                alt67=6;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 67, 0, input);

                throw nvae;
            }

            switch (alt67) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:139:3: 'impossible'
                    {
                    match(input,91,FOLLOW_91_in_qualProb1311); 

                    }
                    break;
                case 2 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:139:16: 'low'
                    {
                    match(input,81,FOLLOW_81_in_qualProb1313); 

                    }
                    break;
                case 3 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:139:22: 'moderate'
                    {
                    match(input,82,FOLLOW_82_in_qualProb1315); 

                    }
                    break;
                case 4 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:139:33: 'high'
                    {
                    match(input,83,FOLLOW_83_in_qualProb1317); 

                    }
                    break;
                case 5 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:139:40: 'certain'
                    {
                    match(input,92,FOLLOW_92_in_qualProb1319); 

                    }
                    break;
                case 6 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:139:50: 'almost' ( 'certain' | 'impossible' )
                    {
                    match(input,93,FOLLOW_93_in_qualProb1321); 
                    if ( (input.LA(1)>=91 && input.LA(1)<=92) ) {
                        input.consume();
                        state.errorRecovery=false;
                    }
                    else {
                        MismatchedSetException mse = new MismatchedSetException(null,input);
                        throw mse;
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
        return ;
    }
    // $ANTLR end "qualProb"


    // $ANTLR start "quantProb"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:141:1: quantProb : ( 'between' weight 'and' weight | ( 'about' | 'near' | 'exactly' ) weight );
    public final void quantProb() throws RecognitionException {
        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:141:11: ( 'between' weight 'and' weight | ( 'about' | 'near' | 'exactly' ) weight )
            int alt68=2;
            int LA68_0 = input.LA(1);

            if ( (LA68_0==94) ) {
                alt68=1;
            }
            else if ( ((LA68_0>=95 && LA68_0<=97)) ) {
                alt68=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 68, 0, input);

                throw nvae;
            }
            switch (alt68) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:141:13: 'between' weight 'and' weight
                    {
                    match(input,94,FOLLOW_94_in_quantProb1337); 
                    pushFollow(FOLLOW_weight_in_quantProb1339);
                    weight();

                    state._fsp--;

                    match(input,43,FOLLOW_43_in_quantProb1341); 
                    pushFollow(FOLLOW_weight_in_quantProb1343);
                    weight();

                    state._fsp--;


                    }
                    break;
                case 2 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:141:45: ( 'about' | 'near' | 'exactly' ) weight
                    {
                    if ( (input.LA(1)>=95 && input.LA(1)<=97) ) {
                        input.consume();
                        state.errorRecovery=false;
                    }
                    else {
                        MismatchedSetException mse = new MismatchedSetException(null,input);
                        throw mse;
                    }

                    pushFollow(FOLLOW_weight_in_quantProb1355);
                    weight();

                    state._fsp--;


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
        return ;
    }
    // $ANTLR end "quantProb"


    // $ANTLR start "description"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:143:1: description : '\"' ( STRING | punct )+ '\"' ;
    public final void description() throws RecognitionException {
        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:143:13: ( '\"' ( STRING | punct )+ '\"' )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:143:16: '\"' ( STRING | punct )+ '\"'
            {
            match(input,98,FOLLOW_98_in_description1365); 
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:143:20: ( STRING | punct )+
            int cnt69=0;
            loop69:
            do {
                int alt69=3;
                int LA69_0 = input.LA(1);

                if ( (LA69_0==STRING) ) {
                    alt69=1;
                }
                else if ( (LA69_0==14||LA69_0==21) ) {
                    alt69=2;
                }


                switch (alt69) {
            	case 1 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:143:21: STRING
            	    {
            	    match(input,STRING,FOLLOW_STRING_in_description1368); 

            	    }
            	    break;
            	case 2 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:143:28: punct
            	    {
            	    pushFollow(FOLLOW_punct_in_description1370);
            	    punct();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    if ( cnt69 >= 1 ) break loop69;
                        EarlyExitException eee =
                            new EarlyExitException(69, input);
                        throw eee;
                }
                cnt69++;
            } while (true);

            match(input,98,FOLLOW_98_in_description1374); 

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
    // $ANTLR end "description"


    // $ANTLR start "num"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:145:1: num : ( '-' )? ( INTEGER )+ ( '.' ( INTEGER )+ )? ;
    public final void num() throws RecognitionException {
        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:145:6: ( ( '-' )? ( INTEGER )+ ( '.' ( INTEGER )+ )? )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:145:8: ( '-' )? ( INTEGER )+ ( '.' ( INTEGER )+ )?
            {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:145:8: ( '-' )?
            int alt70=2;
            int LA70_0 = input.LA(1);

            if ( (LA70_0==57) ) {
                alt70=1;
            }
            switch (alt70) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:145:9: '-'
                    {
                    match(input,57,FOLLOW_57_in_num1384); 

                    }
                    break;

            }

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:145:15: ( INTEGER )+
            int cnt71=0;
            loop71:
            do {
                int alt71=2;
                int LA71_0 = input.LA(1);

                if ( (LA71_0==INTEGER) ) {
                    alt71=1;
                }


                switch (alt71) {
            	case 1 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:145:15: INTEGER
            	    {
            	    match(input,INTEGER,FOLLOW_INTEGER_in_num1388); 

            	    }
            	    break;

            	default :
            	    if ( cnt71 >= 1 ) break loop71;
                        EarlyExitException eee =
                            new EarlyExitException(71, input);
                        throw eee;
                }
                cnt71++;
            } while (true);

            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:145:24: ( '.' ( INTEGER )+ )?
            int alt73=2;
            int LA73_0 = input.LA(1);

            if ( (LA73_0==21) ) {
                alt73=1;
            }
            switch (alt73) {
                case 1 :
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:145:25: '.' ( INTEGER )+
                    {
                    match(input,21,FOLLOW_21_in_num1392); 
                    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:145:29: ( INTEGER )+
                    int cnt72=0;
                    loop72:
                    do {
                        int alt72=2;
                        int LA72_0 = input.LA(1);

                        if ( (LA72_0==INTEGER) ) {
                            alt72=1;
                        }


                        switch (alt72) {
                    	case 1 :
                    	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:145:29: INTEGER
                    	    {
                    	    match(input,INTEGER,FOLLOW_INTEGER_in_num1394); 

                    	    }
                    	    break;

                    	default :
                    	    if ( cnt72 >= 1 ) break loop72;
                                EarlyExitException eee =
                                    new EarlyExitException(72, input);
                                throw eee;
                        }
                        cnt72++;
                    } while (true);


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
        return ;
    }
    // $ANTLR end "num"


    // $ANTLR start "integerstring"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:147:1: integerstring : ( INTEGER )+ ;
    public final void integerstring() throws RecognitionException {
        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:147:15: ( ( INTEGER )+ )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:147:17: ( INTEGER )+
            {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:147:17: ( INTEGER )+
            int cnt74=0;
            loop74:
            do {
                int alt74=2;
                int LA74_0 = input.LA(1);

                if ( (LA74_0==INTEGER) ) {
                    alt74=1;
                }


                switch (alt74) {
            	case 1 :
            	    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:147:18: INTEGER
            	    {
            	    match(input,INTEGER,FOLLOW_INTEGER_in_integerstring1406); 

            	    }
            	    break;

            	default :
            	    if ( cnt74 >= 1 ) break loop74;
                        EarlyExitException eee =
                            new EarlyExitException(74, input);
                        throw eee;
                }
                cnt74++;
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
    // $ANTLR end "integerstring"


    // $ANTLR start "punct"
    // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:155:1: punct : ( '.' | ',' ) ;
    public final void punct() throws RecognitionException {
        try {
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:155:8: ( ( '.' | ',' ) )
            // C:\\Documents and Settings\\John\\workspace\\ScenarioModel\\src\\com\\johnbenjamincassel\\scenariomodel\\ScenarioModel.g:155:10: ( '.' | ',' )
            {
            if ( input.LA(1)==14||input.LA(1)==21 ) {
                input.consume();
                state.errorRecovery=false;
            }
            else {
                MismatchedSetException mse = new MismatchedSetException(null,input);
                throw mse;
            }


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
    // $ANTLR end "punct"

    // Delegated rules


 

    public static final BitSet FOLLOW_9_in_model11 = new BitSet(new long[]{0x000013600C410400L,0x0000000000000C00L});
    public static final BitSet FOLLOW_10_in_model14 = new BitSet(new long[]{0x0000000000001000L});
    public static final BitSet FOLLOW_absolutetime_in_model16 = new BitSet(new long[]{0x000013600C410400L,0x0000000000000C00L});
    public static final BitSet FOLLOW_structure_in_model23 = new BitSet(new long[]{0x000013600C410C00L,0x0000000000000C00L});
    public static final BitSet FOLLOW_observation_in_model25 = new BitSet(new long[]{0x000013600C410C00L,0x0000000000000C00L});
    public static final BitSet FOLLOW_stakeholder_in_model27 = new BitSet(new long[]{0x000013600C410C00L,0x0000000000000C00L});
    public static final BitSet FOLLOW_sense_in_model29 = new BitSet(new long[]{0x000013600C410C00L,0x0000000000000C00L});
    public static final BitSet FOLLOW_action_in_model31 = new BitSet(new long[]{0x000013600C410C00L,0x0000000000000C00L});
    public static final BitSet FOLLOW_event_in_model33 = new BitSet(new long[]{0x000013600C410C00L,0x0000000000000C00L});
    public static final BitSet FOLLOW_impact_in_model35 = new BitSet(new long[]{0x000013600C410C00L,0x0000000000000C00L});
    public static final BitSet FOLLOW_deference_in_model37 = new BitSet(new long[]{0x000013600C410C00L,0x0000000000000C00L});
    public static final BitSet FOLLOW_anticipate_in_model39 = new BitSet(new long[]{0x000013600C410C00L,0x0000000000000C00L});
    public static final BitSet FOLLOW_criteria_in_model41 = new BitSet(new long[]{0x000013600C410C00L,0x0000000000000C00L});
    public static final BitSet FOLLOW_dependence_in_model43 = new BitSet(new long[]{0x000013600C410C00L,0x0000000000000C00L});
    public static final BitSet FOLLOW_11_in_model49 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_EOF_in_model53 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_12_in_absolutetime62 = new BitSet(new long[]{0x0000000000002000L});
    public static final BitSet FOLLOW_13_in_absolutetime64 = new BitSet(new long[]{0x0000000000000020L});
    public static final BitSet FOLLOW_integerstring_in_absolutetime66 = new BitSet(new long[]{0x000000000000C000L});
    public static final BitSet FOLLOW_14_in_absolutetime69 = new BitSet(new long[]{0x0000000000000020L});
    public static final BitSet FOLLOW_integerstring_in_absolutetime71 = new BitSet(new long[]{0x000000000000C000L});
    public static final BitSet FOLLOW_15_in_absolutetime75 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_16_in_criteria85 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_criteria89 = new BitSet(new long[]{0x0000000000060000L,0x0000000400000000L});
    public static final BitSet FOLLOW_description_in_criteria94 = new BitSet(new long[]{0x0000000000060000L});
    public static final BitSet FOLLOW_set_in_criteria98 = new BitSet(new long[]{0x0000000000380000L});
    public static final BitSet FOLLOW_19_in_criteria105 = new BitSet(new long[]{0x0200000000200020L});
    public static final BitSet FOLLOW_weight_in_criteria107 = new BitSet(new long[]{0x0000000000300000L});
    public static final BitSet FOLLOW_20_in_criteria112 = new BitSet(new long[]{0x0200000000200020L});
    public static final BitSet FOLLOW_weight_in_criteria114 = new BitSet(new long[]{0x0000000000200000L});
    public static final BitSet FOLLOW_21_in_criteria118 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_22_in_structure126 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_structure130 = new BitSet(new long[]{0x0000000040200400L,0x0000000400000000L});
    public static final BitSet FOLLOW_structuredcloud_in_structure133 = new BitSet(new long[]{0x0000000000200400L,0x0000000400000000L});
    public static final BitSet FOLLOW_description_in_structure138 = new BitSet(new long[]{0x0000000000200400L});
    public static final BitSet FOLLOW_currentStructure_in_structure146 = new BitSet(new long[]{0x0000000000200000L});
    public static final BitSet FOLLOW_21_in_structure150 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_10_in_currentStructure158 = new BitSet(new long[]{0x0000000000800000L});
    public static final BitSet FOLLOW_23_in_currentStructure160 = new BitSet(new long[]{0x0000000001000000L});
    public static final BitSet FOLLOW_24_in_currentStructure162 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_currentStructure166 = new BitSet(new long[]{0x0000000002004002L});
    public static final BitSet FOLLOW_14_in_currentStructure169 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_currentStructure173 = new BitSet(new long[]{0x0000000002004002L});
    public static final BitSet FOLLOW_25_in_currentStructure180 = new BitSet(new long[]{0x0000000000000000L,0x00000003FF8E4000L});
    public static final BitSet FOLLOW_likelihood_in_currentStructure184 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_26_in_observation196 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_observation200 = new BitSet(new long[]{0x0000000000200400L,0x0000000400000000L});
    public static final BitSet FOLLOW_description_in_observation205 = new BitSet(new long[]{0x0000000000200400L});
    public static final BitSet FOLLOW_10_in_observation211 = new BitSet(new long[]{0x0000000000800000L});
    public static final BitSet FOLLOW_observerClause_in_observation213 = new BitSet(new long[]{0x0000000000200000L});
    public static final BitSet FOLLOW_21_in_observation218 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_27_in_impact229 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_impact233 = new BitSet(new long[]{0x0200000000200020L,0x00000004007F8000L});
    public static final BitSet FOLLOW_description_in_impact238 = new BitSet(new long[]{0x0200000000200020L,0x00000004007F8000L});
    public static final BitSet FOLLOW_magnitude_in_impact242 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_impact246 = new BitSet(new long[]{0x0000000001000000L});
    public static final BitSet FOLLOW_24_in_impact248 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_impact252 = new BitSet(new long[]{0x0000000010000000L});
    public static final BitSet FOLLOW_28_in_impact256 = new BitSet(new long[]{0x0000000040000000L});
    public static final BitSet FOLLOW_cloudexpression_in_impact260 = new BitSet(new long[]{0x0000000020A00000L});
    public static final BitSet FOLLOW_29_in_impact263 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_temporalExpression_in_impact265 = new BitSet(new long[]{0x0000000000A00000L});
    public static final BitSet FOLLOW_23_in_impact271 = new BitSet(new long[]{0x0000000001000000L});
    public static final BitSet FOLLOW_24_in_impact273 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_impact277 = new BitSet(new long[]{0x0000000000204000L});
    public static final BitSet FOLLOW_14_in_impact280 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_impact284 = new BitSet(new long[]{0x0000000000204000L});
    public static final BitSet FOLLOW_21_in_impact291 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_30_in_cloudexpression299 = new BitSet(new long[]{0x0000000040000050L});
    public static final BitSet FOLLOW_var_in_cloudexpression304 = new BitSet(new long[]{0x0000000100000000L});
    public static final BitSet FOLLOW_cloudexpression_in_cloudexpression311 = new BitSet(new long[]{0x0000000100000000L});
    public static final BitSet FOLLOW_STRING_in_cloudexpression318 = new BitSet(new long[]{0x0000000180000000L});
    public static final BitSet FOLLOW_31_in_cloudexpression321 = new BitSet(new long[]{0x0000001E00000000L});
    public static final BitSet FOLLOW_valueExpression_in_cloudexpression323 = new BitSet(new long[]{0x0000000100000000L});
    public static final BitSet FOLLOW_32_in_cloudexpression329 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_set_in_valueExpression337 = new BitSet(new long[]{0x0200000000200020L});
    public static final BitSet FOLLOW_weight_in_valueExpression347 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_qualMagnitude_in_magnitude358 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_quantMagnitude_in_magnitude360 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_weight_in_quantMagnitude371 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_STRING_in_temporalExpression384 = new BitSet(new long[]{0x0000000000001000L});
    public static final BitSet FOLLOW_absolutetime_in_temporalExpression387 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_37_in_stakeholder396 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_stakeholder400 = new BitSet(new long[]{0x0000000040200400L,0x0000000400000000L});
    public static final BitSet FOLLOW_structuredcloud_in_stakeholder403 = new BitSet(new long[]{0x0000000000200400L,0x0000000400000000L});
    public static final BitSet FOLLOW_description_in_stakeholder408 = new BitSet(new long[]{0x0000000000200400L});
    public static final BitSet FOLLOW_10_in_stakeholder415 = new BitSet(new long[]{0x0000000000800000L});
    public static final BitSet FOLLOW_23_in_stakeholder417 = new BitSet(new long[]{0x0000000001000000L});
    public static final BitSet FOLLOW_24_in_stakeholder419 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_stakeholder423 = new BitSet(new long[]{0x0000000000204000L});
    public static final BitSet FOLLOW_14_in_stakeholder426 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_stakeholder430 = new BitSet(new long[]{0x0000000000204000L});
    public static final BitSet FOLLOW_21_in_stakeholder437 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_38_in_action446 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_action450 = new BitSet(new long[]{0x0000008000200000L,0x0000000400000000L});
    public static final BitSet FOLLOW_description_in_action456 = new BitSet(new long[]{0x0000008000200000L});
    public static final BitSet FOLLOW_39_in_action462 = new BitSet(new long[]{0xF000000000000020L,0x000000000000003FL});
    public static final BitSet FOLLOW_duration_in_action464 = new BitSet(new long[]{0x0000000000200000L});
    public static final BitSet FOLLOW_21_in_action468 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_40_in_sense480 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_sense484 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_sense488 = new BitSet(new long[]{0x0000000020000000L});
    public static final BitSet FOLLOW_29_in_sense490 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_sense494 = new BitSet(new long[]{0x0000000002800000L});
    public static final BitSet FOLLOW_25_in_sense497 = new BitSet(new long[]{0x0000000000000000L,0x00000003FF8E4000L});
    public static final BitSet FOLLOW_likelihood_in_sense501 = new BitSet(new long[]{0x0000000000800000L});
    public static final BitSet FOLLOW_23_in_sense507 = new BitSet(new long[]{0x0000000001000000L});
    public static final BitSet FOLLOW_24_in_sense509 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_sense513 = new BitSet(new long[]{0x0000000000200000L});
    public static final BitSet FOLLOW_21_in_sense515 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_41_in_event525 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_event529 = new BitSet(new long[]{0x0000000010000000L});
    public static final BitSet FOLLOW_28_in_event534 = new BitSet(new long[]{0x0000000040000040L,0x0000000000000380L});
    public static final BitSet FOLLOW_orclause_in_event538 = new BitSet(new long[]{0x0000040000000000L});
    public static final BitSet FOLLOW_42_in_event543 = new BitSet(new long[]{0x0000000000000040L});
    public static final BitSet FOLLOW_var_in_event545 = new BitSet(new long[]{0x0054000000000000L});
    public static final BitSet FOLLOW_consequence_in_event549 = new BitSet(new long[]{0x0000080002800000L});
    public static final BitSet FOLLOW_43_in_event554 = new BitSet(new long[]{0x0000000000000040L});
    public static final BitSet FOLLOW_var_in_event557 = new BitSet(new long[]{0x0054000000000000L});
    public static final BitSet FOLLOW_consequence_in_event561 = new BitSet(new long[]{0x0000080002800000L});
    public static final BitSet FOLLOW_25_in_event569 = new BitSet(new long[]{0x0000000000000000L,0x00000003FF8E4000L});
    public static final BitSet FOLLOW_likelihood_in_event573 = new BitSet(new long[]{0x0000000000800000L});
    public static final BitSet FOLLOW_observerClause_in_event580 = new BitSet(new long[]{0x0000000000200000L});
    public static final BitSet FOLLOW_21_in_event583 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_44_in_dependence594 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_dependence598 = new BitSet(new long[]{0x0000200000000000L});
    public static final BitSet FOLLOW_45_in_dependence600 = new BitSet(new long[]{0x0002000000000010L});
    public static final BitSet FOLLOW_jointDependenceTerm_in_dependence607 = new BitSet(new long[]{0x0001C00000000000L,0x00000003FF8E4000L});
    public static final BitSet FOLLOW_STRING_in_dependence613 = new BitSet(new long[]{0x0001C00000000000L,0x00000003FF8E4000L});
    public static final BitSet FOLLOW_46_in_dependence621 = new BitSet(new long[]{0x0001800000000000L,0x00000003FF8E4000L});
    public static final BitSet FOLLOW_47_in_dependence626 = new BitSet(new long[]{0x0002000000000010L});
    public static final BitSet FOLLOW_48_in_dependence628 = new BitSet(new long[]{0x0002000000000010L});
    public static final BitSet FOLLOW_likelihood_in_dependence632 = new BitSet(new long[]{0x0002000000000010L});
    public static final BitSet FOLLOW_jointDependenceTerm_in_dependence640 = new BitSet(new long[]{0x0000000000800000L});
    public static final BitSet FOLLOW_STRING_in_dependence646 = new BitSet(new long[]{0x0000000000800000L});
    public static final BitSet FOLLOW_observerClause_in_dependence652 = new BitSet(new long[]{0x0000000000200000L});
    public static final BitSet FOLLOW_21_in_dependence655 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_49_in_jointDependenceTerm664 = new BitSet(new long[]{0x0000000000002000L});
    public static final BitSet FOLLOW_13_in_jointDependenceTerm666 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_jointDependenceTerm670 = new BitSet(new long[]{0x000000000000C000L});
    public static final BitSet FOLLOW_14_in_jointDependenceTerm673 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_jointDependenceTerm677 = new BitSet(new long[]{0x000000000000C000L});
    public static final BitSet FOLLOW_15_in_jointDependenceTerm681 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_50_in_consequence695 = new BitSet(new long[]{0x0000000040000000L});
    public static final BitSet FOLLOW_structuredcloud_in_consequence699 = new BitSet(new long[]{0x0088000000000002L});
    public static final BitSet FOLLOW_51_in_consequence705 = new BitSet(new long[]{0x0000000040000000L});
    public static final BitSet FOLLOW_structuredcloud_in_consequence709 = new BitSet(new long[]{0x0080000000000002L});
    public static final BitSet FOLLOW_52_in_consequence721 = new BitSet(new long[]{0x0020000000000000L});
    public static final BitSet FOLLOW_53_in_consequence723 = new BitSet(new long[]{0x0000000040000000L});
    public static final BitSet FOLLOW_structuredcloud_in_consequence727 = new BitSet(new long[]{0x0080000000000002L});
    public static final BitSet FOLLOW_54_in_consequence732 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_cloudMathExpr_in_consequence735 = new BitSet(new long[]{0x0080000000004002L});
    public static final BitSet FOLLOW_14_in_consequence738 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_cloudMathExpr_in_consequence740 = new BitSet(new long[]{0x0080000000004002L});
    public static final BitSet FOLLOW_55_in_consequence747 = new BitSet(new long[]{0xF000000000000020L,0x000000000000003FL});
    public static final BitSet FOLLOW_duration_in_consequence749 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_STRING_in_cloudMathExpr761 = new BitSet(new long[]{0x0000000800000000L});
    public static final BitSet FOLLOW_35_in_cloudMathExpr763 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_cloudMathExpr765 = new BitSet(new long[]{0x0700000000000000L});
    public static final BitSet FOLLOW_set_in_cloudMathExpr767 = new BitSet(new long[]{0x0200000000200020L});
    public static final BitSet FOLLOW_weight_in_cloudMathExpr775 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_integerstring_in_duration785 = new BitSet(new long[]{0xF000000000000020L,0x000000000000003FL});
    public static final BitSet FOLLOW_calendarUnits_in_duration787 = new BitSet(new long[]{0x0800000000000002L});
    public static final BitSet FOLLOW_59_in_duration790 = new BitSet(new long[]{0xF000000000000020L,0x000000000000003FL});
    public static final BitSet FOLLOW_duration_in_duration792 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_calendarUnits_in_duration799 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_set_in_calendarUnits807 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_cloudchild_in_structuredcloud835 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_30_in_cloudchild843 = new BitSet(new long[]{0x0000000140000010L});
    public static final BitSet FOLLOW_wt_in_cloudchild846 = new BitSet(new long[]{0x0000000140000010L});
    public static final BitSet FOLLOW_cloudchild_in_cloudchild851 = new BitSet(new long[]{0x0000000140000000L});
    public static final BitSet FOLLOW_32_in_cloudchild857 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_STRING_in_wt865 = new BitSet(new long[]{0x0000000080000002L});
    public static final BitSet FOLLOW_31_in_wt868 = new BitSet(new long[]{0x0200000000200020L});
    public static final BitSet FOLLOW_weight_in_wt870 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_weightstring_in_weight882 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_57_in_weightstring893 = new BitSet(new long[]{0x0000000000200020L});
    public static final BitSet FOLLOW_INTEGER_in_weightstring902 = new BitSet(new long[]{0x0000000000200022L});
    public static final BitSet FOLLOW_21_in_weightstring908 = new BitSet(new long[]{0x0000000000000022L});
    public static final BitSet FOLLOW_INTEGER_in_weightstring912 = new BitSet(new long[]{0x0000000000000022L});
    public static final BitSet FOLLOW_21_in_weightstring925 = new BitSet(new long[]{0x0000000000000020L});
    public static final BitSet FOLLOW_INTEGER_in_weightstring929 = new BitSet(new long[]{0x0000000000000022L});
    public static final BitSet FOLLOW_andclause_in_orclause942 = new BitSet(new long[]{0x0000000000000002L,0x0000000000000040L});
    public static final BitSet FOLLOW_70_in_orclause945 = new BitSet(new long[]{0x0000000040000040L,0x0000000000000380L});
    public static final BitSet FOLLOW_andclause_in_orclause947 = new BitSet(new long[]{0x0000000000000002L,0x0000000000000040L});
    public static final BitSet FOLLOW_notclause_in_andclause958 = new BitSet(new long[]{0x0000080000000002L});
    public static final BitSet FOLLOW_43_in_andclause961 = new BitSet(new long[]{0x0000000040000040L,0x0000000000000380L});
    public static final BitSet FOLLOW_notclause_in_andclause963 = new BitSet(new long[]{0x0000080000000002L});
    public static final BitSet FOLLOW_71_in_notclause974 = new BitSet(new long[]{0x0000000040000040L,0x0000000000000380L});
    public static final BitSet FOLLOW_notclause_in_notclause976 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_parenclause_in_notclause980 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_30_in_parenclause988 = new BitSet(new long[]{0x0000000040000040L,0x0000000000000380L});
    public static final BitSet FOLLOW_orclause_in_parenclause990 = new BitSet(new long[]{0x0000000100000000L});
    public static final BitSet FOLLOW_32_in_parenclause992 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_condition_in_parenclause996 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_72_in_parenclause1002 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_73_in_parenclause1006 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_conditionalvariable_in_condition1018 = new BitSet(new long[]{0x0000000E00000010L});
    public static final BitSet FOLLOW_set_in_condition1020 = new BitSet(new long[]{0x0000000000002000L});
    public static final BitSet FOLLOW_13_in_condition1033 = new BitSet(new long[]{0x0000000000008070L});
    public static final BitSet FOLLOW_value_in_condition1036 = new BitSet(new long[]{0x000000000000C000L});
    public static final BitSet FOLLOW_14_in_condition1039 = new BitSet(new long[]{0x0000000000000070L});
    public static final BitSet FOLLOW_value_in_condition1041 = new BitSet(new long[]{0x000000000000C000L});
    public static final BitSet FOLLOW_15_in_condition1048 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_VARIABLE_in_conditionalvariable1057 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_var_in_value1066 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_constant_in_value1071 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_integerstring_in_value1076 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_STRING_in_constant1085 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_VARIABLE_in_var1094 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_74_in_deference1103 = new BitSet(new long[]{0x0000000001000000L});
    public static final BitSet FOLLOW_24_in_deference1105 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_deference1109 = new BitSet(new long[]{0x0000200000000000L});
    public static final BitSet FOLLOW_45_in_deference1111 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_deference1115 = new BitSet(new long[]{0x0000000000800000L});
    public static final BitSet FOLLOW_23_in_deference1117 = new BitSet(new long[]{0x0000000001000000L});
    public static final BitSet FOLLOW_24_in_deference1119 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_deference1123 = new BitSet(new long[]{0x0000000002200000L});
    public static final BitSet FOLLOW_25_in_deference1127 = new BitSet(new long[]{0x0000000000000000L,0x00000003FF8E4000L});
    public static final BitSet FOLLOW_likelihood_in_deference1131 = new BitSet(new long[]{0x0000000000200000L});
    public static final BitSet FOLLOW_21_in_deference1135 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_75_in_anticipate1149 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_anticipate1153 = new BitSet(new long[]{0x0000022000000000L});
    public static final BitSet FOLLOW_anticipatedEvent_in_anticipate1155 = new BitSet(new long[]{0x0000080022800000L});
    public static final BitSet FOLLOW_43_in_anticipate1160 = new BitSet(new long[]{0x0000022000000000L});
    public static final BitSet FOLLOW_anticipatedEvent_in_anticipate1162 = new BitSet(new long[]{0x0000080022800000L});
    public static final BitSet FOLLOW_25_in_anticipate1170 = new BitSet(new long[]{0x0000000000000000L,0x00000003FF8E4000L});
    public static final BitSet FOLLOW_likelihood_in_anticipate1174 = new BitSet(new long[]{0x0000000020800000L});
    public static final BitSet FOLLOW_29_in_anticipate1182 = new BitSet(new long[]{0x0054000000000000L});
    public static final BitSet FOLLOW_consequence_in_anticipate1184 = new BitSet(new long[]{0x0000000000800000L});
    public static final BitSet FOLLOW_observerClause_in_anticipate1190 = new BitSet(new long[]{0x0000000000200000L});
    public static final BitSet FOLLOW_21_in_anticipate1192 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_23_in_observerClause1202 = new BitSet(new long[]{0x0000000001000000L});
    public static final BitSet FOLLOW_24_in_observerClause1204 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_observerClause1208 = new BitSet(new long[]{0x0000000000004002L});
    public static final BitSet FOLLOW_14_in_observerClause1211 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_observerClause1213 = new BitSet(new long[]{0x0000000000004002L});
    public static final BitSet FOLLOW_41_in_anticipatedEvent1225 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_anticipatedEvent1229 = new BitSet(new long[]{0x0000000000000000L,0x0000000000001000L});
    public static final BitSet FOLLOW_76_in_anticipatedEvent1233 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_37_in_anticipatedEvent1237 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_anticipatedEvent1241 = new BitSet(new long[]{0x0000000000000000L,0x0000000000002000L});
    public static final BitSet FOLLOW_77_in_anticipatedEvent1243 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_STRING_in_anticipatedEvent1247 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_qualProb_in_likelihood1255 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_quantProb_in_likelihood1257 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_78_in_likelihood1259 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_set_in_qualMagnitude1267 = new BitSet(new long[]{0x0000000000000000L,0x0000000000600000L});
    public static final BitSet FOLLOW_set_in_qualMagnitude1282 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_set_in_qualProb1297 = new BitSet(new long[]{0x0000000000000000L,0x00000000380E0000L});
    public static final BitSet FOLLOW_91_in_qualProb1311 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_81_in_qualProb1313 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_82_in_qualProb1315 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_83_in_qualProb1317 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_92_in_qualProb1319 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_93_in_qualProb1321 = new BitSet(new long[]{0x0000000000000000L,0x0000000018000000L});
    public static final BitSet FOLLOW_set_in_qualProb1323 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_94_in_quantProb1337 = new BitSet(new long[]{0x0200000000200020L});
    public static final BitSet FOLLOW_weight_in_quantProb1339 = new BitSet(new long[]{0x0000080000000000L});
    public static final BitSet FOLLOW_43_in_quantProb1341 = new BitSet(new long[]{0x0200000000200020L});
    public static final BitSet FOLLOW_weight_in_quantProb1343 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_set_in_quantProb1347 = new BitSet(new long[]{0x0200000000200020L});
    public static final BitSet FOLLOW_weight_in_quantProb1355 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_98_in_description1365 = new BitSet(new long[]{0x0000000000204010L});
    public static final BitSet FOLLOW_STRING_in_description1368 = new BitSet(new long[]{0x0000000000204010L,0x0000000400000000L});
    public static final BitSet FOLLOW_punct_in_description1370 = new BitSet(new long[]{0x0000000000204010L,0x0000000400000000L});
    public static final BitSet FOLLOW_98_in_description1374 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_57_in_num1384 = new BitSet(new long[]{0x0000000000000020L});
    public static final BitSet FOLLOW_INTEGER_in_num1388 = new BitSet(new long[]{0x0000000000200022L});
    public static final BitSet FOLLOW_21_in_num1392 = new BitSet(new long[]{0x0000000000000020L});
    public static final BitSet FOLLOW_INTEGER_in_num1394 = new BitSet(new long[]{0x0000000000000022L});
    public static final BitSet FOLLOW_INTEGER_in_integerstring1406 = new BitSet(new long[]{0x0000000000000022L});
    public static final BitSet FOLLOW_set_in_punct1479 = new BitSet(new long[]{0x0000000000000002L});

}