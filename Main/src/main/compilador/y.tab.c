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
    3,    3,    4,    4,    6,    7,    7,    9,    9,    9,
   10,    8,   12,   12,   13,   13,   13,    5,    5,    5,
    5,    5,   14,   14,   14,   19,   19,   15,   15,   16,
   17,   17,   18,   11,   11,   11,   23,   23,   23,   24,
   24,   24,   24,   24,   24,   24,   25,   27,   27,   28,
   26,   21,   29,   29,   29,   29,   29,   29,   22,   22,
   20,   20,
};
short yylen[] = {                                         2,
    4,    3,    1,    3,    3,    3,    2,    2,    1,    2,
    2,    1,    2,    1,    1,    1,    3,    1,    1,    3,
    3,    8,    1,    3,    2,    3,    2,    1,    1,    1,
    1,    1,    3,    3,    3,    1,    3,    8,    6,    9,
    4,    4,    4,    1,    3,    3,    1,    3,    3,    1,
    1,    2,    1,    1,    4,    1,    4,    1,    3,    3,
   10,    3,    1,    1,    1,    1,    1,    1,    1,    3,
    1,    1,
};
short yydefred[] = {                                      0,
    0,    0,    0,    3,   12,    0,    0,    0,    0,    0,
   15,    0,    0,    9,    0,    0,    0,    0,   14,   16,
    0,   28,   29,   30,   31,   32,    0,    0,    0,    0,
    0,    0,    0,    2,    0,    5,    8,   10,   11,    0,
    0,   19,    0,    0,    0,    4,    0,   71,   72,    0,
    0,    0,   54,    0,   51,    0,   47,   53,   56,   21,
    0,    0,    0,    0,    0,    0,    1,    0,    0,    0,
   17,    0,   36,    0,    0,    0,   52,    0,    0,    0,
    0,    0,    0,   65,   66,   67,   68,   63,   64,    0,
    0,   41,   42,   43,    0,    0,    0,    0,    0,   23,
    0,    0,    0,   58,    0,    0,    0,    0,   48,   49,
    0,    0,    0,   69,    0,   27,    0,   25,    0,    0,
   37,    0,    0,   57,   55,    0,    0,    0,    0,   39,
   26,   24,    0,   60,   59,    0,    0,   70,    0,    0,
    0,    0,   38,   22,    0,   40,    0,    0,   61,
};
short yydgoto[] = {                                       3,
   13,    4,   14,   15,   16,   17,   18,   19,   20,   21,
  102,   99,  100,   22,   23,   24,   25,   26,   72,   55,
   63,  115,   56,   57,   58,   59,  103,  104,   90,
};
short yysindex[] = {                                    -79,
 -112, -197,    0,    0,    0,    1,   14,   28,   32,   36,
    0,  -82,  -70,    0,  -14,   66, -115,    5,    0,    0,
 -123,    0,    0,    0,    0,    0,  -64,   -3, -105,  -99,
   -3,   -7,   -3,    0,  -56,    0,    0,    0,    0,  -24,
  118,    0,  -93, -155,   -3,    0,   65,    0,    0,  125,
 -155, -119,    0,   90,    0,   77,    0,    0,    0,    0,
  -94,   -4,  128,  134,   89,   95,    0,   -3, -192,    2,
    0,  132,    0,   90,   -3,   -3,    0,  -76,   -3,   -3,
   -3,   -3, -155,    0,    0,    0,    0,    0,    0,   -3,
  -96,    0,    0,    0,   90,  -75, -119,  -74,  115,    0,
 -155,  -28,  117,    0,  109,  138,   77,   77,    0,    0,
  -71,   90, -197,    0, -172,    0,  -73,    0, -192,   70,
    0,  -61,   -3,    0,    0,   74, -155,   17,  -96,    0,
    0,    0, -197,    0,    0, -197,  158,    0,  -65,   24,
   30,  -96,    0,    0,  166,    0,   -3,  168,    0,
};
short yyrindex[] = {                                      0,
    0,    0,    0,    0,    0,   21,    0,    0,    0,    0,
    0,    0,  207,    0,    0,    0,    0,    0,    0,    0,
   37,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,  211,    0,    0,    0,    0,   18,
  153,    0,    0,    0,    0,    0,  -41,    0,    0,    0,
    0,    0,    0,   45,    0,  -36,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,   53,
    0,  159,    0,  163,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,   57,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,  -31,   -9,    0,    0,
    0,  182,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,
};
short yygindex[] = {                                      0,
   72,    0,  247,    0,    0,  -12,  208,    0,  183,   47,
   63,    0,  126,    0,    0,    0,    0,    0,    0,   16,
    0,  -29,   41,   64,    0,    0,    0,  -77,    0,
};
#define YYTABLESIZE 389
short yytable[] = {                                      50,
   50,   50,   50,   50,   44,   50,   44,   44,   44,   45,
   12,   45,   45,   45,   79,   69,   80,   50,   50,   50,
   50,   29,   44,   44,   44,   44,  113,   45,   45,   45,
   45,   46,   52,   46,   46,   46,   52,   51,   79,   78,
   80,   51,   34,    2,   38,  135,   29,   29,   43,   46,
   46,   46,   46,   30,   36,   89,   98,   88,    6,   73,
   46,   18,    7,   42,   18,   44,   77,   31,   67,  148,
   96,   32,   97,   27,   53,   33,   18,   53,   53,   53,
   19,   18,    8,   35,  117,    9,   10,   11,   20,   42,
   54,   53,   11,   62,   65,   66,   18,   19,  111,  139,
   20,   48,   49,   33,   75,   20,   98,   74,  129,  130,
   29,   18,  146,   18,   53,   20,  121,   20,   81,  107,
  108,   53,   53,   82,   39,   53,   53,   53,   53,   93,
   95,   79,   79,   80,   80,   94,   53,   79,  105,   80,
   40,  138,  137,    6,  109,  110,   45,    7,  144,  125,
   60,   79,  112,   80,  145,  120,   61,  124,  119,    6,
  123,   43,   70,    7,   76,   11,   83,    8,   91,   53,
    9,   10,   11,    6,   92,  101,    1,    7,  126,  106,
  116,  118,  131,    8,  128,    6,    9,   10,   11,    7,
  127,    6,  133,   53,  134,    7,  136,    8,  142,    6,
    9,   10,   11,    7,  140,  147,    7,  141,  149,    8,
    6,   13,    9,   10,   11,    8,  143,   35,    9,   10,
   11,   34,   62,    8,   41,   71,    9,   10,   11,   50,
   50,   50,   50,   50,   44,   44,   44,   44,   44,   45,
   45,   45,   45,   45,  132,   68,  122,    0,   47,   48,
   49,   64,   47,   48,   49,    0,   50,    0,    0,   37,
   50,   46,   46,   46,   46,   46,   84,   85,   86,   87,
   28,   68,    6,   37,    0,    0,    7,    0,    0,    6,
    0,   37,    0,    7,    0,    6,    0,    0,    0,    7,
    0,    0,    0,    0,    0,    0,    8,    0,    0,    9,
   10,   11,    0,    8,    0,    0,    9,   10,   11,    8,
    0,    0,    9,   10,   11,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,  114,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,   37,  114,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,   37,   37,  114,
};
short yycheck[] = {                                      41,
   42,   43,   44,   45,   41,   47,   43,   44,   45,   41,
  123,   43,   44,   45,   43,   40,   45,   59,   60,   61,
   62,   46,   59,   60,   61,   62,  123,   59,   60,   61,
   62,   41,   40,   43,   44,   45,   40,   45,   43,   52,
   45,   45,  125,  123,   59,  123,   46,   46,   44,   59,
   60,   61,   62,   40,  125,   60,   69,   62,  256,   44,
  125,   44,  260,   17,   44,   61,   51,   40,  125,  147,
  263,   40,  265,    2,   28,   40,   59,   31,   32,   33,
   44,   61,  280,   12,   97,  283,  284,  285,   44,   43,
   28,   45,  285,   31,   32,   33,   44,   61,   83,  129,
   44,  257,  258,   59,   40,   61,  119,   45,  281,  282,
   46,   59,  142,   61,   68,   59,  101,   61,   42,   79,
   80,   75,   76,   47,   59,   79,   80,   81,   82,   41,
   68,   43,   43,   45,   45,   41,   90,   43,   76,   45,
  256,  125,  127,  256,   81,   82,  270,  260,  125,   41,
  256,   43,   90,   45,  125,   41,  256,   41,   44,  256,
   44,   44,  256,  260,   40,  285,  261,  280,   41,  123,
  283,  284,  285,  256,   41,   44,  256,  260,   41,  256,
  256,  256,  256,  280,  113,  256,  283,  284,  285,  260,
  262,  256,  123,  147,  256,  260,  123,  280,   41,  256,
  283,  284,  285,  260,  133,   40,    0,  136,   41,  280,
    0,   59,  283,  284,  285,  280,  282,   59,  283,  284,
  285,   59,   41,  280,   17,   43,  283,  284,  285,  271,
  272,  273,  274,  275,  271,  272,  273,  274,  275,  271,
  272,  273,  274,  275,  119,  270,  275,   -1,  256,  257,
  258,  259,  256,  257,  258,   -1,  264,   -1,   -1,   13,
  264,  271,  272,  273,  274,  275,  271,  272,  273,  274,
  270,  270,  256,   27,   -1,   -1,  260,   -1,   -1,  256,
   -1,   35,   -1,  260,   -1,  256,   -1,   -1,   -1,  260,
   -1,   -1,   -1,   -1,   -1,   -1,  280,   -1,   -1,  283,
  284,  285,   -1,  280,   -1,   -1,  283,  284,  285,  280,
   -1,   -1,  283,  284,  285,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   91,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,  128,  129,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,  140,  141,  142,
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
"sentencia : declarativa ';'",
"sentencia : ejecutable ';'",
"sentencia : error",
"declarativa : tipo lista_variables",
"declarativa : funcion",
"tipo : INT",
"lista_variables : var",
"lista_variables : lista_variables ',' var",
"var : IDENTIFICADOR",
"var : prefijado",
"var : IDENTIFICADOR ASIGN_DOBLE expresion",
"prefijado : IDENTIFICADOR '.' IDENTIFICADOR",
"funcion : tipo IDENTIFICADOR '(' lista_parametros ')' '{' lista_sentencias '}'",
"lista_parametros : parametro",
"lista_parametros : lista_parametros ',' parametro",
"parametro : tipo IDENTIFICADOR",
"parametro : CR tipo IDENTIFICADOR",
"parametro : LAMBDA IDENTIFICADOR",
"ejecutable : asignacion",
"ejecutable : seleccion",
"ejecutable : iteracion",
"ejecutable : impresion",
"ejecutable : retorno",
"asignacion : IDENTIFICADOR ASIGN_DOBLE expresion",
"asignacion : prefijado ASIGN_DOBLE expresion",
"asignacion : lista_variables '=' lista_constantes",
"lista_constantes : constante",
"lista_constantes : lista_constantes ',' constante",
"seleccion : IF '(' condicion ')' bloque ELSE bloque ENDIF",
"seleccion : IF '(' condicion ')' bloque ENDIF",
"iteracion : FOR '(' IDENTIFICADOR FROM constante TO constante ')' bloque",
"impresion : PRINT '(' CADENA ')'",
"impresion : PRINT '(' expresion ')'",
"retorno : RETURN '(' expresion ')'",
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
#line 283 "Gramitica.y"

#line 332 "y.tab.c"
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
case 12:
#line 71 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ; (linea "+ AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 13:
#line 77 "Gramitica.y"
{
        System.out.println("asignacion declarativa" + yyvsp[-1].obj.getTipo());
    }
break;
case 18:
#line 94 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Declaracion detectada");
        yyval = yyvsp[0];
    }
