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
   16,   16,   16,   22,   22,   22,   17,   17,   17,   24,
   24,   24,   24,   26,   26,   18,   28,   28,   28,   28,
   28,   29,   29,   29,   29,   29,   29,   19,   19,   19,
   30,   20,   20,   21,   21,   21,   21,   21,   21,   32,
   32,   32,   31,   31,   31,   31,   31,   31,   31,   31,
   31,   33,   33,   33,   33,   33,   33,   33,   33,   34,
   37,   37,   38,   38,   39,   39,   36,   36,   36,   36,
   36,   36,   40,   35,   27,   27,   42,   42,   42,   41,
   41,   41,   41,   41,   41,   25,   25,   25,   43,   23,
   23,
};
short yylen[] = {                                         2,
    4,    3,    1,    3,    3,    3,    2,    2,    1,    1,
    2,    2,    3,    3,    2,    2,    1,    1,    3,    3,
    1,    1,    3,    8,    8,    8,    8,    1,    7,    7,
    1,    3,    2,    3,    2,    1,    1,    1,    2,    1,
    1,    2,    1,    1,    1,    1,    1,    3,    3,    3,
    3,    2,    4,    1,    3,    2,    6,    4,    1,    3,
    2,    2,    1,    6,    4,    3,    7,    5,    6,    6,
    1,    6,    6,    6,    6,    6,    3,    4,    4,    1,
    3,    4,    3,    3,    3,    1,    3,    3,    2,    1,
    1,    1,    3,    3,    1,    3,    3,    3,    3,    1,
    1,    1,    1,    2,    1,    1,    1,    1,    2,    4,
    1,    3,    3,    1,    2,    1,    4,    4,    3,    3,
    4,    1,    2,   10,    3,    1,    2,    3,    3,    1,
    1,    1,    1,    1,    1,    1,    3,    1,    2,    1,
    1,
};
short yydefred[] = {                                      0,
    0,    0,    0,    3,    0,    0,    0,    0,    0,    0,
   17,    0,    0,    9,   10,    0,    0,    0,    0,   18,
    0,   28,   43,   44,   45,   46,   47,   59,   80,    0,
    0,    0,    0,    0,    0,    0,   71,    0,    0,  140,
  141,    0,    0,    0,  100,  101,    0,  106,    0,    0,
    0,   95,  105,  107,  108,  122,    0,  132,  133,  134,
  135,  130,  131,    0,    0,    0,    0,    0,  126,    0,
    0,    2,    0,    5,    8,   12,   11,    0,    0,    0,
   22,    0,    0,    0,    0,   16,   15,    0,    4,   51,
    0,   23,    0,    0,    0,    0,    0,   31,   36,   37,
    0,    0,    0,    0,    0,  136,   66,  138,    0,    0,
    0,  123,    0,    0,    0,  104,    0,    0,    0,  109,
    0,    0,    0,    0,    0,    0,    0,   61,    0,    0,
   81,    0,   83,    0,    1,    0,    0,    0,   14,   13,
   19,    0,   54,   20,    0,   42,   35,    0,   33,    0,
    0,    0,   77,    0,    0,    0,  139,    0,   98,   99,
    0,    0,  111,  114,    0,  119,    0,  120,    0,   90,
   92,   91,    0,   87,    0,   88,   96,   93,   97,   94,
  129,   60,    0,    0,   65,    0,   58,   78,   79,   82,
    0,    0,    0,    0,   56,   34,   32,    0,    0,    0,
    0,    0,    0,  137,    0,    0,  110,  121,  118,  117,
    0,    0,    0,    0,    0,   55,    0,    0,    0,    0,
    0,    0,    0,  113,  112,    0,   64,   57,    0,    0,
    0,    0,   30,   70,   74,   76,    0,   75,   73,   72,
    0,    0,    0,    0,   29,   67,    0,   25,   26,   27,
   24,    0,    0,  124,
};
short yydgoto[] = {                                       3,
   13,    4,   14,   15,   16,   17,   18,   19,   20,   21,
   97,   22,   98,   99,  100,   23,   24,   25,   26,   27,
  161,  142,   50,   66,  107,   28,   67,   36,   37,   29,
   51,  174,   52,   53,   54,   55,  162,  163,  164,   56,
   68,   69,  108,
};
short yysindex[] = {                                   -101,
  288,  296,    0,    0,   -9,  -28,  476,  395,   65,   81,
    0,  500,  511,    0,    0,  -43,  -25,    4,  -42,    0,
 -192,    0,    0,    0,    0,    0,    0,    0,    0,  522,
  447, -131, -129, -118, -128,  305,    0,  153,   20,    0,
    0,  456,  399, -215,    0,    0, -148,    0,  293, -215,
  154,    0,    0,    0,    0,    0,  -34,    0,    0,    0,
    0,    0,    0,  -22,  143,  305,  110,  476,    0,  418,
  467,    0,  533,    0,    0,    0,    0,   -1, -129,  -12,
    0,  106,  -97, -215,  -91,    0,    0,  476,    0,    0,
  293,    0,  135,  -77, -148,  -59,  171,    0,    0,    0,
 -215,  157,  -51, -215,  554,    0,    0,    0,  289,  289,
  476,    0,  -38,  146,  154,    0,  -52,  429,  429,    0,
  386,  386,  -39,  180,  476,  476, -124,    0,  293,  191,
    0,  325,    0,  337,    0,  476, -129,  226,    0,    0,
    0,   18,    0,    0,  293,    0,    0,  -31,    0, -129,
  125,   -8,    0, -109,   12,   27,    0,  563,    0,    0,
  -16,  270,    0,    0,  131,    0,   34,    0,  221,    0,
    0,    0,  154,    0,  154,    0,    0,    0,    0,    0,
    0,    0,  293,  293,    0,  305,    0,    0,    0,    0,
  293,   15,  173, -215,    0,    0,    0,  296, -215, -215,
  -81, -215, -215,    0,   10,  476,    0,    0,    0,    0,
  186, -147,  187,  -82,  296,    0,  570,  274,  275,  -35,
  285,  306,  324,    0,    0,  296,    0,    0,  296,  296,
  296,  596,    0,    0,    0,    0,  328,    0,    0,    0,
  603,  622,  629,  347,    0,    0,  348,    0,    0,    0,
    0,  476,  336,    0,
};
short yyrindex[] = {                                      0,
    0,    0,    0,    0,   56,    0,    0,    0,    0,    0,
    0,    0,  389,    0,    0,    0,    0,    0,    0,    0,
   69,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    8,    0,
    0,    0,    0,    0,    0,    0,    0,    0,  -40,   48,
   79,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,  339,    0,    0,    0,
    0,    0,  391,    0,    0,    0,    0,   42,    0,    0,
    0,   38,    0,    0,    0,    0,    0,    0,    0,    0,
  -29,    0,   28,   30,    0,   39,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,  101,    0,    0,    0,    0,    0,
    0,    0,    0,  459,    0,    0,    0,    0,  -27,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,  -26,    0,    0,  -15,    0,    0,   43,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
  304,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,  123,    0,  149,    0,    0,    0,    0,    0,
    0,    0,   17,   57,    0,    0,    0,    0,    0,    0,
   29,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,  346,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,  481,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,  489,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,
};
short yygindex[] = {                                      0,
  253,    0,  294,    0,    0,  798,  329,    0,   67,   -7,
   47,    0,  242,    0,    0,    0,    0,    0,    0,    0,
  853,    0,  507,    0,  -32,    0,  338,    0,    0,    0,
   51,  184,  234,    0,    0,    0,    0,  -90,    0,    0,
  -11,    0,    0,
};
#define YYTABLESIZE 989
short yytable[] = {                                      48,
   48,   47,  166,   45,   43,  236,   44,  109,   46,   81,
   81,   35,  110,  127,   79,   77,   87,   47,   52,   45,
   43,    2,   44,   48,   46,   63,  118,   62,  119,   48,
   33,   83,   50,  127,   48,   48,   32,   63,  137,   62,
  231,   40,   41,   49,   32,  123,  140,   83,  102,  102,
  102,  102,  102,  126,  102,  214,   48,  128,  150,  111,
   48,  194,   48,   48,   84,   32,  102,  102,   41,  102,
   40,   41,   81,   40,  210,   81,  118,   88,  119,   38,
   48,   21,   38,   39,   85,   21,   39,   53,  103,  103,
  103,  103,  103,  115,  103,  127,   21,  125,   21,   21,
   21,   48,   48,   48,   70,   48,  103,  103,  227,  103,
   48,   48,   22,   48,   48,  225,   21,   48,   48,   86,
   71,   86,   86,   86,   92,  138,   93,  103,   48,   22,
  102,  185,  104,   94,  228,   95,   11,   86,   86,  128,
   86,   89,  101,   89,   89,   89,   85,   40,   41,  141,
  128,   32,  200,  212,    1,   11,  186,  187,   82,   89,
   89,  253,   89,   84,  144,   84,   84,   84,  173,  175,
  103,  208,  109,  230,  146,   40,   41,  110,  147,  125,
  220,   84,   84,  192,   84,  118,  168,  119,  118,   85,
  119,   85,   85,   85,  109,  121,  149,  153,   48,  110,
  122,   86,   63,  169,   62,   40,   41,   85,   85,  154,
   85,  151,   76,   86,  150,   52,  181,   39,   40,   41,
  182,   40,   41,   89,  196,   42,   48,   34,  127,   50,
   78,  188,  127,   39,   40,   41,   58,   59,   60,   61,
   49,   42,  127,   82,   48,   84,   11,  198,   58,   59,
   60,   61,  127,  199,   30,  127,  127,  127,  205,   82,
   31,  211,   11,  102,   73,  224,  193,  102,  136,  150,
  213,   85,  128,  202,   40,   41,  128,  102,  102,  102,
  102,  102,  102,   41,   53,   40,  128,  102,  203,  209,
  102,  102,  102,   21,   38,  215,  128,   21,   39,  128,
  128,  128,  176,  103,  177,  179,   75,  103,  226,  229,
  207,   21,  125,  206,  234,  235,  125,  103,  103,  103,
  103,  103,  103,   75,   22,  238,  125,  103,   47,  106,
  103,  103,  103,   44,   86,  118,  125,  119,   86,  125,
  125,  125,  159,  160,  116,   80,  239,  116,   86,   86,
   86,   86,   86,   86,  178,  180,   89,  158,   86,  106,
   89,   86,   86,   86,  240,  189,   75,  118,  246,  119,
   89,   89,   89,   89,   89,   89,  254,  190,   84,  118,
   89,  119,   84,   89,   89,   89,  115,  252,    7,  115,
    6,  197,   84,   84,   84,   84,   84,   84,  125,    0,
    0,  124,   84,    0,   85,   84,   84,   84,   85,    0,
   12,    0,    0,   58,   59,   60,   61,    0,   85,   85,
   85,   85,   85,   85,    0,   47,  172,  105,   85,  171,
   44,   85,   85,   85,   64,    0,   45,   43,   47,   44,
   45,   46,    0,   44,  170,   46,    0,    0,    0,    0,
  217,   75,    0,    0,   63,    0,   62,   47,  131,   45,
   43,   63,   44,    0,   46,    0,    0,  232,   47,  172,
   45,  251,  171,   44,    0,   46,    0,    0,  241,  106,
    0,  242,  243,  244,    0,    0,   47,  170,   45,   43,
    0,   44,    0,   46,    0,  113,    0,   45,   43,    0,
   44,    0,   46,    0,    0,   90,   47,  133,   45,   43,
   75,   44,    0,   46,  112,   47,    0,   45,   43,    0,
   44,    0,   46,    0,    0,   75,    0,    0,    0,    0,
    0,    0,    0,    0,   75,   75,   75,   75,    0,    0,
    0,    0,    0,    5,   39,   40,   41,    6,    0,    0,
  116,    5,   42,    0,    0,    6,  120,    7,    0,    0,
    5,    0,    0,    0,    6,    7,    0,    8,    0,    0,
    9,   10,   11,    0,    7,    8,    0,    0,    9,   10,
   11,   62,    0,    0,    8,    0,    0,    9,   10,   11,
  143,    0,    0,    0,   63,    0,    0,    0,   63,    0,
    0,    0,    5,   68,    0,    0,    6,  152,   63,  155,
  156,   69,    0,    0,    0,    0,    7,    0,   63,    0,
    0,   63,   63,   63,   72,    0,    8,    0,    0,    9,
   10,   11,    0,    0,    0,   74,    0,    0,    0,    0,
    0,   39,   40,   41,    0,    0,   89,    0,  195,   42,
   39,   40,   41,    0,   39,   40,   41,  135,   42,    0,
  201,    0,   42,    0,    0,   58,   59,   60,   61,    0,
    0,    0,    0,   39,   40,   41,  130,    0,  157,    0,
    0,   42,    0,    0,   39,   40,   41,  204,    0,    0,
    0,    0,   42,    0,  233,    0,    0,    0,    0,    0,
  216,    0,   39,   40,   41,  218,  219,  221,  222,  223,
   42,   39,   40,   41,   62,    0,    0,    0,   62,   42,
  245,    0,   39,   40,   41,    0,  237,  247,   62,    0,
   42,   39,   40,   41,    0,    0,   68,    0,   62,   42,
   68,   62,   62,   62,   69,    0,  248,    0,   69,    0,
   68,    0,    0,  249,    0,    5,    0,    0,   69,    6,
   68,    0,    0,   68,   68,   68,    5,    0,   69,    7,
    6,   69,   69,   69,    0,    0,    0,    5,    0,    8,
    7,    6,    9,   10,   11,    0,    0,    0,    5,    0,
    8,    7,    6,    9,   10,   11,    0,    0,    0,    0,
    0,    8,    7,    0,    9,   10,   11,    0,    0,    5,
    0,    0,    8,    6,    0,    9,   10,   11,    5,    0,
    0,    0,    6,    7,    0,    5,    0,    0,    0,    6,
   96,    0,    7,    8,    0,    0,    9,   10,   11,    7,
    0,    0,    8,    0,  117,    9,   10,   11,    0,    8,
    0,    5,    9,   10,   11,    6,    0,    0,    5,   49,
   65,  117,    6,    0,    0,    7,    0,    0,    0,    0,
    0,    0,    7,    0,    0,    8,   96,    5,    9,   10,
   11,    6,    8,   91,    5,    9,   10,   11,    6,    0,
    0,    7,  148,    0,  114,    0,    0,    0,    7,    0,
    0,    8,    0,    0,    9,   10,   11,    0,    8,    0,
  117,    9,   10,   11,    0,    0,   65,    0,    0,    0,
  129,    0,  132,  134,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,   96,    0,    0,    0,    0,    0,
  145,    0,    0,    0,    0,    0,    0,   96,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,  167,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,  183,  184,    0,
    0,    0,    0,    0,    0,    0,    0,    0,  191,
};
short yycheck[] = {                                       7,
    8,   40,   41,   42,   43,   41,   45,   42,   47,   17,
   18,   40,   47,   41,   40,   59,   59,   40,   59,   42,
   43,  123,   45,   31,   47,   60,   43,   62,   45,   59,
   40,   44,   59,   66,   42,   43,   46,   60,   40,   62,
  123,  257,  258,   59,   46,   57,   59,   44,   41,   42,
   43,   44,   45,   65,   47,   41,   64,   41,   44,   40,
   68,   44,   70,   71,   61,   46,   59,   60,   41,   62,
   41,   44,   80,   44,   41,   83,   43,  270,   45,   41,
   88,   44,   44,   41,   18,   44,   44,   59,   41,   42,
   43,   44,   45,   43,   47,  123,   59,   41,   61,   44,
   59,  109,  110,  111,   40,  113,   59,   60,  256,   62,
  118,  119,   44,  121,  122,  206,   61,  125,  126,   41,
   40,   43,   44,   45,  256,   79,  256,  256,  136,   61,
  123,  256,  261,  263,  282,  265,  285,   59,   60,  123,
   62,   41,  261,   43,   44,   45,   80,  257,  258,   83,
   41,   46,  262,  186,  256,  285,  281,  282,  256,   59,
   60,  252,   62,   41,  256,   43,   44,   45,  118,  119,
  123,   41,   42,  256,   40,  257,  258,   47,  256,  123,
  262,   59,   60,  137,   62,   43,   41,   45,   43,   41,
   45,   43,   44,   45,   42,   42,  256,   41,  206,   47,
   47,  123,   60,  256,   62,  257,  258,   59,   60,  261,
   62,   41,  256,  256,   44,  256,  256,  256,  257,  258,
   41,  257,  258,  123,  256,  264,  256,  256,  256,  256,
  256,   41,  260,  256,  257,  258,  271,  272,  273,  274,
  256,  264,  270,  256,  252,  123,  285,  123,  271,  272,
  273,  274,  280,  262,    2,  283,  284,  285,  275,  256,
  270,   41,  285,  256,   12,  256,   41,  260,  270,   44,
  256,  123,  256,  262,  257,  258,  260,  270,  271,  272,
  273,  274,  275,  256,  256,  256,  270,  280,  262,  256,
  283,  284,  285,  256,  256,  123,  280,  256,  256,  283,
  284,  285,  119,  256,  121,  122,   13,  260,  123,  123,
   41,  256,  256,   44,   41,   41,  260,  270,  271,  272,
  273,  274,  275,   30,  256,   41,  270,  280,   40,   36,
  283,  284,  285,   45,  256,   43,  280,   45,  260,  283,
  284,  285,  109,  110,   41,   17,   41,   44,  270,  271,
  272,  273,  274,  275,  121,  122,  256,  105,  280,   66,
  260,  283,  284,  285,   41,   41,   73,   43,   41,   45,
  270,  271,  272,  273,  274,  275,   41,   41,  256,   43,
  280,   45,  260,  283,  284,  285,   41,   40,    0,   44,
    0,  150,  270,  271,  272,  273,  274,  275,  256,   -1,
   -1,   64,  280,   -1,  256,  283,  284,  285,  260,   -1,
  123,   -1,   -1,  271,  272,  273,  274,   -1,  270,  271,
  272,  273,  274,  275,   -1,   40,   41,  123,  280,   44,
   45,  283,  284,  285,   40,   -1,   42,   43,   40,   45,
   42,   47,   -1,   45,   59,   47,   -1,   -1,   -1,   -1,
  198,  158,   -1,   -1,   60,   -1,   62,   40,   41,   42,
   43,  123,   45,   -1,   47,   -1,   -1,  215,   40,   41,
   42,  125,   44,   45,   -1,   47,   -1,   -1,  226,  186,
   -1,  229,  230,  231,   -1,   -1,   40,   59,   42,   43,
   -1,   45,   -1,   47,   -1,   40,   -1,   42,   43,   -1,
   45,   -1,   47,   -1,   -1,   59,   40,   41,   42,   43,
  217,   45,   -1,   47,   59,   40,   -1,   42,   43,   -1,
   45,   -1,   47,   -1,   -1,  232,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,  241,  242,  243,  244,   -1,   -1,
   -1,   -1,   -1,  256,  256,  257,  258,  260,   -1,   -1,
   44,  256,  264,   -1,   -1,  260,   50,  270,   -1,   -1,
  256,   -1,   -1,   -1,  260,  270,   -1,  280,   -1,   -1,
  283,  284,  285,   -1,  270,  280,   -1,   -1,  283,  284,
  285,  123,   -1,   -1,  280,   -1,   -1,  283,  284,  285,
   84,   -1,   -1,   -1,  256,   -1,   -1,   -1,  260,   -1,
   -1,   -1,  256,  123,   -1,   -1,  260,  101,  270,  103,
  104,  123,   -1,   -1,   -1,   -1,  270,   -1,  280,   -1,
   -1,  283,  284,  285,  125,   -1,  280,   -1,   -1,  283,
  284,  285,   -1,   -1,   -1,  125,   -1,   -1,   -1,   -1,
   -1,  256,  257,  258,   -1,   -1,  125,   -1,  142,  264,
  256,  257,  258,   -1,  256,  257,  258,  125,  264,   -1,
  154,   -1,  264,   -1,   -1,  271,  272,  273,  274,   -1,
   -1,   -1,   -1,  256,  257,  258,  259,   -1,  125,   -1,
   -1,  264,   -1,   -1,  256,  257,  258,  125,   -1,   -1,
   -1,   -1,  264,   -1,  125,   -1,   -1,   -1,   -1,   -1,
  194,   -1,  256,  257,  258,  199,  200,  201,  202,  203,
  264,  256,  257,  258,  256,   -1,   -1,   -1,  260,  264,
  125,   -1,  256,  257,  258,   -1,  220,  125,  270,   -1,
  264,  256,  257,  258,   -1,   -1,  256,   -1,  280,  264,
  260,  283,  284,  285,  256,   -1,  125,   -1,  260,   -1,
  270,   -1,   -1,  125,   -1,  256,   -1,   -1,  270,  260,
  280,   -1,   -1,  283,  284,  285,  256,   -1,  280,  270,
  260,  283,  284,  285,   -1,   -1,   -1,  256,   -1,  280,
  270,  260,  283,  284,  285,   -1,   -1,   -1,  256,   -1,
  280,  270,  260,  283,  284,  285,   -1,   -1,   -1,   -1,
   -1,  280,  270,   -1,  283,  284,  285,   -1,   -1,  256,
   -1,   -1,  280,  260,   -1,  283,  284,  285,  256,   -1,
   -1,   -1,  260,  270,   -1,  256,   -1,   -1,   -1,  260,
   33,   -1,  270,  280,   -1,   -1,  283,  284,  285,  270,
   -1,   -1,  280,   -1,   47,  283,  284,  285,   -1,  280,
   -1,  256,  283,  284,  285,  260,   -1,   -1,  256,    7,
    8,   64,  260,   -1,   -1,  270,   -1,   -1,   -1,   -1,
   -1,   -1,  270,   -1,   -1,  280,   79,  256,  283,  284,
  285,  260,  280,   31,  256,  283,  284,  285,  260,   -1,
   -1,  270,   95,   -1,   42,   -1,   -1,   -1,  270,   -1,
   -1,  280,   -1,   -1,  283,  284,  285,   -1,  280,   -1,
  113,  283,  284,  285,   -1,   -1,   64,   -1,   -1,   -1,
   68,   -1,   70,   71,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,  137,   -1,   -1,   -1,   -1,   -1,
   88,   -1,   -1,   -1,   -1,   -1,   -1,  150,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,  113,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,  125,  126,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,  136,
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
"asignacion : IDENTIFICADOR ASIGN_DOBLE ';'",
"asignacion : ASIGN_DOBLE expresion",
"asignacion : tipo IDENTIFICADOR ASIGN_DOBLE expresion",
"lista_constantes : constante",
"lista_constantes : lista_constantes ',' constante",
"lista_constantes : lista_constantes constante",
"seleccion : IF bloque_condicion_if bloque ELSE bloque ENDIF",
"seleccion : IF bloque_condicion_if bloque ENDIF",
"seleccion : seleccion_error",
"bloque_condicion_if : '(' condicion ')'",
"bloque_condicion_if : condicion ')'",
"bloque_condicion_if : '(' condicion",
"bloque_condicion_if : condicion",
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
"termino : termino '*' fin_expr",
"termino : termino '/' fin_expr",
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
#line 363 "Gramitica.y"
	private AnalizadorLexico a_lexico;
	public Parser(AnalizadorLexico a_lexico){
        this.a_lexico = a_lexico;
    }


#line 580 "y.tab.c"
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
#line 181 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan , entre las constantes( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 57:
#line 186 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF-ELSE detectada");
      }
