%{
	import main.compilador.AnalizadorLexico;
	import java.io.*;
%}
/* ---- Declaración de tokens ---- */
%token IDENTIFICADOR 256
%token ENTERO_I 257
%token FLOAT_F 258
%token CADENA 259
%token FOR 260
%token FROM 261
%token TO 262
%token LAMBDA 263
%token TRUNC 264
%token CR 265
%token ASIGN_DOBLE 270
%token IGUAL 271
%token DISTINTO 272
%token MAYOR_IGUAL 273
%token MENOR_IGUAL 274
%token FLECHA 275
%token IF 280
%token ELSE 281
%token ENDIF 282
%token PRINT 283
%token RETURN 284
%token INT 285
%token FLOAT 286
%token VAR 287
%token MAS '+'
%token MENOS '-'
%token POR '*'
%token DIV '/'
%token ASIGN 61
%token MAYOR '>'
%token MENOR '<'

/* ---- Precedencia y asociatividad ---- */
%left MAS MENOS          /* + y - asociativos a la izquierda */
%left POR DIV            /* * y / asociativos a la izquierda */
%nonassoc MAYOR MENOR MAYOR_IGUAL MENOR_IGUAL IGUAL DISTINTO   /* comparadores, no asociativos */
%right UMINUS
%%

/* Reglas de la gramática comienzan aquí */
/* ----------- PROGRAMA ----------- */
programa
    : IDENTIFICADOR '{' lista_sentencias '}'
    | IDENTIFICADOR '{' '}'
    | error_programa
    ;
