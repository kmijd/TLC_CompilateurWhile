// $ANTLR 3.5.3 projet.g 2026-11-27 11:47:17

import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

import org.antlr.runtime.tree.*;


@SuppressWarnings("all")
public class projetParser extends Parser {
	public static final String[] tokenNames = new String[] {
		"<invalid>", "<EOR>", "<DOWN>", "<UP>", "ARGUMENTS", "ATTRIBUTION", "CALL", 
		"CONDITION", "CONS", "CREATE_FUNCTION", "DEF", "Dec", "FOR", "FOREACH", 
		"HD", "INPUTS", "LIST", "LIST_COMMANDS", "LIST_EXPRESSIONS", "Maj", "Min", 
		"OUTPUTS", "Symbol", "TL", "VALUE", "VARS", "Variable", "WHILE", "WS", 
		"'%'", "'('", "')'", "','", "':'", "':='", "';'", "'=?'", "'cons'", "'do'", 
		"'else'", "'fi'", "'for'", "'foreach'", "'function'", "'hd'", "'if'", 
		"'in'", "'list'", "'nil'", "'nop'", "'od'", "'read'", "'then'", "'tl'", 
		"'while'", "'write'"
	};
	public static final int EOF=-1;
	public static final int T__29=29;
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
	public static final int T__40=40;
	public static final int T__41=41;
	public static final int T__42=42;
	public static final int T__43=43;
	public static final int T__44=44;
	public static final int T__45=45;
	public static final int T__46=46;
	public static final int T__47=47;
	public static final int T__48=48;
	public static final int T__49=49;
	public static final int T__50=50;
	public static final int T__51=51;
	public static final int T__52=52;
	public static final int T__53=53;
	public static final int T__54=54;
	public static final int T__55=55;
	public static final int ARGUMENTS=4;
	public static final int ATTRIBUTION=5;
	public static final int CALL=6;
	public static final int CONDITION=7;
	public static final int CONS=8;
	public static final int CREATE_FUNCTION=9;
	public static final int DEF=10;
	public static final int Dec=11;
	public static final int FOR=12;
	public static final int FOREACH=13;
	public static final int HD=14;
	public static final int INPUTS=15;
	public static final int LIST=16;
	public static final int LIST_COMMANDS=17;
	public static final int LIST_EXPRESSIONS=18;
	public static final int Maj=19;
	public static final int Min=20;
	public static final int OUTPUTS=21;
	public static final int Symbol=22;
	public static final int TL=23;
	public static final int VALUE=24;
	public static final int VARS=25;
	public static final int Variable=26;
	public static final int WHILE=27;
	public static final int WS=28;

	// delegates
	public Parser[] getDelegates() {
		return new Parser[] {};
	}

	// delegators


	public projetParser(TokenStream input) {
		this(input, new RecognizerSharedState());
	}
	public projetParser(TokenStream input, RecognizerSharedState state) {
		super(input, state);
	}

	protected TreeAdaptor adaptor = new CommonTreeAdaptor();

	public void setTreeAdaptor(TreeAdaptor adaptor) {
		this.adaptor = adaptor;
	}
	public TreeAdaptor getTreeAdaptor() {
		return adaptor;
	}
	@Override public String[] getTokenNames() { return projetParser.tokenNames; }
	@Override public String getGrammarFileName() { return "projet.g"; }


	public static class start_return extends ParserRuleReturnScope {
		CommonTree tree;
		@Override
		public CommonTree getTree() { return tree; }
	};


	// $ANTLR start "start"
	// projet.g:30:1: start : program ;
	public final projetParser.start_return start() throws RecognitionException {
		projetParser.start_return retval = new projetParser.start_return();
		retval.start = input.LT(1);

		CommonTree root_0 = null;

		ParserRuleReturnScope program1 =null;


		try {
			// projet.g:30:8: ( program )
			// projet.g:30:11: program
			{
			root_0 = (CommonTree)adaptor.nil();


			pushFollow(FOLLOW_program_in_start177);
			program1=program();
			state._fsp--;

			adaptor.addChild(root_0, program1.getTree());

			}

			retval.stop = input.LT(-1);

			retval.tree = (CommonTree)adaptor.rulePostProcessing(root_0);
			adaptor.setTokenBoundaries(retval.tree, retval.start, retval.stop);

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
			retval.tree = (CommonTree)adaptor.errorNode(input, retval.start, input.LT(-1), re);
		}
		finally {
			// do for sure before leaving
		}
		return retval;
	}
	// $ANTLR end "start"


	public static class program_return extends ParserRuleReturnScope {
		CommonTree tree;
		@Override
		public CommonTree getTree() { return tree; }
	};


	// $ANTLR start "program"
	// projet.g:32:1: program : ( function )+ ;
	public final projetParser.program_return program() throws RecognitionException {
		projetParser.program_return retval = new projetParser.program_return();
		retval.start = input.LT(1);

		CommonTree root_0 = null;

		ParserRuleReturnScope function2 =null;


		try {
			// projet.g:33:5: ( ( function )+ )
			// projet.g:33:9: ( function )+
			{
			root_0 = (CommonTree)adaptor.nil();


			// projet.g:33:9: ( function )+
			int cnt1=0;
			loop1:
			while (true) {
				int alt1=2;
				int LA1_0 = input.LA(1);
				if ( (LA1_0==43) ) {
					alt1=1;
				}

				switch (alt1) {
				case 1 :
					// projet.g:33:9: function
					{
					pushFollow(FOLLOW_function_in_program191);
					function2=function();
					state._fsp--;

					adaptor.addChild(root_0, function2.getTree());

					}
					break;

				default :
					if ( cnt1 >= 1 ) break loop1;
					EarlyExitException eee = new EarlyExitException(1, input);
					throw eee;
				}
				cnt1++;
			}

			}

			retval.stop = input.LT(-1);

			retval.tree = (CommonTree)adaptor.rulePostProcessing(root_0);
			adaptor.setTokenBoundaries(retval.tree, retval.start, retval.stop);

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
			retval.tree = (CommonTree)adaptor.errorNode(input, retval.start, input.LT(-1), re);
		}
		finally {
			// do for sure before leaving
		}
		return retval;
	}
	// $ANTLR end "program"


	public static class function_return extends ParserRuleReturnScope {
		CommonTree tree;
		@Override
		public CommonTree getTree() { return tree; }
	};


