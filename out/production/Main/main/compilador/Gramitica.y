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
    : '{' lista_sentencias '}'
    { System.err.println("Error sintactico : Falta el nombre del programa( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
    | IDENTIFICADOR lista_sentencias '}'
    { System.err.println("Error sintactico : Falta la primer '{' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
    | IDENTIFICADOR '{' lista_sentencias
    { System.err.println("Error sintactico : Falta la ultima '}' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
    | IDENTIFICADOR lista_sentencias
    { System.err.println("Error sintactico : Faltan las '{' '}' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
    ;
lista_sentencias
    : lista_sentencias sentencia
    | sentencia
    ;

sentencia
    : declarativa ';'
    | ejecutable ';'
    | error
    { System.err.println("Error sintactico : Falta el ; (linea "+ AnalizadorLexico.getcontador_lineas().get() + ")");}
    ;

/* ----------- DECLARATIVAS ----------- */
declarativa
    : tipo lista_variables              /* Tema 1 */
    | funcion
    ;

tipo
    : INT
    ;

lista_variables
    : var
    | lista_variables ',' var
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
funcion
    : tipo IDENTIFICADOR '(' lista_parametros ')' '{' lista_sentencias '}'
    ;

lista_parametros
    : parametro
    | lista_parametros ',' parametro
    ;

parametro
    : tipo IDENTIFICADOR
    | CR tipo IDENTIFICADOR        /* Tema 25 */
    | LAMBDA IDENTIFICADOR         /* Tema 28 */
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
    }
    | prefijado ASIGN_DOBLE expresion
    {
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación prefijada detectada: ");
    }
    | lista_variables '=' lista_constantes   /* Tema 18 */
    {
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación múltiple detectada");
        $$.obj.setValor($3.obj.getValor());
        System.out.println("A se asigno el valor "+ $1.obj.getValor());
    }
    ;

lista_constantes
    : constante
    | lista_constantes ',' constante
    ;

seleccion
    : IF '(' condicion ')' bloque ELSE bloque ENDIF
    {
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF-ELSE detectada");
    }
    | IF '(' condicion ')' bloque ENDIF
    {
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF detectada");
    }
    ;

iteracion
    : FOR '(' IDENTIFICADOR FROM constante TO constante ')' bloque   /* Tema 15 */
    {
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia FOR detectada");
    }
    ;

impresion
    : PRINT '(' CADENA ')'                  /* Tema 8 */
    {
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de cadena detectada");
    }
    | PRINT '(' expresion ')'
    {
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de expresión detectada");
    }
    ;

retorno
    : RETURN '(' expresion ')'
    {
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia RETURN detectada");
    }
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
    ;

termino
    : factor
    {
        $$.obj.setValor($1.obj.getValor());
    }
    | termino '*' factor
    | termino '/' factor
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
    | TRUNC '(' expresion ')'   /* Tema 29 */
    | lambda_expr               /* Tema 28 */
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
    ;

/* ----------- LAMBDA ----------- */
lambda_expr
    : '(' tipo IDENTIFICADOR ')' '{' lista_sentencias '}' '(' argumento ')'
    ;

/* ----------- CONDICIONES ----------- */
condicion
    : expresion operador expresion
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
    ;

/* ----------- CONSTANTES ----------- */
constante
    : ENTERO_I
    | FLOAT_F
    ;

%%