break;
case 58:
#line 190 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF detectada");
      }
break;
case 61:
#line 197 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el '(' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 62:
#line 198 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ')' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 63:
#line 199 "Gramitica.y"
{ System.err.println("Error sintactico : Falta los parentesis en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 64:
#line 202 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ENDIF en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 65:
#line 203 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ENDIF en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 66:
#line 207 "Gramitica.y"
{ System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia FOR detectada"); }
break;
case 68:
#line 211 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan los ( ) en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 69:
#line 212 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan  ) en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 70:
#line 213 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan  ( en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 72:
#line 218 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el IDENTIFICADOR en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 73:
#line 219 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el FROM en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 74:
#line 220 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la primer constante en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 75:
#line 221 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el TO en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 76:
#line 222 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la segunda constante en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 77:
#line 223 "Gramitica.y"
{ System.err.println("Error sintactico : Falta algun elemento del FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 78:
#line 228 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de cadena detectada");
      }
break;
case 79:
#line 232 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de expresión detectada");
      }
break;
case 81:
#line 238 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el argumento en la impresion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 82:
#line 243 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia RETURN detectada");
      }
break;
case 83:
#line 246 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el argumento en el retorno( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 87:
#line 255 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion de la derecha en el + ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 88:
#line 256 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion de la derecha en el - ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 89:
#line 257 "Gramitica.y"
{ System.err.println("Error sintáctico: falta la expresión a la izquierda del '+' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 96:
#line 269 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el termino en el * ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 97:
#line 270 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el termino en el / ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 98:
#line 271 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el término a la izquierda del '*' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 99:
#line 272 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el término a la izquierda del '/' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 100:
#line 273 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan los terminos en el * ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 101:
#line 274 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan los terminos en el / ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 109:
#line 285 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan operador entre las constantes ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 115:
#line 301 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el parametro formal( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 116:
#line 302 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la flecha que indica a que parametro real pertenece( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 117:
#line 305 "Gramitica.y"
{ System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia TRUNC detectada correctamente"); }
break;
case 118:
#line 306 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ')' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 119:
#line 307 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion dentro de trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 120:
#line 308 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el '(' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 121:
#line 309 "Gramitica.y"
{ System.err.println("Error sintactico : Expresion invalida dentro de trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 123:
#line 314 "Gramitica.y"
{ System.err.println("Error sintactico : Falta '(' y ')' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 124:
#line 319 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Expresion Lambda detectada");
    }
break;
case 127:
#line 331 "Gramitica.y"
{ System.err.println("Error sintactico : Falta una expresion en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 128:
#line 332 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el comparador en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 129:
#line 333 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el comparador en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 139:
#line 353 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el contenido del bloque( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
#line 1036 "y.tab.c"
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
