%{
	import main.compilador.AnalizadorLexico;
	import java.io.*;
%}

%token IDENTIFICADOR ENTERO_I CADENA MAS MENOS POR DIV ASIGN ASIGN_DOBLE IGUAL DISTINTO MAYOR MENOR MAYOR_IGUAL MENOR_IGUAL FLECHA FROM LAMBDA TRUNC VAR PRINT RETURN FOR TO IF ELSE ENDIF CR INT

%start programa
%%
programa
	: IDENTIFICADOR bloque
	;
bloque
	: '{' lista_sentencias '}'
	;
lista_sentencias
	:
	| lista_sentencias sentencia
	;
sentencia
	: declaracion
	| asignacion
	| print_stmt
	| error_stmt
	;
declaracion
	: INT lista_ids ';'
	| INT lista_ids CR
	;
lista_ids
	: IDENTIFICADOR
	| lista_ids ',' IDENTIFICADOR
	;
asignacion
	: IDENTIFICADOR ASIGN expresion ';'
	| IDENTIFICADOR ASIGN expresion CR
	;
print_stmt
	: PRINT '(' CADENA ')' ';'
	| PRINT '(' expresion ')' ';'
	| PRINT '(' CADENA ')' CR
	| PRINT '(' expresion ')' CR
	;

error_stmt
    : error ';' { Main.errores.add("Linea: " + AnalizadorLexico.getcontador_lineas() + " | sentencia inválida."); }
    ;

expresion
    : expresion MAS termino
    | expresion MENOS termino
    | termino
    ;

termino
    : termino POR factor
    | termino DIV factor
    | factor
    ;

factor
    : IDENTIFICADOR
    | ENTERO_I
    | '(' expresion ')'
    | TRUNC '(' expresion ')'   /* ya lo tenés en lista de temas */
    ;
%%

public int yylex() {
  return (AnalizadorLexico.yylex());
}

public void yyerror(String s){
  //Main.errores.add("Parser: " + s);
}
