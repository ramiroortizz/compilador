#ifndef lint
static char yysccsid[] = "@(#)yaccpar	1.8 (Berkeley) 01/20/90";
#endif
#define YYBYACC 1
#line 2 "Gramitica.y"
	import main.compilador.AnalizadorLexico;
	import java.io.*;
#line 9 "y.tab.c"
#define IDENTIFICADOR 256
#define ENTERO_I 257
#define FLOAT_F 258
#define CADENA 259
#define FOR 260
#define FROM 261
#define TO 262
#define LAMBDA 263
#define TRUNC 264
#define CR 265
#define ASIGN_DOBLE 270
#define IGUAL 271
#define DISTINTO 272
#define MAYOR_IGUAL 273
#define MENOR_IGUAL 274
#define FLECHA 275
#define IF 280
#define ELSE 281
#define ENDIF 282
#define PRINT 283
#define RETURN 284
#define INT 285
#define FLOAT 286
#define VAR 287
#define MAS 266
#define MENOS 267
#define POR 268
#define DIV 269
#define ASIGN 61
#define MAYOR 276
#define MENOR 277
#define UMINUS 278
#define YYERRCODE 256
short yylhs[] = {                                        -1,
    0,    0,    0,    2,    2,    2,    2,    1,    1,    3,
    3,    4,    4,    4,    6,    7,    7,    7,   10,    9,
    9,    9,   11,    8,    8,    8,    8,    8,    8,   14,
   13,   13,   15,   15,   15,   15,   15,   16,   16,   16,
   17,   17,    5,    5,    5,    5,    5,   18,   18,   18,
   18,   18,   18,   23,   23,   19,   19,   19,   19,   20,
   20,   21,   21,   21,   21,   22,   22,   12,   12,   12,
   27,   27,   27,   28,   28,   28,   28,   28,   28,   28,
   29,   31,   31,   32,   30,   25,   33,   33,   33,   33,
   33,   33,   26,   26,   24,   24,
};
short yylen[] = {                                         2,
    4,    3,    1,    3,    3,    3,    2,    2,    1,    1,
    1,    3,    1,    3,    1,    1,    3,    1,    2,    1,
    1,    3,    3,    9,    9,    9,    9,    9,    1,    8,
    1,    3,    2,    3,    2,    1,    1,    1,    2,    1,
    1,    2,    1,    1,    1,    1,    1,    4,    4,    4,
    4,    4,    4,    1,    3,    9,    7,    9,    7,   10,
   10,    5,    5,    5,    5,    5,    5,    1,    3,    3,
    1,    3,    3,    1,    1,    2,    1,    1,    4,    1,
    4,    1,    3,    3,   10,    3,    1,    1,    1,    1,
    1,    1,    1,    3,    1,    1,
};
short yydefred[] = {                                      0,
    0,    0,    0,    3,    0,    0,    0,    0,    0,   15,
    0,    0,    9,   10,   11,    0,    0,   13,   16,   18,
    0,   29,   43,   44,   45,   46,   47,    0,    0,    0,
    0,    0,    0,    0,    2,    0,    5,    8,    0,    0,
    0,   21,    0,    0,    0,   19,    0,    4,    0,   95,
   96,    0,    0,    0,   78,    0,   75,    0,   71,   77,
   80,   23,    0,    0,    0,    0,    0,    0,    1,    0,
    0,    0,    0,    0,    0,    0,   31,   36,   37,   14,
   12,   17,    0,   54,    0,    0,    0,   76,    0,   49,
    0,    0,   48,    0,    0,    0,   89,   90,   91,   92,
   87,   88,    0,    0,    0,    0,    0,    0,    0,   42,
   35,    0,   33,    0,    0,   53,   52,    0,   51,   50,
    0,    0,   82,    0,    0,    0,    0,   72,   73,    0,
    0,    0,   93,    0,   64,   62,   65,   63,   67,   66,
    0,    0,   34,   32,    0,   55,    0,    0,   81,   79,
    0,    0,    0,    0,    0,    0,    0,    0,    0,   84,
   83,    0,    0,   94,    0,   59,   57,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,   30,    0,
    0,   58,   56,   26,   27,   28,   25,   24,    0,   61,
   60,    0,   85,
};
short yydgoto[] = {                                       3,
   12,    4,   13,   14,   15,   16,   17,   18,   19,   20,
   21,  121,   76,   22,   77,   78,   79,   23,   24,   25,
   26,   27,   83,   57,   65,  134,   58,   59,   60,   61,
  122,  123,  103,
};
short yysindex[] = {                                    -83,
  -77, -152,    0,    0,    8,   58,   90,  106,  108,    0,
   68,   85,    0,    0,    0,  -29,   34,    0,    0,    0,
 -151,    0,    0,    0,    0,    0,    0,   94,    3, -101,
  -98,    3,   -7,    3,    0,  101,    0,    0,  -24, -160,
   32,    0,    9,  -95, -122,    0,    3,    0,   66,    0,
    0,  123, -122, -115,    0,   29,    0,   76,    0,    0,
    0,    0,  -87,   -1,  134,  136,   79,  104,    0,    3,
 -160,  149,  -68, -115,  -66,   96,    0,    0,    0,    0,
    0,    0,   38,    0,   30,    3,    3,    0,  -65,    0,
    3,    3,    0,    3,    3, -122,    0,    0,    0,    0,
    0,    0,    3,   42,  -44,  -42,  -32,    4,   19,    0,
    0,  -62,    0, -160,   72,    0,    0, -122,    0,    0,
   -6,  112,    0,  121,  157,   76,   76,    0,    0,  -63,
    4, -152,    0, -114,    0,    0,    0,    0,    0,    0,
   86,  -78,    0,    0, -152,    0,  -45,    3,    0,    0,
   95, -122,  120,   42,   -2, -152, -152, -152,  131,    0,
    0, -152,  176,    0,  -61,    0,    0,  167,  175,   59,
  163,  182,   42,   28,  169,  170,  189,   31,    0,  183,
   35,    0,    0,    0,    0,    0,    0,    0,    3,    0,
    0,  214,    0,
};
short yyrindex[] = {                                      0,
    0,    0,    0,    0,   39,    0,    0,    0,    0,    0,
    0,  274,    0,    0,    0,    0,    0,    0,    0,    0,
   40,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,  301,    0,    0,   33,    0,
    0,    0,   -3,    0,    0,    0,    0,    0,  -41,    0,
    0,    0,    0,    0,    0,   41,    0,  -36,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,   21,   25,    0,   26,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,   20,    0,    0,
    0,   27,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,  -31,   -9,    0,    0,    0,
  262,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,
};
short yygindex[] = {                                      0,
  148,    0,  164,    0,    0,   67,  292,    0,   69,    0,
  110,   82,  238,    0,  197,    0,    0,    0,    0,    0,
    0,    0,    0,   64,    0,  -74,   80,   92,    0,    0,
    0,  -55,    0,
};
#define YYTABLESIZE 467
short yytable[] = {                                      74,
   74,   74,   74,   74,   68,   74,   68,   68,   68,   69,
   40,   69,   69,   69,  136,   71,  138,   74,   74,   74,
   74,   30,   68,   68,   68,   68,  140,   69,   69,   69,
   69,   70,   54,   70,   70,   70,   91,   53,   92,    2,
   20,   91,   54,   92,  158,   11,   91,   53,   92,   70,
   70,   70,   70,   30,   30,   20,  167,   20,  102,  142,
  101,   41,  114,   22,   41,   40,   38,   39,   40,   38,
   39,   91,   91,   92,   92,   44,   20,   44,   22,  165,
   22,  118,   20,   21,   22,   46,  183,   93,  120,  188,
   81,   20,  161,  191,   45,   72,  117,   31,  181,   20,
   21,   22,   73,    5,   74,   86,   75,    6,   84,   46,
   56,   30,   82,   64,   67,   68,   88,   94,   47,  106,
   89,   91,   95,   92,   10,   42,   42,    7,   85,   32,
    8,    9,   10,  192,   50,   51,  115,   75,   55,  114,
  112,   55,   55,   55,  107,   33,   91,   34,   92,   28,
   42,  108,  149,   42,   62,  148,   55,   63,   36,  130,
   43,  150,   87,   91,  132,   92,  154,  155,  124,   10,
  126,  127,    1,   96,  104,   38,  105,  157,    5,   55,
   75,  146,    6,  178,  131,  128,  129,  111,  110,  113,
  125,   38,   35,  143,  145,   55,   55,  151,  152,   38,
   55,   55,    7,   55,   55,    8,    9,   10,  156,   37,
  160,  135,   55,  137,   74,  163,  173,  162,   48,   68,
  174,  179,  189,  139,   69,   69,   39,  184,  185,   74,
   74,   74,   74,   74,   68,   68,   68,   68,   68,   69,
   69,   69,   69,   69,  164,   70,   70,  186,   49,   50,
   51,   66,   20,  166,  193,  171,   52,   55,   49,   50,
   51,   70,   70,   70,   70,   70,   52,  133,  147,   97,
   98,   99,  100,    7,  141,   22,   41,   29,   70,  153,
   40,   38,   39,  182,   90,  119,  187,   43,   20,   43,
  190,  175,  159,  116,   20,   21,   22,    5,   55,  176,
    6,    6,   86,  168,  169,  170,  180,   41,  109,  172,
  144,    0,    0,    0,    5,    0,   38,  133,    6,    0,
    0,    7,   38,    5,    8,    9,   10,    6,    0,    0,
    0,   38,   38,   38,    0,   38,  133,    0,    7,    0,
    5,    8,    9,   10,    6,    0,    0,    7,    0,    5,
    8,    9,   10,    6,    0,    0,    5,    0,    0,    0,
    6,    0,    0,    0,    7,    0,    0,    8,    9,   10,
    0,    0,    0,    7,    0,    5,    8,    9,   10,    6,
    7,    0,    0,    8,    9,   10,    5,    0,    0,    0,
    6,    0,    0,    0,    0,    0,    0,    0,    0,    7,
    0,    0,    8,    9,   10,    0,    0,    0,    0,    0,
    7,    0,    0,    8,    9,   10,    0,    0,    0,    0,
    0,    0,    5,    0,    0,    0,    6,    0,    0,    0,
    5,    0,    0,    0,    6,    0,    0,    5,    0,    0,
    0,    6,    0,    0,    0,    0,    7,    0,    0,    8,
    9,   10,    0,    0,    7,    0,    0,    8,    9,   10,
    0,    7,    0,    0,    8,    9,   10,
};
short yycheck[] = {                                      41,
   42,   43,   44,   45,   41,   47,   43,   44,   45,   41,
   40,   43,   44,   45,   59,   40,   59,   59,   60,   61,
   62,   46,   59,   60,   61,   62,   59,   59,   60,   61,
   62,   41,   40,   43,   44,   45,   43,   45,   45,  123,
   44,   43,   40,   45,  123,  123,   43,   45,   45,   59,
   60,   61,   62,   46,   46,   59,   59,   61,   60,   41,
   62,   41,   44,   44,   44,   41,   41,   41,   44,   44,
   44,   43,   43,   45,   45,   44,   44,   44,   59,  154,
   61,   44,   44,   44,   44,   17,   59,   59,   59,   59,
   59,   59,  148,   59,   61,  256,   59,   40,  173,   61,
   61,   61,  263,  256,  265,   40,   40,  260,   45,   41,
   29,   46,   44,   32,   33,   34,   53,   42,  270,   41,
   54,   43,   47,   45,  285,   16,   17,  280,   47,   40,
  283,  284,  285,  189,  257,  258,   41,   71,   29,   44,
   74,   32,   33,   34,   41,   40,   43,   40,   45,    2,
   41,   70,   41,   44,  256,   44,   47,  256,   11,   96,
  256,   41,   40,   43,  123,   45,  281,  282,   87,  285,
   91,   92,  256,  261,   41,   12,   41,  256,  256,   70,
  114,  118,  260,  125,  103,   94,   95,  256,   40,  256,
  256,   28,  125,  256,  123,   86,   87,   41,  262,   36,
   91,   92,  280,   94,   95,  283,  284,  285,  123,  125,
  256,  256,  103,  256,  256,  152,   41,  123,  125,  256,
  282,   59,   40,  256,  256,  125,  256,   59,   59,  271,
  272,  273,  274,  275,  271,  272,  273,  274,  275,  271,
  272,  273,  274,  275,  125,  270,  256,   59,  256,  257,
  258,  259,  256,  256,   41,  125,  264,  148,  256,  257,
  258,  271,  272,  273,  274,  275,  264,  104,  275,  271,
  272,  273,  274,    0,  256,  256,  256,  270,  270,  132,
  256,  256,  256,  256,  256,  256,  256,  256,  256,  256,
  256,  125,  145,  256,  256,  256,  256,  256,  189,  125,
    0,  260,   41,  156,  157,  158,  125,   16,   71,  162,
  114,   -1,   -1,   -1,  256,   -1,  153,  154,  260,   -1,
   -1,  280,  159,  256,  283,  284,  285,  260,   -1,   -1,
   -1,  168,  169,  170,   -1,  172,  173,   -1,  280,   -1,
  256,  283,  284,  285,  260,   -1,   -1,  280,   -1,  256,
  283,  284,  285,  260,   -1,   -1,  256,   -1,   -1,   -1,
  260,   -1,   -1,   -1,  280,   -1,   -1,  283,  284,  285,
   -1,   -1,   -1,  280,   -1,  256,  283,  284,  285,  260,
  280,   -1,   -1,  283,  284,  285,  256,   -1,   -1,   -1,
  260,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,  280,
   -1,   -1,  283,  284,  285,   -1,   -1,   -1,   -1,   -1,
  280,   -1,   -1,  283,  284,  285,   -1,   -1,   -1,   -1,
   -1,   -1,  256,   -1,   -1,   -1,  260,   -1,   -1,   -1,
  256,   -1,   -1,   -1,  260,   -1,   -1,  256,   -1,   -1,
   -1,  260,   -1,   -1,   -1,   -1,  280,   -1,   -1,  283,
  284,  285,   -1,   -1,  280,   -1,   -1,  283,  284,  285,
   -1,  280,   -1,   -1,  283,  284,  285,
};
#define YYFINAL 3
#ifndef YYDEBUG
#define YYDEBUG 0
#endif
#define YYMAXTOKEN 287
#if YYDEBUG
char *yyname[] = {
"end-of-file",0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,
0,0,0,0,0,0,"'('","')'","'*'","'+'","','","'-'","'.'","'/'",0,0,0,0,0,0,0,0,0,0,
0,"';'","'<'","ASIGN","'>'",0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,
0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,"'{'",0,
"'}'",0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,
0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,
0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,
0,0,0,0,0,0,0,0,0,0,0,0,0,"IDENTIFICADOR","ENTERO_I","FLOAT_F","CADENA","FOR",
"FROM","TO","LAMBDA","TRUNC","CR","MAS","MENOS","POR","DIV","ASIGN_DOBLE",
"IGUAL","DISTINTO","MAYOR_IGUAL","MENOR_IGUAL","FLECHA","MAYOR","MENOR",
"UMINUS",0,"IF","ELSE","ENDIF","PRINT","RETURN","INT","FLOAT","VAR",
};
char *yyrule[] = {
"$accept : programa",
"programa : IDENTIFICADOR '{' lista_sentencias '}'",
"programa : IDENTIFICADOR '{' '}'",
"programa : error_programa",
"error_programa : '{' lista_sentencias '}'",
"error_programa : IDENTIFICADOR lista_sentencias '}'",
"error_programa : IDENTIFICADOR '{' lista_sentencias",
"error_programa : IDENTIFICADOR lista_sentencias",
"lista_sentencias : lista_sentencias sentencia",
"lista_sentencias : sentencia",
"sentencia : declarativa",
"sentencia : ejecutable",
"declarativa : tipo lista_variables ';'",
"declarativa : funcion",
"declarativa : tipo lista_variables error",
"tipo : INT",
"lista_variables : var",
"lista_variables : lista_variables ',' var",
"lista_variables : errorlista_variables",
"errorlista_variables : lista_variables var",
"var : IDENTIFICADOR",
"var : prefijado",
"var : IDENTIFICADOR ASIGN_DOBLE expresion",
"prefijado : IDENTIFICADOR '.' IDENTIFICADOR",
"funcion : tipo IDENTIFICADOR '(' lista_parametros ')' '{' lista_sentencias '}' ';'",
"funcion : tipo IDENTIFICADOR '(' lista_parametros ')' '{' lista_sentencias '}' error",
"funcion : tipo IDENTIFICADOR '(' lista_parametros error '{' lista_sentencias '}' ';'",
"funcion : tipo IDENTIFICADOR '(' lista_parametros ')' error lista_sentencias '}' ';'",
"funcion : tipo IDENTIFICADOR '(' lista_parametros ')' '{' lista_sentencias error ';'",
"funcion : error_funcion",
"error_funcion : tipo '(' lista_parametros ')' '{' lista_sentencias '}' ';'",
"lista_parametros : parametro",
"lista_parametros : lista_parametros ',' parametro",
"parametro : tipo IDENTIFICADOR",
"parametro : CR tipo IDENTIFICADOR",
"parametro : LAMBDA IDENTIFICADOR",
"parametro : parametro_error",
"parametro : parametro_sin_tipo",
"parametro_error : tipo",
"parametro_error : CR tipo",
"parametro_error : LAMBDA",
"parametro_sin_tipo : IDENTIFICADOR",
"parametro_sin_tipo : IDENTIFICADOR '('",
"ejecutable : asignacion",
"ejecutable : seleccion",
"ejecutable : iteracion",
"ejecutable : impresion",
"ejecutable : retorno",
"asignacion : IDENTIFICADOR ASIGN_DOBLE expresion ';'",
"asignacion : IDENTIFICADOR ASIGN_DOBLE expresion error",
"asignacion : prefijado ASIGN_DOBLE expresion ';'",
"asignacion : prefijado ASIGN_DOBLE expresion error",
"asignacion : lista_variables '=' lista_constantes ';'",
"asignacion : lista_variables '=' lista_constantes error",
"lista_constantes : constante",
"lista_constantes : lista_constantes ',' constante",
"seleccion : IF '(' condicion ')' bloque ELSE bloque ENDIF ';'",
"seleccion : IF '(' condicion ')' bloque ENDIF ';'",
"seleccion : IF '(' condicion ')' bloque ELSE bloque ENDIF error",
"seleccion : IF '(' condicion ')' bloque ENDIF error",
"iteracion : FOR '(' IDENTIFICADOR FROM constante TO constante ')' bloque ';'",
"iteracion : FOR '(' IDENTIFICADOR FROM constante TO constante ')' bloque error",
"impresion : PRINT '(' CADENA ')' ';'",
"impresion : PRINT '(' expresion ')' ';'",
"impresion : PRINT '(' CADENA ')' error",
"impresion : PRINT '(' expresion ')' error",
"retorno : RETURN '(' expresion ')' ';'",
"retorno : RETURN '(' expresion ')' error",
"expresion : termino",
"expresion : expresion '+' termino",
"expresion : expresion '-' termino",
"termino : factor",
"termino : termino '*' factor",
"termino : termino '/' factor",
"factor : IDENTIFICADOR",
"factor : constante",
"factor : '-' constante",
"factor : llamada_funcion",
"factor : prefijado",
"factor : TRUNC '(' expresion ')'",
"factor : lambda_expr",
"llamada_funcion : IDENTIFICADOR '(' lista_argumentos ')'",
"lista_argumentos : argumento",
"lista_argumentos : lista_argumentos ',' argumento",
"argumento : expresion FLECHA IDENTIFICADOR",
"lambda_expr : '(' tipo IDENTIFICADOR ')' '{' lista_sentencias '}' '(' argumento ')'",
"condicion : expresion operador expresion",
"operador : '>'",
"operador : '<'",
"operador : IGUAL",
"operador : DISTINTO",
"operador : MAYOR_IGUAL",
"operador : MENOR_IGUAL",
"bloque : sentencia",
"bloque : '{' lista_sentencias '}'",
"constante : ENTERO_I",
"constante : FLOAT_F",
};
#endif
#ifndef YYSTYPE
typedef int YYSTYPE;
#endif
#define yyclearin (yychar=(-1))
#define yyerrok (yyerrflag=0)
#ifdef YYSTACKSIZE
#ifndef YYMAXDEPTH
#define YYMAXDEPTH YYSTACKSIZE
#endif
#else
#ifdef YYMAXDEPTH
#define YYSTACKSIZE YYMAXDEPTH
#else
#define YYSTACKSIZE 500
#define YYMAXDEPTH 500
#endif
#endif
int yydebug;
int yynerrs;
int yyerrflag;
int yychar;
short *yyssp;
YYSTYPE *yyvsp;
YYSTYPE yyval;
YYSTYPE yylval;
short yyss[YYSTACKSIZE];
YYSTYPE yyvs[YYSTACKSIZE];
#define yystacksize YYSTACKSIZE
#line 407 "Gramitica.y"

