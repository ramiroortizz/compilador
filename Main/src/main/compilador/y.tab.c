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
   18,   18,   18,   23,   23,   19,   19,   19,   19,   19,
   25,   25,   25,   27,   27,   20,   20,   29,   29,   30,
   30,   30,   30,   30,   30,   21,   21,   21,   21,   21,
   31,   22,   22,   12,   12,   12,   32,   32,   32,   33,
   33,   33,   33,   33,   33,   33,   34,   36,   36,   37,
   37,   38,   38,   35,   28,   39,   39,   39,   39,   39,
   39,   26,   26,   26,   40,   24,   24,
};
short yylen[] = {                                         2,
    4,    3,    1,    3,    3,    3,    2,    2,    1,    1,
    1,    3,    1,    3,    1,    1,    3,    1,    2,    1,
    1,    3,    3,    9,    9,    9,    9,    9,    1,    8,
    1,    3,    2,    3,    2,    1,    1,    1,    2,    1,
    1,    2,    1,    1,    1,    1,    1,    4,    4,    4,
    4,    4,    4,    1,    3,    7,    5,    7,    5,    1,
    3,    2,    2,    6,    4,    4,    4,    7,    1,    6,
    6,    6,    6,    6,    3,    5,    5,    5,    5,    1,
    4,    5,    5,    1,    3,    3,    1,    3,    3,    1,
    1,    2,    1,    1,    4,    1,    4,    1,    3,    3,
    1,    2,    1,   10,    3,    1,    1,    1,    1,    1,
    1,    1,    3,    1,    2,    1,    1,
};
short yydefred[] = {                                      0,
    0,    0,    0,    3,    0,    0,    0,    0,    0,   15,
    0,    0,    9,   10,   11,    0,    0,   13,   16,   18,
    0,   29,   43,   44,   45,   46,   47,   60,   80,    0,
    0,    0,    0,    0,   69,    0,  116,  117,    0,    0,
    0,   94,    0,   91,    0,    0,    0,   87,   93,   96,
    0,    0,    2,    0,    5,    8,    0,    0,    0,   21,
    0,    0,    0,   19,    0,    4,    0,    0,   23,    0,
    0,    0,    0,  112,    0,  114,    0,    0,   92,    0,
    0,  108,  109,  110,  111,    0,    0,  106,  107,    0,
    0,   62,    0,    0,    0,    0,    0,    0,    1,    0,
    0,    0,    0,    0,    0,    0,   31,   36,   37,   14,
   12,   17,    0,   54,    0,   49,   48,   75,    0,    0,
    0,  115,    0,   67,   66,    0,    0,   98,  101,    0,
    0,   61,    0,    0,    0,    0,    0,   65,   88,   89,
    0,   81,    0,    0,    0,    0,   42,   35,    0,   33,
    0,    0,   53,   52,    0,   51,   50,    0,    0,    0,
    0,  113,    0,    0,   97,   95,    0,    0,   59,   57,
   78,   76,   79,   77,   83,   82,    0,    0,   34,   32,
    0,   55,    0,    0,    0,    0,    0,  100,   99,    0,
    0,   64,    0,    0,    0,    0,   72,   74,    0,   73,
   71,   70,    0,   58,   56,    0,    0,    0,    0,   68,
    0,    0,    0,    0,    0,   30,    0,   26,   27,   28,
   25,   24,    0,  104,
};
short yydgoto[] = {                                       3,
   12,    4,   13,   14,   15,   16,   17,   18,   19,   20,
   21,  126,  106,   22,  107,  108,  109,   23,   24,   25,
   26,   27,  113,   44,   45,   75,   28,   46,   34,   35,
   29,   47,   48,   49,   50,  127,  128,  129,   90,   76,
};
short yysindex[] = {                                    -87,
 -107, -100,    0,    0,  -45,   -6,   22,    4,   16,    0,
   96,  142,    0,    0,    0,  -21,   -9,    0,    0,    0,
 -205,    0,    0,    0,    0,    0,    0,    0,    0,  149,
   72, -170, -182,  -93,    0,   68,    0,    0,   55,  -50,
  -40,    0,   37,    0,  -93,   83,   36,    0,    0,    0,
   62,   72,    0,  164,    0,    0,  -28, -197,   46,    0,
  -43, -147,  -50,    0,   72,    0, -156,   -2,    0,   95,
  -99,  -50,  212,    0,  -53,    0,   72,   72,    0, -125,
  103,    0,    0,    0,    0,   72,   72,    0,    0,   72,
  -17,    0,   72,   72,  105,   98,  109,  123,    0,   72,
 -197,  121,  -91, -156,  -86,   82,    0,    0,    0,    0,
    0,    0,   76,    0,   42,    0,    0,    0, -117,  -88,
  -81,    0,  218,    0,    0,  -41,  138,    0,    0,  161,
  147,    0,   36,   36,   73,  -93,  -42,    0,    0,    0,
  -37,    0,  -36,   -1,   73,  -20,    0,    0,  -62,    0,
 -197,   74,    0,    0,  -50,    0,    0,  -50, -115,  -50,
  -50,    0,  -55,   72,    0,    0,   86,  -39,    0,    0,
    0,    0,    0,    0,    0,    0,  100,  -84,    0,    0,
 -100,    0,  187,  -26,  189,  228,  236,    0,    0, -100,
   41,    0, -100, -100, -100,  229,    0,    0,  246,    0,
    0,    0,  261,    0,    0,  267,  278,   90,  146,    0,
  259,  254,  280,  281,   45,    0,   72,    0,    0,    0,
    0,    0,  300,    0,
};
short yyrindex[] = {                                      0,
    0,    0,    0,    0,   71,    0,    0,    0,    0,    0,
    0,  342,    0,    0,    0,    0,    0,    0,    0,    0,
   77,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,  -34,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,  -12,    0,    0,    0,
    0,    0,    0,  344,    0,    0,   75,    0,    0,    0,
   66,    0,    0,    0,    0,    0,    0,   78,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
  -85,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,   -4,   19,    0,   20,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,  145,    0,    0,    0,    0,
    0,    0,   10,   32,  -27,    0,    0,    0,    0,    0,
    0,    0,    0,    0,   69,    0,    0,    0,   40,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,  152,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,
};
short yygindex[] = {                                      0,
  289,    0,  323,    0,    0,  337,  329,    0,   89,    0,
  307,  508,  248,    0,  196,    0,    0,    0,    0,    0,
    0,    0,    0,  436,    0,    1,    0,  310,    0,    0,
    0,  124,  119,    0,    0,    0, -119,    0,    0,    0,
};
#define YYTABLESIZE 620
short yytable[] = {                                      67,
   32,   86,   32,   87,   40,  125,   90,   90,   90,   90,
   90,  101,   90,  105,  198,   11,  170,   32,   58,  192,
  178,  172,  174,  151,   90,   90,   90,   90,   84,   73,
   84,   84,   84,   33,   62,    2,   41,   63,  195,   41,
   86,  138,   87,   51,  189,   91,   84,   84,   84,   84,
   85,   63,   85,   85,   85,   52,  117,  176,  102,   40,
   38,   41,   40,   38,   65,  103,   40,  104,   85,   85,
   85,   85,   86,   71,   86,   86,   86,   93,   72,   86,
   39,   87,   94,   39,   86,   69,   87,   10,   90,   62,
   86,   86,   86,   86,   78,  105,   89,  223,   88,  205,
  157,   67,   96,  222,  111,   64,   40,   77,   61,   20,
   84,   67,   22,   32,   20,   86,   40,   87,   20,  155,
   21,   22,  152,   92,   20,  151,   20,   22,   10,   22,
  131,   20,   85,   20,  154,  118,  168,   21,   22,   37,
   38,   37,   38,  132,  158,  141,  184,   64,    5,  143,
  112,   86,    6,   87,   86,    5,  142,   37,   38,    6,
  147,  119,    5,  144,  148,   86,    6,   87,    1,  150,
   63,  194,    7,  160,   63,    8,    9,   10,  165,    7,
  161,  164,    8,    9,   10,  103,    7,  167,  103,    8,
    9,   10,  102,  179,   63,  102,  181,   63,   63,   63,
  188,  166,  124,   86,  216,   87,   37,   38,  190,  133,
  134,  139,  140,  169,  215,   36,   37,   38,  171,  173,
   53,   90,  193,   39,   31,   90,  100,  197,  105,  200,
   37,   38,  105,  163,   57,  177,   90,   90,   90,   90,
   90,  100,  191,   84,   10,   90,   61,   84,   90,   90,
   90,   41,  105,  116,  175,  105,  105,  105,   84,   84,
   84,   84,   84,  136,  137,   85,   55,   84,  201,   85,
   84,   84,   84,   66,   40,   38,  202,   36,   37,   38,
   85,   85,   85,   85,   85,   39,  210,   86,   99,   85,
   30,   86,   85,   85,   85,   39,  204,  156,  217,   54,
  221,   61,   86,   86,   86,   86,   86,   82,   83,   84,
   85,   86,  218,   42,   86,   86,   86,   36,   37,   38,
   95,   20,   60,   60,   22,   39,   20,   36,   37,   38,
   20,  153,   21,   22,   56,   39,  122,   42,  219,  220,
  224,    7,  162,    6,   59,    5,  180,   42,  146,    6,
   81,    5,   56,  209,    0,    6,   74,   42,   42,    0,
    0,  123,    0,    0,    0,   60,    0,   74,   60,    7,
    0,   42,    8,    9,   10,    7,   56,   80,    8,    9,
   10,    0,    0,   42,   42,  211,    0,    0,    0,    0,
    0,  212,   42,   42,  105,    0,   42,    5,    0,   42,
   42,    6,  213,   80,    5,    0,   42,    0,    6,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    5,
    0,    7,    0,    6,    8,    9,   10,    0,    7,    0,
    0,    8,    9,   10,    0,    0,    0,  105,    0,    0,
  149,    0,    0,    7,    0,   56,    8,    9,   10,    0,
    0,    0,    0,    0,    0,    0,    0,    0,   74,    0,
    0,    0,    0,    0,    0,    0,    0,    5,    0,  196,
   42,    6,    0,    5,    0,   79,    0,    6,  203,    0,
    0,  206,  207,  208,    5,    0,    0,  105,    6,    0,
    0,    7,    0,    0,    8,    9,   10,    7,  114,    0,
    8,    9,   10,    0,    0,    0,  120,  121,    7,    0,
    0,    8,    9,   10,   43,    0,    5,    0,   56,    0,
    6,    0,    5,   42,    0,   56,    6,    0,   56,   56,
   56,    0,    0,    5,    0,    0,    0,    6,   68,    0,
    7,    0,    0,    8,    9,   10,    7,    0,   43,    8,
    9,   10,    0,    0,  159,    0,    0,    7,   97,   98,
    8,    9,   10,    0,    0,    0,    0,    0,    0,    0,
    0,    0,  115,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,  130,    0,    0,    0,    0,
  182,    0,    0,  183,  185,  186,  187,  135,    0,    0,
    0,    0,    0,    0,    0,    0,    0,  145,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,  199,
};
short yycheck[] = {                                      40,
   46,   43,   46,   45,   45,   59,   41,   42,   43,   44,
   45,   40,   47,   41,   41,  123,   59,   46,   40,   59,
   41,   59,   59,   44,   59,   60,   61,   62,   41,  123,
   43,   44,   45,   40,   44,  123,   41,  123,  123,   44,
   43,   59,   45,   40,  164,   45,   59,   60,   61,   62,
   41,   61,   43,   44,   45,   40,   59,   59,  256,   41,
   41,   40,   44,   44,  270,  263,   45,  265,   59,   60,
   61,   62,   41,  256,   43,   44,   45,   42,  261,   43,
   41,   45,   47,   44,   43,  256,   45,  285,  123,   44,
   59,   60,   61,   62,   40,  123,   60,  217,   62,   59,
   59,   40,   41,   59,   59,   17,   45,   40,  256,   44,
  123,   40,   44,   46,   44,   43,   45,   45,   44,   44,
   44,   44,   41,   41,   59,   44,   61,   59,  285,   61,
  256,   61,  123,   59,   59,   41,  136,   61,   61,  257,
  258,  257,  258,   41,  262,   41,  262,   59,  256,   41,
   62,   43,  260,   45,  123,  256,   59,  257,  258,  260,
   40,  261,  256,   41,  256,   43,  260,   45,  256,  256,
  256,  256,  280,  262,  260,  283,  284,  285,   41,  280,
  262,   44,  283,  284,  285,   41,  280,   41,   44,  283,
  284,  285,   41,  256,  280,   44,  123,  283,  284,  285,
  256,   41,  256,   43,   59,   45,  257,  258,  123,   86,
   87,   93,   94,  256,  125,  256,  257,  258,  256,  256,
  125,  256,  123,  264,  270,  260,  270,   41,  256,   41,
  257,  258,  260,  275,  256,  256,  271,  272,  273,  274,
  275,  270,  282,  256,  285,  280,  256,  260,  283,  284,
  285,  256,  280,  256,  256,  283,  284,  285,  271,  272,
  273,  274,  275,  281,  282,  256,  125,  280,   41,  260,
  283,  284,  285,  125,  256,  256,   41,  256,  257,  258,
  271,  272,  273,  274,  275,  264,   41,  256,  125,  280,
    2,  260,  283,  284,  285,  256,  256,  256,   40,   11,
  256,  256,  271,  272,  273,  274,  275,  271,  272,  273,
  274,  280,   59,    7,  283,  284,  285,  256,  257,  258,
  259,  256,   16,   17,  256,  264,  256,  256,  257,  258,
  256,  256,  256,  256,   12,  264,  125,   31,   59,   59,
   41,    0,  125,    0,   16,  256,  151,   41,  101,  260,
   41,  256,   30,  125,   -1,  260,   34,   51,   52,   -1,
   -1,   73,   -1,   -1,   -1,   59,   -1,   45,   62,  280,
   -1,   65,  283,  284,  285,  280,   54,   41,  283,  284,
  285,   -1,   -1,   77,   78,  125,   -1,   -1,   -1,   -1,
   -1,  125,   86,   87,   58,   -1,   90,  256,   -1,   93,
   94,  260,  125,   67,  256,   -1,  100,   -1,  260,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,  256,
   -1,  280,   -1,  260,  283,  284,  285,   -1,  280,   -1,
   -1,  283,  284,  285,   -1,   -1,   -1,  101,   -1,   -1,
  104,   -1,   -1,  280,   -1,  123,  283,  284,  285,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,  136,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,  256,   -1,  181,
  164,  260,   -1,  256,   -1,   40,   -1,  260,  190,   -1,
   -1,  193,  194,  195,  256,   -1,   -1,  151,  260,   -1,
   -1,  280,   -1,   -1,  283,  284,  285,  280,   63,   -1,
  283,  284,  285,   -1,   -1,   -1,   71,   72,  280,   -1,
   -1,  283,  284,  285,    7,   -1,  256,   -1,  196,   -1,
  260,   -1,  256,  217,   -1,  203,  260,   -1,  206,  207,
  208,   -1,   -1,  256,   -1,   -1,   -1,  260,   31,   -1,
  280,   -1,   -1,  283,  284,  285,  280,   -1,   41,  283,
  284,  285,   -1,   -1,  119,   -1,   -1,  280,   51,   52,
  283,  284,  285,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   65,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   78,   -1,   -1,   -1,   -1,
  155,   -1,   -1,  158,  159,  160,  161,   90,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,  100,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,  184,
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
"seleccion : IF bloque_condicion_if bloque ELSE bloque ENDIF ';'",
"seleccion : IF bloque_condicion_if bloque ENDIF ';'",
"seleccion : IF bloque_condicion_if bloque ELSE bloque ENDIF error",
"seleccion : IF bloque_condicion_if bloque ENDIF error",
"seleccion : seleccion_error",
"bloque_condicion_if : '(' condicion ')'",
"bloque_condicion_if : condicion ')'",
"bloque_condicion_if : '(' condicion",
"seleccion_error : IF bloque_condicion_if bloque ELSE bloque ';'",
"seleccion_error : IF bloque_condicion_if bloque ';'",
"iteracion : FOR encabezado_for bloque ';'",
"iteracion : FOR encabezado_for bloque error",
"encabezado_for : '(' IDENTIFICADOR FROM constante TO constante ')'",
"encabezado_for : error_encabezado_for",
"error_encabezado_for : '(' FROM constante TO constante ')'",
"error_encabezado_for : '(' IDENTIFICADOR constante TO constante ')'",
"error_encabezado_for : '(' IDENTIFICADOR FROM TO constante ')'",
"error_encabezado_for : '(' IDENTIFICADOR FROM constante constante ')'",
"error_encabezado_for : '(' IDENTIFICADOR FROM constante TO ')'",
"error_encabezado_for : '(' error ')'",
"impresion : PRINT '(' CADENA ')' ';'",
"impresion : PRINT '(' expresion ')' ';'",
"impresion : PRINT '(' CADENA ')' error",
"impresion : PRINT '(' expresion ')' error",
"impresion : error_impresion",
"error_impresion : PRINT '(' ')' ';'",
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
"argumento : error_argumento",
"error_argumento : expresion FLECHA",
"error_argumento : expresion",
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
"bloque : error_bloque",
"error_bloque : '{' '}'",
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
#line 485 "Gramitica.y"

#line 457 "y.tab.c"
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
#line 123 "Gramitica.y"
{
        System.err.println("Error sintáctico: falta ';' al final de la declaración de función (línea " +
            AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 26:
#line 130 "Gramitica.y"
{
        System.err.println("Error sintáctico: falta ')' en la declaración de función (línea " +
            AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 27:
#line 137 "Gramitica.y"
{
        System.err.println("Error sintáctico: falta '{' en la declaración de función (línea " +
            AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 28:
#line 144 "Gramitica.y"
{
        System.err.println("Error sintáctico: falta '}' en la declaración de función (línea " +
            AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 30:
#line 155 "Gramitica.y"
{
        System.err.println("Error sintáctico: falta el nombre en la declaración de función (línea " +
            AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 38:
#line 177 "Gramitica.y"
{
          System.err.println("Error sintáctico: falta el nombre del parámetro (línea " +
                             AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 39:
#line 183 "Gramitica.y"
{
          System.err.println("Error sintáctico: falta el nombre del parámetro con CR (línea " +
                             AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 40:
#line 189 "Gramitica.y"
{
          System.err.println("Error sintáctico: falta el nombre del parámetro lambda (línea " +
                             AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 41:
#line 197 "Gramitica.y"
{
          System.err.println("Error sintáctico: falta el tipo del parámetro (línea " +
                             AnalizadorLexico.getcontador_lineas().get() + ")");
      }
break;
case 42:
#line 202 "Gramitica.y"
{
          System.err.println("Error sintáctico: falta el tipo del parámetro lambda (línea " +
                             AnalizadorLexico.getcontador_lineas().get() + ")");
      }
break;
case 48:
#line 219 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación detectada: ");
        yyval.obj.setValor(yyvsp[-1].obj.getValor());
      }
break;
case 49:
#line 224 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ';' en la asignacion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 50:
#line 229 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación prefijada detectada: ");
      }
break;
case 51:
#line 233 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ';' en la asignacion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 52:
#line 238 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación múltiple detectada");
      }
break;
case 53:
#line 242 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ';' en la asignacion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 56:
#line 255 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF-ELSE detectada");
      }
break;
case 57:
#line 259 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF detectada");
      }
break;
case 58:
#line 264 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ';' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 59:
#line 269 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ';' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
      }
break;
case 62:
#line 277 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el '(' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
    }
break;
case 63:
#line 281 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ')' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
     }
break;
case 64:
#line 287 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ENDIF en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
    }
break;
case 65:
#line 291 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ENDIF en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
     }
break;
case 66:
#line 298 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia FOR detectada");
      }
break;
case 67:
#line 302 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ';' en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
      }
break;
case 70:
#line 312 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el IDENTIFICADOR en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
     }
break;
case 71:
#line 316 "Gramitica.y"
{
         System.err.println("Error sintactico : Falta el FROM en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
      }
break;
case 72:
#line 320 "Gramitica.y"
{
          System.err.println("Error sintactico : Falta la primer constante en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
       }
break;
case 73:
#line 324 "Gramitica.y"
{
          System.err.println("Error sintactico : Falta el TO en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
       }
break;
case 74:
#line 328 "Gramitica.y"
{
            System.err.println("Error sintactico : Falta la segunda constante en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
         }
break;
case 75:
#line 332 "Gramitica.y"
{    yyerrok;
            System.err.println("Error sintactico : Falta algun elemento del FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
       }
break;
case 76:
#line 340 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de cadena detectada");
      }
break;
case 77:
#line 344 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de expresión detectada");
      }
break;
case 78:
#line 348 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ';' en la impresion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 79:
#line 353 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ';' en la impresion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 81:
#line 361 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el argumento en la impresion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");

    }
break;
case 82:
#line 369 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia RETURN detectada");
      }
break;
case 83:
#line 373 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ';' en el return( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 84:
#line 382 "Gramitica.y"
{
        yyval.obj.setValor(yyvsp[0].obj.getValor());
    }
break;
case 85:
#line 386 "Gramitica.y"
{
        yyval = new ParseVal(new EntradaTablaSimbolos("Entero",null,"constante",0));
        yyval.obj.setValor((int)yyvsp[-2].obj.getValor()+(int)yyvsp[0].obj.getValor());
        System.out.println("Se sumaron los valores "+yyvsp[-2].obj.getValor()+" y "+yyvsp[0].obj.getValor());
    }
break;
case 86:
#line 392 "Gramitica.y"
{
        yyval.obj.setValor((int)yyvsp[-2].obj.getValor()-(int)yyvsp[0].obj.getValor());
        System.out.println("Se restaron los valores "+yyvsp[-2].obj.getValor()+ " y "+yyvsp[0].obj.getValor());
    }
break;
case 87:
#line 400 "Gramitica.y"
{
        yyval.obj.setValor(yyvsp[0].obj.getValor());
    }
break;
case 91:
#line 410 "Gramitica.y"
{
        yyval.obj.setValor(yyvsp[0].obj.getValor());
    }
break;
case 102:
#line 435 "Gramitica.y"
{
      System.err.println("Error sintactico : Falta el parametro real( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
    }
break;
case 103:
#line 439 "Gramitica.y"
{
      System.err.println("Error sintactico : Falta la flecha que indica a que parametro real pertenece( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
    }
break;
case 115:
#line 473 "Gramitica.y"
{
            System.err.println("Error sintactico : Falta el contenido del bloque( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");

    }
break;
#line 957 "y.tab.c"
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
