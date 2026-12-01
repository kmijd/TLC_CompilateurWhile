grammar projet;

options {
    output = AST;
    ASTLabelType = CommonTree;
}

tokens {
    CREATE_FUNCTION;
    DEF;
    INPUTS;
    LIST_COMMANDS;
    OUTPUTS;
    LIST_EXPRESSIONS;
    ARGUMENTS;
    ATTRIBUTION;
    VALUE;
    CONDITION;
    FOR;
    FOREACH;
    CONS;
    LIST;
    TL;
    HD;
    CALL;
    WHILE;
    VARS;
}

@header {
package compiler;
}

@lexer::header {
package compiler;
}

start 	:	 program;

program
    :   function+
    ;

function 
	:	'function' Symbol ':' definition -> ^(CREATE_FUNCTION Symbol definition);
	
definition 
	:	'read' input '%' commands '%' 'write' output -> ^( DEF input commands output);
	
input 	
	:	inputSub? -> ^(INPUTS inputSub?)
	;

inputSub 
	:	Variable (',' Variable)* -> Variable+
	;
	
output 
	: Variable (',' Variable)* -> ^(OUTPUTS Variable+);

commands
    :   command (';' command)* -> ^(LIST_COMMANDS command+)
    ;
	
command
	:  (vars ':=' exprs) -> ^(ATTRIBUTION vars exprs)
	| 'nop'
	| ('if' expression 'then' c1=commands ('else' c2=commands)? 'fi') -> ^(CONDITION expression $c1 $c2?)
	| ('while' expression 'do' commands 'od') -> ^(WHILE expression commands)
	| ('for' expression 'do' commands 'od') -> ^(FOR expression commands)
	| ('foreach' Variable 'in' expression 'do' commands 'od') -> ^(FOREACH Variable expression commands)
	;
vars
	:	Variable (',' Variable)* -> ^(VARS Variable+);
	
exprs
	:	expression (',' expression)* -> ^(ARGUMENTS expression+);
	
exprBase 
	:	('nil' | Variable | Symbol)
	|	'(' 'cons' lexpr ')' -> ^(CONS lexpr) 
	| 	'(' 'list' lexpr ')' -> ^(LIST lexpr)
	|	'(' 'hd' lexpr ')'  -> ^(HD lexpr)
	| 	'(' 'tl' lexpr ')' -> ^(TL lexpr)
	|	'('  Symbol lexpr ')' -> ^(CALL Symbol lexpr);
	
expression 
	:	exprBase ('=?' exprBase)? -> ^(VALUE exprBase exprBase?);
	
lexpr 	
	:	exprBase+ -> ^(LIST_EXPRESSIONS exprBase+);
	
WS
    :   (' ' | '\t' | '\r' | '\n')+ { $channel = HIDDEN; }
    ;
	
Variable 
	:	Maj (Maj | Min | Dec )*('!'|'?')? ;
	
Symbol 
	:	Min (Maj | Min | Dec )*('!'|'?')? ;
	

fragment Min
	:	'a' .. 'z';
	
fragment Maj
	:	'A' .. 'Z';
	
fragment Dec
	:	'0' .. '9';	