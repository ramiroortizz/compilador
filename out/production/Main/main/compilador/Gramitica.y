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
    ;

lista_sentencias
    : lista_sentencias sentencia
    | sentencia
    ;

sentencia
    : declarativa ';'
    | ejecutable ';'
    ;

/* ----------- DECLARATIVAS ----------- */
declarativa
    : tipo lista_variables              /* Tema 1 */
    {
        System.out.println("asignacion declarativa" + $1.getTipo());
    }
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

    : IDENTIFICADOR ASIGN_DOBLE expresion  /* Aca no se por que no tenemos en cuenta el = para las asignaciones que no son con listas de variables */
    {
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación detectada: ");
    }
    | prefijado ASIGN_DOBLE expresion 
    {
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación prefijada detectada: ");
    }
    | lista_variables '=' lista_constantes   /* Tema 18 */
    {
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación múltiple detectada");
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
    | expresion MAS termino
    | expresion MENOS termino
    ;

termino
    : factor
    | termino '*' factor
    | termino '/' factor
    ;

factor
    : IDENTIFICADOR
    | constante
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

