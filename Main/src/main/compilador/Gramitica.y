%{
	package main.compilador;
	import main.compilador.AnalizadorLexico;
	import java.io.*;
	import main.utilidades.EntradaTablaSimbolos;
	import main.utilidades.UtilidadesConstantes;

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
%left '+' '-'          /* + y - asociativos a la izquierda */
%left '*' '/'            /* * y / asociativos a la izquierda */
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
    : '{' lista_sentencias '}'                              { System.err.println("Error sintactico : Falta el nombre del programa( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
    | IDENTIFICADOR lista_sentencias '}'                    { System.err.println("Error sintactico : Falta la primer '{' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
    | IDENTIFICADOR '{' lista_sentencias                    { System.err.println("Error sintactico : Falta la ultima '}' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
    | IDENTIFICADOR lista_sentencias                        { System.err.println("Error sintactico : Faltan las '{' '}' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
    ;
lista_sentencias
    : lista_sentencias sentencia
    | sentencia
    ;

sentencia
    : declarativa
    | ejecutable ';'
    | ejecutable error                                      { System.err.println("Error sintactico : Faltan el ; en la sentencia ejecutable( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
    ;

/* ----------- DECLARATIVAS ----------- */
declarativa
    : tipo lista_variables ';'
    | tipo lista_variables error                            { System.err.println("Error sintáctico: falta ';' en la declaracion (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | funcion ';'
    | funcion error                                         { System.err.println("Error sintáctico: falta ';' en la declaracion de funcion (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    ;

tipo
    : INT
    ;

lista_variables
    : var
    | lista_variables ',' var
    | lista_variables var error                             { System.err.println("Error sintáctico: falta la ',' y/o ';' en la declaración de variables (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    ;

var
    : IDENTIFICADOR
    {

        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Declaracion detectada");
        $$.obj.setTipo("int");
        $$.obj.setUso("variable");
    }
    | prefijado
    {
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Declaracion Prefija detectada");
    }
    ;

prefijado
    : IDENTIFICADOR '.' IDENTIFICADOR   /* Tema 23 */
    ;

/* ----------- FUNCIONES ----------- */
/* ----------- FUNCIONES ----------- */

funcion
    : tipo IDENTIFICADOR '(' lista_parametros ')' '{' lista_sentencias '}'                  {
    $2.obj.setTipo($1.obj.getTipo());
    $2.obj.setUso("funcion");
    System.out.println("Linea "+ AnalizadorLexico.getcontador_lineas().get() + ": Funcion detectada");}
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
    : tipo '(' lista_parametros ')' '{' lista_sentencias '}'                                { System.err.println("Error sintáctico: falta el nombre en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | IDENTIFICADOR '(' lista_parametros ')' '{' lista_sentencias '}'                       { System.err.println("Error sintáctico: falta el tipo en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    ;

lista_parametros
    : parametro
    | lista_parametros ',' parametro
    ;

parametro
    : tipo IDENTIFICADOR {
    $2.obj.setTipo("int");
    $2.obj.setUso("variable");
    }
    | CR tipo IDENTIFICADOR        /* Tema 25 */
    {
    $3.obj.setTipo("int");
    $3.obj.setUso("variable");
    }
    | LAMBDA IDENTIFICADOR         /* Tema 28 */
    {
    $2.obj.setTipo("lambda");        /* PREGUNTAR ESTO */
    $2.obj.setUso("lambda");}
    | parametro_error
    | parametro_sin_tipo
    ;

parametro_error
    : tipo                                                          { System.err.println("Error sintáctico: falta el nombre del parámetro (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | CR tipo                                                       { System.err.println("Error sintáctico: falta el nombre del parámetro con CR (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | LAMBDA                                                        { System.err.println("Error sintáctico: falta el nombre del parámetro lambda (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    ;
parametro_sin_tipo
    : IDENTIFICADOR                                                 { System.err.println("Error sintáctico: falta el tipo del parámetro (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");  }
    | IDENTIFICADOR '('                                             { System.err.println("Error sintáctico: falta el tipo del parámetro lambda (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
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
    : IDENTIFICADOR ASIGN_DOBLE expresion
      {
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación detectada: ");
        $$.obj.setValor($3.obj.getValor());
        ManejadorTerceto.getInstance().nuevo(":=",$1.obj.toString(),$3.obj.toString());
      }
    | prefijado ASIGN_DOBLE expresion
      {
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación prefijada detectada: ");
        ManejadorTerceto.getInstance().nuevo(":=",$1.obj.toString(),$3.obj.toString());
      }
    | lista_variables '=' lista_constantes
      {
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación múltiple detectada");
      }
    | IDENTIFICADOR ASIGN_DOBLE  ';'                                   { System.err.println("Error sintáctico: falta la expresión en la asignación (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
    | ASIGN_DOBLE expresion                                             { System.err.println("Error sintáctico: falta el IDENTIFICADOR en la asignación (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
    | tipo IDENTIFICADOR ASIGN_DOBLE expresion                          { System.err.println("Error sintáctico: No se puede asignar en una declaracion (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
    ;

lista_constantes
    : constante
    | lista_constantes ',' constante
    | lista_constantes constante { System.err.println("Error sintactico : Faltan , entre las constantes( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    ;

seleccion
    : IF bloque_condicion_if bloque ELSE bloque ENDIF
      {
       System.out.println("El numero de indice del terceto que le llega a la condicion del if es "+ $2);
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF-ELSE detectada");
      }
    | IF bloque_condicion_if bloque ENDIF
      {
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF detectada");
        System.out.println("El numero de indice del terceto que le llega a la condicion del if es "+ $2);
      }
     | seleccion_error
    ;
bloque_condicion_if
    : '(' condicion ')'
                                                                    { $$ = $2; }
    | condicion ')'                                                 { System.err.println("Error sintactico : Falta el '(' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | '(' condicion                                                 { System.err.println("Error sintactico : Falta el ')' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | condicion                                                 { System.err.println("Error sintactico : Falta los parentesis en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    ;
seleccion_error
    : IF bloque_condicion_if bloque ELSE bloque error               { System.err.println("Error sintactico : Falta el ENDIF en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | IF bloque_condicion_if bloque error                            { System.err.println("Error sintactico : Falta el ENDIF en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    ;

iteracion
    : FOR encabezado_for bloque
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
    : PRINT '(' CADENA ')'
      {
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de cadena detectada");
        ManejadorTerceto.getInstance().nuevo("print",$3.sval,null);
      }
    | PRINT '(' expresion ')'
      {
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de expresión detectada");
        ManejadorTerceto.getInstance().nuevo("print",$3.obj.toString(),null);
      }
    | error_impresion
    ;
error_impresion
    : PRINT '(' ')'                                         { System.err.println("Error sintactico : Falta el argumento en la impresion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    ;

retorno
    : RETURN '(' expresion ')'
      {
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia RETURN detectada");
        ManejadorTerceto.getInstance().nuevo("return",$3.obj.toString(),null);
      }
    | RETURN '(' ')'                                        { System.err.println("Error sintactico : Falta el argumento en el retorno( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    ;


/* ----------- EXPRESIONES ----------- */
expresion
    : expresion '+' termino                                 {System.out.println( "+" + $1 + $3.obj.toString());
                                                            $$ = new ParserVal(ManejadorTerceto.getInstance().nuevo("+",$1.obj.getValor().toString(), $3.obj.getValor().toString()));
    }
    | expresion '-' termino                                 {ManejadorTerceto.getInstance().nuevo("-",$1.obj.toString(),$3.obj.toString());}
    | termino                                               { $$ = $1;}
    | expresion '+' fin_expr                                { System.err.println("Error sintactico : Falta la expresion de la derecha en el + ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | expresion '-' fin_expr                                { System.err.println("Error sintactico : Falta la expresion de la derecha en el - ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | '+' termino                                           { System.err.println("Error sintáctico: falta la expresión a la izquierda del '+' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    ;
fin_expr
    : ';'
    | ')'
    | ','
    ;

termino
    :termino '*' factor                                     { ManejadorTerceto.getInstance().nuevo("*",$1.obj.toString(),$3.obj.toString());}
    | termino '/' factor                                    { ManejadorTerceto.getInstance().nuevo("/",$1.obj.toString(),$3.obj.toString());}
    | factor
    | termino '*' fin_expr                                  { System.err.println("Error sintactico : Falta el termino en el * ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | termino '/'  fin_expr                                 { System.err.println("Error sintactico : Falta el termino en el / ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | error '*' factor                                      { System.err.println("Error sintáctico: falta el término a la izquierda del '*' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | error '/' factor                                      { System.err.println("Error sintáctico: falta el término a la izquierda del '/' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | '*'                                                   { System.err.println("Error sintactico : Faltan los terminos en el * ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | '/'                                                   { System.err.println("Error sintactico : Faltan los terminos en el / ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    ;

factor
    : IDENTIFICADOR
    | constante {
                    TablaSimbolo ts = TablaSimbolo.getInstance();

                    // Obtenemos la constante positiva (la reconoció el analizador léxico)
                    EntradaTablaSimbolos entradaPos = $1.obj;
                    String lexemaPos = entradaPos.getValor().toString();
                    String tipo = entradaPos.getTipo();

                    if (!UtilidadesConstantes.validarPositivo(lexemaPos)){
                        System.err.println("Error semantico: constante positiva " + lexemaPos + " fuera de rango (linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                    }
     }
    | '-' constante   {
                          TablaSimbolo ts = TablaSimbolo.getInstance();

                          // Obtenemos la constante positiva (la reconoció el analizador léxico)
                          EntradaTablaSimbolos entradaPos = (EntradaTablaSimbolos) $2.obj;
                          String lexemaPos = entradaPos.getValor().toString();
                          String tipo = entradaPos.getTipo();

                          // Validamos rango solo para negativos
                          if (!UtilidadesConstantes.validarNegativo(lexemaPos)) {
                              System.err.println(
                                  "Error semántico: constante negativa -" + lexemaPos +
                                  " fuera de rango (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"
                              );
                          } else {
                              String lexemaNeg = "-" + lexemaPos;

                              // Evitamos duplicados en la tabla
                              if (!ts.contiene(lexemaNeg)) {
                                  EntradaTablaSimbolos entradaNeg = new EntradaTablaSimbolos(
                                      tipo,                      // mismo tipo (int o float)
                                      lexemaNeg,                 // valor con el signo
                                      "constante",               // uso
                                      AnalizadorLexico.getcontador_lineas().get() // línea actual
                                  );
                                  ts.agregarSimbolo(lexemaNeg, entradaNeg);
                              }

                              $$.obj = ts.get(lexemaNeg); // devolvemos la referencia a la nueva entrada
                          }
                      }
    | llamada_funcion
    | prefijado
    | lambda_expr               /* Tema 28 */
    | trunc
    | constante constante                                   { System.err.println("Error sintactico : Faltan operador entre las constantes ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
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
    : expresion FLECHA                      { System.err.println("Error sintactico : Falta el parametro formal( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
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
    {
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Expresion Lambda detectada");
    }
    ;


/* ----------- CONDICIONES ----------- */
condicion
    : expresion operador expresion
     {
              int posCond = ManejadorTerceto.getInstance().nuevo($2.sval, String.valueOf($1.ival), String.valueOf($3.ival));

     }
    | error_condicion
    ;
error_condicion
    : operador expresion                                        { System.err.println("Error sintactico : Falta una expresion en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | expresion error expresion                                 { System.err.println("Error sintactico : Falta el comparador en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | error operador error                                      { System.err.println("Error sintactico : Falta el comparador en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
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
	private AnalizadorLexico a_lexico;
	public Parser(AnalizadorLexico a_lexico){
        this.a_lexico = a_lexico;
    }