	// $ANTLR start "function"
	// projet.g:36:1: function : 'function' Symbol ':' definition -> ^( CREATE_FUNCTION Symbol definition ) ;
	public final projetParser.function_return function() throws RecognitionException {
		projetParser.function_return retval = new projetParser.function_return();
		retval.start = input.LT(1);

		CommonTree root_0 = null;

		Token string_literal3=null;
		Token Symbol4=null;
		Token char_literal5=null;
		ParserRuleReturnScope definition6 =null;

		CommonTree string_literal3_tree=null;
		CommonTree Symbol4_tree=null;
		CommonTree char_literal5_tree=null;
		RewriteRuleTokenStream stream_33=new RewriteRuleTokenStream(adaptor,"token 33");
		RewriteRuleTokenStream stream_Symbol=new RewriteRuleTokenStream(adaptor,"token Symbol");
		RewriteRuleTokenStream stream_43=new RewriteRuleTokenStream(adaptor,"token 43");
		RewriteRuleSubtreeStream stream_definition=new RewriteRuleSubtreeStream(adaptor,"rule definition");

		try {
			// projet.g:37:2: ( 'function' Symbol ':' definition -> ^( CREATE_FUNCTION Symbol definition ) )
			// projet.g:37:4: 'function' Symbol ':' definition
			{
			string_literal3=(Token)match(input,43,FOLLOW_43_in_function207);  
			stream_43.add(string_literal3);

			Symbol4=(Token)match(input,Symbol,FOLLOW_Symbol_in_function209);  
			stream_Symbol.add(Symbol4);

			char_literal5=(Token)match(input,33,FOLLOW_33_in_function211);  
			stream_33.add(char_literal5);

			pushFollow(FOLLOW_definition_in_function213);
			definition6=definition();
			state._fsp--;

			stream_definition.add(definition6.getTree());

			// AST REWRITE
			// elements: Symbol, definition
			// token labels: 
			// rule labels: retval
			// token list labels: 
			// rule list labels: 
			// wildcard labels: 
			retval.tree = root_0;
			RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.getTree():null);

			root_0 = (CommonTree)adaptor.nil();
			// 37:37: -> ^( CREATE_FUNCTION Symbol definition )
			{
				// projet.g:37:40: ^( CREATE_FUNCTION Symbol definition )
				{
				CommonTree root_1 = (CommonTree)adaptor.nil();
				root_1 = (CommonTree)adaptor.becomeRoot((CommonTree)adaptor.create(CREATE_FUNCTION, "CREATE_FUNCTION"), root_1);
				adaptor.addChild(root_1, stream_Symbol.nextNode());
				adaptor.addChild(root_1, stream_definition.nextTree());
				adaptor.addChild(root_0, root_1);
				}

			}


			retval.tree = root_0;

			}

			retval.stop = input.LT(-1);

			retval.tree = (CommonTree)adaptor.rulePostProcessing(root_0);
			adaptor.setTokenBoundaries(retval.tree, retval.start, retval.stop);

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
			retval.tree = (CommonTree)adaptor.errorNode(input, retval.start, input.LT(-1), re);
		}
		finally {
			// do for sure before leaving
		}
		return retval;
	}
	// $ANTLR end "function"


	public static class definition_return extends ParserRuleReturnScope {
		CommonTree tree;
		@Override
		public CommonTree getTree() { return tree; }
	};


	// $ANTLR start "definition"
	// projet.g:39:1: definition : 'read' input '%' commands '%' 'write' output -> ^( DEF input commands output ) ;
	public final projetParser.definition_return definition() throws RecognitionException {
		projetParser.definition_return retval = new projetParser.definition_return();
		retval.start = input.LT(1);

		CommonTree root_0 = null;

		Token string_literal7=null;
		Token char_literal9=null;
		Token char_literal11=null;
		Token string_literal12=null;
		ParserRuleReturnScope input8 =null;
		ParserRuleReturnScope commands10 =null;
		ParserRuleReturnScope output13 =null;

		CommonTree string_literal7_tree=null;
		CommonTree char_literal9_tree=null;
		CommonTree char_literal11_tree=null;
		CommonTree string_literal12_tree=null;
		RewriteRuleTokenStream stream_55=new RewriteRuleTokenStream(adaptor,"token 55");
		RewriteRuleTokenStream stream_29=new RewriteRuleTokenStream(adaptor,"token 29");
		RewriteRuleTokenStream stream_51=new RewriteRuleTokenStream(adaptor,"token 51");
		RewriteRuleSubtreeStream stream_output=new RewriteRuleSubtreeStream(adaptor,"rule output");
		RewriteRuleSubtreeStream stream_input=new RewriteRuleSubtreeStream(adaptor,"rule input");
		RewriteRuleSubtreeStream stream_commands=new RewriteRuleSubtreeStream(adaptor,"rule commands");

		try {
			// projet.g:40:2: ( 'read' input '%' commands '%' 'write' output -> ^( DEF input commands output ) )
			// projet.g:40:4: 'read' input '%' commands '%' 'write' output
			{
			string_literal7=(Token)match(input,51,FOLLOW_51_in_definition234);  
			stream_51.add(string_literal7);

			pushFollow(FOLLOW_input_in_definition236);
			input8=input();
			state._fsp--;

			stream_input.add(input8.getTree());
			char_literal9=(Token)match(input,29,FOLLOW_29_in_definition238);  
			stream_29.add(char_literal9);

			pushFollow(FOLLOW_commands_in_definition240);
			commands10=commands();
			state._fsp--;

			stream_commands.add(commands10.getTree());
			char_literal11=(Token)match(input,29,FOLLOW_29_in_definition242);  
			stream_29.add(char_literal11);

			string_literal12=(Token)match(input,55,FOLLOW_55_in_definition244);  
			stream_55.add(string_literal12);

			pushFollow(FOLLOW_output_in_definition246);
			output13=output();
			state._fsp--;

			stream_output.add(output13.getTree());

			// AST REWRITE
			// elements: output, input, commands
			// token labels: 
			// rule labels: retval
			// token list labels: 
			// rule list labels: 
			// wildcard labels: 
			retval.tree = root_0;
			RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.getTree():null);

			root_0 = (CommonTree)adaptor.nil();
			// 40:49: -> ^( DEF input commands output )
			{
				// projet.g:40:52: ^( DEF input commands output )
				{
				CommonTree root_1 = (CommonTree)adaptor.nil();
				root_1 = (CommonTree)adaptor.becomeRoot((CommonTree)adaptor.create(DEF, "DEF"), root_1);
				adaptor.addChild(root_1, stream_input.nextTree());
				adaptor.addChild(root_1, stream_commands.nextTree());
				adaptor.addChild(root_1, stream_output.nextTree());
				adaptor.addChild(root_0, root_1);
				}

			}


			retval.tree = root_0;

			}

			retval.stop = input.LT(-1);

			retval.tree = (CommonTree)adaptor.rulePostProcessing(root_0);
			adaptor.setTokenBoundaries(retval.tree, retval.start, retval.stop);

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
			retval.tree = (CommonTree)adaptor.errorNode(input, retval.start, input.LT(-1), re);
		}
		finally {
			// do for sure before leaving
		}
		return retval;
	}
	// $ANTLR end "definition"


	public static class input_return extends ParserRuleReturnScope {
		CommonTree tree;
		@Override
		public CommonTree getTree() { return tree; }
	};


	// $ANTLR start "input"
	// projet.g:42:1: input : ( inputSub )? -> ^( INPUTS ( inputSub )? ) ;
	public final projetParser.input_return input() throws RecognitionException {
		projetParser.input_return retval = new projetParser.input_return();
		retval.start = input.LT(1);

		CommonTree root_0 = null;

		ParserRuleReturnScope inputSub14 =null;

		RewriteRuleSubtreeStream stream_inputSub=new RewriteRuleSubtreeStream(adaptor,"rule inputSub");

		try {
			// projet.g:43:2: ( ( inputSub )? -> ^( INPUTS ( inputSub )? ) )
			// projet.g:43:4: ( inputSub )?
			{
			// projet.g:43:4: ( inputSub )?
			int alt2=2;
			int LA2_0 = input.LA(1);
			if ( (LA2_0==Variable) ) {
				alt2=1;
			}
			switch (alt2) {
				case 1 :
					// projet.g:43:4: inputSub
					{
					pushFollow(FOLLOW_inputSub_in_input271);
					inputSub14=inputSub();
					state._fsp--;

					stream_inputSub.add(inputSub14.getTree());
					}
					break;

			}


			// AST REWRITE
			// elements: inputSub
			// token labels: 
			// rule labels: retval
			// token list labels: 
			// rule list labels: 
			// wildcard labels: 
			retval.tree = root_0;
			RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.getTree():null);

			root_0 = (CommonTree)adaptor.nil();
			// 43:14: -> ^( INPUTS ( inputSub )? )
			{
				// projet.g:43:17: ^( INPUTS ( inputSub )? )
				{
				CommonTree root_1 = (CommonTree)adaptor.nil();
				root_1 = (CommonTree)adaptor.becomeRoot((CommonTree)adaptor.create(INPUTS, "INPUTS"), root_1);
				// projet.g:43:26: ( inputSub )?
				if ( stream_inputSub.hasNext() ) {
					adaptor.addChild(root_1, stream_inputSub.nextTree());
				}
				stream_inputSub.reset();

				adaptor.addChild(root_0, root_1);
				}

			}


			retval.tree = root_0;

			}

			retval.stop = input.LT(-1);

			retval.tree = (CommonTree)adaptor.rulePostProcessing(root_0);
			adaptor.setTokenBoundaries(retval.tree, retval.start, retval.stop);

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
			retval.tree = (CommonTree)adaptor.errorNode(input, retval.start, input.LT(-1), re);
		}
		finally {
			// do for sure before leaving
		}
		return retval;
	}
	// $ANTLR end "input"


	public static class inputSub_return extends ParserRuleReturnScope {
		CommonTree tree;
		@Override
		public CommonTree getTree() { return tree; }
	};


	// $ANTLR start "inputSub"
	// projet.g:46:1: inputSub : Variable ( ',' Variable )* -> ( Variable )+ ;
	public final projetParser.inputSub_return inputSub() throws RecognitionException {
		projetParser.inputSub_return retval = new projetParser.inputSub_return();
		retval.start = input.LT(1);

		CommonTree root_0 = null;

		Token Variable15=null;
		Token char_literal16=null;
		Token Variable17=null;

		CommonTree Variable15_tree=null;
		CommonTree char_literal16_tree=null;
		CommonTree Variable17_tree=null;
		RewriteRuleTokenStream stream_Variable=new RewriteRuleTokenStream(adaptor,"token Variable");
		RewriteRuleTokenStream stream_32=new RewriteRuleTokenStream(adaptor,"token 32");

		try {
			// projet.g:47:2: ( Variable ( ',' Variable )* -> ( Variable )+ )
			// projet.g:47:4: Variable ( ',' Variable )*
			{
			Variable15=(Token)match(input,Variable,FOLLOW_Variable_in_inputSub293);  
			stream_Variable.add(Variable15);

			// projet.g:47:13: ( ',' Variable )*
			loop3:
			while (true) {
				int alt3=2;
				int LA3_0 = input.LA(1);
				if ( (LA3_0==32) ) {
					alt3=1;
				}

				switch (alt3) {
				case 1 :
					// projet.g:47:14: ',' Variable
					{
					char_literal16=(Token)match(input,32,FOLLOW_32_in_inputSub296);  
					stream_32.add(char_literal16);

					Variable17=(Token)match(input,Variable,FOLLOW_Variable_in_inputSub298);  
					stream_Variable.add(Variable17);

					}
					break;

				default :
					break loop3;
				}
			}


			// AST REWRITE
			// elements: Variable
			// token labels: 
			// rule labels: retval
			// token list labels: 
			// rule list labels: 
			// wildcard labels: 
			retval.tree = root_0;
			RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.getTree():null);

			root_0 = (CommonTree)adaptor.nil();
			// 47:29: -> ( Variable )+
			{
				if ( !(stream_Variable.hasNext()) ) {
					throw new RewriteEarlyExitException();
				}
				while ( stream_Variable.hasNext() ) {
					adaptor.addChild(root_0, stream_Variable.nextNode());
				}
				stream_Variable.reset();

			}


			retval.tree = root_0;

			}

			retval.stop = input.LT(-1);

			retval.tree = (CommonTree)adaptor.rulePostProcessing(root_0);
			adaptor.setTokenBoundaries(retval.tree, retval.start, retval.stop);

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
			retval.tree = (CommonTree)adaptor.errorNode(input, retval.start, input.LT(-1), re);
		}
		finally {
			// do for sure before leaving
		}
		return retval;
	}
	// $ANTLR end "inputSub"


	public static class output_return extends ParserRuleReturnScope {
		CommonTree tree;
		@Override
		public CommonTree getTree() { return tree; }
	};


	// $ANTLR start "output"
	// projet.g:50:1: output : Variable ( ',' Variable )* -> ^( OUTPUTS ( Variable )+ ) ;
	public final projetParser.output_return output() throws RecognitionException {
		projetParser.output_return retval = new projetParser.output_return();
		retval.start = input.LT(1);

		CommonTree root_0 = null;

		Token Variable18=null;
		Token char_literal19=null;
		Token Variable20=null;

		CommonTree Variable18_tree=null;
		CommonTree char_literal19_tree=null;
		CommonTree Variable20_tree=null;
		RewriteRuleTokenStream stream_Variable=new RewriteRuleTokenStream(adaptor,"token Variable");
		RewriteRuleTokenStream stream_32=new RewriteRuleTokenStream(adaptor,"token 32");

		try {
			// projet.g:51:2: ( Variable ( ',' Variable )* -> ^( OUTPUTS ( Variable )+ ) )
			// projet.g:51:4: Variable ( ',' Variable )*
			{
			Variable18=(Token)match(input,Variable,FOLLOW_Variable_in_output318);  
			stream_Variable.add(Variable18);

			// projet.g:51:13: ( ',' Variable )*
			loop4:
			while (true) {
				int alt4=2;
				int LA4_0 = input.LA(1);
				if ( (LA4_0==32) ) {
					alt4=1;
				}

				switch (alt4) {
				case 1 :
					// projet.g:51:14: ',' Variable
					{
					char_literal19=(Token)match(input,32,FOLLOW_32_in_output321);  
					stream_32.add(char_literal19);

					Variable20=(Token)match(input,Variable,FOLLOW_Variable_in_output323);  
					stream_Variable.add(Variable20);

					}
					break;

				default :
					break loop4;
				}
			}


			// AST REWRITE
			// elements: Variable
			// token labels: 
			// rule labels: retval
			// token list labels: 
			// rule list labels: 
			// wildcard labels: 
			retval.tree = root_0;
			RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.getTree():null);

			root_0 = (CommonTree)adaptor.nil();
			// 51:29: -> ^( OUTPUTS ( Variable )+ )
			{
				// projet.g:51:32: ^( OUTPUTS ( Variable )+ )
				{
				CommonTree root_1 = (CommonTree)adaptor.nil();
				root_1 = (CommonTree)adaptor.becomeRoot((CommonTree)adaptor.create(OUTPUTS, "OUTPUTS"), root_1);
				if ( !(stream_Variable.hasNext()) ) {
					throw new RewriteEarlyExitException();
				}
				while ( stream_Variable.hasNext() ) {
					adaptor.addChild(root_1, stream_Variable.nextNode());
				}
				stream_Variable.reset();

				adaptor.addChild(root_0, root_1);
				}

			}


			retval.tree = root_0;

			}

			retval.stop = input.LT(-1);

			retval.tree = (CommonTree)adaptor.rulePostProcessing(root_0);
			adaptor.setTokenBoundaries(retval.tree, retval.start, retval.stop);

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
			retval.tree = (CommonTree)adaptor.errorNode(input, retval.start, input.LT(-1), re);
		}
		finally {
			// do for sure before leaving
		}
		return retval;
	}
	// $ANTLR end "output"


	public static class commands_return extends ParserRuleReturnScope {
		CommonTree tree;
		@Override
		public CommonTree getTree() { return tree; }
	};


	// $ANTLR start "commands"
	// projet.g:53:1: commands : command ( ';' command )* -> ^( LIST_COMMANDS ( command )+ ) ;
	public final projetParser.commands_return commands() throws RecognitionException {
		projetParser.commands_return retval = new projetParser.commands_return();
		retval.start = input.LT(1);

		CommonTree root_0 = null;

		Token char_literal22=null;
		ParserRuleReturnScope command21 =null;
		ParserRuleReturnScope command23 =null;

		CommonTree char_literal22_tree=null;
		RewriteRuleTokenStream stream_35=new RewriteRuleTokenStream(adaptor,"token 35");
		RewriteRuleSubtreeStream stream_command=new RewriteRuleSubtreeStream(adaptor,"rule command");

		try {
			// projet.g:54:5: ( command ( ';' command )* -> ^( LIST_COMMANDS ( command )+ ) )
			// projet.g:54:9: command ( ';' command )*
			{
			pushFollow(FOLLOW_command_in_commands348);
			command21=command();
			state._fsp--;

			stream_command.add(command21.getTree());
			// projet.g:54:17: ( ';' command )*
			loop5:
			while (true) {
				int alt5=2;
				int LA5_0 = input.LA(1);
				if ( (LA5_0==35) ) {
					alt5=1;
				}

				switch (alt5) {
				case 1 :
					// projet.g:54:18: ';' command
					{
					char_literal22=(Token)match(input,35,FOLLOW_35_in_commands351);  
					stream_35.add(char_literal22);

					pushFollow(FOLLOW_command_in_commands353);
					command23=command();
					state._fsp--;

					stream_command.add(command23.getTree());
					}
					break;

				default :
					break loop5;
				}
			}


			// AST REWRITE
			// elements: command
			// token labels: 
			// rule labels: retval
			// token list labels: 
			// rule list labels: 
			// wildcard labels: 
			retval.tree = root_0;
			RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.getTree():null);

			root_0 = (CommonTree)adaptor.nil();
			// 54:32: -> ^( LIST_COMMANDS ( command )+ )
			{
				// projet.g:54:35: ^( LIST_COMMANDS ( command )+ )
				{
				CommonTree root_1 = (CommonTree)adaptor.nil();
				root_1 = (CommonTree)adaptor.becomeRoot((CommonTree)adaptor.create(LIST_COMMANDS, "LIST_COMMANDS"), root_1);
				if ( !(stream_command.hasNext()) ) {
					throw new RewriteEarlyExitException();
				}
				while ( stream_command.hasNext() ) {
					adaptor.addChild(root_1, stream_command.nextTree());
				}
				stream_command.reset();

				adaptor.addChild(root_0, root_1);
				}

			}


			retval.tree = root_0;

			}

			retval.stop = input.LT(-1);

			retval.tree = (CommonTree)adaptor.rulePostProcessing(root_0);
			adaptor.setTokenBoundaries(retval.tree, retval.start, retval.stop);

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
			retval.tree = (CommonTree)adaptor.errorNode(input, retval.start, input.LT(-1), re);
		}
		finally {
			// do for sure before leaving
		}
		return retval;
	}
	// $ANTLR end "commands"


	public static class command_return extends ParserRuleReturnScope {
		CommonTree tree;
		@Override
		public CommonTree getTree() { return tree; }
	};


	// $ANTLR start "command"
	// projet.g:57:1: command : ( ( vars ':=' exprs ) -> ^( ATTRIBUTION vars exprs ) | 'nop' | ( 'if' expression 'then' c1= commands ( 'else' c2= commands )? 'fi' ) -> ^( CONDITION expression $c1 ( $c2)? ) | ( 'while' expression 'do' commands 'od' ) -> ^( WHILE expression commands ) | ( 'for' expression 'do' commands 'od' ) -> ^( FOR expression commands ) | ( 'foreach' Variable 'in' expression 'do' commands 'od' ) -> ^( FOREACH Variable expression commands ) );
	public final projetParser.command_return command() throws RecognitionException {
		projetParser.command_return retval = new projetParser.command_return();
		retval.start = input.LT(1);

		CommonTree root_0 = null;

		Token string_literal25=null;
		Token string_literal27=null;
		Token string_literal28=null;
		Token string_literal30=null;
		Token string_literal31=null;
		Token string_literal32=null;
		Token string_literal33=null;
		Token string_literal35=null;
		Token string_literal37=null;
		Token string_literal38=null;
		Token string_literal40=null;
		Token string_literal42=null;
		Token string_literal43=null;
		Token Variable44=null;
		Token string_literal45=null;
		Token string_literal47=null;
		Token string_literal49=null;
		ParserRuleReturnScope c1 =null;
		ParserRuleReturnScope c2 =null;
		ParserRuleReturnScope vars24 =null;
		ParserRuleReturnScope exprs26 =null;
		ParserRuleReturnScope expression29 =null;
		ParserRuleReturnScope expression34 =null;
		ParserRuleReturnScope commands36 =null;
		ParserRuleReturnScope expression39 =null;
		ParserRuleReturnScope commands41 =null;
		ParserRuleReturnScope expression46 =null;
		ParserRuleReturnScope commands48 =null;

		CommonTree string_literal25_tree=null;
		CommonTree string_literal27_tree=null;
		CommonTree string_literal28_tree=null;
		CommonTree string_literal30_tree=null;
		CommonTree string_literal31_tree=null;
		CommonTree string_literal32_tree=null;
		CommonTree string_literal33_tree=null;
		CommonTree string_literal35_tree=null;
		CommonTree string_literal37_tree=null;
		CommonTree string_literal38_tree=null;
		CommonTree string_literal40_tree=null;
		CommonTree string_literal42_tree=null;
		CommonTree string_literal43_tree=null;
		CommonTree Variable44_tree=null;
		CommonTree string_literal45_tree=null;
		CommonTree string_literal47_tree=null;
		CommonTree string_literal49_tree=null;
		RewriteRuleTokenStream stream_34=new RewriteRuleTokenStream(adaptor,"token 34");
		RewriteRuleTokenStream stream_45=new RewriteRuleTokenStream(adaptor,"token 45");
		RewriteRuleTokenStream stream_46=new RewriteRuleTokenStream(adaptor,"token 46");
		RewriteRuleTokenStream stream_Variable=new RewriteRuleTokenStream(adaptor,"token Variable");
		RewriteRuleTokenStream stream_38=new RewriteRuleTokenStream(adaptor,"token 38");
		RewriteRuleTokenStream stream_39=new RewriteRuleTokenStream(adaptor,"token 39");
		RewriteRuleTokenStream stream_50=new RewriteRuleTokenStream(adaptor,"token 50");
		RewriteRuleTokenStream stream_40=new RewriteRuleTokenStream(adaptor,"token 40");
		RewriteRuleTokenStream stream_52=new RewriteRuleTokenStream(adaptor,"token 52");
		RewriteRuleTokenStream stream_41=new RewriteRuleTokenStream(adaptor,"token 41");
		RewriteRuleTokenStream stream_42=new RewriteRuleTokenStream(adaptor,"token 42");
		RewriteRuleTokenStream stream_54=new RewriteRuleTokenStream(adaptor,"token 54");
		RewriteRuleSubtreeStream stream_expression=new RewriteRuleSubtreeStream(adaptor,"rule expression");
		RewriteRuleSubtreeStream stream_exprs=new RewriteRuleSubtreeStream(adaptor,"rule exprs");
		RewriteRuleSubtreeStream stream_vars=new RewriteRuleSubtreeStream(adaptor,"rule vars");
		RewriteRuleSubtreeStream stream_commands=new RewriteRuleSubtreeStream(adaptor,"rule commands");

		try {
			// projet.g:58:2: ( ( vars ':=' exprs ) -> ^( ATTRIBUTION vars exprs ) | 'nop' | ( 'if' expression 'then' c1= commands ( 'else' c2= commands )? 'fi' ) -> ^( CONDITION expression $c1 ( $c2)? ) | ( 'while' expression 'do' commands 'od' ) -> ^( WHILE expression commands ) | ( 'for' expression 'do' commands 'od' ) -> ^( FOR expression commands ) | ( 'foreach' Variable 'in' expression 'do' commands 'od' ) -> ^( FOREACH Variable expression commands ) )
			int alt7=6;
			switch ( input.LA(1) ) {
			case Variable:
				{
				alt7=1;
				}
				break;
			case 49:
				{
				alt7=2;
				}
				break;
			case 45:
				{
				alt7=3;
				}
				break;
			case 54:
				{
				alt7=4;
				}
				break;
			case 41:
				{
				alt7=5;
				}
				break;
			case 42:
				{
				alt7=6;
				}
				break;
			default:
				NoViableAltException nvae =
					new NoViableAltException("", 7, 0, input);
				throw nvae;
			}
			switch (alt7) {
				case 1 :
					// projet.g:58:5: ( vars ':=' exprs )
					{
					// projet.g:58:5: ( vars ':=' exprs )
					// projet.g:58:6: vars ':=' exprs
					{
					pushFollow(FOLLOW_vars_in_command381);
					vars24=vars();
					state._fsp--;

					stream_vars.add(vars24.getTree());
					string_literal25=(Token)match(input,34,FOLLOW_34_in_command383);  
					stream_34.add(string_literal25);

					pushFollow(FOLLOW_exprs_in_command385);
					exprs26=exprs();
					state._fsp--;

					stream_exprs.add(exprs26.getTree());
					}


					// AST REWRITE
					// elements: vars, exprs
					// token labels: 
					// rule labels: retval
					// token list labels: 
					// rule list labels: 
					// wildcard labels: 
					retval.tree = root_0;
					RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.getTree():null);

					root_0 = (CommonTree)adaptor.nil();
					// 58:23: -> ^( ATTRIBUTION vars exprs )
					{
						// projet.g:58:26: ^( ATTRIBUTION vars exprs )
						{
						CommonTree root_1 = (CommonTree)adaptor.nil();
						root_1 = (CommonTree)adaptor.becomeRoot((CommonTree)adaptor.create(ATTRIBUTION, "ATTRIBUTION"), root_1);
						adaptor.addChild(root_1, stream_vars.nextTree());
						adaptor.addChild(root_1, stream_exprs.nextTree());
						adaptor.addChild(root_0, root_1);
						}

					}


					retval.tree = root_0;

					}
					break;
				case 2 :
					// projet.g:59:4: 'nop'
					{
					root_0 = (CommonTree)adaptor.nil();


					string_literal27=(Token)match(input,49,FOLLOW_49_in_command401); 
					string_literal27_tree = (CommonTree)adaptor.create(string_literal27);
					adaptor.addChild(root_0, string_literal27_tree);

					}
					break;
				case 3 :
					// projet.g:60:4: ( 'if' expression 'then' c1= commands ( 'else' c2= commands )? 'fi' )
					{
					// projet.g:60:4: ( 'if' expression 'then' c1= commands ( 'else' c2= commands )? 'fi' )
					// projet.g:60:5: 'if' expression 'then' c1= commands ( 'else' c2= commands )? 'fi'
					{
					string_literal28=(Token)match(input,45,FOLLOW_45_in_command407);  
					stream_45.add(string_literal28);

					pushFollow(FOLLOW_expression_in_command409);
					expression29=expression();
					state._fsp--;

					stream_expression.add(expression29.getTree());
					string_literal30=(Token)match(input,52,FOLLOW_52_in_command411);  
					stream_52.add(string_literal30);

					pushFollow(FOLLOW_commands_in_command415);
					c1=commands();
					state._fsp--;

					stream_commands.add(c1.getTree());
					// projet.g:60:40: ( 'else' c2= commands )?
					int alt6=2;
					int LA6_0 = input.LA(1);
					if ( (LA6_0==39) ) {
						alt6=1;
					}
					switch (alt6) {
						case 1 :
							// projet.g:60:41: 'else' c2= commands
							{
							string_literal31=(Token)match(input,39,FOLLOW_39_in_command418);  
							stream_39.add(string_literal31);

							pushFollow(FOLLOW_commands_in_command422);
							c2=commands();
							state._fsp--;

							stream_commands.add(c2.getTree());
							}
							break;

					}

					string_literal32=(Token)match(input,40,FOLLOW_40_in_command426);  
					stream_40.add(string_literal32);

					}


					// AST REWRITE
					// elements: c1, c2, expression
					// token labels: 
					// rule labels: c1, retval, c2
					// token list labels: 
					// rule list labels: 
					// wildcard labels: 
					retval.tree = root_0;
					RewriteRuleSubtreeStream stream_c1=new RewriteRuleSubtreeStream(adaptor,"rule c1",c1!=null?c1.getTree():null);
					RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.getTree():null);
					RewriteRuleSubtreeStream stream_c2=new RewriteRuleSubtreeStream(adaptor,"rule c2",c2!=null?c2.getTree():null);

					root_0 = (CommonTree)adaptor.nil();
					// 60:68: -> ^( CONDITION expression $c1 ( $c2)? )
					{
						// projet.g:60:71: ^( CONDITION expression $c1 ( $c2)? )
						{
						CommonTree root_1 = (CommonTree)adaptor.nil();
						root_1 = (CommonTree)adaptor.becomeRoot((CommonTree)adaptor.create(CONDITION, "CONDITION"), root_1);
						adaptor.addChild(root_1, stream_expression.nextTree());
						adaptor.addChild(root_1, stream_c1.nextTree());
						// projet.g:60:99: ( $c2)?
						if ( stream_c2.hasNext() ) {
							adaptor.addChild(root_1, stream_c2.nextTree());
						}
						stream_c2.reset();

						adaptor.addChild(root_0, root_1);
						}

					}


					retval.tree = root_0;

					}
					break;
				case 4 :
					// projet.g:61:4: ( 'while' expression 'do' commands 'od' )
					{
					// projet.g:61:4: ( 'while' expression 'do' commands 'od' )
					// projet.g:61:5: 'while' expression 'do' commands 'od'
					{
					string_literal33=(Token)match(input,54,FOLLOW_54_in_command448);  
					stream_54.add(string_literal33);

					pushFollow(FOLLOW_expression_in_command450);
					expression34=expression();
					state._fsp--;

					stream_expression.add(expression34.getTree());
					string_literal35=(Token)match(input,38,FOLLOW_38_in_command452);  
					stream_38.add(string_literal35);

					pushFollow(FOLLOW_commands_in_command454);
					commands36=commands();
					state._fsp--;

					stream_commands.add(commands36.getTree());
					string_literal37=(Token)match(input,50,FOLLOW_50_in_command456);  
					stream_50.add(string_literal37);

					}


					// AST REWRITE
					// elements: commands, expression
					// token labels: 
					// rule labels: retval
					// token list labels: 
					// rule list labels: 
					// wildcard labels: 
					retval.tree = root_0;
					RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.getTree():null);

					root_0 = (CommonTree)adaptor.nil();
					// 61:44: -> ^( WHILE expression commands )
					{
						// projet.g:61:47: ^( WHILE expression commands )
						{
						CommonTree root_1 = (CommonTree)adaptor.nil();
						root_1 = (CommonTree)adaptor.becomeRoot((CommonTree)adaptor.create(WHILE, "WHILE"), root_1);
						adaptor.addChild(root_1, stream_expression.nextTree());
						adaptor.addChild(root_1, stream_commands.nextTree());
						adaptor.addChild(root_0, root_1);
						}

					}


					retval.tree = root_0;

					}
					break;
				case 5 :
					// projet.g:62:4: ( 'for' expression 'do' commands 'od' )
					{
					// projet.g:62:4: ( 'for' expression 'do' commands 'od' )
					// projet.g:62:5: 'for' expression 'do' commands 'od'
					{
					string_literal38=(Token)match(input,41,FOLLOW_41_in_command473);  
					stream_41.add(string_literal38);

					pushFollow(FOLLOW_expression_in_command475);
					expression39=expression();
					state._fsp--;

					stream_expression.add(expression39.getTree());
					string_literal40=(Token)match(input,38,FOLLOW_38_in_command477);  
					stream_38.add(string_literal40);

					pushFollow(FOLLOW_commands_in_command479);
					commands41=commands();
					state._fsp--;

					stream_commands.add(commands41.getTree());
					string_literal42=(Token)match(input,50,FOLLOW_50_in_command481);  
					stream_50.add(string_literal42);

					}


					// AST REWRITE
					// elements: expression, commands
					// token labels: 
					// rule labels: retval
					// token list labels: 
					// rule list labels: 
					// wildcard labels: 
					retval.tree = root_0;
					RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.getTree():null);

					root_0 = (CommonTree)adaptor.nil();
					// 62:42: -> ^( FOR expression commands )
					{
						// projet.g:62:45: ^( FOR expression commands )
						{
						CommonTree root_1 = (CommonTree)adaptor.nil();
						root_1 = (CommonTree)adaptor.becomeRoot((CommonTree)adaptor.create(FOR, "FOR"), root_1);
						adaptor.addChild(root_1, stream_expression.nextTree());
						adaptor.addChild(root_1, stream_commands.nextTree());
						adaptor.addChild(root_0, root_1);
						}

					}


					retval.tree = root_0;

					}
					break;
				case 6 :
					// projet.g:63:4: ( 'foreach' Variable 'in' expression 'do' commands 'od' )
					{
					// projet.g:63:4: ( 'foreach' Variable 'in' expression 'do' commands 'od' )
					// projet.g:63:5: 'foreach' Variable 'in' expression 'do' commands 'od'
					{
					string_literal43=(Token)match(input,42,FOLLOW_42_in_command498);  
					stream_42.add(string_literal43);

					Variable44=(Token)match(input,Variable,FOLLOW_Variable_in_command500);  
					stream_Variable.add(Variable44);

					string_literal45=(Token)match(input,46,FOLLOW_46_in_command502);  
					stream_46.add(string_literal45);

					pushFollow(FOLLOW_expression_in_command504);
					expression46=expression();
					state._fsp--;

					stream_expression.add(expression46.getTree());
					string_literal47=(Token)match(input,38,FOLLOW_38_in_command506);  
					stream_38.add(string_literal47);

					pushFollow(FOLLOW_commands_in_command508);
					commands48=commands();
					state._fsp--;

					stream_commands.add(commands48.getTree());
					string_literal49=(Token)match(input,50,FOLLOW_50_in_command510);  
					stream_50.add(string_literal49);

					}


					// AST REWRITE
					// elements: expression, commands, Variable
					// token labels: 
					// rule labels: retval
					// token list labels: 
					// rule list labels: 
					// wildcard labels: 
					retval.tree = root_0;
					RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.getTree():null);

					root_0 = (CommonTree)adaptor.nil();
					// 63:60: -> ^( FOREACH Variable expression commands )
					{
						// projet.g:63:63: ^( FOREACH Variable expression commands )
						{
						CommonTree root_1 = (CommonTree)adaptor.nil();
						root_1 = (CommonTree)adaptor.becomeRoot((CommonTree)adaptor.create(FOREACH, "FOREACH"), root_1);
						adaptor.addChild(root_1, stream_Variable.nextNode());
						adaptor.addChild(root_1, stream_expression.nextTree());
						adaptor.addChild(root_1, stream_commands.nextTree());
						adaptor.addChild(root_0, root_1);
						}

					}


					retval.tree = root_0;

					}
					break;

			}
			retval.stop = input.LT(-1);

			retval.tree = (CommonTree)adaptor.rulePostProcessing(root_0);
			adaptor.setTokenBoundaries(retval.tree, retval.start, retval.stop);

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
			retval.tree = (CommonTree)adaptor.errorNode(input, retval.start, input.LT(-1), re);
		}
		finally {
			// do for sure before leaving
		}
		return retval;
	}
	// $ANTLR end "command"


	public static class vars_return extends ParserRuleReturnScope {
		CommonTree tree;
		@Override
		public CommonTree getTree() { return tree; }
	};


	// $ANTLR start "vars"
	// projet.g:65:1: vars : Variable ( ',' Variable )* -> ^( VARS ( Variable )+ ) ;
	public final projetParser.vars_return vars() throws RecognitionException {
		projetParser.vars_return retval = new projetParser.vars_return();
		retval.start = input.LT(1);

		CommonTree root_0 = null;

		Token Variable50=null;
		Token char_literal51=null;
		Token Variable52=null;

		CommonTree Variable50_tree=null;
		CommonTree char_literal51_tree=null;
		CommonTree Variable52_tree=null;
		RewriteRuleTokenStream stream_Variable=new RewriteRuleTokenStream(adaptor,"token Variable");
		RewriteRuleTokenStream stream_32=new RewriteRuleTokenStream(adaptor,"token 32");

		try {
			// projet.g:66:2: ( Variable ( ',' Variable )* -> ^( VARS ( Variable )+ ) )
			// projet.g:66:4: Variable ( ',' Variable )*
			{
			Variable50=(Token)match(input,Variable,FOLLOW_Variable_in_vars533);  
			stream_Variable.add(Variable50);

			// projet.g:66:13: ( ',' Variable )*
			loop8:
			while (true) {
				int alt8=2;
				int LA8_0 = input.LA(1);
				if ( (LA8_0==32) ) {
					alt8=1;
				}

				switch (alt8) {
				case 1 :
					// projet.g:66:14: ',' Variable
					{
					char_literal51=(Token)match(input,32,FOLLOW_32_in_vars536);  
					stream_32.add(char_literal51);

					Variable52=(Token)match(input,Variable,FOLLOW_Variable_in_vars538);  
					stream_Variable.add(Variable52);

					}
					break;

				default :
					break loop8;
				}
			}


			// AST REWRITE
			// elements: Variable
			// token labels: 
			// rule labels: retval
			// token list labels: 
			// rule list labels: 
			// wildcard labels: 
			retval.tree = root_0;
			RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.getTree():null);

			root_0 = (CommonTree)adaptor.nil();
			// 66:29: -> ^( VARS ( Variable )+ )
			{
				// projet.g:66:32: ^( VARS ( Variable )+ )
				{
				CommonTree root_1 = (CommonTree)adaptor.nil();
				root_1 = (CommonTree)adaptor.becomeRoot((CommonTree)adaptor.create(VARS, "VARS"), root_1);
				if ( !(stream_Variable.hasNext()) ) {
					throw new RewriteEarlyExitException();
				}
				while ( stream_Variable.hasNext() ) {
					adaptor.addChild(root_1, stream_Variable.nextNode());
				}
				stream_Variable.reset();

				adaptor.addChild(root_0, root_1);
				}

			}


			retval.tree = root_0;

			}

			retval.stop = input.LT(-1);

			retval.tree = (CommonTree)adaptor.rulePostProcessing(root_0);
			adaptor.setTokenBoundaries(retval.tree, retval.start, retval.stop);

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
			retval.tree = (CommonTree)adaptor.errorNode(input, retval.start, input.LT(-1), re);
		}
		finally {
			// do for sure before leaving
		}
		return retval;
	}
	// $ANTLR end "vars"


	public static class exprs_return extends ParserRuleReturnScope {
		CommonTree tree;
		@Override
		public CommonTree getTree() { return tree; }
	};


	// $ANTLR start "exprs"
	// projet.g:68:1: exprs : expression ( ',' expression )* -> ^( ARGUMENTS ( expression )+ ) ;
	public final projetParser.exprs_return exprs() throws RecognitionException {
		projetParser.exprs_return retval = new projetParser.exprs_return();
		retval.start = input.LT(1);

		CommonTree root_0 = null;

		Token char_literal54=null;
		ParserRuleReturnScope expression53 =null;
		ParserRuleReturnScope expression55 =null;

		CommonTree char_literal54_tree=null;
		RewriteRuleTokenStream stream_32=new RewriteRuleTokenStream(adaptor,"token 32");
		RewriteRuleSubtreeStream stream_expression=new RewriteRuleSubtreeStream(adaptor,"rule expression");

		try {
			// projet.g:69:2: ( expression ( ',' expression )* -> ^( ARGUMENTS ( expression )+ ) )
			// projet.g:69:4: expression ( ',' expression )*
			{
			pushFollow(FOLLOW_expression_in_exprs559);
			expression53=expression();
			state._fsp--;

			stream_expression.add(expression53.getTree());
			// projet.g:69:15: ( ',' expression )*
			loop9:
			while (true) {
				int alt9=2;
				int LA9_0 = input.LA(1);
				if ( (LA9_0==32) ) {
					alt9=1;
				}

				switch (alt9) {
				case 1 :
					// projet.g:69:16: ',' expression
					{
					char_literal54=(Token)match(input,32,FOLLOW_32_in_exprs562);  
					stream_32.add(char_literal54);

					pushFollow(FOLLOW_expression_in_exprs564);
					expression55=expression();
					state._fsp--;

					stream_expression.add(expression55.getTree());
					}
					break;

				default :
					break loop9;
				}
			}


			// AST REWRITE
			// elements: expression
			// token labels: 
			// rule labels: retval
			// token list labels: 
			// rule list labels: 
			// wildcard labels: 
			retval.tree = root_0;
			RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.getTree():null);

			root_0 = (CommonTree)adaptor.nil();
			// 69:33: -> ^( ARGUMENTS ( expression )+ )
			{
				// projet.g:69:36: ^( ARGUMENTS ( expression )+ )
				{
				CommonTree root_1 = (CommonTree)adaptor.nil();
				root_1 = (CommonTree)adaptor.becomeRoot((CommonTree)adaptor.create(ARGUMENTS, "ARGUMENTS"), root_1);
				if ( !(stream_expression.hasNext()) ) {
					throw new RewriteEarlyExitException();
				}
				while ( stream_expression.hasNext() ) {
					adaptor.addChild(root_1, stream_expression.nextTree());
				}
				stream_expression.reset();

				adaptor.addChild(root_0, root_1);
				}

			}


			retval.tree = root_0;

			}

			retval.stop = input.LT(-1);

			retval.tree = (CommonTree)adaptor.rulePostProcessing(root_0);
			adaptor.setTokenBoundaries(retval.tree, retval.start, retval.stop);

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
			retval.tree = (CommonTree)adaptor.errorNode(input, retval.start, input.LT(-1), re);
		}
		finally {
			// do for sure before leaving
		}
		return retval;
	}
	// $ANTLR end "exprs"


	public static class exprBase_return extends ParserRuleReturnScope {
		CommonTree tree;
		@Override
		public CommonTree getTree() { return tree; }
	};


	// $ANTLR start "exprBase"
	// projet.g:71:1: exprBase : ( ( 'nil' | Variable | Symbol ) | '(' 'cons' lexpr ')' -> ^( CONS lexpr ) | '(' 'list' lexpr ')' -> ^( LIST lexpr ) | '(' 'hd' lexpr ')' -> ^( HD lexpr ) | '(' 'tl' lexpr ')' -> ^( TL lexpr ) | '(' Symbol lexpr ')' -> ^( CALL Symbol lexpr ) );
	public final projetParser.exprBase_return exprBase() throws RecognitionException {
		projetParser.exprBase_return retval = new projetParser.exprBase_return();
		retval.start = input.LT(1);

		CommonTree root_0 = null;

		Token set56=null;
		Token char_literal57=null;
		Token string_literal58=null;
		Token char_literal60=null;
		Token char_literal61=null;
		Token string_literal62=null;
		Token char_literal64=null;
		Token char_literal65=null;
		Token string_literal66=null;
		Token char_literal68=null;
		Token char_literal69=null;
		Token string_literal70=null;
		Token char_literal72=null;
		Token char_literal73=null;
		Token Symbol74=null;
		Token char_literal76=null;
		ParserRuleReturnScope lexpr59 =null;
		ParserRuleReturnScope lexpr63 =null;
		ParserRuleReturnScope lexpr67 =null;
		ParserRuleReturnScope lexpr71 =null;
		ParserRuleReturnScope lexpr75 =null;

		CommonTree set56_tree=null;
		CommonTree char_literal57_tree=null;
		CommonTree string_literal58_tree=null;
		CommonTree char_literal60_tree=null;
		CommonTree char_literal61_tree=null;
		CommonTree string_literal62_tree=null;
		CommonTree char_literal64_tree=null;
		CommonTree char_literal65_tree=null;
		CommonTree string_literal66_tree=null;
		CommonTree char_literal68_tree=null;
		CommonTree char_literal69_tree=null;
		CommonTree string_literal70_tree=null;
		CommonTree char_literal72_tree=null;
		CommonTree char_literal73_tree=null;
		CommonTree Symbol74_tree=null;
		CommonTree char_literal76_tree=null;
		RewriteRuleTokenStream stream_44=new RewriteRuleTokenStream(adaptor,"token 44");
		RewriteRuleTokenStream stream_47=new RewriteRuleTokenStream(adaptor,"token 47");
		RewriteRuleTokenStream stream_37=new RewriteRuleTokenStream(adaptor,"token 37");
		RewriteRuleTokenStream stream_Symbol=new RewriteRuleTokenStream(adaptor,"token Symbol");
		RewriteRuleTokenStream stream_30=new RewriteRuleTokenStream(adaptor,"token 30");
		RewriteRuleTokenStream stream_31=new RewriteRuleTokenStream(adaptor,"token 31");
		RewriteRuleTokenStream stream_53=new RewriteRuleTokenStream(adaptor,"token 53");
		RewriteRuleSubtreeStream stream_lexpr=new RewriteRuleSubtreeStream(adaptor,"rule lexpr");

		try {
			// projet.g:72:2: ( ( 'nil' | Variable | Symbol ) | '(' 'cons' lexpr ')' -> ^( CONS lexpr ) | '(' 'list' lexpr ')' -> ^( LIST lexpr ) | '(' 'hd' lexpr ')' -> ^( HD lexpr ) | '(' 'tl' lexpr ')' -> ^( TL lexpr ) | '(' Symbol lexpr ')' -> ^( CALL Symbol lexpr ) )
			int alt10=6;
			int LA10_0 = input.LA(1);
			if ( (LA10_0==Symbol||LA10_0==Variable||LA10_0==48) ) {
				alt10=1;
			}
			else if ( (LA10_0==30) ) {
				switch ( input.LA(2) ) {
				case 37:
					{
					alt10=2;
					}
					break;
				case 47:
					{
					alt10=3;
					}
					break;
				case 44:
					{
					alt10=4;
					}
					break;
				case 53:
					{
					alt10=5;
					}
					break;
				case Symbol:
					{
					alt10=6;
					}
					break;
				default:
					int nvaeMark = input.mark();
					try {
						input.consume();
						NoViableAltException nvae =
							new NoViableAltException("", 10, 2, input);
						throw nvae;
					} finally {
						input.rewind(nvaeMark);
					}
				}
			}

			else {
				NoViableAltException nvae =
					new NoViableAltException("", 10, 0, input);
				throw nvae;
			}

			switch (alt10) {
				case 1 :
					// projet.g:72:4: ( 'nil' | Variable | Symbol )
					{
					root_0 = (CommonTree)adaptor.nil();


					set56=input.LT(1);
					if ( input.LA(1)==Symbol||input.LA(1)==Variable||input.LA(1)==48 ) {
						input.consume();
						adaptor.addChild(root_0, (CommonTree)adaptor.create(set56));
						state.errorRecovery=false;
					}
					else {
						MismatchedSetException mse = new MismatchedSetException(null,input);
						throw mse;
					}
					}
					break;
				case 2 :
					// projet.g:73:4: '(' 'cons' lexpr ')'
					{
					char_literal57=(Token)match(input,30,FOLLOW_30_in_exprBase601);  
					stream_30.add(char_literal57);

					string_literal58=(Token)match(input,37,FOLLOW_37_in_exprBase603);  
					stream_37.add(string_literal58);

					pushFollow(FOLLOW_lexpr_in_exprBase605);
					lexpr59=lexpr();
					state._fsp--;

					stream_lexpr.add(lexpr59.getTree());
					char_literal60=(Token)match(input,31,FOLLOW_31_in_exprBase607);  
					stream_31.add(char_literal60);


					// AST REWRITE
					// elements: lexpr
					// token labels: 
					// rule labels: retval
					// token list labels: 
					// rule list labels: 
					// wildcard labels: 
					retval.tree = root_0;
					RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.getTree():null);

					root_0 = (CommonTree)adaptor.nil();
					// 73:25: -> ^( CONS lexpr )
					{
						// projet.g:73:28: ^( CONS lexpr )
						{
						CommonTree root_1 = (CommonTree)adaptor.nil();
						root_1 = (CommonTree)adaptor.becomeRoot((CommonTree)adaptor.create(CONS, "CONS"), root_1);
						adaptor.addChild(root_1, stream_lexpr.nextTree());
						adaptor.addChild(root_0, root_1);
						}

					}


					retval.tree = root_0;

					}
					break;
				case 3 :
					// projet.g:74:5: '(' 'list' lexpr ')'
					{
					char_literal61=(Token)match(input,30,FOLLOW_30_in_exprBase622);  
					stream_30.add(char_literal61);

					string_literal62=(Token)match(input,47,FOLLOW_47_in_exprBase624);  
					stream_47.add(string_literal62);

					pushFollow(FOLLOW_lexpr_in_exprBase626);
					lexpr63=lexpr();
					state._fsp--;

					stream_lexpr.add(lexpr63.getTree());
					char_literal64=(Token)match(input,31,FOLLOW_31_in_exprBase628);  
					stream_31.add(char_literal64);


					// AST REWRITE
					// elements: lexpr
					// token labels: 
					// rule labels: retval
					// token list labels: 
					// rule list labels: 
					// wildcard labels: 
					retval.tree = root_0;
					RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.getTree():null);

					root_0 = (CommonTree)adaptor.nil();
					// 74:26: -> ^( LIST lexpr )
					{
						// projet.g:74:29: ^( LIST lexpr )
						{
						CommonTree root_1 = (CommonTree)adaptor.nil();
						root_1 = (CommonTree)adaptor.becomeRoot((CommonTree)adaptor.create(LIST, "LIST"), root_1);
						adaptor.addChild(root_1, stream_lexpr.nextTree());
						adaptor.addChild(root_0, root_1);
						}

					}


					retval.tree = root_0;

					}
					break;
				case 4 :
					// projet.g:75:4: '(' 'hd' lexpr ')'
					{
					char_literal65=(Token)match(input,30,FOLLOW_30_in_exprBase641);  
					stream_30.add(char_literal65);

					string_literal66=(Token)match(input,44,FOLLOW_44_in_exprBase643);  
					stream_44.add(string_literal66);

					pushFollow(FOLLOW_lexpr_in_exprBase645);
					lexpr67=lexpr();
					state._fsp--;

					stream_lexpr.add(lexpr67.getTree());
					char_literal68=(Token)match(input,31,FOLLOW_31_in_exprBase647);  
					stream_31.add(char_literal68);


					// AST REWRITE
					// elements: lexpr
					// token labels: 
					// rule labels: retval
					// token list labels: 
					// rule list labels: 
					// wildcard labels: 
					retval.tree = root_0;
					RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.getTree():null);

					root_0 = (CommonTree)adaptor.nil();
					// 75:24: -> ^( HD lexpr )
					{
						// projet.g:75:27: ^( HD lexpr )
						{
						CommonTree root_1 = (CommonTree)adaptor.nil();
						root_1 = (CommonTree)adaptor.becomeRoot((CommonTree)adaptor.create(HD, "HD"), root_1);
						adaptor.addChild(root_1, stream_lexpr.nextTree());
						adaptor.addChild(root_0, root_1);
						}

					}


					retval.tree = root_0;

					}
					break;
				case 5 :
					// projet.g:76:5: '(' 'tl' lexpr ')'
					{
					char_literal69=(Token)match(input,30,FOLLOW_30_in_exprBase662);  
					stream_30.add(char_literal69);

					string_literal70=(Token)match(input,53,FOLLOW_53_in_exprBase664);  
					stream_53.add(string_literal70);

					pushFollow(FOLLOW_lexpr_in_exprBase666);
					lexpr71=lexpr();
					state._fsp--;

					stream_lexpr.add(lexpr71.getTree());
					char_literal72=(Token)match(input,31,FOLLOW_31_in_exprBase668);  
					stream_31.add(char_literal72);


					// AST REWRITE
					// elements: lexpr
					// token labels: 
					// rule labels: retval
					// token list labels: 
					// rule list labels: 
					// wildcard labels: 
					retval.tree = root_0;
					RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.getTree():null);

					root_0 = (CommonTree)adaptor.nil();
					// 76:24: -> ^( TL lexpr )
					{
						// projet.g:76:27: ^( TL lexpr )
						{
						CommonTree root_1 = (CommonTree)adaptor.nil();
						root_1 = (CommonTree)adaptor.becomeRoot((CommonTree)adaptor.create(TL, "TL"), root_1);
						adaptor.addChild(root_1, stream_lexpr.nextTree());
						adaptor.addChild(root_0, root_1);
						}

					}


					retval.tree = root_0;

					}
					break;
				case 6 :
					// projet.g:77:4: '(' Symbol lexpr ')'
					{
					char_literal73=(Token)match(input,30,FOLLOW_30_in_exprBase681);  
					stream_30.add(char_literal73);

					Symbol74=(Token)match(input,Symbol,FOLLOW_Symbol_in_exprBase684);  
					stream_Symbol.add(Symbol74);

					pushFollow(FOLLOW_lexpr_in_exprBase686);
					lexpr75=lexpr();
					state._fsp--;

					stream_lexpr.add(lexpr75.getTree());
					char_literal76=(Token)match(input,31,FOLLOW_31_in_exprBase688);  
					stream_31.add(char_literal76);


					// AST REWRITE
					// elements: Symbol, lexpr
					// token labels: 
					// rule labels: retval
					// token list labels: 
					// rule list labels: 
					// wildcard labels: 
					retval.tree = root_0;
					RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.getTree():null);

					root_0 = (CommonTree)adaptor.nil();
					// 77:26: -> ^( CALL Symbol lexpr )
					{
						// projet.g:77:29: ^( CALL Symbol lexpr )
						{
						CommonTree root_1 = (CommonTree)adaptor.nil();
						root_1 = (CommonTree)adaptor.becomeRoot((CommonTree)adaptor.create(CALL, "CALL"), root_1);
						adaptor.addChild(root_1, stream_Symbol.nextNode());
						adaptor.addChild(root_1, stream_lexpr.nextTree());
						adaptor.addChild(root_0, root_1);
						}

					}


					retval.tree = root_0;

					}
					break;

			}
			retval.stop = input.LT(-1);

			retval.tree = (CommonTree)adaptor.rulePostProcessing(root_0);
			adaptor.setTokenBoundaries(retval.tree, retval.start, retval.stop);

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
			retval.tree = (CommonTree)adaptor.errorNode(input, retval.start, input.LT(-1), re);
		}
		finally {
			// do for sure before leaving
		}
		return retval;
	}
	// $ANTLR end "exprBase"


	public static class expression_return extends ParserRuleReturnScope {
		CommonTree tree;
		@Override
		public CommonTree getTree() { return tree; }
	};


	// $ANTLR start "expression"
	// projet.g:79:1: expression : exprBase ( '=?' exprBase )? -> ^( VALUE exprBase ( exprBase )? ) ;
	public final projetParser.expression_return expression() throws RecognitionException {
		projetParser.expression_return retval = new projetParser.expression_return();
		retval.start = input.LT(1);

		CommonTree root_0 = null;

		Token string_literal78=null;
		ParserRuleReturnScope exprBase77 =null;
		ParserRuleReturnScope exprBase79 =null;

		CommonTree string_literal78_tree=null;
		RewriteRuleTokenStream stream_36=new RewriteRuleTokenStream(adaptor,"token 36");
		RewriteRuleSubtreeStream stream_exprBase=new RewriteRuleSubtreeStream(adaptor,"rule exprBase");

		try {
			// projet.g:80:2: ( exprBase ( '=?' exprBase )? -> ^( VALUE exprBase ( exprBase )? ) )
			// projet.g:80:4: exprBase ( '=?' exprBase )?
			{
			pushFollow(FOLLOW_exprBase_in_expression709);
			exprBase77=exprBase();
			state._fsp--;

			stream_exprBase.add(exprBase77.getTree());
			// projet.g:80:13: ( '=?' exprBase )?
			int alt11=2;
			int LA11_0 = input.LA(1);
			if ( (LA11_0==36) ) {
				alt11=1;
			}
			switch (alt11) {
				case 1 :
					// projet.g:80:14: '=?' exprBase
					{
					string_literal78=(Token)match(input,36,FOLLOW_36_in_expression712);  
					stream_36.add(string_literal78);

					pushFollow(FOLLOW_exprBase_in_expression714);
					exprBase79=exprBase();
					state._fsp--;

					stream_exprBase.add(exprBase79.getTree());
					}
					break;

			}


			// AST REWRITE
			// elements: exprBase, exprBase
			// token labels: 
			// rule labels: retval
			// token list labels: 
			// rule list labels: 
			// wildcard labels: 
			retval.tree = root_0;
			RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.getTree():null);

			root_0 = (CommonTree)adaptor.nil();
			// 80:30: -> ^( VALUE exprBase ( exprBase )? )
			{
				// projet.g:80:33: ^( VALUE exprBase ( exprBase )? )
				{
				CommonTree root_1 = (CommonTree)adaptor.nil();
				root_1 = (CommonTree)adaptor.becomeRoot((CommonTree)adaptor.create(VALUE, "VALUE"), root_1);
				adaptor.addChild(root_1, stream_exprBase.nextTree());
				// projet.g:80:50: ( exprBase )?
				if ( stream_exprBase.hasNext() ) {
					adaptor.addChild(root_1, stream_exprBase.nextTree());
				}
				stream_exprBase.reset();

				adaptor.addChild(root_0, root_1);
				}

			}


			retval.tree = root_0;

			}

			retval.stop = input.LT(-1);

			retval.tree = (CommonTree)adaptor.rulePostProcessing(root_0);
			adaptor.setTokenBoundaries(retval.tree, retval.start, retval.stop);

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
			retval.tree = (CommonTree)adaptor.errorNode(input, retval.start, input.LT(-1), re);
		}
		finally {
			// do for sure before leaving
		}
		return retval;
	}
	// $ANTLR end "expression"


	public static class lexpr_return extends ParserRuleReturnScope {
		CommonTree tree;
		@Override
		public CommonTree getTree() { return tree; }
	};


	// $ANTLR start "lexpr"
	// projet.g:82:1: lexpr : ( exprBase )+ -> ^( LIST_EXPRESSIONS ( exprBase )+ ) ;
	public final projetParser.lexpr_return lexpr() throws RecognitionException {
		projetParser.lexpr_return retval = new projetParser.lexpr_return();
		retval.start = input.LT(1);

		CommonTree root_0 = null;

		ParserRuleReturnScope exprBase80 =null;

		RewriteRuleSubtreeStream stream_exprBase=new RewriteRuleSubtreeStream(adaptor,"rule exprBase");

		try {
			// projet.g:83:2: ( ( exprBase )+ -> ^( LIST_EXPRESSIONS ( exprBase )+ ) )
			// projet.g:83:4: ( exprBase )+
			{
			// projet.g:83:4: ( exprBase )+
			int cnt12=0;
			loop12:
			while (true) {
				int alt12=2;
				int LA12_0 = input.LA(1);
				if ( (LA12_0==Symbol||LA12_0==Variable||LA12_0==30||LA12_0==48) ) {
					alt12=1;
				}

				switch (alt12) {
				case 1 :
					// projet.g:83:4: exprBase
					{
					pushFollow(FOLLOW_exprBase_in_lexpr739);
					exprBase80=exprBase();
					state._fsp--;

					stream_exprBase.add(exprBase80.getTree());
					}
					break;

				default :
					if ( cnt12 >= 1 ) break loop12;
					EarlyExitException eee = new EarlyExitException(12, input);
					throw eee;
				}
				cnt12++;
			}


			// AST REWRITE
			// elements: exprBase
			// token labels: 
			// rule labels: retval
			// token list labels: 
			// rule list labels: 
			// wildcard labels: 
			retval.tree = root_0;
			RewriteRuleSubtreeStream stream_retval=new RewriteRuleSubtreeStream(adaptor,"rule retval",retval!=null?retval.getTree():null);

			root_0 = (CommonTree)adaptor.nil();
			// 83:14: -> ^( LIST_EXPRESSIONS ( exprBase )+ )
			{
				// projet.g:83:17: ^( LIST_EXPRESSIONS ( exprBase )+ )
				{
				CommonTree root_1 = (CommonTree)adaptor.nil();
				root_1 = (CommonTree)adaptor.becomeRoot((CommonTree)adaptor.create(LIST_EXPRESSIONS, "LIST_EXPRESSIONS"), root_1);
				if ( !(stream_exprBase.hasNext()) ) {
					throw new RewriteEarlyExitException();
				}
				while ( stream_exprBase.hasNext() ) {
					adaptor.addChild(root_1, stream_exprBase.nextTree());
				}
				stream_exprBase.reset();

				adaptor.addChild(root_0, root_1);
				}

			}


			retval.tree = root_0;

			}

			retval.stop = input.LT(-1);

			retval.tree = (CommonTree)adaptor.rulePostProcessing(root_0);
			adaptor.setTokenBoundaries(retval.tree, retval.start, retval.stop);

		}
		catch (RecognitionException re) {
			reportError(re);
			recover(input,re);
			retval.tree = (CommonTree)adaptor.errorNode(input, retval.start, input.LT(-1), re);
		}
		finally {
			// do for sure before leaving
		}
		return retval;
	}
	// $ANTLR end "lexpr"

	// Delegated rules



	public static final BitSet FOLLOW_program_in_start177 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_function_in_program191 = new BitSet(new long[]{0x0000080000000002L});
	public static final BitSet FOLLOW_43_in_function207 = new BitSet(new long[]{0x0000000000400000L});
	public static final BitSet FOLLOW_Symbol_in_function209 = new BitSet(new long[]{0x0000000200000000L});
	public static final BitSet FOLLOW_33_in_function211 = new BitSet(new long[]{0x0008000000000000L});
	public static final BitSet FOLLOW_definition_in_function213 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_51_in_definition234 = new BitSet(new long[]{0x0000000024000000L});
	public static final BitSet FOLLOW_input_in_definition236 = new BitSet(new long[]{0x0000000020000000L});
	public static final BitSet FOLLOW_29_in_definition238 = new BitSet(new long[]{0x0042260004000000L});
	public static final BitSet FOLLOW_commands_in_definition240 = new BitSet(new long[]{0x0000000020000000L});
	public static final BitSet FOLLOW_29_in_definition242 = new BitSet(new long[]{0x0080000000000000L});
	public static final BitSet FOLLOW_55_in_definition244 = new BitSet(new long[]{0x0000000004000000L});
	public static final BitSet FOLLOW_output_in_definition246 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_inputSub_in_input271 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_Variable_in_inputSub293 = new BitSet(new long[]{0x0000000100000002L});
	public static final BitSet FOLLOW_32_in_inputSub296 = new BitSet(new long[]{0x0000000004000000L});
	public static final BitSet FOLLOW_Variable_in_inputSub298 = new BitSet(new long[]{0x0000000100000002L});
	public static final BitSet FOLLOW_Variable_in_output318 = new BitSet(new long[]{0x0000000100000002L});
	public static final BitSet FOLLOW_32_in_output321 = new BitSet(new long[]{0x0000000004000000L});
	public static final BitSet FOLLOW_Variable_in_output323 = new BitSet(new long[]{0x0000000100000002L});
	public static final BitSet FOLLOW_command_in_commands348 = new BitSet(new long[]{0x0000000800000002L});
	public static final BitSet FOLLOW_35_in_commands351 = new BitSet(new long[]{0x0042260004000000L});
	public static final BitSet FOLLOW_command_in_commands353 = new BitSet(new long[]{0x0000000800000002L});
	public static final BitSet FOLLOW_vars_in_command381 = new BitSet(new long[]{0x0000000400000000L});
	public static final BitSet FOLLOW_34_in_command383 = new BitSet(new long[]{0x0001000044400000L});
	public static final BitSet FOLLOW_exprs_in_command385 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_49_in_command401 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_45_in_command407 = new BitSet(new long[]{0x0001000044400000L});
	public static final BitSet FOLLOW_expression_in_command409 = new BitSet(new long[]{0x0010000000000000L});
	public static final BitSet FOLLOW_52_in_command411 = new BitSet(new long[]{0x0042260004000000L});
	public static final BitSet FOLLOW_commands_in_command415 = new BitSet(new long[]{0x0000018000000000L});
	public static final BitSet FOLLOW_39_in_command418 = new BitSet(new long[]{0x0042260004000000L});
	public static final BitSet FOLLOW_commands_in_command422 = new BitSet(new long[]{0x0000010000000000L});
	public static final BitSet FOLLOW_40_in_command426 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_54_in_command448 = new BitSet(new long[]{0x0001000044400000L});
	public static final BitSet FOLLOW_expression_in_command450 = new BitSet(new long[]{0x0000004000000000L});
	public static final BitSet FOLLOW_38_in_command452 = new BitSet(new long[]{0x0042260004000000L});
	public static final BitSet FOLLOW_commands_in_command454 = new BitSet(new long[]{0x0004000000000000L});
	public static final BitSet FOLLOW_50_in_command456 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_41_in_command473 = new BitSet(new long[]{0x0001000044400000L});
	public static final BitSet FOLLOW_expression_in_command475 = new BitSet(new long[]{0x0000004000000000L});
	public static final BitSet FOLLOW_38_in_command477 = new BitSet(new long[]{0x0042260004000000L});
	public static final BitSet FOLLOW_commands_in_command479 = new BitSet(new long[]{0x0004000000000000L});
	public static final BitSet FOLLOW_50_in_command481 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_42_in_command498 = new BitSet(new long[]{0x0000000004000000L});
	public static final BitSet FOLLOW_Variable_in_command500 = new BitSet(new long[]{0x0000400000000000L});
	public static final BitSet FOLLOW_46_in_command502 = new BitSet(new long[]{0x0001000044400000L});
	public static final BitSet FOLLOW_expression_in_command504 = new BitSet(new long[]{0x0000004000000000L});
	public static final BitSet FOLLOW_38_in_command506 = new BitSet(new long[]{0x0042260004000000L});
	public static final BitSet FOLLOW_commands_in_command508 = new BitSet(new long[]{0x0004000000000000L});
	public static final BitSet FOLLOW_50_in_command510 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_Variable_in_vars533 = new BitSet(new long[]{0x0000000100000002L});
	public static final BitSet FOLLOW_32_in_vars536 = new BitSet(new long[]{0x0000000004000000L});
	public static final BitSet FOLLOW_Variable_in_vars538 = new BitSet(new long[]{0x0000000100000002L});
	public static final BitSet FOLLOW_expression_in_exprs559 = new BitSet(new long[]{0x0000000100000002L});
	public static final BitSet FOLLOW_32_in_exprs562 = new BitSet(new long[]{0x0001000044400000L});
	public static final BitSet FOLLOW_expression_in_exprs564 = new BitSet(new long[]{0x0000000100000002L});
	public static final BitSet FOLLOW_set_in_exprBase586 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_30_in_exprBase601 = new BitSet(new long[]{0x0000002000000000L});
	public static final BitSet FOLLOW_37_in_exprBase603 = new BitSet(new long[]{0x0001000044400000L});
	public static final BitSet FOLLOW_lexpr_in_exprBase605 = new BitSet(new long[]{0x0000000080000000L});
	public static final BitSet FOLLOW_31_in_exprBase607 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_30_in_exprBase622 = new BitSet(new long[]{0x0000800000000000L});
	public static final BitSet FOLLOW_47_in_exprBase624 = new BitSet(new long[]{0x0001000044400000L});
	public static final BitSet FOLLOW_lexpr_in_exprBase626 = new BitSet(new long[]{0x0000000080000000L});
	public static final BitSet FOLLOW_31_in_exprBase628 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_30_in_exprBase641 = new BitSet(new long[]{0x0000100000000000L});
	public static final BitSet FOLLOW_44_in_exprBase643 = new BitSet(new long[]{0x0001000044400000L});
	public static final BitSet FOLLOW_lexpr_in_exprBase645 = new BitSet(new long[]{0x0000000080000000L});
	public static final BitSet FOLLOW_31_in_exprBase647 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_30_in_exprBase662 = new BitSet(new long[]{0x0020000000000000L});
	public static final BitSet FOLLOW_53_in_exprBase664 = new BitSet(new long[]{0x0001000044400000L});
	public static final BitSet FOLLOW_lexpr_in_exprBase666 = new BitSet(new long[]{0x0000000080000000L});
	public static final BitSet FOLLOW_31_in_exprBase668 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_30_in_exprBase681 = new BitSet(new long[]{0x0000000000400000L});
	public static final BitSet FOLLOW_Symbol_in_exprBase684 = new BitSet(new long[]{0x0001000044400000L});
	public static final BitSet FOLLOW_lexpr_in_exprBase686 = new BitSet(new long[]{0x0000000080000000L});
	public static final BitSet FOLLOW_31_in_exprBase688 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_exprBase_in_expression709 = new BitSet(new long[]{0x0000001000000002L});
	public static final BitSet FOLLOW_36_in_expression712 = new BitSet(new long[]{0x0001000044400000L});
	public static final BitSet FOLLOW_exprBase_in_expression714 = new BitSet(new long[]{0x0000000000000002L});
	public static final BitSet FOLLOW_exprBase_in_lexpr739 = new BitSet(new long[]{0x0001000044400002L});
}
