#ifndef lint
static char yysccsid[] = "@(#)yaccpar	1.8 (Berkeley) 01/20/90";
#endif
#define YYBYACC 1
#line 2 "Gramitica.y"
	package main.compilador;
	import main.compilador.AnalizadorLexico;
	import java.io.*;
	import main.utilidades.EntradaTablaSimbolos;

#line 12 "y.tab.c"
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
    3,    3,    4,    4,    4,    4,    6,    7,    7,    7,
    9,    9,   10,    8,    8,    8,    8,    8,   12,   12,
   11,   11,   13,   13,   13,   13,   13,   14,   14,   14,
   15,   15,    5,    5,    5,    5,    5,   16,   16,   16,
   16,   16,   16,   22,   22,   17,   17,   17,   24,   24,
   24,   26,   26,   18,   28,   28,   28,   28,   28,   29,
   29,   29,   29,   29,   29,   19,   19,   19,   30,   20,
   20,   21,   21,   21,   21,   21,   21,   32,   32,   32,
   31,   31,   31,   31,   31,   31,   31,   31,   31,   33,
   33,   33,   33,   33,   33,   33,   33,   34,   37,   37,
   38,   38,   39,   39,   36,   36,   36,   36,   36,   36,
   40,   35,   27,   27,   42,   42,   42,   41,   41,   41,
   41,   41,   41,   25,   25,   25,   43,   23,   23,
};
short yylen[] = {                                         2,
    4,    3,    1,    3,    3,    3,    2,    2,    1,    1,
    2,    2,    3,    3,    2,    2,    1,    1,    3,    3,
    1,    1,    3,    8,    8,    8,    8,    1,    7,    7,
    1,    3,    2,    3,    2,    1,    1,    1,    2,    1,
    1,    2,    1,    1,    1,    1,    1,    3,    3,    3,
    3,    2,    4,    1,    3,    6,    4,    1,    3,    2,
    2,    6,    4,    3,    7,    5,    6,    6,    1,    6,
    6,    6,    6,    6,    3,    4,    4,    1,    3,    4,
    3,    3,    3,    1,    3,    3,    2,    1,    1,    1,
    3,    3,    1,    3,    3,    3,    3,    1,    1,    1,
    1,    2,    1,    1,    1,    1,    2,    4,    1,    3,
    3,    1,    2,    1,    4,    4,    3,    3,    4,    1,
    2,   10,    3,    1,    2,    3,    3,    1,    1,    1,
    1,    1,    1,    1,    3,    1,    2,    1,    1,
};
short yydefred[] = {                                      0,
    0,    0,    0,    3,    0,    0,    0,    0,    0,    0,
   17,    0,    0,    9,   10,    0,    0,    0,    0,   18,
    0,   28,   43,   44,   45,   46,   47,   58,   78,    0,
    0,    0,    0,    0,    0,    0,   69,    0,    0,  138,
  139,    0,    0,    0,   98,   99,    0,  104,    0,    0,
    0,   93,  103,  105,  106,  120,    0,  130,  131,  132,
  133,  128,  129,    0,    0,    0,    0,    0,  124,    0,
    0,    2,    0,    5,    8,   12,   11,    0,    0,    0,
   22,    0,    0,    0,    0,   16,   15,    0,    4,    0,
    0,   23,    0,    0,    0,    0,    0,   31,   36,   37,
    0,    0,    0,    0,    0,  134,   64,  136,    0,    0,
    0,  121,    0,    0,    0,  102,    0,    0,    0,  107,
    0,    0,    0,    0,    0,    0,    0,   60,    0,    0,
   79,    0,   81,    0,    1,    0,    0,    0,   14,   13,
   19,    0,   54,   20,    0,   42,   35,    0,   33,    0,
    0,    0,   75,    0,    0,    0,  137,    0,   96,   97,
    0,    0,  109,  112,    0,  117,    0,  118,    0,   88,
   90,   89,    0,   85,    0,   86,   94,   91,   95,   92,
  127,   59,    0,    0,   63,    0,   57,   76,   77,   80,
    0,    0,    0,    0,   34,   32,    0,    0,    0,    0,
    0,    0,  135,    0,    0,  108,  119,  116,  115,    0,
    0,    0,    0,    0,   55,    0,    0,    0,    0,    0,
    0,    0,  111,  110,    0,   62,   56,    0,    0,    0,
    0,   30,   68,   72,   74,    0,   73,   71,   70,    0,
    0,    0,    0,   29,   65,    0,   25,   26,   27,   24,
    0,    0,  122,
};
short yydgoto[] = {                                       3,
   13,    4,   14,   15,   16,   17,   18,   19,   20,   21,
   97,   22,   98,   99,  100,   23,   24,   25,   26,   27,
  161,  142,   50,   66,  107,   28,   67,   36,   37,   29,
   51,  174,   52,   53,   54,   55,  162,  163,  164,   56,
   68,   69,  108,
};
short yysindex[] = {                                    -95,
  267,  324,    0,    0,  -31,  -36,  429,  206,  -39,   41,
    0,  460,  467,    0,    0,  -42,  -30,   44,  -33,    0,
 -169,    0,    0,    0,    0,    0,    0,    0,    0,  476,
  442, -137, -194, -129, -205,  289,    0,  102,  123,    0,
    0,  396,  451,  -16,    0,    0, -149,    0,  283,  -16,
  144,    0,    0,    0,    0,    0,  106,    0,    0,    0,
    0,    0,    0,  -40,  305,  289,  110,  429,    0,  166,
  407,    0,  498,    0,    0,    0,    0,  -15, -194,   69,
    0,  151, -109,  -16,  -78,    0,    0,  429,    0,  102,
  283,    0,  142,  -66, -149,  -51,   56,    0,    0,    0,
  -16,  169,  -58,  -16,  506,    0,    0,    0,  331,  331,
  429,    0,  -29,   -5,  144,    0,  -26,  387,  387,    0,
  272,  307,   -2,  184,  429,  429,  -89,    0,  283,  217,
    0,  350,    0,  392,    0,  429, -194,  160,    0,    0,
    0,  218,    0,    0,  283,    0,    0,   26,    0, -194,
  179,   30,    0, -140,   76,   98,    0,  514,    0,    0,
  -37,  178,    0,    0,    8,    0,   -4,    0,  327,    0,
    0,    0,  144,    0,  144,    0,    0,    0,    0,    0,
    0,    0,  283,  283,    0,  289,    0,    0,    0,    0,
  283,   -9,  246,  -16,    0,    0,  324,  -16,  -16,  -73,
  -16,  -16,    0,  116,  429,    0,    0,    0,    0,  252,
 -203,  277,  -94,  324,    0,  532,  362,  363,  -14,  364,
  374,  376,    0,    0,  324,    0,    0,  324,  324,  324,
  548,    0,    0,    0,    0,  377,    0,    0,    0,  564,
  570,  603,  441,    0,    0,  386,    0,    0,    0,    0,
  429,  401,    0,
};
short yyrindex[] = {                                      0,
    0,    0,    0,    0,  126,    0,    0,    0,    0,    0,
    0,    0,  440,    0,    0,    0,    0,    0,    0,    0,
  127,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    1,    0,
    0,    0,    0,    0,    0,    0,    0,    0,   14,   23,
   49,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,  444,    0,    0,    0,    0,  101,    0,    0,
    0,   62,    0,    0,    0,    0,    0,    0,    0,   43,
   48,    0,   13,   33,    0,   34,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,   71,    0,    0,    0,    0,    0,
    0,    0,    0,  342,    0,    0,    0,    0,  -20,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,   81,    0,    0,   84,    0,    0,   54,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
  236,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,  114,    0,  136,    0,    0,    0,    0,    0,
    0,    0,   31,   79,    0,    0,    0,    0,    0,    0,
   97,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,  317,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,  399,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,  434,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,
};
short yygindex[] = {                                      0,
  276,    0,  300,    0,    0,  511,  428,    0,  132,   16,
  -27,    0,  301,    0,    0,    0,    0,    0,    0,    0,
  814,    0,  416,    0,  -47,    0,  389,    0,    0,    0,
   46,  337,  292,    0,    0,    0,    0, -175,    0,    0,
  118,    0,    0,
};
#define YYTABLESIZE 950
short yytable[] = {                                      47,
   70,   45,   43,   35,   44,  118,   46,  119,   33,   79,
   47,  166,   45,   43,   32,   44,   77,   46,  127,   63,
  125,   62,   48,   48,  137,   87,  235,    2,  230,  224,
   32,  213,   81,   81,  150,  168,  209,  118,  118,  119,
  119,  100,  100,  100,  100,  100,   48,  100,  207,  109,
  103,  138,  226,   41,  110,  104,   41,   48,   48,  100,
  100,   93,  100,  101,  101,  101,  101,  101,   94,  101,
   95,  126,   52,   40,   38,  252,   40,   38,  227,   48,
   71,  101,  101,   48,  101,   48,   48,   83,  115,   84,
   11,   84,   84,   84,   39,   81,  151,   39,   81,  150,
   88,   51,  125,   48,   84,   21,   48,   84,   84,  192,
   84,   87,   83,   87,   87,   87,   40,   41,   92,  123,
   21,  199,   21,  100,   48,   48,   48,  140,   48,   87,
   87,  101,   87,   48,   48,   11,   48,   48,  211,   50,
   48,   48,   49,  109,   21,  101,   82,  109,  110,   85,
  128,   48,  110,  126,   82,   53,   82,   82,   82,   21,
    1,  229,  111,  173,  175,   63,  185,   62,   32,   21,
   22,   84,   82,   82,  123,   82,   83,  144,   83,   83,
   83,  146,  126,   40,   41,  121,   21,   22,  219,  147,
  122,  186,  187,   87,   83,   83,   32,   83,   40,   41,
  193,  123,  154,  150,  149,   47,  131,   45,   43,  153,
   44,   85,   46,   76,  141,   39,   40,   41,  206,   34,
   48,  205,   86,   42,  182,   78,   39,   40,   41,  169,
   58,   59,   60,   61,   42,  125,   82,  204,   31,  125,
   40,   41,   40,   41,   11,   64,  212,   45,   43,  125,
   44,  208,   46,  181,  136,   11,  100,  188,   83,  125,
  100,  194,  125,  125,  125,   63,   48,   62,   41,   52,
  100,  100,  100,  100,  100,  100,  114,   30,  101,  114,
  100,  195,  101,  100,  100,  100,  126,   73,   40,   38,
  126,  198,  101,  101,  101,  101,  101,  101,   51,   82,
  126,  197,  101,   48,   84,  101,  101,  101,   84,   39,
  126,   47,   75,  126,  126,  126,   44,   21,   84,   84,
   84,   84,   84,   84,   82,  118,   87,  119,   84,   75,
   87,   84,   84,   84,  123,  106,   50,  201,  123,   49,
   87,   87,   87,   87,   87,   87,   47,  118,  123,  119,
   87,   44,   53,   87,   87,   87,   21,  113,  123,  202,
  113,  123,  123,  123,   63,  106,   62,  210,  214,   82,
   47,  223,   75,   82,  225,   44,   58,   59,   60,   61,
  158,   21,   22,   82,   82,   82,   82,   82,   82,   12,
  189,   83,  118,   82,  119,   83,   82,   82,   82,  228,
  159,  160,  233,  234,  237,   83,   83,   83,   83,   83,
   83,  105,  178,  180,  238,   83,  239,  245,   83,   83,
   83,   39,   40,   41,  130,  251,   47,  172,   45,   42,
  171,   44,  190,   46,  118,  113,  119,   45,   43,    7,
   44,  253,   46,    6,   80,  170,   47,  133,   45,   43,
  196,   44,  124,   46,  112,  176,    0,   75,    0,  116,
    0,   39,   40,   41,   61,  120,    0,    0,   47,   42,
   45,   43,  216,   44,    0,   46,   58,   59,   60,   61,
    0,   47,    0,   45,   43,  106,   44,    0,   46,  231,
   47,    0,   45,    0,    0,   44,    0,   46,    0,  143,
  240,    0,    0,  241,  242,  243,    0,    0,    0,    0,
    0,    0,    0,    0,    0,   75,  152,    0,  155,  156,
    0,   66,    5,    0,    0,    0,    6,   39,   40,   41,
   75,    0,    0,    0,    0,   42,    7,    0,    0,   75,
   75,   75,   75,   96,    5,    0,    8,    0,    6,    9,
   10,   11,    0,    0,    0,    0,   67,  117,    7,    0,
  125,    0,   39,   40,   41,  250,    0,    0,    8,  200,
   42,    9,   10,   11,  117,   58,   59,   60,   61,    5,
    0,    0,    0,    6,   72,    0,   39,   40,   41,   96,
    0,   74,    0,    7,   42,    0,    0,   61,    0,    0,
   89,   61,    0,    8,    0,  148,    9,   10,   11,  215,
    0,   61,    0,  217,  218,  220,  221,  222,    0,    0,
    0,   61,  135,  117,   61,   61,   61,    0,    0,    0,
  157,    0,    0,    0,  236,    0,    0,    0,  203,    0,
    0,    0,   39,   40,   41,    0,    0,   96,    0,    0,
   42,   39,   40,   41,   66,    0,  232,    0,   66,   42,
   96,    0,   39,   40,   41,    0,    0,    0,   66,    0,
   42,    0,  244,    0,    0,    0,    0,    0,   66,    0,
    0,   66,   66,   66,   39,   40,   41,    0,  246,   67,
    0,    0,   42,   67,  247,    0,    5,   39,   40,   41,
    6,    0,    0,   67,    0,   42,   39,   40,   41,    0,
    7,    0,    0,   67,   42,    5,   67,   67,   67,    6,
    8,    0,    5,    9,   10,   11,    6,  248,    0,    7,
    0,    5,    0,    0,    0,    6,    7,    0,    0,    8,
    0,    0,    9,   10,   11,    7,    8,    0,    0,    9,
   10,   11,    0,    5,    0,    8,    0,    6,    9,   10,
   11,    5,    0,    0,    0,    6,    0,    7,    0,    5,
    0,    0,    0,    6,    0,    7,    0,    8,    0,    0,
    9,   10,   11,    7,    0,    8,    0,    5,    9,   10,
   11,    6,    0,    8,    0,    0,    9,   10,   11,    0,
    0,    7,    0,    5,    0,    0,    0,    6,    0,    0,
    0,    8,    0,    0,    9,   10,   11,    7,    0,    5,
   49,   65,    0,    6,    0,    5,    0,    8,    0,    6,
    9,   10,   11,    7,    0,    0,    0,    0,    0,    7,
    0,    0,    0,    8,   91,    0,    9,   10,   11,    8,
    0,    0,    9,   10,   11,  114,    0,    0,    5,    0,
    0,    0,    6,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    7,    0,    0,    0,    0,   65,    0,    0,
    0,  129,    8,  132,  134,    9,   10,   11,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,  145,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,  167,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,  183,  184,
    0,    0,    0,    0,    0,    0,    0,    0,    0,  191,
};
short yycheck[] = {                                      40,
   40,   42,   43,   40,   45,   43,   47,   45,   40,   40,
   40,   41,   42,   43,   46,   45,   59,   47,   66,   60,
   41,   62,    7,    8,   40,   59,   41,  123,  123,  205,
   46,   41,   17,   18,   44,   41,   41,   43,   43,   45,
   45,   41,   42,   43,   44,   45,   31,   47,   41,   42,
  256,   79,  256,   41,   47,  261,   44,   42,   43,   59,
   60,  256,   62,   41,   42,   43,   44,   45,  263,   47,
  265,   41,   59,   41,   41,  251,   44,   44,  282,   64,
   40,   59,   60,   68,   62,   70,   71,   44,   43,   41,
  285,   43,   44,   45,   41,   80,   41,   44,   83,   44,
  270,   59,  123,   88,   61,   44,   59,   59,   60,  137,
   62,   41,   44,   43,   44,   45,  257,  258,  256,   41,
   59,  262,   61,  123,  109,  110,  111,   59,  113,   59,
   60,  261,   62,  118,  119,  285,  121,  122,  186,   59,
  125,  126,   59,   42,   44,  123,  256,   42,   47,   18,
   41,  136,   47,  123,   41,   59,   43,   44,   45,   59,
  256,  256,   40,  118,  119,   60,  256,   62,   46,   44,
   44,  123,   59,   60,   57,   62,   41,  256,   43,   44,
   45,   40,   65,  257,  258,   42,   61,   61,  262,  256,
   47,  281,  282,  123,   59,   60,   46,   62,  257,  258,
   41,  123,  261,   44,  256,   40,   41,   42,   43,   41,
   45,   80,   47,  256,   83,  256,  257,  258,   41,  256,
  205,   44,  256,  264,   41,  256,  256,  257,  258,  256,
  271,  272,  273,  274,  264,  256,  123,  275,  270,  260,
  257,  258,  257,  258,  285,   40,  256,   42,   43,  270,
   45,  256,   47,  256,  270,  285,  256,   41,  123,  280,
  260,   44,  283,  284,  285,   60,  251,   62,  256,  256,
  270,  271,  272,  273,  274,  275,   41,    2,  256,   44,
  280,  256,  260,  283,  284,  285,  256,   12,  256,  256,
  260,  262,  270,  271,  272,  273,  274,  275,  256,  256,
  270,  123,  280,  256,  256,  283,  284,  285,  260,  256,
  280,   40,   13,  283,  284,  285,   45,  256,  270,  271,
  272,  273,  274,  275,  256,   43,  256,   45,  280,   30,
  260,  283,  284,  285,  256,   36,  256,  262,  260,  256,
  270,  271,  272,  273,  274,  275,   40,   43,  270,   45,
  280,   45,  256,  283,  284,  285,  256,   41,  280,  262,
   44,  283,  284,  285,   60,   66,   62,   41,  123,  256,
   40,  256,   73,  260,  123,   45,  271,  272,  273,  274,
  105,  256,  256,  270,  271,  272,  273,  274,  275,  123,
   41,  256,   43,  280,   45,  260,  283,  284,  285,  123,
  109,  110,   41,   41,   41,  270,  271,  272,  273,  274,
  275,  123,  121,  122,   41,  280,   41,   41,  283,  284,
  285,  256,  257,  258,  259,   40,   40,   41,   42,  264,
   44,   45,   41,   47,   43,   40,   45,   42,   43,    0,
   45,   41,   47,    0,   17,   59,   40,   41,   42,   43,
  150,   45,   64,   47,   59,  119,   -1,  158,   -1,   44,
   -1,  256,  257,  258,  123,   50,   -1,   -1,   40,  264,
   42,   43,  197,   45,   -1,   47,  271,  272,  273,  274,
   -1,   40,   -1,   42,   43,  186,   45,   -1,   47,  214,
   40,   -1,   42,   -1,   -1,   45,   -1,   47,   -1,   84,
  225,   -1,   -1,  228,  229,  230,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,  216,  101,   -1,  103,  104,
   -1,  123,  256,   -1,   -1,   -1,  260,  256,  257,  258,
  231,   -1,   -1,   -1,   -1,  264,  270,   -1,   -1,  240,
  241,  242,  243,   33,  256,   -1,  280,   -1,  260,  283,
  284,  285,   -1,   -1,   -1,   -1,  123,   47,  270,   -1,
  256,   -1,  256,  257,  258,  125,   -1,   -1,  280,  154,
  264,  283,  284,  285,   64,  271,  272,  273,  274,  256,
   -1,   -1,   -1,  260,  125,   -1,  256,  257,  258,   79,
   -1,  125,   -1,  270,  264,   -1,   -1,  256,   -1,   -1,
  125,  260,   -1,  280,   -1,   95,  283,  284,  285,  194,
   -1,  270,   -1,  198,  199,  200,  201,  202,   -1,   -1,
   -1,  280,  125,  113,  283,  284,  285,   -1,   -1,   -1,
  125,   -1,   -1,   -1,  219,   -1,   -1,   -1,  125,   -1,
   -1,   -1,  256,  257,  258,   -1,   -1,  137,   -1,   -1,
  264,  256,  257,  258,  256,   -1,  125,   -1,  260,  264,
  150,   -1,  256,  257,  258,   -1,   -1,   -1,  270,   -1,
  264,   -1,  125,   -1,   -1,   -1,   -1,   -1,  280,   -1,
   -1,  283,  284,  285,  256,  257,  258,   -1,  125,  256,
   -1,   -1,  264,  260,  125,   -1,  256,  256,  257,  258,
  260,   -1,   -1,  270,   -1,  264,  256,  257,  258,   -1,
  270,   -1,   -1,  280,  264,  256,  283,  284,  285,  260,
  280,   -1,  256,  283,  284,  285,  260,  125,   -1,  270,
   -1,  256,   -1,   -1,   -1,  260,  270,   -1,   -1,  280,
   -1,   -1,  283,  284,  285,  270,  280,   -1,   -1,  283,
  284,  285,   -1,  256,   -1,  280,   -1,  260,  283,  284,
  285,  256,   -1,   -1,   -1,  260,   -1,  270,   -1,  256,
   -1,   -1,   -1,  260,   -1,  270,   -1,  280,   -1,   -1,
  283,  284,  285,  270,   -1,  280,   -1,  256,  283,  284,
  285,  260,   -1,  280,   -1,   -1,  283,  284,  285,   -1,
   -1,  270,   -1,  256,   -1,   -1,   -1,  260,   -1,   -1,
   -1,  280,   -1,   -1,  283,  284,  285,  270,   -1,  256,
    7,    8,   -1,  260,   -1,  256,   -1,  280,   -1,  260,
  283,  284,  285,  270,   -1,   -1,   -1,   -1,   -1,  270,
   -1,   -1,   -1,  280,   31,   -1,  283,  284,  285,  280,
   -1,   -1,  283,  284,  285,   42,   -1,   -1,  256,   -1,
   -1,   -1,  260,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,  270,   -1,   -1,   -1,   -1,   64,   -1,   -1,
   -1,   68,  280,   70,   71,  283,  284,  285,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   88,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,  113,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,  125,  126,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,  136,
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
"sentencia : ejecutable ';'",
"sentencia : ejecutable error",
"declarativa : tipo lista_variables ';'",
"declarativa : tipo lista_variables error",
"declarativa : funcion ';'",
"declarativa : funcion error",
"tipo : INT",
"lista_variables : var",
"lista_variables : lista_variables ',' var",
"lista_variables : lista_variables var error",
"var : IDENTIFICADOR",
"var : prefijado",
"prefijado : IDENTIFICADOR '.' IDENTIFICADOR",
"funcion : tipo IDENTIFICADOR '(' lista_parametros ')' '{' lista_sentencias '}'",
"funcion : tipo IDENTIFICADOR '(' lista_parametros error '{' lista_sentencias '}'",
"funcion : tipo IDENTIFICADOR '(' lista_parametros ')' error lista_sentencias '}'",
"funcion : tipo IDENTIFICADOR '(' lista_parametros ')' '{' lista_sentencias error",
"funcion : error_funcion",
"error_funcion : tipo '(' lista_parametros ')' '{' lista_sentencias '}'",
"error_funcion : IDENTIFICADOR '(' lista_parametros ')' '{' lista_sentencias '}'",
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
"asignacion : IDENTIFICADOR ASIGN_DOBLE expresion",
"asignacion : prefijado ASIGN_DOBLE expresion",
"asignacion : lista_variables '=' lista_constantes",
"asignacion : IDENTIFICADOR ASIGN_DOBLE error",
"asignacion : ASIGN_DOBLE expresion",
"asignacion : tipo IDENTIFICADOR ASIGN_DOBLE expresion",
"lista_constantes : constante",
"lista_constantes : lista_constantes ',' constante",
"seleccion : IF bloque_condicion_if bloque ELSE bloque ENDIF",
"seleccion : IF bloque_condicion_if bloque ENDIF",
"seleccion : seleccion_error",
"bloque_condicion_if : '(' condicion ')'",
"bloque_condicion_if : condicion ')'",
"bloque_condicion_if : '(' condicion",
"seleccion_error : IF bloque_condicion_if bloque ELSE bloque error",
"seleccion_error : IF bloque_condicion_if bloque error",
"iteracion : FOR encabezado_for bloque",
"encabezado_for : '(' IDENTIFICADOR FROM constante TO constante ')'",
"encabezado_for : IDENTIFICADOR FROM constante TO constante",
"encabezado_for : '(' IDENTIFICADOR FROM constante TO constante",
"encabezado_for : IDENTIFICADOR FROM constante TO constante ')'",
"encabezado_for : error_encabezado_for",
"error_encabezado_for : '(' FROM constante TO constante ')'",
"error_encabezado_for : '(' IDENTIFICADOR constante TO constante ')'",
"error_encabezado_for : '(' IDENTIFICADOR FROM TO constante ')'",
"error_encabezado_for : '(' IDENTIFICADOR FROM constante constante ')'",
"error_encabezado_for : '(' IDENTIFICADOR FROM constante TO ')'",
"error_encabezado_for : '(' error ')'",
"impresion : PRINT '(' CADENA ')'",
"impresion : PRINT '(' expresion ')'",
"impresion : error_impresion",
"error_impresion : PRINT '(' ')'",
"retorno : RETURN '(' expresion ')'",
"retorno : RETURN '(' ')'",
"expresion : expresion '+' termino",
"expresion : expresion '-' termino",
"expresion : termino",
"expresion : expresion '+' fin_expr",
"expresion : expresion '-' fin_expr",
"expresion : '+' termino",
"fin_expr : ';'",
"fin_expr : ')'",
"fin_expr : ','",
"termino : termino '*' factor",
"termino : termino '/' factor",
"termino : factor",
"termino : termino '*' error",
"termino : termino '/' error",
"termino : error '*' factor",
"termino : error '/' factor",
"termino : '*'",
"termino : '/'",
"factor : IDENTIFICADOR",
"factor : constante",
"factor : '-' constante",
"factor : llamada_funcion",
"factor : prefijado",
"factor : lambda_expr",
"factor : trunc",
"factor : constante constante",
"llamada_funcion : IDENTIFICADOR '(' lista_argumentos ')'",
"lista_argumentos : argumento",
"lista_argumentos : lista_argumentos ',' argumento",
"argumento : expresion FLECHA IDENTIFICADOR",
"argumento : error_argumento",
"error_argumento : expresion FLECHA",
"error_argumento : expresion",
"trunc : TRUNC '(' expresion ')'",
"trunc : TRUNC '(' expresion error",
"trunc : TRUNC '(' ')'",
"trunc : TRUNC expresion ')'",
"trunc : TRUNC '(' error ')'",
"trunc : error_trunc",
"error_trunc : TRUNC ';'",
"lambda_expr : '(' tipo IDENTIFICADOR ')' '{' lista_sentencias '}' '(' argumento ')'",
"condicion : expresion operador expresion",
"condicion : error_condicion",
"error_condicion : operador expresion",
"error_condicion : expresion error expresion",
"error_condicion : error operador error",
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
#line 364 "Gramitica.y"
	private AnalizadorLexico a_lexico;
	public Parser(AnalizadorLexico a_lexico){
        this.a_lexico = a_lexico;
    }


#line 568 "y.tab.c"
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
#line 57 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el nombre del programa( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 5:
#line 58 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la primer '{' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 6:
#line 59 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la ultima '}' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 7:
#line 60 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan las '{' '}' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 12:
#line 70 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan el ; en la sentencia ejecutable( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 14:
#line 76 "Gramitica.y"
{ System.err.println("Error sintáctico: falta ';' en la declaracion (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 16:
#line 78 "Gramitica.y"
{ System.err.println("Error sintáctico: falta ';' en la declaracion de funcion (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 20:
#line 88 "Gramitica.y"
{ System.err.println("Error sintáctico: falta la ',' y/o ';' en la declaración de variables (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 21:
#line 93 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Declaracion detectada");
        yyval = yyvsp[0];
    }
break;
case 22:
#line 98 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Declaracion Prefija detectada");
    }
break;
case 24:
#line 111 "Gramitica.y"
{ System.out.println("Linea "+ AnalizadorLexico.getcontador_lineas().get() + ": Funcion detectada");}
break;
case 25:
#line 113 "Gramitica.y"
{ System.err.println("Error sintáctico: falta ')' en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 26:
#line 115 "Gramitica.y"
{ System.err.println("Error sintáctico: falta '{' en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 27:
#line 117 "Gramitica.y"
{ System.err.println("Error sintáctico: falta '}' en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 29:
#line 123 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 30:
#line 124 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el tipo en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 38:
#line 141 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre del parámetro (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 39:
#line 142 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre del parámetro con CR (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 40:
#line 143 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre del parámetro lambda (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 41:
#line 146 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el tipo del parámetro (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");  }
break;
case 42:
#line 147 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el tipo del parámetro lambda (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 48:
#line 161 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación detectada: ");
        yyval.obj.setValor(yyvsp[0].obj.getValor());
      }
break;
case 49:
#line 166 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación prefijada detectada: ");
      }
break;
case 50:
#line 170 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación múltiple detectada");
      }
break;
case 51:
#line 173 "Gramitica.y"
{ System.err.println("Error sintáctico: falta la expresión en la asignación (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 52:
#line 174 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el IDENTIFICADOR en la asignación (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 53:
#line 175 "Gramitica.y"
{ System.err.println("Error sintáctico: No se puede asignar en una declaracion (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 56:
#line 185 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF-ELSE detectada");
      }
break;
case 57:
#line 189 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF detectada");
      }
break;
case 60:
#line 196 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el '(' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 61:
#line 197 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ')' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 62:
#line 200 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ENDIF en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 63:
#line 201 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ENDIF en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 64:
#line 205 "Gramitica.y"
{ System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia FOR detectada"); }
break;
case 66:
#line 209 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan los ( ) en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 67:
#line 210 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan  ) en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 68:
#line 211 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan  ( en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 70:
#line 216 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el IDENTIFICADOR en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 71:
#line 217 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el FROM en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 72:
#line 218 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la primer constante en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 73:
#line 219 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el TO en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 74:
#line 220 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la segunda constante en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 75:
#line 221 "Gramitica.y"
{ System.err.println("Error sintactico : Falta algun elemento del FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 76:
#line 226 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de cadena detectada");
      }
break;
case 77:
#line 230 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de expresión detectada");
      }
break;
case 79:
#line 236 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el argumento en la impresion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 80:
#line 241 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia RETURN detectada");
      }
break;
case 81:
#line 244 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el argumento en el retorno( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 85:
#line 253 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion de la derecha en el + ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 86:
#line 254 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion de la derecha en el - ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 87:
#line 255 "Gramitica.y"
{ System.err.println("Error sintáctico: falta la expresión a la izquierda del '+' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 94:
#line 273 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el termino en el * ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 95:
#line 274 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el termino en el / ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 96:
#line 275 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el término a la izquierda del '*' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 97:
#line 276 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el término a la izquierda del '/' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 98:
#line 277 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan los terminos en el * ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 99:
#line 278 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan los terminos en el / ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 107:
#line 289 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan operador entre las constantes ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 113:
#line 305 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el parametro real( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 114:
#line 306 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la flecha que indica a que parametro real pertenece( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 115:
#line 309 "Gramitica.y"
{ System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia TRUNC detectada correctamente"); }
break;
case 116:
#line 310 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ')' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 117:
#line 311 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion dentro de trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 118:
#line 312 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el '(' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 119:
#line 313 "Gramitica.y"
{ System.err.println("Error sintactico : Expresion invalida dentro de trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 121:
#line 318 "Gramitica.y"
{ System.err.println("Error sintactico : Falta '(' y ')' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 125:
#line 332 "Gramitica.y"
{ System.err.println("Error sintactico : Falta una expresion en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 126:
#line 333 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el comparador en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 127:
#line 334 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el comparador en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 137:
#line 354 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el contenido del bloque( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
#line 1010 "y.tab.c"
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
