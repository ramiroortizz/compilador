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
    0,    0,    0,    0,    0,    0,    1,    1,    2,    2,
    2,    5,    5,    3,    3,    3,    6,    7,    7,    9,
   10,   10,   10,   11,    8,    8,    8,   13,   13,   14,
   15,   15,   15,   15,   15,   15,   15,   15,   15,   15,
    4,    4,    4,    4,    4,    4,    4,   17,   17,   17,
   17,   17,   24,   24,   25,   18,   28,   28,   19,   19,
   20,   21,   21,   21,   22,   22,   22,   23,   23,   12,
   12,   12,   12,   29,   29,   29,   30,   30,   30,   30,
   30,   30,   30,   30,   30,   30,   31,   31,   31,   34,
   34,   35,   36,   37,   37,   33,   33,   33,   33,   26,
   26,   38,   38,   38,   38,   38,   38,   27,   27,   27,
   16,   16,   32,   32,
};
short yylen[] = {                                         2,
    4,    3,    3,    3,    3,    2,    2,    1,    2,    2,
    1,    1,    1,    2,    1,    2,    1,    3,    1,    2,
    1,    1,    3,    3,    8,    7,    8,    1,    3,    2,
    2,    3,    2,    1,    2,    1,    1,    2,    2,    3,
    1,    1,    1,    1,    1,    1,    1,    3,    3,    3,
    3,    3,    1,    3,    2,    7,    2,    0,    5,    5,
    9,    8,    8,    8,    4,    4,    3,    4,    3,    1,
    3,    3,    3,    1,    3,    3,    1,    1,    1,    1,
    1,    4,    4,    3,    3,    1,    4,    4,    3,    1,
    3,    2,    3,    2,    1,   10,   10,    7,    9,    3,
    2,    1,    1,    1,    1,    1,    1,    1,    3,    2,
    1,    1,    2,    2,
};
short yydefred[] = {                                      0,
    0,    0,    0,    0,    0,    0,    0,    0,   17,    0,
    0,    8,    0,    0,   11,    0,    0,   15,    0,   19,
    0,   41,   42,   43,   44,   45,   46,   47,    6,    0,
    0,    0,    0,    0,    0,  111,  112,    0,    0,    0,
   78,    0,   80,    0,    0,   74,   77,   81,   86,    0,
    0,    2,    0,    4,    7,    9,   10,    0,    0,    0,
   16,   22,    0,    0,    0,   20,    0,    0,    3,    0,
    0,   24,    0,    0,    0,    0,    0,  113,  114,    0,
    0,    0,  104,  105,  106,  107,    0,    0,  102,  103,
    0,    0,    0,    0,    0,    0,   67,    0,   69,    0,
    1,    0,    0,   37,    0,    0,    0,    0,   28,   18,
   53,    0,   52,    0,    0,    0,    0,    0,   89,    0,
    0,    0,   90,    0,    0,   85,    0,    0,    0,  108,
    0,    0,    0,    0,    0,    0,    0,    0,   75,   76,
   65,   66,   68,    0,    0,    0,   33,   38,    0,   39,
   31,    0,    0,    0,    0,   55,    0,    0,    0,    0,
   87,   92,   88,   83,   82,    0,  110,    0,    0,   60,
   59,    0,   30,    0,   32,   40,   29,    0,   54,    0,
    0,   93,   91,    0,  109,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,   57,   56,    0,    0,   26,
   62,   64,    0,   63,    0,    0,   25,   27,   61,    0,
    0,    0,   99,    0,   97,   96,
};
short yydgoto[] = {                                       3,
   11,   12,   13,   14,   15,   16,   17,   18,   19,   20,
   21,  120,  108,  146,  109,   43,   22,   23,   24,   25,
   26,   27,   28,  112,  113,   44,  131,  187,   45,   46,
   47,   48,   49,  121,  122,  123,    0,   92,
};
short yysindex[] = {                                   -106,
 -112,  353,    0,  -27,  -26,  511,   11,   26,    0,  577,
  583,    0,  -44,  -12,    0,  -10,   23,    0,    3,    0,
 -215,    0,    0,    0,    0,    0,    0,    0,    0,  673,
  554, -187, -182, -168,   25,    0,    0,  558, -171,  179,
    0,  464,    0,   60,   -6,    0,    0,    0,    0,  460,
  388,    0,  692,    0,    0,    0,    0,  -28, -236,   -5,
    0,    0,  -25, -149, -154,    0, -154,  554,    0, -175,
    7,    0, -154, -145,  530,  -17,  -36,    0,    0, -136,
  269,  554,    0,    0,    0,    0,  554,  567,    0,    0,
    7,  554,  449,  554,  554,   80,    0,  -19,    0,   -8,
    0,  554, -236,    0, -131, -162, -231,   36,    0,    0,
    0,  -42,    0,   87,    7,  554, -127, -154,    0,  -39,
   13,   99,    0,  105,   40,    0,  106,  707,  449,    0,
 -130,   -6,   -6,    0,    0,   -6,    7, -121,    0,    0,
    0,    0,    0,    7,  -31,  110,    0,    0, -101,    0,
    0,  -94, -236,   41, -154,    0, -154,  -97,  -90,  554,
    0,    0,    0,    0,    0,   46,    0,  722, -111,    0,
    0,   53,    0,   56,    0,    0,    0,  609,    0,  144,
   76,    0,    0,  592,    0,  449,  -96,  609,  609,  729,
  449,  449,  405,   62,  739,    0,    0,  755,  761,    0,
    0,    0,  449,    0,  148,  149,    0,    0,    0,  554,
  533,  151,    0,  159,    0,    0,
};
short yyrindex[] = {                                      0,
    0,    0,    0,   61,    0,    0,    0,    0,    0,    0,
    0,    0,  374,  387,    0,    0,    0,    0,    0,    0,
   71,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    1,    0,    0,    0,    0,    0,
    0,    0,    0,    0,   68,    0,    0,    0,    0,    0,
    0,    0,  201,    0,    0,    0,    0,  301,    0,  413,
    0,    0,   38,    0,    0,    0,    0,    0,    0,    0,
  174,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
  427,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,   15,    0,  -41,    0,    0,    0,
    0,  238,    0,  250,  307,    0,    0,    0,    0,    0,
    0,    0,    0,    0,  344,    0,    0,    0,    0,    0,
    0,   98,  137,  500,  639,  167,  470,    0,    0,    0,
    0,    0,    0,  205,    0,    0,    0,    0,  211,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,  -80,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,   31,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,
};
short yygindex[] = {                                      0,
    6,  610,    0,    0,    0,   30,  190,    0,  193,   85,
  867, 1019,  111,    0, -113,  931,    0,    0,    0,    0,
    0,    0,    0,  146,    0,  191,  373,    0,  249,   24,
    0,    0,    0,    0,    0,   -7,    0,    0,
};
#define YYTABLESIZE 1121
short yytable[] = {                                      34,
   79,  155,   34,   87,  126,  116,   87,   30,  116,  172,
   10,  103,  153,   34,   56,   53,    2,   32,   32,  104,
   32,  142,   70,   87,  151,  116,  105,   39,  106,   59,
   98,  173,  143,  152,   87,   94,  116,   21,   64,  177,
   95,   79,   79,   79,   79,   79,   57,   79,    9,   87,
   50,  116,   70,  161,   68,   36,  160,   39,   36,   79,
   79,   79,   79,   67,   75,   51,   64,   70,   72,   80,
   32,   98,   98,   98,   98,   98,  154,   98,   73,  153,
  165,   21,   87,   65,  116,   78,   79,   74,  107,   98,
   98,   98,   98,  148,   36,   37,   21,   73,   21,   80,
   93,   66,   36,   37,   21,   80,   63,   70,   70,    9,
   70,   70,   70,  162,   22,  118,  192,  139,  140,  127,
  141,   21,    9,   79,  147,   79,   70,   70,   70,   70,
  155,   22,  107,  168,  157,  149,   71,   73,   73,  163,
   73,   73,   73,    4,   66,  164,  166,    5,  110,    1,
  174,  170,  183,   98,  175,   98,   73,   73,   73,   73,
  171,  176,   21,  178,  181,  182,   72,    6,  184,  186,
    7,    8,    9,   48,  107,  188,   71,   71,  189,   71,
   71,   71,  107,  190,  191,  197,  205,  210,  211,  195,
   70,  215,   70,  198,  199,   71,   71,   71,   71,  216,
    5,   58,  212,  214,   23,   60,   72,   72,   61,   72,
   72,   72,  114,  145,   36,   37,   82,   23,   70,   82,
   73,   34,   73,   39,  104,   72,   72,   72,   72,   33,
   81,  105,   48,  106,   23,  159,   82,   50,   35,   36,
   37,  102,   31,   34,  102,   58,   38,   82,   23,   51,
   63,   35,    0,    9,   35,    0,   79,   79,   79,   71,
   79,   71,   82,   23,   79,   23,    0,    9,   35,   36,
   37,   79,   79,   79,   79,   79,   38,   36,   63,   36,
   79,   79,   79,   79,   79,   79,   98,   98,   98,   72,
   98,   72,    0,   21,   98,   82,   50,   21,   48,   36,
   21,   98,   98,   98,   98,   98,   49,    0,   51,  129,
   98,   98,   98,   98,   98,   98,   21,   21,   21,   21,
   21,   21,   21,   70,   70,   70,   22,   70,    0,   23,
  132,   70,   36,   37,    0,  133,  136,    0,   70,   70,
   70,   70,   70,   84,   21,    0,    0,   70,   70,   70,
   70,   70,   70,   73,   73,   73,    0,   73,    0,   21,
    0,   73,   50,    0,  136,   49,    0,    0,   73,   73,
   73,   73,   73,   12,   51,    0,    0,   73,   73,   73,
   73,   73,   73,   84,    0,   84,   13,   84,    0,    0,
   84,  128,   71,   71,   71,    0,   71,    0,    0,    0,
   71,    0,   84,   84,   84,   84,    0,   71,   71,   71,
   71,   71,   14,    0,    0,    0,   71,   71,   71,   71,
   71,   71,   72,   72,   72,   21,   72,   70,   99,   23,
   72,   49,   39,   48,   35,   36,   37,   72,   72,   72,
   72,   72,   38,    0,    0,  203,   72,   72,   72,   72,
   72,   72,    0,   48,   48,   48,   48,   48,   48,    0,
   23,    0,    0,    9,   23,  138,   84,  101,   84,    0,
    0,   14,    0,   35,    0,   35,    0,   29,    0,    0,
    0,    0,    0,    0,   23,   23,   23,   23,   23,   23,
    0,    0,    0,   50,    0,   35,    0,   50,   12,   70,
   97,  169,    0,   70,   39,   51,   87,    0,   88,   51,
  100,   13,    0,    0,    0,    0,    0,   50,   50,   50,
   50,   50,   50,   90,    4,   89,    0,  128,    5,   51,
   51,   51,   51,   51,   51,    0,    0,   14,    0,  111,
  113,  111,  111,    0,  111,    0,  111,    0,    6,  101,
   40,    7,    8,    9,    0,   39,   21,    0,  196,  111,
   21,  111,   49,  201,  202,  204,   49,    0,    0,   70,
  119,  128,   70,  213,   39,  209,    0,   39,    0,    0,
   21,   21,   21,   21,   21,   21,   49,   49,   49,   49,
   49,   49,  100,   70,    0,    0,    0,   76,   39,   84,
   84,   84,   39,   84,    0,    0,   70,   84,    4,    0,
    0,   39,    5,    0,   84,   84,   84,   84,   84,    0,
   55,    0,  113,   84,   84,   84,   84,   84,   84,   12,
    0,    0,    6,   12,    0,    7,    8,    9,    0,   55,
    0,    0,   13,   35,   36,   37,   13,    0,    0,    0,
    0,   38,    0,   12,   12,   12,   12,   12,   12,    0,
    4,    0,   55,    0,    5,    0,   13,   13,   13,   13,
   13,   13,   14,    0,    0,    0,    0,    0,  112,  114,
  112,  112,  101,  112,    6,  112,  101,    7,    8,    9,
  130,    0,   14,   14,   14,   14,   14,   14,  112,    0,
  112,   52,  130,    0,    4,    0,  101,   54,    5,  101,
  101,  101,    0,    0,    0,   35,   36,   37,   96,   35,
   36,   37,    0,   38,    0,  100,    0,   38,    6,  100,
    0,    7,    8,    9,   83,   84,   85,   86,  130,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,  100,
    0,    0,  100,  100,  100,  111,  111,  111,    0,  113,
    0,  114,    0,  111,    0,    0,   35,   36,   37,    0,
  111,  111,  111,  111,   38,    0,    0,   55,    0,  113,
    0,    0,  113,  113,  113,   35,   36,   37,   35,   36,
   37,    0,    0,   38,    0,  130,   38,   69,    0,   55,
  130,  130,  130,    0,   55,    0,    0,   55,   55,   35,
   36,   37,  130,   35,   36,   37,  101,   38,    0,    0,
    0,   38,   35,  134,  135,    0,    0,    0,    0,    0,
   38,  167,    4,    0,    0,    0,    5,    0,    4,    0,
    0,    0,    5,    0,    0,    0,  185,    4,    0,    0,
    0,    5,    0,  200,    0,    0,    6,    0,    0,    7,
    8,    9,    6,  206,    4,    7,    8,    9,    5,    0,
    0,    6,   41,    0,    7,    8,    9,    0,    0,  207,
    0,    0,   62,   62,    0,  208,    0,    0,    6,    0,
    0,    7,    8,    9,  112,  112,  112,   41,  114,    0,
    0,    0,  112,    0,   41,    0,   41,    0,   41,  112,
  112,  112,  112,    0,    0,    0,   41,   41,  114,    0,
    0,  114,  114,  114,    0,    0,   62,    0,    4,    0,
   62,    0,    5,    0,   41,    0,    0,    0,    0,    0,
    0,   41,   41,    0,    0,    0,    0,    4,   41,    0,
    0,    5,    6,   41,   41,    7,    8,    9,   41,    0,
   41,   41,    4,    0,    0,    0,    5,    0,   41,    0,
    0,    6,    0,    0,    7,    8,    9,    4,    0,    0,
    0,    5,   41,    0,    4,    0,    6,   41,    5,    7,
    8,    9,    0,    0,    4,  111,    0,  111,    5,    0,
    0,    6,    0,  117,    7,    8,    9,    0,    6,    0,
    4,    7,    8,    9,    5,    0,    4,    0,    6,    0,
    5,    7,    8,    9,   42,    0,   41,    0,    0,    0,
    0,    0,    0,    0,    6,    0,  150,    7,    8,    9,
    6,    0,  156,    7,    8,    9,    0,    0,  158,   71,
    0,    0,    0,    0,    0,    0,   77,    0,   42,    0,
   91,    0,    0,    0,    0,    0,    0,    0,   98,  100,
    0,    0,    0,    0,    0,    0,   41,   41,    0,    0,
    0,    0,    0,    0,    0,  179,  115,  180,    0,    0,
    0,    0,    0,    0,  125,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
  137,  193,    0,    0,    0,    0,    0,    0,    0,    0,
  144,
};
short yycheck[] = {                                      41,
    0,   44,   44,   43,   41,   45,   43,    2,   45,   41,
  123,   40,   44,   40,   59,   10,  123,   46,   46,  256,
   46,   41,   40,   43,  256,   45,  263,   45,  265,   40,
    0,  145,   41,  265,   43,   42,   45,    0,   44,  153,
   47,   41,   42,   43,   44,   45,   59,   47,  285,   43,
   40,   45,   40,   41,  270,   41,   44,   45,   44,   59,
   60,   61,   62,   61,   40,   40,   44,    0,  256,   40,
   46,   41,   42,   43,   44,   45,   41,   47,  261,   44,
   41,   44,   43,   61,   45,  257,  258,  256,   59,   59,
   60,   61,   62,  256,  257,  258,   59,    0,   61,   70,
   41,   17,  257,  258,   44,   76,  256,   40,   41,  285,
   43,   44,   45,  121,   44,  261,   41,   94,   95,  256,
   41,   61,  285,  123,  256,  125,   59,   60,   61,   62,
   44,   61,  103,  128,  262,  106,    0,   40,   41,   41,
   43,   44,   45,  256,   60,   41,   41,  260,   64,  256,
   41,  282,  160,  123,  256,  125,   59,   60,   61,   62,
  282,  256,  125,  123,  262,  256,    0,  280,  123,  281,
  283,  284,  285,    0,  145,  123,   40,   41,  123,   43,
   44,   45,  153,  178,   41,  282,  125,   40,   40,  184,
  123,   41,  125,  188,  189,   59,   60,   61,   62,   41,
    0,  282,  210,  211,    0,   16,   40,   41,   16,   43,
   44,   45,   67,  103,  257,  258,  256,   44,   40,  256,
  123,  263,  125,   45,  256,   59,   60,   61,   62,  256,
   40,  263,   59,  265,   61,  275,  256,    0,  256,  257,
  258,  270,  270,  285,  270,  256,  264,  256,   44,    0,
  256,   41,   -1,  285,   44,   -1,  256,  257,  258,  123,
  260,  125,  256,   59,  264,   61,   -1,  285,  256,  257,
  258,  271,  272,  273,  274,  275,  264,  263,  256,  265,
  280,  281,  282,  283,  284,  285,  256,  257,  258,  123,
  260,  125,   -1,  256,  264,  256,   59,  260,  125,  285,
    0,  271,  272,  273,  274,  275,    0,   -1,   59,   41,
  280,  281,  282,  283,  284,  285,  256,  280,  281,  282,
  283,  284,  285,  256,  257,  258,  256,  260,   -1,  125,
   82,  264,  257,  258,   -1,   87,   88,   -1,  271,  272,
  273,  274,  275,    0,   44,   -1,   -1,  280,  281,  282,
  283,  284,  285,  256,  257,  258,   -1,  260,   -1,   59,
   -1,  264,  125,   -1,  116,   59,   -1,   -1,  271,  272,
  273,  274,  275,    0,  125,   -1,   -1,  280,  281,  282,
  283,  284,  285,   40,   -1,   42,    0,   44,   -1,   -1,
   47,  123,  256,  257,  258,   -1,  260,   -1,   -1,   -1,
  264,   -1,   59,   60,   61,   62,   -1,  271,  272,  273,
  274,  275,    0,   -1,   -1,   -1,  280,  281,  282,  283,
  284,  285,  256,  257,  258,  125,  260,   40,   41,  256,
  264,  125,   45,  260,  256,  257,  258,  271,  272,  273,
  274,  275,  264,   -1,   -1,   41,  280,  281,  282,  283,
  284,  285,   -1,  280,  281,  282,  283,  284,  285,   -1,
  256,   -1,   -1,  285,  260,   93,  123,   41,  125,   -1,
   -1,   59,   -1,  263,   -1,  265,   -1,  125,   -1,   -1,
   -1,   -1,   -1,   -1,  280,  281,  282,  283,  284,  285,
   -1,   -1,   -1,  256,   -1,  285,   -1,  260,  125,   40,
   41,  129,   -1,   40,   45,  256,   43,   -1,   45,  260,
   41,  125,   -1,   -1,   -1,   -1,   -1,  280,  281,  282,
  283,  284,  285,   60,  256,   62,   -1,  123,  260,  280,
  281,  282,  283,  284,  285,   -1,   -1,  125,   -1,   40,
   41,   42,   43,   -1,   45,   -1,   47,   -1,  280,  123,
   40,  283,  284,  285,   -1,   45,  256,   -1,  186,   60,
  260,   62,  256,  191,  192,  193,  260,   -1,   -1,   40,
   41,  123,   40,   41,   45,  203,   -1,   45,   -1,   -1,
  280,  281,  282,  283,  284,  285,  280,  281,  282,  283,
  284,  285,  123,   40,   -1,   -1,   -1,   40,   45,  256,
  257,  258,   45,  260,   -1,   -1,   40,  264,  256,   -1,
   -1,   45,  260,   -1,  271,  272,  273,  274,  275,   -1,
   11,   -1,  123,  280,  281,  282,  283,  284,  285,  256,
   -1,   -1,  280,  260,   -1,  283,  284,  285,   -1,   30,
   -1,   -1,  256,  256,  257,  258,  260,   -1,   -1,   -1,
   -1,  264,   -1,  280,  281,  282,  283,  284,  285,   -1,
  256,   -1,   53,   -1,  260,   -1,  280,  281,  282,  283,
  284,  285,  260,   -1,   -1,   -1,   -1,   -1,   40,   41,
   42,   43,  256,   45,  280,   47,  260,  283,  284,  285,
   81,   -1,  280,  281,  282,  283,  284,  285,   60,   -1,
   62,  125,   93,   -1,  256,   -1,  280,  125,  260,  283,
  284,  285,   -1,   -1,   -1,  256,  257,  258,  259,  256,
  257,  258,   -1,  264,   -1,  256,   -1,  264,  280,  260,
   -1,  283,  284,  285,  271,  272,  273,  274,  129,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,  280,
   -1,   -1,  283,  284,  285,  256,  257,  258,   -1,  260,
   -1,  123,   -1,  264,   -1,   -1,  256,  257,  258,   -1,
  271,  272,  273,  274,  264,   -1,   -1,  168,   -1,  280,
   -1,   -1,  283,  284,  285,  256,  257,  258,  256,  257,
  258,   -1,   -1,  264,   -1,  186,  264,  125,   -1,  190,
  191,  192,  193,   -1,  195,   -1,   -1,  198,  199,  256,
  257,  258,  203,  256,  257,  258,  125,  264,   -1,   -1,
   -1,  264,  256,  257,  258,   -1,   -1,   -1,   -1,   -1,
  264,  125,  256,   -1,   -1,   -1,  260,   -1,  256,   -1,
   -1,   -1,  260,   -1,   -1,   -1,  125,  256,   -1,   -1,
   -1,  260,   -1,  125,   -1,   -1,  280,   -1,   -1,  283,
  284,  285,  280,  125,  256,  283,  284,  285,  260,   -1,
   -1,  280,    6,   -1,  283,  284,  285,   -1,   -1,  125,
   -1,   -1,   16,   17,   -1,  125,   -1,   -1,  280,   -1,
   -1,  283,  284,  285,  256,  257,  258,   31,  260,   -1,
   -1,   -1,  264,   -1,   38,   -1,   40,   -1,   42,  271,
  272,  273,  274,   -1,   -1,   -1,   50,   51,  280,   -1,
   -1,  283,  284,  285,   -1,   -1,   60,   -1,  256,   -1,
   64,   -1,  260,   -1,   68,   -1,   -1,   -1,   -1,   -1,
   -1,   75,   76,   -1,   -1,   -1,   -1,  256,   82,   -1,
   -1,  260,  280,   87,   88,  283,  284,  285,   92,   -1,
   94,   95,  256,   -1,   -1,   -1,  260,   -1,  102,   -1,
   -1,  280,   -1,   -1,  283,  284,  285,  256,   -1,   -1,
   -1,  260,  116,   -1,  256,   -1,  280,  121,  260,  283,
  284,  285,   -1,   -1,  256,   65,   -1,   67,  260,   -1,
   -1,  280,   -1,   73,  283,  284,  285,   -1,  280,   -1,
  256,  283,  284,  285,  260,   -1,  256,   -1,  280,   -1,
  260,  283,  284,  285,    6,   -1,  160,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,  280,   -1,  106,  283,  284,  285,
  280,   -1,  112,  283,  284,  285,   -1,   -1,  118,   31,
   -1,   -1,   -1,   -1,   -1,   -1,   38,   -1,   40,   -1,
   42,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   50,   51,
   -1,   -1,   -1,   -1,   -1,   -1,  210,  211,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,  155,   68,  157,   -1,   -1,
   -1,   -1,   -1,   -1,   76,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   92,  181,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
  102,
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
"programa : '{' lista_sentencias '}'",
"programa : IDENTIFICADOR lista_sentencias '}'",
"programa : IDENTIFICADOR '{' lista_sentencias",
"programa : '{' '}'",
"lista_sentencias : lista_sentencias sentencia",
"lista_sentencias : sentencia",
"sentencia : declarativa ';'",
"sentencia : ejecutable ';'",
"sentencia : sentencia_error",
"sentencia_error : declarativa",
"sentencia_error : ejecutable",
"declarativa : tipo lista_variables",
"declarativa : funcion",
"declarativa : tipo lista_variables_error",
"tipo : INT",
"lista_variables : lista_variables ',' var",
"lista_variables : var",
"lista_variables_error : lista_variables var",
"var : IDENTIFICADOR",
"var : prefijado",
"var : IDENTIFICADOR ASIGN_DOBLE expresion",
"prefijado : IDENTIFICADOR '.' IDENTIFICADOR",
"funcion : tipo IDENTIFICADOR '(' lista_parametros ')' '{' lista_sentencias '}'",
"funcion : tipo '(' lista_parametros ')' '{' lista_sentencias '}'",
"funcion : tipo IDENTIFICADOR '(' lista_parametros_error ')' '{' lista_sentencias '}'",
"lista_parametros : parametro",
"lista_parametros : lista_parametros ',' parametro",
"lista_parametros_error : lista_parametros parametro",
"parametro : tipo IDENTIFICADOR",
"parametro : CR tipo IDENTIFICADOR",
"parametro : LAMBDA IDENTIFICADOR",
"parametro : tipo",
"parametro : CR tipo",
"parametro : LAMBDA",
"parametro : IDENTIFICADOR",
"parametro : CR IDENTIFICADOR",
"parametro : CR constante",
"parametro : tipo CR IDENTIFICADOR",
"ejecutable : asignacion",
"ejecutable : seleccion",
"ejecutable : seleccion_error",
"ejecutable : iteracion",
"ejecutable : iteracion_error",
"ejecutable : impresion",
"ejecutable : retorno",
"asignacion : IDENTIFICADOR ASIGN_DOBLE expresion",
"asignacion : prefijado ASIGN_DOBLE expresion",
"asignacion : lista_variables '=' lista_constantes",
"asignacion : lista_variables_error '=' lista_constantes",
"asignacion : lista_variables '=' lista_constantes_error",
"lista_constantes : constante",
"lista_constantes : lista_constantes ',' constante",
"lista_constantes_error : lista_constantes constante",
"seleccion : IF '(' condicion ')' bloque else_opcional ENDIF",
"else_opcional : ELSE bloque",
"else_opcional :",
"seleccion_error : IF condicion ')' bloque ENDIF",
"seleccion_error : IF '(' condicion bloque ENDIF",
"iteracion : FOR '(' IDENTIFICADOR FROM constante TO constante ')' bloque",
"iteracion_error : FOR IDENTIFICADOR FROM constante TO constante ')' bloque",
"iteracion_error : FOR '(' IDENTIFICADOR FROM constante TO constante bloque",
"iteracion_error : FOR '(' IDENTIFICADOR FROM constante TO ')' bloque",
"impresion : PRINT '(' CADENA ')'",
"impresion : PRINT '(' expresion ')'",
"impresion : PRINT '(' ')'",
"retorno : RETURN '(' expresion ')'",
"retorno : RETURN '(' ')'",
"expresion : termino",
"expresion : expresion '+' termino",
"expresion : expresion '-' termino",
"expresion : expresion error termino",
"termino : factor",
"termino : termino '*' factor",
"termino : termino '/' factor",
"factor : llamada_funcion",
"factor : prefijado",
"factor : IDENTIFICADOR",
"factor : constante",
"factor : constante_con_signo",
"factor : TRUNC '(' expresion ')'",
"factor : TRUNC '(' error ')'",
"factor : TRUNC '(' expresion",
"factor : TRUNC expresion ')'",
"factor : lambda_expr",
"llamada_funcion : IDENTIFICADOR '(' lista_argumentos ')'",
"llamada_funcion : IDENTIFICADOR '(' lista_argumentos_error ')'",
"llamada_funcion : IDENTIFICADOR '(' ')'",
"lista_argumentos : argumento",
"lista_argumentos : lista_argumentos ',' argumento",
"lista_argumentos_error : lista_argumentos argumento",
"argumento : expresion FLECHA IDENTIFICADOR",
"argumento_error : expresion FLECHA",
"argumento_error : expresion",
"lambda_expr : '(' tipo IDENTIFICADOR ')' '{' lista_sentencias '}' '(' argumento ')'",
"lambda_expr : '(' tipo IDENTIFICADOR ')' '{' error '}' '(' argumento ')'",
"lambda_expr : '(' tipo IDENTIFICADOR ')' '{' lista_sentencias '}'",
"lambda_expr : '(' tipo IDENTIFICADOR ')' '{' lista_sentencias '}' '(' ')'",
"condicion : expresion operador expresion",
"condicion : expresion expresion",
"operador : '>'",
"operador : '<'",
"operador : IGUAL",
"operador : DISTINTO",
"operador : MAYOR_IGUAL",
"operador : MENOR_IGUAL",
"bloque : sentencia",
"bloque : '{' lista_sentencias '}'",
"bloque : '{' '}'",
"constante : ENTERO_I",
"constante : FLOAT_F",
"constante_con_signo : '-' ENTERO_I",
"constante_con_signo : '-' FLOAT_F",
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
#line 398 "Gramitica.y"

#line 553 "y.tab.c"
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
case 3:
#line 51 "Gramitica.y"
{
               System.err.println("Error sintáctico: falta el nombre del programa (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
           }
break;
case 4:
#line 55 "Gramitica.y"
{
            System.err.println("Error sintáctico: falta '{' de apertura del programa (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
        }
break;
case 5:
#line 59 "Gramitica.y"
{
            System.err.println("Error sintáctico: falta '}' de cierre del programa (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
        }
break;
case 6:
#line 63 "Gramitica.y"
{
                   System.err.println("Error sintáctico: falta el nombre del programa (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
               }
break;
case 12:
#line 81 "Gramitica.y"
{ System.err.println("Error sintáctico: falta ';' al final de la sentencia declarativa (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 13:
#line 83 "Gramitica.y"
{ System.err.println("Error sintáctico: falta ';' al final de la sentencia ejecutable (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 14:
#line 89 "Gramitica.y"
{
        System.out.println("asignacion declarativa" + yyvsp[-1].obj.getTipo());
    }
break;
case 20:
#line 107 "Gramitica.y"
{ System.err.println("Error: falta ',' entre variables"); }
break;
case 21:
#line 111 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Declaracion detectada");
        yyval = yyvsp[0];
    }
break;
case 22:
#line 116 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Declaracion Prefija detectada");
    }
break;
case 23:
#line 120 "Gramitica.y"
{
        System.out.println("asignacion con identificador");
    }
break;
case 26:
#line 133 "Gramitica.y"
{
        System.err.println("Error sintáctico: falta nombre de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
    }
break;
case 30:
#line 146 "Gramitica.y"
{ System.err.println("Error sintáctico: falta ',' entre parámetros"); }
break;
case 34:
#line 153 "Gramitica.y"
{
            System.err.println("Error sintáctico: falta nombre del parámetro formal (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
        }
break;
case 35:
#line 157 "Gramitica.y"
{
            System.err.println("Error sintáctico: falta nombre del parámetro formal (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
        }
break;
case 36:
#line 161 "Gramitica.y"
{
            System.err.println("Error sintáctico: falta nombre del parámetro formal (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
        }
break;
case 37:
#line 165 "Gramitica.y"
{
                System.err.println("Error sintáctico: falta tipo del parámetro formal (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
            }
break;
case 38:
#line 169 "Gramitica.y"
{
                    System.err.println("Error sintáctico: falta tipo del parámetro formal (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                }
break;
case 39:
#line 173 "Gramitica.y"
{
                        System.err.println("Error sintáctico: no se puede pasar una constante como copia resultado (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                    }
break;
case 40:
#line 177 "Gramitica.y"
{
                            System.err.println("Error sintáctico: el CR debe ir a la izquierda del tipo (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                        }
break;
case 48:
#line 195 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación detectada: ");
        yyval.obj.setValor(yyvsp[0].obj.getValor());
    }
break;
case 49:
#line 200 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación prefijada detectada: ");
    }
break;
case 50:
#line 204 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación múltiple detectada");
        yyval.obj.setValor(yyvsp[0].obj.getValor());
        System.out.println("A se asigno el valor "+ yyvsp[-2].obj.getValor());
    }
break;
case 55:
#line 219 "Gramitica.y"
{ System.err.println("Error sintáctico: falta ',' entre constantes"); }
break;
case 59:
#line 232 "Gramitica.y"
{ System.err.println("Error sintáctico: falta paréntesis de apertura '(' en IF"); }
break;
case 60:
#line 234 "Gramitica.y"
{ System.err.println("Error sintáctico: falta paréntesis de cierre ')' en IF"); }
break;
case 62:
#line 242 "Gramitica.y"
{ System.err.println("Error: falta '(' en FOR"); }
break;
case 63:
#line 244 "Gramitica.y"
{ System.err.println("Error: falta ')' en FOR"); }
break;
case 64:
#line 246 "Gramitica.y"
{ System.err.println("Error: falta constante final en FOR"); }
break;
case 65:
#line 251 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de cadena detectada");
    }
break;
case 66:
#line 255 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de expresión detectada");
    }
break;
case 67:
#line 259 "Gramitica.y"
{
            System.err.println("Error sintáctico: falta argumento en la sentencia print (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
        }
break;
case 68:
#line 267 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia RETURN detectada");
    }
break;
case 69:
#line 271 "Gramitica.y"
{
            System.err.println("Error sintáctico: falta especificar retorno (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
        }
break;
case 73:
#line 282 "Gramitica.y"
{ System.err.println("Error sintáctico: falta operador entre expresiones"); }
break;
case 74:
#line 287 "Gramitica.y"
{
        yyval.obj.setValor(yyvsp[0].obj.getValor());
    }
break;
case 80:
#line 299 "Gramitica.y"
{ yyval.obj.setValor(yyvsp[0].obj.getValor()); }
break;
case 83:
#line 303 "Gramitica.y"
{ System.err.println("Error sintáctico: expresión inválida dentro de trunc"); }
break;
case 84:
#line 305 "Gramitica.y"
{ System.err.println("Error sintáctico: falta ')' en trunc"); }
break;
case 85:
#line 307 "Gramitica.y"
{ System.err.println("Error sintáctico: falta '(' en trunc"); }
break;
case 89:
#line 315 "Gramitica.y"
{
            System.err.println("Error sintáctico: falta argumentos en llamada a la funcion (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
        }
break;
case 92:
#line 327 "Gramitica.y"
{
        System.err.println("Error sintáctico: falta , en argumentos (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
    }
break;
case 94:
#line 337 "Gramitica.y"
{
                                System.err.println("Error sintáctico: falta especificar parametro formal en la llamada (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                            }
break;
case 95:
#line 341 "Gramitica.y"
{
                                    System.err.println("Error sintáctico: falta especificar parametro formal en la llamada (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                }
break;
case 97:
#line 351 "Gramitica.y"
{ System.err.println("Error sintáctico: cuerpo inválido en lambda"); }
break;
case 98:
#line 353 "Gramitica.y"
{ System.err.println("Error sintáctico: falta llamada a la lambda (argumento)"); }
break;
case 99:
#line 355 "Gramitica.y"
{ System.err.println("Error sintáctico: falta argumento en la invocación de lambda"); }
break;
case 101:
#line 363 "Gramitica.y"
{
                    System.err.println("Error sintáctico: falta operador en la condicion(línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                }
break;
case 110:
#line 382 "Gramitica.y"
{
            System.err.println("Error sintáctico: falta el contenido del bloque (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
        }
break;
#line 955 "y.tab.c"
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
