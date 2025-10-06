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
    | '{' lista_sentencias '}'
        {
               System.err.println("Error sintáctico: falta el nombre del programa (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
           }
    | IDENTIFICADOR lista_sentencias'}'
    {
            System.err.println("Error sintáctico: falta '{' de apertura del programa (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
        }
    | IDENTIFICADOR '{' lista_sentencias
    {
            System.err.println("Error sintáctico: falta '}' de cierre del programa (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
        }
    | '{' '}'
    {
                   System.err.println("Error sintáctico: falta el nombre del programa (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
               }
    ;

lista_sentencias
    : lista_sentencias sentencia
    | sentencia
    ;

sentencia
    : declarativa ';'
    | ejecutable ';'
    | sentencia_error
    ;

sentencia_error
    : declarativa
      { System.err.println("Error sintáctico: falta ';' al final de la sentencia declarativa (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    | ejecutable
      { System.err.println("Error sintáctico: falta ';' al final de la sentencia ejecutable (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
    ;

/* ----------- DECLARATIVAS ----------- */
declarativa
    : tipo lista_variables              /* Tema 1 */
    {
        System.out.println("asignacion declarativa" + $1.obj.getTipo());
    }
    | funcion
    | tipo lista_variables_error
    ;

tipo
    : INT
    ;

lista_variables
    : lista_variables ',' var
    | var
    ;

lista_variables_error
    : lista_variables var
      { System.err.println("Error: falta ',' entre variables"); }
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
    | tipo '(' lista_parametros ')' '{' lista_sentencias '}'
    {
        System.err.println("Error sintáctico: falta nombre de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
    }
    | tipo IDENTIFICADOR '(' lista_parametros_error ')' '{' lista_sentencias '}'
    ;

lista_parametros
    : parametro
    | lista_parametros ',' parametro
    ;

lista_parametros_error
    : lista_parametros parametro
      { System.err.println("Error sintáctico: falta ',' entre parámetros"); }
    ;
parametro
    : tipo IDENTIFICADOR
    | CR tipo IDENTIFICADOR        /* Tema 25 */
    | LAMBDA IDENTIFICADOR         /* Tema 28 */
    | tipo
    {
            System.err.println("Error sintáctico: falta nombre del parámetro formal (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
        }
    | CR tipo
    {
            System.err.println("Error sintáctico: falta nombre del parámetro formal (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
        }
    | LAMBDA
    {
            System.err.println("Error sintáctico: falta nombre del parámetro formal (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
        }
    | IDENTIFICADOR
     {
                System.err.println("Error sintáctico: falta tipo del parámetro formal (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
            }
    | CR IDENTIFICADOR
    {
                    System.err.println("Error sintáctico: falta tipo del parámetro formal (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                }
    | CR constante
       {
                        System.err.println("Error sintáctico: no se puede pasar una constante como copia resultado (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                    }
    | tipo CR IDENTIFICADOR
     {
                            System.err.println("Error sintáctico: el CR debe ir a la izquierda del tipo (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                        }
    ;

/* ----------- EJECUTABLES ----------- */
ejecutable
    : asignacion
    | seleccion
    | seleccion_error
    | iteracion
    | iteracion_error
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
    | lista_variables_error '=' lista_constantes
    | lista_variables '=' lista_constantes_error
    ;

lista_constantes
    : constante
    | lista_constantes ',' constante
    ;
lista_constantes_error
    : lista_constantes constante
    { System.err.println("Error sintáctico: falta ',' entre constantes"); }
    ;

seleccion
    : IF '(' condicion ')' bloque else_opcional ENDIF
    ;

else_opcional
    : ELSE bloque
    | /* vacío */
    ;
seleccion_error
    : IF condicion ')' bloque ENDIF
      { System.err.println("Error sintáctico: falta paréntesis de apertura '(' en IF"); }
    | IF '(' condicion bloque ENDIF
      { System.err.println("Error sintáctico: falta paréntesis de cierre ')' en IF"); }
    ;

iteracion
    : FOR '(' IDENTIFICADOR FROM constante TO constante ')' bloque
    ;
iteracion_error
    : FOR IDENTIFICADOR FROM constante TO constante ')' bloque
      { System.err.println("Error: falta '(' en FOR"); }
    | FOR '(' IDENTIFICADOR FROM constante TO constante bloque
      { System.err.println("Error: falta ')' en FOR"); }
    | FOR '(' IDENTIFICADOR FROM constante TO ')' bloque
      { System.err.println("Error: falta constante final en FOR"); }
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
    | PRINT '(' ')'
    {
            System.err.println("Error sintáctico: falta argumento en la sentencia print (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
        }

    ;

retorno
    : RETURN '(' expresion ')'
    {
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia RETURN detectada");
    }
    | RETURN '(' ')'
    {
            System.err.println("Error sintáctico: falta especificar retorno (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
        }
    ;

/* ----------- EXPRESIONES ----------- */
expresion
    : termino
    | expresion '+' termino
    | expresion '-' termino
    | expresion error termino
      { System.err.println("Error sintáctico: falta operador entre expresiones"); }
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
    : llamada_funcion
    | prefijado
    | IDENTIFICADOR
    | constante
      { $$.obj.setValor($1.obj.getValor()); }
    | constante_con_signo
    | TRUNC '(' expresion ')'
    | TRUNC '(' error ')'
      { System.err.println("Error sintáctico: expresión inválida dentro de trunc"); }
    | TRUNC '(' expresion
      { System.err.println("Error sintáctico: falta ')' en trunc"); }
    | TRUNC expresion ')'
      { System.err.println("Error sintáctico: falta '(' en trunc"); }
    | lambda_expr
    ;

llamada_funcion
    : IDENTIFICADOR '(' lista_argumentos ')'
    | IDENTIFICADOR '(' lista_argumentos_error ')'
    | IDENTIFICADOR '(' ')'
     {
            System.err.println("Error sintáctico: falta argumentos en llamada a la funcion (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
        }

    ;

lista_argumentos
    : argumento
    | lista_argumentos ',' argumento
    ;
lista_argumentos_error
    : lista_argumentos argumento
    {
        System.err.println("Error sintáctico: falta , en argumentos (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
    }
    ;

argumento
    : expresion FLECHA IDENTIFICADOR
    ;
argumento_error
    : expresion FLECHA
        {
                                System.err.println("Error sintáctico: falta especificar parametro formal en la llamada (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                            }
    | expresion
      {
                                    System.err.println("Error sintáctico: falta especificar parametro formal en la llamada (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                }
    ;


/* ----------- LAMBDA ----------- */
lambda_expr
    : '(' tipo IDENTIFICADOR ')' '{' lista_sentencias '}' '(' argumento ')'
    | '(' tipo IDENTIFICADOR ')' '{' error '}' '(' argumento ')'
      { System.err.println("Error sintáctico: cuerpo inválido en lambda"); }
    | '(' tipo IDENTIFICADOR ')' '{' lista_sentencias '}'
      { System.err.println("Error sintáctico: falta llamada a la lambda (argumento)"); }
    | '(' tipo IDENTIFICADOR ')' '{' lista_sentencias '}' '(' ')'
      { System.err.println("Error sintáctico: falta argumento en la invocación de lambda"); }
    ;


/* ----------- CONDICIONES ----------- */
condicion
    : expresion operador expresion
    | expresion expresion
     {
                    System.err.println("Error sintáctico: falta operador en la condicion(línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                }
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
    | '{' '}'
    {
            System.err.println("Error sintáctico: falta el contenido del bloque (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
        }
    ;

/* ----------- CONSTANTES ----------- */
constante
    : ENTERO_I
    | FLOAT_F
    ;
constante_con_signo
    : '-' ENTERO_I
    | '-' FLOAT_F
    ;

%%