#line 393 "y.tab.c"
#define YYABORT goto yyabort
#define YYACCEPT goto yyaccept
#define YYERROR goto yyerrlab
int
yyparse()
{
    register int yym, yyn, yystate;
#if YYDEBUG
    register char *yys;
    extern char *getenv();

    if (yys = getenv("YYDEBUG"))
    {
        yyn = *yys;
        if (yyn >= '0' && yyn <= '9')
            yydebug = yyn - '0';
    }
#endif

    yynerrs = 0;
    yyerrflag = 0;
    yychar = (-1);

    yyssp = yyss;
    yyvsp = yyvs;
    *yyssp = yystate = 0;

yyloop:
    if (yyn = yydefred[yystate]) goto yyreduce;
    if (yychar < 0)
    {
        if ((yychar = yylex()) < 0) yychar = 0;
#if YYDEBUG
        if (yydebug)
        {
            yys = 0;
            if (yychar <= YYMAXTOKEN) yys = yyname[yychar];
            if (!yys) yys = "illegal-symbol";
            printf("yydebug: state %d, reading %d (%s)\n", yystate,
                    yychar, yys);
        }
#endif
    }
    if ((yyn = yysindex[yystate]) && (yyn += yychar) >= 0 &&
            yyn <= YYTABLESIZE && yycheck[yyn] == yychar)
    {
#if YYDEBUG
        if (yydebug)
            printf("yydebug: state %d, shifting to state %d (%s)\n",
                    yystate, yytable[yyn],yyrule[yyn]);
#endif
        if (yyssp >= yyss + yystacksize - 1)
        {
            goto yyoverflow;
        }
        *++yyssp = yystate = yytable[yyn];
        *++yyvsp = yylval;
        yychar = (-1);
        if (yyerrflag > 0)  --yyerrflag;
        goto yyloop;
    }
    if ((yyn = yyrindex[yystate]) && (yyn += yychar) >= 0 &&
            yyn <= YYTABLESIZE && yycheck[yyn] == yychar)
    {
        yyn = yytable[yyn];
        goto yyreduce;
    }
    if (yyerrflag) goto yyinrecovery;
#ifdef lint
    goto yynewerror;
#endif
yynewerror:
    yyerror("syntax error");
#ifdef lint
    goto yyerrlab;
#endif
yyerrlab:
    ++yynerrs;
yyinrecovery:
    if (yyerrflag < 3)
    {
        yyerrflag = 3;
        for (;;)
        {
            if ((yyn = yysindex[*yyssp]) && (yyn += YYERRCODE) >= 0 &&
                    yyn <= YYTABLESIZE && yycheck[yyn] == YYERRCODE)
            {
#if YYDEBUG
                if (yydebug)
                    printf("yydebug: state %d, error recovery shifting\
 to state %d\n", *yyssp, yytable[yyn]);
#endif
                if (yyssp >= yyss + yystacksize - 1)
                {
                    goto yyoverflow;
                }
                *++yyssp = yystate = yytable[yyn];
                *++yyvsp = yylval;
                goto yyloop;
            }
            else
            {
#if YYDEBUG
                if (yydebug)
                    printf("yydebug: error recovery discarding state %d\n",
                            *yyssp);
#endif
                if (yyssp <= yyss) goto yyabort;
                --yyssp;
                --yyvsp;
            }
        }
    }
    else
    {
        if (yychar == 0) goto yyabort;
#if YYDEBUG
        if (yydebug)
        {
            yys = 0;
            if (yychar <= YYMAXTOKEN) yys = yyname[yychar];
            if (!yys) yys = "illegal-symbol";
            printf("yydebug: state %d, error recovery discards token %d (%s)\n",
                    yystate, yychar, yys);
        }
#endif
        yychar = (-1);
        goto yyloop;
    }
yyreduce:
#if YYDEBUG
    if (yydebug)
        printf("yydebug: state %d, reducing by rule %d (%s)\n",
                yystate, yyn, yyrule[yyn]);
#endif
    yym = yylen[yyn];
    yyval = yyvsp[1-yym];
    switch (yyn)
    {
case 4:
#line 54 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el nombre del programa( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 5:
#line 56 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la primer '{' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 6:
#line 58 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la ultima '}' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 7:
#line 60 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan las '{' '}' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 14:
#line 77 "Gramitica.y"
{
            System.err.println("Error sintáctico: falta ';' en declarativa (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");

    }
break;
case 19:
#line 92 "Gramitica.y"
{System.err.println("Error sintáctico: falta ',' entre las variables (línea " +
                                                      AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 20:
#line 98 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Declaracion detectada");
        yyval = yyvsp[0];
    }
break;
case 21:
#line 103 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Declaracion Prefija detectada");
    }
break;
case 22:
#line 107 "Gramitica.y"
{
        System.out.println("asignacion con identificador");
    }
break;
case 25:
#line 122 "Gramitica.y"
{
        System.err.println("Error sintáctico: falta ';' al final de la declaración de función (línea " +
            AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 26:
#line 129 "Gramitica.y"
{
        System.err.println("Error sintáctico: falta ')' en la declaración de función (línea " +
            AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 27:
#line 136 "Gramitica.y"
{
        System.err.println("Error sintáctico: falta '{' en la declaración de función (línea " +
            AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 28:
#line 143 "Gramitica.y"
{
        System.err.println("Error sintáctico: falta '}' en la declaración de función (línea " +
            AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 30:
#line 154 "Gramitica.y"
{
        System.err.println("Error sintáctico: falta el nombre en la declaración de función (línea " +
            AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 38:
#line 176 "Gramitica.y"
{
          System.err.println("Error sintáctico: falta el nombre del parámetro (línea " +
                             AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 39:
#line 182 "Gramitica.y"
{
          System.err.println("Error sintáctico: falta el nombre del parámetro con CR (línea " +
                             AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 40:
#line 188 "Gramitica.y"
{
          System.err.println("Error sintáctico: falta el nombre del parámetro lambda (línea " +
                             AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 41:
#line 196 "Gramitica.y"
{
          System.err.println("Error sintáctico: falta el tipo del parámetro (línea " +
                             AnalizadorLexico.getcontador_lineas().get() + ")");
      }
break;
case 42:
#line 201 "Gramitica.y"
{
          System.err.println("Error sintáctico: falta el tipo del parámetro lambda (línea " +
                             AnalizadorLexico.getcontador_lineas().get() + ")");
      }
break;
case 48:
#line 218 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación detectada: ");
        yyval.obj.setValor(yyvsp[-1].obj.getValor());
      }
break;
case 49:
#line 223 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ';' en la asignacion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 50:
#line 228 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación prefijada detectada: ");
      }
break;
case 51:
#line 232 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ';' en la asignacion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 52:
#line 237 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación múltiple detectada");
      }
break;
case 53:
#line 241 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ';' en la asignacion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 56:
#line 254 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF-ELSE detectada");
      }
break;
case 57:
#line 258 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF detectada");
      }
break;
case 58:
#line 263 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ';' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 59:
#line 268 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ';' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 60:
#line 277 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia FOR detectada");
      }
break;
case 61:
#line 281 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ';' en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 62:
#line 290 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de cadena detectada");
      }
break;
case 63:
#line 294 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de expresión detectada");
      }
break;
case 64:
#line 298 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ';' en la impresion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 65:
#line 303 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ';' en la impresion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 66:
#line 311 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia RETURN detectada");
      }
break;
case 67:
#line 315 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ';' en el return( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 68:
#line 324 "Gramitica.y"
{
        yyval.obj.setValor(yyvsp[0].obj.getValor());
    }
break;
case 69:
#line 328 "Gramitica.y"
{
        yyval = new ParseVal(new EntradaTablaSimbolos("Entero",null,"constante",0));
        yyval.obj.setValor((int)yyvsp[-2].obj.getValor()+(int)yyvsp[0].obj.getValor());
        System.out.println("Se sumaron los valores "+yyvsp[-2].obj.getValor()+" y "+yyvsp[0].obj.getValor());
    }
break;
case 70:
#line 334 "Gramitica.y"
{
        yyval.obj.setValor((int)yyvsp[-2].obj.getValor()-(int)yyvsp[0].obj.getValor());
        System.out.println("Se restaron los valores "+yyvsp[-2].obj.getValor()+ " y "+yyvsp[0].obj.getValor());
    }
break;
case 71:
#line 342 "Gramitica.y"
{
        yyval.obj.setValor(yyvsp[0].obj.getValor());
    }
break;
case 75:
#line 352 "Gramitica.y"
{
        yyval.obj.setValor(yyvsp[0].obj.getValor());
    }
break;
#line 809 "y.tab.c"
    }
    yyssp -= yym;
    yystate = *yyssp;
    yyvsp -= yym;
    yym = yylhs[yyn];
    if (yystate == 0 && yym == 0)
    {
#if YYDEBUG
        if (yydebug)
            printf("yydebug: after reduction, shifting from state 0 to\
 state %d\n", YYFINAL);
#endif
        yystate = YYFINAL;
        *++yyssp = YYFINAL;
        *++yyvsp = yyval;
        if (yychar < 0)
        {
            if ((yychar = yylex()) < 0) yychar = 0;
#if YYDEBUG
            if (yydebug)
            {
                yys = 0;
                if (yychar <= YYMAXTOKEN) yys = yyname[yychar];
                if (!yys) yys = "illegal-symbol";
                printf("yydebug: state %d, reading %d (%s)\n",
                        YYFINAL, yychar, yys);
            }
#endif
        }
        if (yychar == 0) goto yyaccept;
        goto yyloop;
    }
    if ((yyn = yygindex[yym]) && (yyn += yystate) >= 0 &&
            yyn <= YYTABLESIZE && yycheck[yyn] == yystate)
        yystate = yytable[yyn];
    else
        yystate = yydgoto[yym];
#if YYDEBUG
    if (yydebug)
        printf("yydebug: after reduction, shifting from state %d \
to state %d\n", *yyssp, yystate);
#endif
    if (yyssp >= yyss + yystacksize - 1)
    {
        goto yyoverflow;
    }
    *++yyssp = yystate;
    *++yyvsp = yyval;
    goto yyloop;
yyoverflow:
    yyerror("yacc stack overflow");
yyabort:
    return (1);
yyaccept:
    return (0);
}