break;
case 19:
#line 99 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Declaracion Prefija detectada");
    }
break;
case 20:
#line 103 "Gramitica.y"
{
        System.out.println("asignacion con identificador");
    }
break;
case 33:
#line 140 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación detectada: ");
        yyval.obj.setValor(yyvsp[0].obj.getValor());
    }
break;
case 34:
#line 145 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación prefijada detectada: ");
    }
break;
case 35:
#line 149 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación múltiple detectada");
        yyval.obj.setValor(yyvsp[0].obj.getValor());
        System.out.println("A se asigno el valor "+ yyvsp[-2].obj.getValor());
    }
break;
case 38:
#line 163 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF-ELSE detectada");
    }
break;
case 39:
#line 167 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF detectada");
    }
break;
case 40:
#line 174 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia FOR detectada");
    }
break;
case 41:
#line 181 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de cadena detectada");
    }
break;
case 42:
#line 185 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de expresión detectada");
    }
break;
case 43:
#line 192 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia RETURN detectada");
    }
break;
case 44:
#line 200 "Gramitica.y"
{
        yyval.obj.setValor(yyvsp[0].obj.getValor());
    }
break;
case 45:
#line 204 "Gramitica.y"
{
        yyval = new ParseVal(new EntradaTablaSimbolos("Entero",null,"constante",0));
        yyval.obj.setValor((int)yyvsp[-2].obj.getValor()+(int)yyvsp[0].obj.getValor());
        System.out.println("Se sumaron los valores "+yyvsp[-2].obj.getValor()+" y "+yyvsp[0].obj.getValor());
    }
break;
case 46:
#line 210 "Gramitica.y"
{
        yyval.obj.setValor((int)yyvsp[-2].obj.getValor()-(int)yyvsp[0].obj.getValor());
        System.out.println("Se restaron los valores "+yyvsp[-2].obj.getValor()+ " y "+yyvsp[0].obj.getValor());
    }
break;
case 47:
#line 218 "Gramitica.y"
{
        yyval.obj.setValor(yyvsp[0].obj.getValor());
    }
break;
case 51:
#line 228 "Gramitica.y"
{
        yyval.obj.setValor(yyvsp[0].obj.getValor());
    }
break;
#line 607 "y.tab.c"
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