error_programa
    : '{' lista_sentencias '}'                      { System.err.println("Error sintactico : Falta el nombre del programa( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
    | IDENTIFICADOR lista_sentencias '}'            { System.err.println("Error sintactico : Falta la primer '{' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
    | IDENTIFICADOR '{' lista_sentencias            { System.err.println("Error sintactico : Falta la ultima '}' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
    | IDENTIFICADOR lista_sentencias                { System.err.println("Error sintactico : Faltan las '{' '}' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
    ;
lista_sentencias
    : lista_sentencias sentencia
    | sentencia
    ;

sentencia
    : declarativa
    | ejecutable
    ;

/* ----------- DECLARATIVAS ----------- */
declarativa
    : tipo lista_variables ';'        /* Tema 1 */
    | funcion ';'
    | tipo lista_variables error                          { System.err.println("Error sintáctico: falta ';' en la declaracion (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | funcion error                                         { System.err.println("Error sintáctico: falta ';' en la declaracion de funcion (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    ;

tipo
    : INT
    ;

lista_variables
    : var
    | lista_variables ',' var
    | lista_variables var                   { System.err.println("Error sintáctico: falta la ',' en la declaración de variables (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    ;

var
    : IDENTIFICADOR
    {
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Declaracion detectada");
        $$ = $1;
    }
    | prefijado
    {
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Declaracion Prefija detectada");
    }
    | IDENTIFICADOR ASIGN_DOBLE expresion
    {
        System.out.println("asignacion con identificador");
    }
    ;

prefijado
    : IDENTIFICADOR '.' IDENTIFICADOR   /* Tema 23 */
    ;

/* ----------- FUNCIONES ----------- */
/* ----------- FUNCIONES ----------- */

funcion
    : tipo IDENTIFICADOR '(' lista_parametros ')' '{' lista_sentencias '}'
    /* Falta el ')' */
    | tipo IDENTIFICADOR '(' lista_parametros error '{' lista_sentencias '}'                { System.err.println("Error sintáctico: falta ')' en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    /* Falta la llave de apertura '{' */
    | tipo IDENTIFICADOR '(' lista_parametros ')' error lista_sentencias '}'                { System.err.println("Error sintáctico: falta '{' en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    /* Falta la llave de cierre '}' */
    | tipo IDENTIFICADOR '(' lista_parametros ')' '{' lista_sentencias error                { System.err.println("Error sintáctico: falta '}' en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    /* Falta el nombre de la función */
    | error_funcion
    ;

error_funcion
    : tipo '(' lista_parametros ')' '{' lista_sentencias '}'                    { System.err.println("Error sintáctico: falta el nombre en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | IDENTIFICADOR '(' lista_parametros ')' '{' lista_sentencias '}'           { System.err.println("Error sintáctico: falta el tipo en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    ;

lista_parametros
    : parametro
    | lista_parametros ',' parametro
    ;

parametro
    : tipo IDENTIFICADOR
    | CR tipo IDENTIFICADOR        /* Tema 25 */
    | LAMBDA IDENTIFICADOR         /* Tema 28 */
    | parametro_error
    | parametro_sin_tipo
    ;

parametro_error
    : tipo                                  { System.err.println("Error sintáctico: falta el nombre del parámetro (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | CR tipo                               { System.err.println("Error sintáctico: falta el nombre del parámetro con CR (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | LAMBDA                                { System.err.println("Error sintáctico: falta el nombre del parámetro lambda (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    ;
parametro_sin_tipo
    : IDENTIFICADOR                         { System.err.println("Error sintáctico: falta el tipo del parámetro (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");  }
    | IDENTIFICADOR '('                     { System.err.println("Error sintáctico: falta el tipo del parámetro lambda (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    ;

/* ----------- EJECUTABLES ----------- */
ejecutable
    : asignacion
    | seleccion
    | iteracion
    | impresion
    | retorno
    ;

asignacion
    : IDENTIFICADOR ASIGN_DOBLE expresion ';'
      {
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación detectada: ");
        $$.obj.setValor($3.obj.getValor());
      }
    | IDENTIFICADOR ASIGN_DOBLE expresion error                 { System.err.println("Error sintactico : Falta el ';' en la asignacion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | prefijado ASIGN_DOBLE expresion ';'
      {
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación prefijada detectada: ");
      }
    | prefijado ASIGN_DOBLE expresion error                     { System.err.println("Error sintactico : Falta el ';' en la asignacion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | lista_variables '=' lista_constantes ';'
      {
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación múltiple detectada");
      }
    | lista_variables '=' lista_constantes error                { System.err.println("Error sintactico : Falta el ';' en la asignacion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    ;

lista_constantes
    : constante
    | lista_constantes ',' constante
    ;

seleccion
    : IF bloque_condicion_if bloque ELSE bloque ENDIF ';'
      {
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF-ELSE detectada");
      }
    | IF bloque_condicion_if bloque ENDIF ';'
      {
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF detectada");
      }

    | IF bloque_condicion_if bloque ELSE bloque ENDIF error         { System.err.println("Error sintactico : Falta el ';' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | IF bloque_condicion_if bloque ENDIF error                     { System.err.println("Error sintactico : Falta el ';' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
     | seleccion_error
    ;
bloque_condicion_if
    : '(' condicion ')'
    | condicion ')'                                                 { System.err.println("Error sintactico : Falta el '(' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | '(' condicion                                                 { System.err.println("Error sintactico : Falta el ')' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    ;
seleccion_error
    : IF bloque_condicion_if bloque ELSE bloque  ';'                { System.err.println("Error sintactico : Falta el ENDIF en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | IF bloque_condicion_if bloque  ';'                            { System.err.println("Error sintactico : Falta el ENDIF en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    ;

iteracion
    : FOR encabezado_for bloque ';'                                 { System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia FOR detectada"); }
    | FOR encabezado_for bloque error                               { System.err.println("Error sintactico : Falta el ';' en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    ;
 encabezado_for
    : '(' IDENTIFICADOR FROM constante TO constante ')'
    | IDENTIFICADOR FROM constante TO constante                     { System.err.println("Error sintactico : Faltan los ( ) en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | '(' IDENTIFICADOR FROM constante TO constante                 { System.err.println("Error sintactico : Faltan  ) en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | IDENTIFICADOR FROM constante TO constante ')'                 { System.err.println("Error sintactico : Faltan  ( en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }

    | error_encabezado_for
    ;
 error_encabezado_for
    : '('  FROM constante TO constante ')'                          { System.err.println("Error sintactico : Falta el IDENTIFICADOR en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | '(' IDENTIFICADOR  constante TO constante ')'                 { System.err.println("Error sintactico : Falta el FROM en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | '(' IDENTIFICADOR FROM  TO constante ')'                      { System.err.println("Error sintactico : Falta la primer constante en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | '(' IDENTIFICADOR FROM constante  constante ')'               { System.err.println("Error sintactico : Falta el TO en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | '(' IDENTIFICADOR FROM constante TO ')'                       { System.err.println("Error sintactico : Falta la segunda constante en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | '(' error ')'                                                 { System.err.println("Error sintactico : Falta algun elemento del FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    ;

impresion
    : PRINT '(' CADENA ')' ';'
      {
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de cadena detectada");
      }
    | PRINT '(' expresion ')' ';'
      {
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de expresión detectada");
      }
    | PRINT '(' CADENA ')' error                                { System.err.println("Error sintactico : Falta el ';' en la impresion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | PRINT '(' expresion ')' error                             { System.err.println("Error sintactico : Falta el ';' en la impresion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | error_impresion
    ;
error_impresion
    : PRINT '(' ')' ';'                                         { System.err.println("Error sintactico : Falta el argumento en la impresion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    ;

retorno
    : RETURN '(' expresion ')' ';'
      {
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia RETURN detectada");
      }
    | RETURN '(' expresion ')' error                            { System.err.println("Error sintactico : Falta el ';' en el return( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    ;


/* ----------- EXPRESIONES ----------- */
expresion
    : termino
    {
        $$.obj.setValor($1.obj.getValor());
    }
    | expresion '+' termino
    {
        $$ = new ParseVal(new EntradaTablaSimbolos("Entero",null,"constante",0));
        $$.obj.setValor((int)$1.obj.getValor()+(int)$3.obj.getValor());
        System.out.println("Se sumaron los valores "+$1.obj.getValor()+" y "+$3.obj.getValor());
    }
    | expresion '-' termino
    {
        $$.obj.setValor((int)$1.obj.getValor()-(int)$3.obj.getValor());
        System.out.println("Se restaron los valores "+$1.obj.getValor()+ " y "+$3.obj.getValor());
    }
    | error '-' termino         { System.err.println("Error sintactico : Falta la expresion en el - ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | error '+' termino         { System.err.println("Error sintactico : Falta la expresion en el + ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | error_expresion
    ;
error_expresion
    : '+'                       { System.err.println("Error sintactico : Falta la expresion en el + ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | '-'                       { System.err.println("Error sintactico : Falta la expresion en el -( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    ;
termino
    : factor
    {
        $$.obj.setValor($1.obj.getValor());
    }
    | termino '*' factor
    | termino '/' factor
    | error '*' factor          { System.err.println("Error sintactico : Falta el termino en el * ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | error '/' factor          { System.err.println("Error sintactico : Falta el termino en el / ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | termino_error
    ;
termino_error
    : '*'                       { System.err.println("Error sintactico : Falta el termino en el * ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | '/'                       { System.err.println("Error sintactico : Falta el termino en el / ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    ;

factor
    : IDENTIFICADOR
    | constante
    {
        $$.obj.setValor($1.obj.getValor());
    }
    | '-' constante
    | llamada_funcion
    | prefijado
    | lambda_expr               /* Tema 28 */
    | trunc
    ;

llamada_funcion
    : IDENTIFICADOR '(' lista_argumentos ')'
    ;

lista_argumentos
    : argumento
    | lista_argumentos ',' argumento
    ;

argumento
    : expresion FLECHA IDENTIFICADOR
    | error_argumento
    ;
error_argumento
    : expresion FLECHA                      { System.err.println("Error sintactico : Falta el parametro real( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | expresion                             { System.err.println("Error sintactico : Falta la flecha que indica a que parametro real pertenece( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    ;
trunc
    : TRUNC '(' expresion ')'               { System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia TRUNC detectada correctamente"); }
    | TRUNC '(' expresion error             { System.err.println("Error sintactico : Falta el ')' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | TRUNC '(' ')'                         { System.err.println("Error sintactico : Falta la expresion dentro de trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | TRUNC expresion ')'                   { System.err.println("Error sintactico : Falta el '(' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | TRUNC '(' error ')'                   { System.err.println("Error sintactico : Expresion invalida dentro de trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | error_trunc
    ;

error_trunc
    : TRUNC ';'                             { System.err.println("Error sintactico : Falta '(' y ')' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    ;
/* ----------- LAMBDA ----------- */
lambda_expr
    : '(' tipo IDENTIFICADOR ')' '{' lista_sentencias '}' '(' argumento ')'
    | lambda_error
    ;
lambda_error
    : '(' tipo IDENTIFICADOR ')' '{' lista_sentencias '}' '(' argumento error       { System.err.println("Error sintactico : Falta ')' en la funcion lambda( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | '(' tipo IDENTIFICADOR ')' '{' lista_sentencias '}'  argumento ')'            { System.err.println("Error sintactico : Falta '(' en la funcion lambda( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | '(' tipo IDENTIFICADOR ')' '{' lista_sentencias '(' argumento ')'             { System.err.println("Error sintactico : Falta '}' en el cuerpo lambda( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | '(' tipo IDENTIFICADOR ')' lista_sentencias '}' '(' argumento ')'             { System.err.println("Error sintactico : Falta '{' en el cuerpo lambda( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | '(' tipo IDENTIFICADOR ')' '{' '}' '(' argumento ')'                          { System.err.println("Error sintactico : Falta el cuerpo lambda( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | '(' tipo IDENTIFICADOR '{' lista_sentencias '}' '(' argumento ')'             { System.err.println("Error sintactico : Falta el ')' en el parametro lambda( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | error tipo IDENTIFICADOR ')' '{' lista_sentencias '}' '(' argumento ')'       { System.err.println("Error sintactico : Falta el '(' en el parametro lambda( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | '(' tipo ')' '{' lista_sentencias '}' '(' argumento ')'                       { System.err.println("Error sintactico : Falta el IDENTIFICADOR en el parametro lambda( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | '(' error IDENTIFICADOR ')' '{' lista_sentencias '}' '(' argumento ')'        { System.err.println("Error sintactico : Falta el tipo en el parametro lambda( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    ;

/* ----------- CONDICIONES ----------- */
condicion
    : expresion operador expresion
    | expresion error expresion                                 { System.err.println("Error sintactico : Falta el comparador en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | error operador expresion                                  { System.err.println("Error sintactico : Falta la primera expresion en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    ;

operador
    : '>'
    | '<'
    | IGUAL
    | DISTINTO
    | MAYOR_IGUAL
    | MENOR_IGUAL
    ;

/* ----------- BLOQUES ----------- */
bloque
    : sentencia
    | '{' lista_sentencias '}'
    | error_bloque
    ;

error_bloque
    : '{' '}'                               { System.err.println("Error sintactico : Falta el contenido del bloque( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    ;
/* ----------- CONSTANTES ----------- */
constante
    : ENTERO_I
    | FLOAT_F
    ;

%%

