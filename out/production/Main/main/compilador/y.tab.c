#ifndef lint
static char yysccsid[] = "@(#)yaccpar	1.8 (Berkeley) 01/20/90";
#endif
#define YYBYACC 1
#line 2 "Gramitica.y"
	package main.compilador;
	import main.compilador.AnalizadorLexico;
	import java.io.*;
	import main.utilidades.EntradaTablaSimbolos;
	import main.utilidades.UtilidadesConstantes;
	import main.utilidades.Operando;
	import main.utilidades.OperandoPuntero;
	import main.utilidades.OperandoTerceto;
	import main.utilidades.OperandoString;

#line 17 "y.tab.c"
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
   16,   16,   16,   22,   22,   22,   17,   17,   17,   26,
   26,   24,   24,   24,   24,   27,   27,   18,   29,   29,
   29,   29,   29,   30,   30,   30,   30,   30,   30,   19,
   19,   19,   31,   20,   20,   21,   21,   21,   21,   21,
   21,   33,   33,   33,   32,   32,   32,   32,   32,   32,
   32,   32,   32,   34,   34,   34,   34,   34,   34,   34,
   34,   35,   38,   38,   39,   39,   40,   40,   37,   37,
   37,   37,   37,   37,   41,   36,   28,   28,   43,   43,
   43,   42,   42,   42,   42,   42,   42,   25,   25,   25,
   44,   23,   23,
};
short yylen[] = {                                         2,
    4,    3,    1,    3,    3,    3,    2,    2,    1,    1,
    2,    2,    3,    3,    2,    2,    1,    1,    3,    3,
    1,    1,    3,    8,    8,    8,    8,    1,    7,    7,
    1,    3,    2,    3,    2,    1,    1,    1,    2,    1,
    1,    2,    1,    1,    1,    1,    1,    3,    3,    3,
    3,    2,    4,    1,    3,    2,    6,    4,    1,    1,
    1,    3,    2,    2,    1,    6,    4,    3,    7,    5,
    6,    6,    1,    6,    6,    6,    6,    6,    3,    4,
    4,    1,    3,    4,    3,    3,    3,    1,    3,    3,
    2,    1,    1,    1,    3,    3,    1,    3,    3,    3,
    3,    1,    1,    1,    1,    2,    1,    1,    1,    1,
    2,    4,    1,    3,    3,    1,    2,    1,    4,    4,
    3,    3,    4,    1,    2,   10,    3,    1,    2,    3,
    3,    1,    1,    1,    1,    1,    1,    1,    3,    1,
    2,    1,    1,
};
short yydefred[] = {                                      0,
    0,    0,    0,    3,    0,    0,    0,    0,    0,    0,
   17,    0,    0,    9,   10,    0,    0,    0,    0,   18,
    0,   28,   43,   44,   45,   46,   47,   59,   82,    0,
    0,    0,    0,    0,    0,    0,   73,    0,    0,  142,
  143,    0,    0,    0,  102,  103,    0,  108,    0,    0,
    0,   97,  107,  109,  110,  124,    0,  134,  135,  136,
  137,  132,  133,    0,    0,    0,    0,    0,  128,    0,
    0,    2,    0,    5,    8,   12,   11,    0,    0,    0,
   22,    0,    0,    0,    0,   16,   15,    0,    4,   51,
    0,   23,    0,    0,    0,    0,    0,   31,   36,   37,
    0,    0,    0,    0,    0,  138,   68,  140,    0,    0,
    0,  125,    0,    0,    0,  106,    0,    0,    0,  111,
    0,    0,    0,    0,    0,    0,    0,   63,    0,    0,
   83,    0,   85,    0,    1,    0,    0,    0,   14,   13,
   19,    0,   54,   20,    0,   42,   35,    0,   33,    0,
    0,    0,   79,    0,    0,    0,  141,    0,  100,  101,
    0,    0,  113,  116,    0,  121,    0,  122,    0,   92,
   94,   93,    0,   89,    0,   90,   98,   95,   99,   96,
  131,   62,    0,    0,   67,   60,   61,    0,   80,   81,
   84,    0,    0,    0,    0,   56,   34,   32,    0,    0,
    0,    0,    0,    0,  139,    0,    0,  112,  123,  120,
  119,    0,    0,    0,    0,    0,   55,    0,    0,    0,
    0,    0,    0,    0,  115,  114,    0,   66,   57,    0,
    0,    0,    0,   30,   72,   76,   78,    0,   77,   75,
   74,    0,    0,    0,    0,   29,   69,    0,   25,   26,
   27,   24,    0,    0,  126,
};
short yydgoto[] = {                                       3,
   13,    4,   14,   15,   16,   17,   18,   19,   20,   21,
   97,   22,   98,   99,  100,   23,   24,   25,   26,   27,
  161,  142,   50,   66,  107,  188,   28,   67,   36,   37,
   29,   51,  174,   52,   53,   54,   55,  162,  163,  164,
   56,   68,   69,  108,
};
short yysindex[] = {                                   -101,
  297,  250,    0,    0,   -9,  -26,  442,  243,   -1,   10,
    0,  491,  508,    0,    0,  -46,  -25,   -3,  -42,    0,
 -208,    0,    0,    0,    0,    0,    0,    0,    0,  517,
  286, -177,  -78, -160, -113,  308,    0,  117,   53,    0,
    0,  424,  446, -121,    0,    0, -164,    0,  156, -121,
  135,    0,    0,    0,    0,    0,   47,    0,    0,    0,
    0,    0,    0,  -22,  126,  308,   89,  442,    0,  399,
  433,    0,  529,    0,    0,    0,    0,    2,  -78,   66,
    0,  105,  -98, -121,  -88,    0,    0,  442,    0,    0,
  156,    0,  133,  -72, -164,  -61,  121,    0,    0,    0,
 -121,  170,  -52, -121,  547,    0,    0,    0,  298,  298,
  442,    0,  -38,  138,  135,    0,  -39,  409,  409,    0,
  464,  464,  -31,  180,  442,  442, -129,    0,  156,  196,
    0,  289,    0,  376,    0,  442,  -78,  148,    0,    0,
    0,   16,    0,    0,  156,    0,    0,  -17,    0,  -78,
  125,  -18,    0,  -54,    4,   20,    0,  559,    0,    0,
  -37,  237,    0,    0,   93,    0,    8,    0,  221,    0,
    0,    0,  135,    0,  135,    0,    0,    0,    0,    0,
    0,    0,  156,  156,    0,    0,    0,  308,    0,    0,
    0,  156,   11,  154, -121,    0,    0,    0,  250, -121,
 -121,  -35, -121, -121,    0,   50,  442,    0,    0,    0,
    0,  187, -125,  201,  -90,  250,    0,  568,  305,  306,
  -29,  307,  317,  319,    0,    0,  250,    0,    0,  250,
  250,  250,  589,    0,    0,    0,    0,  325,    0,    0,
    0,  598,  605,  624,  482,    0,    0,  330,    0,    0,
    0,    0,  442,  337,    0,
};
short yyrindex[] = {                                      0,
    0,    0,    0,    0,   56,    0,    0,    0,    0,    0,
    0,    0,  383,    0,    0,    0,    0,    0,    0,    0,
   88,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,  -15,    0,
    0,    0,    0,    0,    0,    0,    0,    0,  -40,   24,
   79,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,  329,    0,    0,    0,
    0,    0,  388,    0,    0,    0,    0,   69,    0,    0,
    0,   36,    0,    0,    0,    0,    0,    0,    0,    0,
  -16,    0,   15,   33,    0,   44,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,  101,    0,    0,    0,    0,    0,
    0,    0,    0,  449,    0,    0,    0,    0,   31,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,   19,    0,    0,   23,    0,    0,   46,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
  336,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,  131,    0,  153,    0,    0,    0,    0,    0,
    0,    0,   57,  109,    0,    0,    0,   37,    0,    0,
    0,   67,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,  366,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,  456,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,  475,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,
};
short yygindex[] = {                                      0,
  231,    0,  382,    0,    0,  800,  373,    0,   87,   -7,
   -4,    0,  258,    0,    0,    0,    0,    0,    0,    0,
  495,    0,  448,    0,  -32,    0,    0,  332,    0,    0,
    0,  -27,  313,  246,    0,    0,    0,    0, -137,    0,
    0,  -11,    0,    0,
};
#define YYTABLESIZE 950
short yytable[] = {                                      48,
   48,   47,  166,   45,   43,  118,   44,  119,   46,   81,
   81,  237,   77,   35,   79,  115,   87,   47,   52,   45,
   43,    2,   44,   48,   46,  104,  104,  104,  104,  104,
   33,  104,  232,  127,   48,   48,   32,   63,   70,   62,
   83,  137,   48,  104,  104,  123,  104,   32,  211,   71,
  118,  215,  119,  126,  150,   41,   48,   84,   41,  195,
   48,   88,   48,   48,  105,  105,  105,  105,  105,  226,
  105,  129,   81,   40,  138,   81,   40,   50,   92,   21,
   48,   49,  105,  105,   38,  105,   39,   38,  109,   39,
  173,  175,  111,  110,   21,   58,   21,  130,   32,   21,
  101,   48,   48,   48,   85,   48,   63,  104,   62,   83,
   48,   48,   21,   48,   48,  254,   21,   48,   48,   88,
   11,   88,   88,   88,  140,   53,  185,   21,   48,  128,
  228,   22,  193,  209,  109,   40,   41,   88,   88,  110,
   88,   91,  103,   91,   91,   91,  105,  104,   22,  127,
   32,  186,  187,  129,    1,  213,  229,   82,  109,   91,
   91,  151,   91,  110,  150,  231,   85,  144,  118,  141,
  119,   86,  146,   86,   86,   86,  121,   93,  168,  130,
  118,  122,  119,  147,   94,   63,   95,   62,  194,   86,
   86,  150,   86,   87,  149,   87,   87,   87,  118,   48,
  119,   88,   40,   41,   40,   41,   11,  201,  154,   76,
  153,   87,   87,   86,   87,   52,  169,   39,   40,   41,
  182,   40,   41,   91,  181,   42,  221,   40,   41,   34,
   78,  127,   30,   39,   40,   41,  189,  206,  197,   48,
  104,   42,   73,  200,  104,   48,   11,  199,   58,   59,
   60,   61,   82,   86,  104,  104,  104,  104,  104,  104,
   31,  212,   11,  210,  104,  203,  214,  104,  104,  104,
   41,  136,   40,   41,   50,   87,  216,  208,   49,  105,
  207,  204,   64,  105,   45,   43,  129,   44,   40,   46,
  129,   21,   58,  105,  105,  105,  105,  105,  105,   38,
  129,   39,   63,  105,   62,  225,  105,  105,  105,  227,
  129,   21,  130,  129,  129,  129,  130,   58,   59,   60,
   61,   82,   53,  230,   21,   47,  130,   45,   43,  190,
   44,  118,   46,  119,   88,  158,  130,   47,   88,  130,
  130,  130,   44,   22,   90,  235,  236,  239,   88,   88,
   88,   88,   88,   88,  159,  160,   91,  240,   88,  241,
   91,   88,   88,   88,  127,  247,  178,  180,  127,  253,
   91,   91,   91,   91,   91,   91,  118,  255,  127,  118,
   91,  125,    7,   91,   91,   91,   86,    6,  127,   80,
   86,  127,  127,  127,   75,  124,   58,   59,   60,   61,
   86,   86,   86,   86,   86,   86,  117,  198,   87,  117,
   86,   75,   87,   86,   86,   86,  191,  106,  118,   12,
  119,    0,   87,   87,   87,   87,   87,   87,    0,  218,
  105,  176,   87,  177,  179,   87,   87,   87,   47,  131,
   45,   43,    0,   44,    0,   46,  233,  106,   47,  172,
   45,   65,  171,   44,   75,   46,    0,  242,    0,    0,
  243,  244,  245,  113,    0,   45,   43,  170,   44,    0,
   46,    0,   47,  133,   45,   43,    0,   44,    0,   46,
    0,   47,  112,   45,   43,   47,   44,   45,   46,    0,
   44,  116,   46,    0,    0,    0,    0,  120,   39,   40,
   41,   49,   65,   47,  172,    5,   42,  171,   44,    6,
    0,    0,    0,   58,   59,   60,   61,    0,    0,    7,
    0,    0,  170,    0,    0,   91,    0,    0,    0,    8,
    0,  143,    9,   10,   11,    0,  114,    0,    0,   75,
    0,   39,   40,   41,    0,    0,    0,    0,  152,   42,
  155,  156,    5,   39,   40,   41,    6,    0,   65,    0,
    0,   42,  129,    5,  132,  134,    7,    6,    0,  106,
    0,   64,    0,    0,    0,    0,    8,    7,   70,    9,
   10,   11,  145,    0,   65,    0,    0,    8,   65,  196,
    9,   10,   11,    0,    0,    0,    0,   71,   65,   75,
    0,  202,    0,    0,    0,    0,  252,  167,   65,    0,
    0,   65,   65,   65,   75,   72,    0,    0,    0,  183,
  184,    0,    0,   75,   75,   75,   75,    0,    0,    0,
  192,    0,   74,    0,    0,    0,    0,    0,    0,    0,
    0,   89,  217,    0,    0,    0,    0,  219,  220,  222,
  223,  224,    0,  135,   39,   40,   41,  130,    0,    0,
    0,    0,   42,    0,   39,   40,   41,    0,  238,    0,
    0,  157,   42,    0,    0,    0,    0,    0,    0,   39,
   40,   41,    0,  205,    0,    0,    0,   42,   39,   40,
   41,    0,  234,    0,    0,    0,   42,   39,   40,   41,
    0,   39,   40,   41,   64,   42,    0,    0,   64,   42,
    0,   70,    0,  246,    0,   70,    0,    0,   64,   39,
   40,   41,  248,    0,    0,   70,    0,   42,   64,  249,
   71,   64,   64,   64,   71,   70,    0,    5,   70,   70,
   70,    6,    0,    0,   71,    0,    5,    0,  250,    0,
    6,    7,    0,    0,   71,    0,    0,   71,   71,   71,
    7,    8,    0,    5,    9,   10,   11,    6,    0,    0,
    8,    0,    5,    9,   10,   11,    6,    7,    0,    0,
    0,    0,    0,    0,    5,    0,    7,    8,    6,    0,
    9,   10,   11,    0,    0,    0,    8,    0,    7,    9,
   10,   11,    5,    0,    0,    0,    6,    0,    8,    0,
    0,    9,   10,   11,    5,    0,    7,    0,    6,    0,
    0,    0,    0,    5,    0,    0,    8,    6,    7,    9,
   10,   11,   96,    0,    0,    0,    0,    7,    8,    0,
    0,    9,   10,   11,    5,    0,  117,    8,    6,    0,
    9,   10,   11,    5,    0,    0,    0,    6,    7,    0,
    5,    0,    0,  117,    6,    0,    0,    7,    8,    0,
    0,    9,   10,   11,    7,    0,    0,    8,   96,    5,
    9,   10,   11,    6,    8,    0,    0,    9,   10,   11,
    0,    0,    0,    7,  148,    0,    0,    0,    0,    0,
    0,    0,    0,    8,    0,    0,    9,   10,   11,    0,
    0,    0,  117,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,   96,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,   96,
};
short yycheck[] = {                                       7,
    8,   40,   41,   42,   43,   43,   45,   45,   47,   17,
   18,   41,   59,   40,   40,   43,   59,   40,   59,   42,
   43,  123,   45,   31,   47,   41,   42,   43,   44,   45,
   40,   47,  123,   66,   42,   43,   46,   60,   40,   62,
   44,   40,   59,   59,   60,   57,   62,   46,   41,   40,
   43,   41,   45,   65,   44,   41,   64,   61,   44,   44,
   68,  270,   70,   71,   41,   42,   43,   44,   45,  207,
   47,   41,   80,   41,   79,   83,   44,   59,  256,   44,
   88,   59,   59,   60,   41,   62,   41,   44,   42,   44,
  118,  119,   40,   47,   59,   59,   61,   41,   46,   44,
  261,  109,  110,  111,   18,  113,   60,  123,   62,   44,
  118,  119,   44,  121,  122,  253,   61,  125,  126,   41,
  285,   43,   44,   45,   59,   59,  256,   59,  136,   41,
  256,   44,  137,   41,   42,  257,  258,   59,   60,   47,
   62,   41,  256,   43,   44,   45,  123,  261,   61,   41,
   46,  281,  282,  123,  256,  188,  282,  256,   42,   59,
   60,   41,   62,   47,   44,  256,   80,  256,   43,   83,
   45,   41,   40,   43,   44,   45,   42,  256,   41,  123,
   43,   47,   45,  256,  263,   60,  265,   62,   41,   59,
   60,   44,   62,   41,  256,   43,   44,   45,   43,  207,
   45,  123,  257,  258,  257,  258,  285,  262,  261,  256,
   41,   59,   60,  256,   62,  256,  256,  256,  257,  258,
   41,  257,  258,  123,  256,  264,  262,  257,  258,  256,
  256,  123,    2,  256,  257,  258,   41,  275,  256,  256,
  256,  264,   12,  262,  260,  253,  285,  123,  271,  272,
  273,  274,  256,  123,  270,  271,  272,  273,  274,  275,
  270,   41,  285,  256,  280,  262,  256,  283,  284,  285,
  256,  270,  257,  258,  256,  123,  123,   41,  256,  256,
   44,  262,   40,  260,   42,   43,  256,   45,  256,   47,
  260,  256,  256,  270,  271,  272,  273,  274,  275,  256,
  270,  256,   60,  280,   62,  256,  283,  284,  285,  123,
  280,  256,  256,  283,  284,  285,  260,  271,  272,  273,
  274,  256,  256,  123,  256,   40,  270,   42,   43,   41,
   45,   43,   47,   45,  256,  105,  280,   40,  260,  283,
  284,  285,   45,  256,   59,   41,   41,   41,  270,  271,
  272,  273,  274,  275,  109,  110,  256,   41,  280,   41,
  260,  283,  284,  285,  256,   41,  121,  122,  260,   40,
  270,  271,  272,  273,  274,  275,   41,   41,  270,   44,
  280,  256,    0,  283,  284,  285,  256,    0,  280,   17,
  260,  283,  284,  285,   13,   64,  271,  272,  273,  274,
  270,  271,  272,  273,  274,  275,   41,  150,  256,   44,
  280,   30,  260,  283,  284,  285,   41,   36,   43,  123,
   45,   -1,  270,  271,  272,  273,  274,  275,   -1,  199,
  123,  119,  280,  121,  122,  283,  284,  285,   40,   41,
   42,   43,   -1,   45,   -1,   47,  216,   66,   40,   41,
   42,  123,   44,   45,   73,   47,   -1,  227,   -1,   -1,
  230,  231,  232,   40,   -1,   42,   43,   59,   45,   -1,
   47,   -1,   40,   41,   42,   43,   -1,   45,   -1,   47,
   -1,   40,   59,   42,   43,   40,   45,   42,   47,   -1,
   45,   44,   47,   -1,   -1,   -1,   -1,   50,  256,  257,
  258,    7,    8,   40,   41,  256,  264,   44,   45,  260,
   -1,   -1,   -1,  271,  272,  273,  274,   -1,   -1,  270,
   -1,   -1,   59,   -1,   -1,   31,   -1,   -1,   -1,  280,
   -1,   84,  283,  284,  285,   -1,   42,   -1,   -1,  158,
   -1,  256,  257,  258,   -1,   -1,   -1,   -1,  101,  264,
  103,  104,  256,  256,  257,  258,  260,   -1,   64,   -1,
   -1,  264,   68,  256,   70,   71,  270,  260,   -1,  188,
   -1,  123,   -1,   -1,   -1,   -1,  280,  270,  123,  283,
  284,  285,   88,   -1,  256,   -1,   -1,  280,  260,  142,
  283,  284,  285,   -1,   -1,   -1,   -1,  123,  270,  218,
   -1,  154,   -1,   -1,   -1,   -1,  125,  113,  280,   -1,
   -1,  283,  284,  285,  233,  125,   -1,   -1,   -1,  125,
  126,   -1,   -1,  242,  243,  244,  245,   -1,   -1,   -1,
  136,   -1,  125,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,  125,  195,   -1,   -1,   -1,   -1,  200,  201,  202,
  203,  204,   -1,  125,  256,  257,  258,  259,   -1,   -1,
   -1,   -1,  264,   -1,  256,  257,  258,   -1,  221,   -1,
   -1,  125,  264,   -1,   -1,   -1,   -1,   -1,   -1,  256,
  257,  258,   -1,  125,   -1,   -1,   -1,  264,  256,  257,
  258,   -1,  125,   -1,   -1,   -1,  264,  256,  257,  258,
   -1,  256,  257,  258,  256,  264,   -1,   -1,  260,  264,
   -1,  256,   -1,  125,   -1,  260,   -1,   -1,  270,  256,
  257,  258,  125,   -1,   -1,  270,   -1,  264,  280,  125,
  256,  283,  284,  285,  260,  280,   -1,  256,  283,  284,
  285,  260,   -1,   -1,  270,   -1,  256,   -1,  125,   -1,
  260,  270,   -1,   -1,  280,   -1,   -1,  283,  284,  285,
  270,  280,   -1,  256,  283,  284,  285,  260,   -1,   -1,
  280,   -1,  256,  283,  284,  285,  260,  270,   -1,   -1,
   -1,   -1,   -1,   -1,  256,   -1,  270,  280,  260,   -1,
  283,  284,  285,   -1,   -1,   -1,  280,   -1,  270,  283,
  284,  285,  256,   -1,   -1,   -1,  260,   -1,  280,   -1,
   -1,  283,  284,  285,  256,   -1,  270,   -1,  260,   -1,
   -1,   -1,   -1,  256,   -1,   -1,  280,  260,  270,  283,
  284,  285,   33,   -1,   -1,   -1,   -1,  270,  280,   -1,
   -1,  283,  284,  285,  256,   -1,   47,  280,  260,   -1,
  283,  284,  285,  256,   -1,   -1,   -1,  260,  270,   -1,
  256,   -1,   -1,   64,  260,   -1,   -1,  270,  280,   -1,
   -1,  283,  284,  285,  270,   -1,   -1,  280,   79,  256,
  283,  284,  285,  260,  280,   -1,   -1,  283,  284,  285,
   -1,   -1,   -1,  270,   95,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,  280,   -1,   -1,  283,  284,  285,   -1,
   -1,   -1,  113,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,  137,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,  150,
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
"seleccion : IF bloque_condicion_if bloque marca bloque ENDIF",
"seleccion : IF bloque_condicion_if bloque marca",
"seleccion : seleccion_error",
"marca : ELSE",
"marca : ENDIF",
"bloque_condicion_if : '(' condicion ')'",
"bloque_condicion_if : condicion ')'",
"bloque_condicion_if : '(' condicion",
"bloque_condicion_if : condicion",
"seleccion_error : IF bloque_condicion_if bloque marca bloque error",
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
#line 541 "Gramitica.y"
	private AnalizadorLexico a_lexico;
	public Parser(AnalizadorLexico a_lexico){
        this.a_lexico = a_lexico;
    }


#line 579 "y.tab.c"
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
#line 62 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el nombre del programa( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 5:
#line 63 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la primer '{' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 6:
#line 64 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la ultima '}' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 7:
#line 65 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan las '{' '}' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 12:
#line 75 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan el ; en la sentencia ejecutable( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 14:
#line 81 "Gramitica.y"
{ System.err.println("Error sintáctico: falta ';' en la declaracion (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 16:
#line 83 "Gramitica.y"
{ System.err.println("Error sintáctico: falta ';' en la declaracion de funcion (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 18:
#line 91 "Gramitica.y"
{
                                                             EntradaTablaSimbolos entrada = (EntradaTablaSimbolos) yyvsp[0].obj;
                                                             OperandoPuntero op_puntero= new OperandoPuntero(entrada);
                                                             Operando[] resultado = {op_puntero};
                                                             yyval.obj = resultado;
                                                            }
break;
case 19:
#line 97 "Gramitica.y"
{
                                                             Operando[] acumulada = (Operando[]) yyvsp[-2].obj;
                                                             EntradaTablaSimbolos entrada = (EntradaTablaSimbolos) yyvsp[0].obj;
                                                             OperandoPuntero op1 = new OperandoPuntero(entrada);
                                                             Operando[] resultado = new Operando[acumulada.length+1];
                                                             System.arraycopy(acumulada, 0, resultado, 0, acumulada.length);
                                                             resultado[acumulada.length] = op1;
                                                             yyval.obj = resultado;
    }
break;
case 20:
#line 106 "Gramitica.y"
{ System.err.println("Error sintáctico: falta la ',' y/o ';' en la declaración de variables (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 21:
#line 111 "Gramitica.y"
{

        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Declaracion detectada");

    }
break;
case 22:
#line 117 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Declaracion Prefija detectada");
        /*no se que se hacen con los prefijados*/
    }
break;
case 24:
#line 131 "Gramitica.y"
{
    System.out.println("Linea "+ AnalizadorLexico.getcontador_lineas().get() + ": Funcion detectada");}
break;
case 25:
#line 134 "Gramitica.y"
{ System.err.println("Error sintáctico: falta ')' en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 26:
#line 136 "Gramitica.y"
{ System.err.println("Error sintáctico: falta '{' en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 27:
#line 138 "Gramitica.y"
{ System.err.println("Error sintáctico: falta '}' en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 29:
#line 144 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 30:
#line 145 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el tipo en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 33:
#line 154 "Gramitica.y"
{
    }
break;
case 34:
#line 157 "Gramitica.y"
{
    }
break;
case 35:
#line 160 "Gramitica.y"
{
    }
break;
case 38:
#line 167 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre del parámetro (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 39:
#line 168 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre del parámetro con CR (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 40:
#line 169 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre del parámetro lambda (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 41:
#line 172 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el tipo del parámetro (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");  }
break;
case 42:
#line 173 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el tipo del parámetro lambda (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 48:
#line 187 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación detectada: ");
        /*Con esto pongo en identificador la entrada que metio la accion semantica cuando creo el token identificador*/
        EntradaTablaSimbolos identificador = (EntradaTablaSimbolos) yyvsp[-2].obj;
        /*Y aca la meto en el operador 1 del terceto*/
        Operando op1 = new OperandoPuntero(identificador);

        /*Para la expresion hay que tomar lo que nos de "expresion" que como viene de abajo lo puedo obligar a que traiga un objeto de tipo Operando*/
        Operando op2 = (Operando) yyvsp[0].obj;
        /*Por ultimo creo el terceto nuevo papa*/
        ManejadorTerceto.getInstance().nuevo(":=",op1,op2);
      }
break;
case 49:
#line 200 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación prefijada detectada: ");
        
        /*En este no se que hacer, si es prefijado habria que hacer una nueva entrada en la tabla de simbolos? y borrar la que tenga los dos identificadores separados?*/
      }
break;
case 50:
#line 206 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación múltiple detectada");
        /*Esto a chequear completamente.*/
        Operando[] arr_identificadores = (Operando[]) yyvsp[-2].obj;
        Operando[] arr_constantes = (Operando[]) yyvsp[0].obj;
        ManejadorTerceto manejador = ManejadorTerceto.getInstance();
        for (int i = 0; i<arr_identificadores.length; i++){
            if (arr_constantes[i] == null){
                manejador.nuevo("=",arr_identificadores[i], null);
            }
            else{
                manejador.nuevo("=",arr_identificadores[i],arr_constantes[i]);
            }
        }
      }
break;
case 51:
#line 221 "Gramitica.y"
{ System.err.println("Error sintáctico: falta la expresión en la asignación (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 52:
#line 222 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el IDENTIFICADOR en la asignación (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 53:
#line 223 "Gramitica.y"
{ System.err.println("Error sintáctico: No se puede asignar en una declaracion (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 54:
#line 227 "Gramitica.y"
{
                                                                          EntradaTablaSimbolos entrada = (EntradaTablaSimbolos) yyvsp[0].obj;
                                                                          OperandoPuntero op_puntero= new OperandoPuntero(entrada);
                                                                          Operando[] resultado = {op_puntero};
                                                                          yyval.obj = resultado;
      }
break;
case 55:
#line 233 "Gramitica.y"
{
                                                                          Operando[] acumulada = (Operando[]) yyvsp[-2].obj;
                                                                          EntradaTablaSimbolos entrada = (EntradaTablaSimbolos) yyvsp[0].obj;
                                                                          OperandoPuntero op1 = new OperandoPuntero(entrada);
                                                                          Operando[] resultado = new Operando[acumulada.length+1];
                                                                          System.arraycopy(acumulada, 0, resultado, 0, acumulada.length);
                                                                          resultado[acumulada.length] = op1;
                                                                          yyval.obj = resultado;
                                                                          }
break;
case 56:
#line 242 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan , entre las constantes( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 57:
#line 247 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF-ELSE detectada");
        ManejadorTerceto.getInstance().completarSalto(true,yyvsp[-4].ival,yyvsp[-2].ival + 1);
        ManejadorTerceto.getInstance().completarSalto(false,yyvsp[-2].ival,ManejadorTerceto.getInstance().getProx());
      }
break;
case 58:
#line 253 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF detectada");
        ManejadorTerceto.getInstance().completarSalto(true,yyvsp[-2].ival,ManejadorTerceto.getInstance().getProx());
      }
break;
case 60:
#line 260 "Gramitica.y"
{
        yyval.ival = ManejadorTerceto.getInstance().nuevo("BI",null,null);
        }
break;
case 62:
#line 267 "Gramitica.y"
{
                                                                    /*Si se llamo esta regla es porque hay un if*/
                                                                    Operando op1 = (Operando) yyvsp[-1].obj;
                                                                    yyval.ival = ManejadorTerceto.getInstance().nuevo("BF", op1, null);
                                                                    }
break;
case 63:
#line 272 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el '(' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 64:
#line 273 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ')' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 65:
#line 274 "Gramitica.y"
{ System.err.println("Error sintactico : Falta los parentesis en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 66:
#line 277 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ENDIF en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 67:
#line 278 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ENDIF en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 68:
#line 282 "Gramitica.y"
{
                                                                    Operando op1 = (Operando) yyvsp[-1].obj;
                                                                    ManejadorTerceto.getInstance().nuevo("BI", op1, null);
                                                                    ManejadorTerceto.getInstance().completarSalto(true, yyvsp[-1].ival, ManejadorTerceto.getInstance().getProx());
                                                                    }
break;
case 69:
#line 289 "Gramitica.y"
{ EntradaTablaSimbolos entrada1 = (EntradaTablaSimbolos) yyvsp[-3].obj;
                                                                      EntradaTablaSimbolos entrada2 = (EntradaTablaSimbolos) yyvsp[-1].obj;
                                                                      OperandoPuntero op1 = new OperandoPuntero(entrada1);
                                                                      OperandoPuntero op2 = new OperandoPuntero(entrada2);
                                                                      yyval.obj = new OperandoTerceto(ManejadorTerceto.getInstance().nuevo("<=",op1,op2)); /*A este valor es donde se tiene que volver cada vez que termine el ciclo*/

                                                                      Operando ope1 = (Operando) yyval.obj;
                                                                      yyval.ival = ManejadorTerceto.getInstance().nuevo("BF", ope1, null);
                                                                      }
break;
case 70:
#line 298 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan los ( ) en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 71:
#line 299 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan  ) en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 72:
#line 300 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan  ( en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 74:
#line 305 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el IDENTIFICADOR en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 75:
#line 306 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el FROM en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 76:
#line 307 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la primer constante en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 77:
#line 308 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el TO en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 78:
#line 309 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la segunda constante en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 79:
#line 310 "Gramitica.y"
{ System.err.println("Error sintactico : Falta algun elemento del FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 80:
#line 315 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de cadena detectada");
        OperandoString cadena = new OperandoString(yyvsp[-1].sval);
        ManejadorTerceto.getInstance().nuevo("print",cadena,null);
      }
break;
case 81:
#line 321 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de expresión detectada");
        Operando op1 = (Operando) yyvsp[-1].obj;
        ManejadorTerceto.getInstance().nuevo("print",op1,null);
      }
break;
case 83:
#line 329 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el argumento en la impresion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 84:
#line 334 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia RETURN detectada");
        Operando op1 = (Operando) yyvsp[-1].obj;
        ManejadorTerceto.getInstance().nuevo("print",op1,null);
      }
break;
case 85:
#line 339 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el argumento en el retorno( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 86:
#line 345 "Gramitica.y"
{System.out.println( "+" + yyvsp[-2] + yyvsp[0].obj.toString());
                                                            Operando op1 = (Operando) yyvsp[-2].obj;
                                                            Operando op2 = (Operando) yyvsp[0].obj;
                                                            Operando resultado= new OperandoTerceto(ManejadorTerceto.getInstance().nuevo("+",op1,op2));
                                                            /*Esto devuelve el objeto resultado para arriba que tiene el id del terceto que se creo en la suma*/
                                                            yyval = new ParserVal(resultado);
    }
break;
case 87:
#line 352 "Gramitica.y"
{
                                                            Operando op1 = (Operando) yyvsp[-2].obj;
                                                            Operando op2 = (Operando) yyvsp[0].obj;
                                                            Operando resultado= new OperandoTerceto(ManejadorTerceto.getInstance().nuevo("-",op1,op2));
                                                            /*Lo mismo que el anterior*/
                                                            yyval = new ParserVal(resultado);
    }
break;
case 88:
#line 359 "Gramitica.y"
{ yyval = yyvsp[0];}
break;
case 89:
#line 360 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion de la derecha en el + ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 90:
#line 361 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion de la derecha en el - ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 91:
#line 362 "Gramitica.y"
{ System.err.println("Error sintáctico: falta la expresión a la izquierda del '+' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 95:
#line 371 "Gramitica.y"
{ 
                                                            Operando op1 = (Operando) yyvsp[-2].obj;
                                                            Operando op2 = (Operando) yyvsp[0].obj;
                                                            Operando resultado= new OperandoTerceto(ManejadorTerceto.getInstance().nuevo("*",op1,op2));
                                                            /*Lo mismo que los anteriores*/
                                                            yyval = new ParserVal(resultado);
    }
break;
case 96:
#line 378 "Gramitica.y"
{ 
                                                            Operando op1 = (Operando) yyvsp[-2].obj;
                                                            Operando op2 = (Operando) yyvsp[0].obj;
                                                            Operando resultado= new OperandoTerceto(ManejadorTerceto.getInstance().nuevo("/",op1,op2));
                                                            /*Lo mismo que los anteriores*/
                                                            yyval = new ParserVal(resultado);
    }
break;
case 97:
#line 385 "Gramitica.y"
{ yyval = yyvsp[0];}
break;
case 98:
#line 386 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el termino en el * ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 99:
#line 387 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el termino en el / ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 100:
#line 388 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el término a la izquierda del '*' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 101:
#line 389 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el término a la izquierda del '/' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 102:
#line 390 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan los terminos en el * ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 103:
#line 391 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan los terminos en el / ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 104:
#line 395 "Gramitica.y"
{
                                                            /*Aca agarras lo que te da la accion semantica en el yylval al detectar un identificador (osea una entrada a la tabla de simbolos) y la pones en */
                                                            /*un nuevo objeto para construir con ese un operador para pasarlo arriba con $$*/
                                                            EntradaTablaSimbolos entrada = (EntradaTablaSimbolos) yyvsp[0].obj;
                                                            OperandoPuntero resultado = new OperandoPuntero(entrada);
                                                            yyval = new ParserVal(resultado);
    }
break;
case 105:
#line 402 "Gramitica.y"
{
                    TablaSimbolo ts = TablaSimbolo.getInstance();

                    /* Obtenemos la constante positiva (la reconoció el analizador léxico)*/
                    EntradaTablaSimbolos entradaPos = (EntradaTablaSimbolos) yyvsp[0].obj;
                    String lexemaPos = entradaPos.getValor().toString();
                    String tipo = entradaPos.getTipo();

                    if (!UtilidadesConstantes.validarPositivo(lexemaPos)){
                        System.err.println("Error semantico: constante positiva " + lexemaPos + " fuera de rango (linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                        entradaPos.setValor(32767);
                        Operando resultado_error = new OperandoPuntero(entradaPos);
                        yyval = new ParserVal(resultado_error);
                    }
                    else{
                        Operando resultado = new OperandoPuntero(entradaPos);
                        yyval = new ParserVal(resultado);
                    }
     }
break;
case 106:
#line 421 "Gramitica.y"
{
                          TablaSimbolo ts = TablaSimbolo.getInstance();

                          /* Obtenemos la constante positiva (la reconoció el analizador léxico)*/
                          EntradaTablaSimbolos entradaPos = (EntradaTablaSimbolos) yyvsp[0].obj;
                          String lexemaPos = entradaPos.getValor().toString();
                          String tipo = entradaPos.getTipo();

                          /* Validamos rango solo para negativos*/
                          if (!UtilidadesConstantes.validarNegativo(lexemaPos)) {
                              System.err.println(
                                  "Error semántico: constante negativa -" + lexemaPos +
                                  " fuera de rango (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"
                              );
                          } else {
                              String lexemaNeg = "-" + lexemaPos;

                              /* Evitamos duplicados en la tabla*/
                              if (!ts.contiene(lexemaNeg)) {
                                  EntradaTablaSimbolos entradaNeg = new EntradaTablaSimbolos(
                                      tipo,                      /* mismo tipo (int o float)*/
                                      lexemaNeg,                 /* valor con el signo*/
                                      "constante",               /* uso*/
                                      AnalizadorLexico.getcontador_lineas().get(), /* línea actual*/
                                      null
                                  );
                                  ts.agregarSimbolo(lexemaNeg, entradaNeg);
                              }
                              OperandoPuntero resultado = new OperandoPuntero(ts.get(lexemaNeg));
                              yyval.obj = resultado;
                          }
                      }
break;
case 111:
#line 457 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan operador entre las constantes ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 117:
#line 473 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el parametro formal( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 118:
#line 474 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la flecha que indica a que parametro real pertenece( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 119:
#line 477 "Gramitica.y"
{ System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia TRUNC detectada correctamente"); }
break;
case 120:
#line 478 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ')' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 121:
#line 479 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion dentro de trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 122:
#line 480 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el '(' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 123:
#line 481 "Gramitica.y"
{ System.err.println("Error sintactico : Expresion invalida dentro de trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 125:
#line 486 "Gramitica.y"
{ System.err.println("Error sintactico : Falta '(' y ')' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 126:
#line 491 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Expresion Lambda detectada");
    }
break;
case 127:
#line 500 "Gramitica.y"
{
              Operando op1 = (Operando) yyvsp[-2].obj;
              Operando op2 = (Operando) yyvsp[0].obj;
              yyval.obj = new OperandoTerceto(ManejadorTerceto.getInstance().nuevo(yyvsp[-1].sval, op1, op2));

     }
break;
case 129:
#line 509 "Gramitica.y"
{ System.err.println("Error sintactico : Falta una expresion en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 130:
#line 510 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el comparador en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 131:
#line 511 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el comparador en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 141:
#line 531 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el contenido del bloque( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
#line 1280 "y.tab.c"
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
