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
    | declarativa
    {
            System.err.println("Error sintáctico: falta ';' al final de la sentencia declarativa (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
        }
    | ejecutable
    {
            System.err.println("Error sintáctico: falta ';' al final de la sentencia ejecutable (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
        }
    ;

/* ----------- DECLARATIVAS ----------- */
declarativa
    : tipo lista_variables              /* Tema 1 */
    {
        System.out.println("asignacion declarativa" + $1.obj.getTipo());
    }
    | funcion
    ;

tipo
    : INT
    ;

lista_variables
    : var
    | lista_variables ',' var
    | lista_variables var
    {
               System.err.println("Error sintáctico: falta ',' entre variables (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
    }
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
    ;

lista_parametros
    : parametro
    | lista_parametros ',' parametro
    | lista_parametros parametro
    {
            System.err.println("Error sintáctico: falta ',' entre parametros (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
        }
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
    | lista_constantes constante
    {
            System.err.println("Error sintáctico: falta ',' entre constantes (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
        }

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
    | IF condicion ')' bloque ENDIF
    {
                System.err.println("Error sintáctico: falta parentesis inicial en la declaracion del if (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
            }
     | IF condicion ')' bloque ELSE bloque ENDIF
        {
                    System.err.println("Error sintáctico: falta parentesis inicial en la declaracion del if (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                }
    | IF '(' condicion bloque ENDIF
    {
                    System.err.println("Error sintáctico: falta parentesis final en la declaracion del if (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                }
    | IF '(' condicion bloque ELSE bloque ENDIF
     {
                        System.err.println("Error sintáctico: falta parentesis final en la declaracion del if (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                    }
    | IF '(' condicion ')' bloque ELSE bloque
      {
                            System.err.println("Error sintáctico: falta el ENDIF(línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                        }
    |  IF '(' condicion ')' bloque
     {
                                System.err.println("Error sintáctico: falta el ENDIF(línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                            }
    ;

iteracion
    : FOR '(' IDENTIFICADOR FROM constante TO constante ')' bloque   /* Tema 15 */
    {
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia FOR detectada");
    }
    | FOR IDENTIFICADOR FROM constante TO constante ')' bloque
    {
            System.err.println("Error sintáctico: falta parentesis inicial en la declaracion del for (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
        }
    | FOR '(' IDENTIFICADOR FROM constante TO constante bloque
    {
                System.err.println("Error sintáctico: falta parentesis final en la declaracion del for (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
            }
    | FOR '(' IDENTIFICADOR FROM constante TO constante ')'
     {
                    System.err.println("Error sintáctico: falta cuerpo en el for  (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                }
    | FOR '(' FROM constante TO constante ')' bloque
        {
            System.err.println("Error sintáctico (Tema 15): falta identificador en encabezado del FOR (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
        }

        | FOR '(' IDENTIFICADOR constante TO constante ')' bloque
        {
            System.err.println("Error sintáctico (Tema 15): falta palabra clave 'FROM' en encabezado del FOR (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
        }

        | FOR '(' IDENTIFICADOR FROM TO constante ')' bloque
        {
            System.err.println("Error sintáctico (Tema 15): falta constante inicial en encabezado del FOR (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
        }

        | FOR '(' IDENTIFICADOR FROM constante constante ')' bloque
        {
            System.err.println("Error sintáctico (Tema 15): falta palabra clave 'TO' en encabezado del FOR (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
        }

        | FOR '(' IDENTIFICADOR FROM constante TO ')' bloque
        {
            System.err.println("Error sintáctico (Tema 15): falta constante final en encabezado del FOR (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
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
    | expresion termino
    {
            System.err.println("Error sintáctico: falta el operador (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
        }
    | expresion '+'
    {
            System.err.println("Error sintáctico: falta operando (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
        }
    | expresion '-'
     {
                System.err.println("Error sintáctico: falta operando (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
            }
    | '-' termino
     {
                    System.err.println("Error sintáctico: falta operando (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                }
    | '+' termino
     {
                    System.err.println("Error sintáctico: falta operando (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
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
    | TRUNC '(' expresion
      {
                        System.err.println("Error sintáctico: falta parentesis final en trunc (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                    }
    | TRUNC expresion ')'
     {
                            System.err.println("Error sintáctico: falta parentesis inicial en trunc (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                        }
    | TRUNC expresion
     {
                            System.err.println("Error sintáctico: falta parentesisen trunc (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                        }
    | TRUNC
     {
                            System.err.println("Error sintáctico: falta parentesis y expresion en trunc (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                        }
    | TRUNC expresion
    {
                                System.err.println("Error sintáctico: falta parentesis en trunc (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                            }
    | TRUNC '(' ')'
     {
                                    System.err.println("Error sintáctico: falta expresion en trunc (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                }
    | lambda_expr               /* Tema 28 */
    ;

llamada_funcion
    : IDENTIFICADOR '(' lista_argumentos ')'
    ;

lista_argumentos
    : argumento
    | lista_argumentos ',' argumento
    | lista_argumentos argumento
    {
            System.err.println("Error sintáctico: falta ',' entre argumentos (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
        }
    ;

argumento
    : expresion FLECHA IDENTIFICADOR
    | expresion FLECHA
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
    /* Forma correcta */
    {
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Expresión LAMBDA detectada correctamente");
    }

    /* Faltan llaves */
    | '(' tipo IDENTIFICADOR ')'  lista_sentencias '}' '(' argumento ')'
    {
        System.err.println("Error sintáctico: falta delimitador inicial '{' en lambda (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
    }
    | '(' tipo IDENTIFICADOR ')' '{' lista_sentencias  '(' argumento ')'
    {
        System.err.println("Error sintáctico: falta delimitador final '}' en lambda (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
    }

    /* Faltan paréntesis de cierre o apertura */
    | '(' tipo IDENTIFICADOR  '{' lista_sentencias '}' '(' argumento ')'
    {
        System.err.println("Error sintáctico: falta paréntesis de cierre ')' en la definición de la lambda (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
    }
    | tipo IDENTIFICADOR ')' '{' lista_sentencias '}' '(' argumento ')'
    {
        System.err.println("Error sintáctico: falta paréntesis de apertura '(' en la definición de la lambda (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
    }

    /* Faltan argumentos de invocación */
    | '(' tipo IDENTIFICADOR ')' '{' lista_sentencias '}' '(' ')'
    {
        System.err.println("Error sintáctico: falta argumento en la invocación de la lambda (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
    }
    | '(' tipo IDENTIFICADOR ')' '{' lista_sentencias '}'
    {
        System.err.println("Error sintáctico: falta llamada (argumento entre paréntesis) después de la definición de la lambda (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
    }

    /* Falta el parámetro formal en la definición */
    | '(' tipo ')' '{' lista_sentencias '}' '(' argumento ')'
    {
        System.err.println("Error sintáctico: falta identificador del parámetro formal en la lambda (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
    }

    /* Falta el tipo del parámetro formal */
    | '(' IDENTIFICADOR ')' '{' lista_sentencias '}' '(' argumento ')'
    {
        System.err.println("Error sintáctico: falta tipo del parámetro formal en la lambda (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
    }

    /* Falta el cuerpo de la lambda */
    | '(' tipo IDENTIFICADOR ')' '{' '}' '(' argumento ')'
    {
        System.err.println("Error sintáctico: falta cuerpo de la función lambda (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
    }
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

%%

