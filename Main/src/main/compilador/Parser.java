package main.compilador;//### This file created by BYACC 1.8(/Java extension  1.15)
//### Java capabilities added 7 Jan 97, Bob Jamison
//### Updated : 27 Nov 97  -- Bob Jamison, Joe Nieten
//###           01 Jan 98  -- Bob Jamison -- fixed generic semantic constructor
//###           01 Jun 99  -- Bob Jamison -- added Runnable support
//###           06 Aug 00  -- Bob Jamison -- made state variables class-global
//###           03 Jan 01  -- Bob Jamison -- improved flags, tracing
//###           16 May 01  -- Bob Jamison -- added custom stack sizing
//###           04 Mar 02  -- Yuval Oren  -- improved java performance, added options
//###           14 Mar 02  -- Tomas Hurka -- -d support, static initializer workaround
//### Please send bug reports to tom@hukatronic.cz
//### static char yysccsid[] = "@(#)yaccpar	1.8 (Berkeley) 01/20/90";






//#line 2 "Gramitica.y"
	import main.compilador.AnalizadorLexico;
    import main.utilidades.EntradaTablaSimbolos;

    import java.io.*;
//#line 20 "Parser.java"




public class Parser
{

boolean yydebug;        //do I want debug output?
int yynerrs;            //number of errors so far
int yyerrflag;          //was there an error?
int yychar;             //the current working character

//########## MESSAGES ##########
//###############################################################
// method: debug
//###############################################################
void debug(String msg)
{
  if (yydebug)
    System.out.println(msg);
}

//########## STATE STACK ##########
final static int YYSTACKSIZE = 500;  //maximum stack size
int statestk[] = new int[YYSTACKSIZE]; //state stack
int stateptr;
int stateptrmax;                     //highest index of stackptr
int statemax;                        //state when highest index reached
//###############################################################
// methods: state stack push,pop,drop,peek
//###############################################################
final void state_push(int state)
{
  try {
		stateptr++;
		statestk[stateptr]=state;
	 }
	 catch (ArrayIndexOutOfBoundsException e) {
     int oldsize = statestk.length;
     int newsize = oldsize * 2;
     int[] newstack = new int[newsize];
     System.arraycopy(statestk,0,newstack,0,oldsize);
     statestk = newstack;
     statestk[stateptr]=state;
  }
}
final int state_pop()
{
  return statestk[stateptr--];
}
final void state_drop(int cnt)
{
  stateptr -= cnt; 
}
final int state_peek(int relative)
{
  return statestk[stateptr-relative];
}
//###############################################################
// method: init_stacks : allocate and prepare stacks
//###############################################################
final boolean init_stacks()
{
  stateptr = -1;
  val_init();
  return true;
}
//###############################################################
// method: dump_stacks : show n levels of the stacks
//###############################################################
void dump_stacks(int count)
{
int i;
  System.out.println("=index==state====value=     s:"+stateptr+"  v:"+valptr);
  for (i=0;i<count;i++)
    System.out.println(" "+i+"    "+statestk[i]+"      "+valstk[i]);
  System.out.println("======================");
}


//########## SEMANTIC VALUES ##########
//public class ParserVal is defined in ParserVal.java


String   yytext;//user variable to return contextual strings
ParserVal yyval; //used to return semantic vals from action routines
public static ParserVal yylval;//the 'lval' (result) I got from yylex()
ParserVal valstk[];
int valptr;
//###############################################################
// methods: value stack push,pop,drop,peek.
//###############################################################
void val_init()
{
  valstk=new ParserVal[YYSTACKSIZE];
  yyval=new ParserVal();
  yylval=new ParserVal();
  valptr=-1;
}
void val_push(ParserVal val)
{
  if (valptr>=YYSTACKSIZE)
    return;
  valstk[++valptr]=val;
}
ParserVal val_pop()
{
  if (valptr<0)
    return new ParserVal();
  return valstk[valptr--];
}
void val_drop(int cnt)
{
int ptr;
  ptr=valptr-cnt;
  if (ptr<0)
    return;
  valptr = ptr;
}
ParserVal val_peek(int relative)
{
int ptr;
  ptr=valptr-relative;
  if (ptr<0)
    return new ParserVal();
  return valstk[ptr];
}
final ParserVal dup_yyval(ParserVal val)
{
  ParserVal dup = new ParserVal();
  dup.ival = val.ival;
  dup.dval = val.dval;
  dup.sval = val.sval;
  dup.obj = val.obj;
  return dup;
}
//#### end semantic value section ####
public final static short IDENTIFICADOR=256;
public final static short ENTERO_I=257;
public final static short FLOAT_F=258;
public final static short CADENA=259;
public final static short FOR=260;
public final static short FROM=261;
public final static short TO=262;
public final static short LAMBDA=263;
public final static short TRUNC=264;
public final static short CR=265;
public final static short ASIGN_DOBLE=270;
public final static short IGUAL=271;
public final static short DISTINTO=272;
public final static short MAYOR_IGUAL=273;
public final static short MENOR_IGUAL=274;
public final static short FLECHA=275;
public final static short IF=280;
public final static short ELSE=281;
public final static short ENDIF=282;
public final static short PRINT=283;
public final static short RETURN=284;
public final static short INT=285;
public final static short FLOAT=286;
public final static short VAR=287;
public final static short MAS=266;
public final static short MENOS=267;
public final static short POR=268;
public final static short DIV=269;
public final static short ASIGN=61;
public final static short MAYOR=276;
public final static short MENOR=277;
public final static short UMINUS=278;
public final static short YYERRCODE=256;
final static short yylhs[] = {                           -1,
    0,    0,    1,    1,    2,    2,    3,    3,    5,    6,
    6,    8,    8,    8,    9,    7,   11,   11,   12,   12,
   12,    4,    4,    4,    4,    4,   13,   13,   13,   18,
   18,   14,   14,   15,   16,   16,   17,   10,   10,   10,
   22,   22,   22,   23,   23,   23,   23,   23,   23,   23,
   24,   26,   26,   27,   25,   20,   28,   28,   28,   28,
   28,   28,   21,   21,   19,   19,
};
final static short yylen[] = {                            2,
    4,    3,    2,    1,    2,    2,    2,    1,    1,    1,
    3,    1,    1,    3,    3,    8,    1,    3,    2,    3,
    2,    1,    1,    1,    1,    1,    3,    3,    3,    1,
    3,    8,    6,    9,    4,    4,    4,    1,    3,    3,
    1,    3,    3,    1,    1,    2,    1,    1,    4,    1,
    4,    1,    3,    3,   10,    3,    1,    1,    1,    1,
    1,    1,    1,    3,    1,    1,
};
final static short yydefred[] = {                         0,
    0,    0,    0,    0,    0,    0,    0,    0,    9,    2,
    0,    4,    0,    0,    0,    0,    8,   10,    0,   22,
   23,   24,   25,   26,    0,    0,    0,    0,    0,    0,
    1,    3,    5,    6,    0,    0,   13,    0,    0,    0,
    0,   65,   66,    0,    0,    0,   48,    0,   45,    0,
   41,   47,   50,   15,    0,    0,    0,    0,    0,    0,
    0,    0,    0,   11,    0,   30,    0,    0,    0,   46,
    0,    0,    0,    0,    0,    0,   59,   60,   61,   62,
   57,   58,    0,    0,   35,   36,   37,    0,    0,    0,
    0,    0,   17,    0,    0,    0,   52,    0,    0,    0,
    0,   42,   43,    0,    0,    0,   63,    0,   21,    0,
   19,    0,    0,   31,    0,    0,   51,   49,    0,    0,
    0,    0,   33,   20,   18,    0,   54,   53,    0,    0,
   64,    0,    0,    0,    0,   32,   16,    0,   34,    0,
    0,   55,
};
final static short yydgoto[] = {                          2,
   11,   12,   13,   14,   15,   16,   17,   18,   47,   95,
   92,   93,   20,   21,   22,   23,   24,   65,   49,   57,
  108,   50,   51,   52,   53,   96,   97,   83,
};
final static short yysindex[] = {                      -216,
  -77,    0,  -98,    1,   54,   64,   83,   89,    0,    0,
  -82,    0,   79,   80, -182,   44,    0,    0, -130,    0,
    0,    0,    0,    0,   -3, -115, -114,   -3,   -7,   -3,
    0,    0,    0,    0,  -24,   99,    0, -111, -158,   -3,
   29,    0,    0,  106, -158, -138,    0,   65,    0,   34,
    0,    0,    0,    0, -110,   -4,  108,  109,   73,   76,
   -3, -192,    2,    0,  110,    0,   65,   -3,   -3,    0,
 -104,   -3,   -3,   -3,   -3, -158,    0,    0,    0,    0,
    0,    0,   -3, -112,    0,    0,    0,   65, -103, -138,
 -101,   84,    0, -158,  -28,   86,    0,   81,  115,   34,
   34,    0,    0, -105,   65, -201,    0, -150,    0,  -97,
    0, -192,   38,    0,  -96,   -3,    0,    0,   40, -158,
  -76, -112,    0,    0,    0, -201,    0,    0, -201,  123,
    0, -117,  -68,  -61, -112,    0,    0,  126,    0,   -3,
  128,    0,
};
final static short yyrindex[] = {                         0,
    0,    0,    0,   46,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,   52,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,   53,  111,    0,    0,    0,    0,
  -41,    0,    0,    0,    0,    0,    0,   19,    0,  -36,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,   26,    0,  116,    0,  117,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,   42,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,  -31,
   -9,    0,    0,    0,  136,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,
};
final static short yygindex[] = {                         0,
  -34,  189,    0,    0,   -1,  152,    0,  141,  210,   37,
    0,   69,    0,    0,    0,    0,    0,    0,   15,    0,
  -20,   61,   62,    0,    0,    0,  -72,    0,
};
final static int YYTABLESIZE=345;
static short yytable[];
static { yytable();}
static void yytable(){
yytable = new short[]{                         44,
   44,   44,   44,   44,   38,   44,   38,   38,   38,   39,
  106,   39,   39,   39,   72,   62,   73,   44,   44,   44,
   44,   26,   38,   38,   38,   38,   10,   39,   39,   39,
   39,   40,   46,   40,   40,   40,   46,   45,   72,    1,
   73,   45,   31,  128,   71,    3,   26,   26,  131,   40,
   40,   40,   40,   66,    4,   82,  137,   81,    5,   70,
   91,   48,   14,  138,   56,   59,   60,  141,   68,   12,
   89,  121,   90,   35,   26,   74,   67,   27,    6,   14,
   75,    7,    8,    9,   12,   14,   12,   38,  110,   12,
  104,  133,    9,   27,  134,   13,   12,   88,   42,   43,
   14,  132,   14,   28,   39,   98,   12,   72,  114,   73,
   91,   12,   13,   86,  139,   72,   87,   73,   72,  105,
   73,  118,   29,   72,  113,   73,  117,  112,   30,  116,
  122,  123,  100,  101,  130,  102,  103,   33,   34,   40,
   54,   55,   38,    4,   63,   69,    9,    5,   84,   85,
   76,   99,  109,   94,  111,  119,  120,    4,  124,  127,
  126,    5,  129,  135,  136,  140,   36,    6,  142,    7,
    7,    8,    9,    4,   29,   28,   56,    5,   64,    4,
  125,    6,    0,    5,    7,    8,    9,    4,    0,    0,
    0,    5,    0,    0,    4,    0,    0,    6,    5,   32,
    7,    8,    9,    6,    0,    0,    7,    8,    9,    0,
    0,    6,   19,    0,    7,    8,    9,    0,    6,    0,
   19,    7,    8,    9,   37,    0,    0,    0,    0,   44,
   44,   44,   44,   44,   38,   38,   38,   38,   38,   39,
   39,   39,   39,   39,    0,   61,  115,   37,   41,   42,
   43,   58,   41,   42,   43,    0,   44,    0,    0,    0,
   44,   40,   40,   40,   40,   40,   77,   78,   79,   80,
   25,   61,  107,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,   19,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,   32,
  107,    0,    0,    0,    0,   19,    0,    0,    0,    0,
    0,   32,   32,  107,    0,    0,    0,    0,    0,    0,
   19,   19,    0,    0,    0,   19,    0,    0,   19,    0,
    0,    0,   19,   19,   19,
};
}
static short yycheck[];
static { yycheck(); }
static void yycheck() {
yycheck = new short[] {                         41,
   42,   43,   44,   45,   41,   47,   43,   44,   45,   41,
  123,   43,   44,   45,   43,   40,   45,   59,   60,   61,
   62,   46,   59,   60,   61,   62,  125,   59,   60,   61,
   62,   41,   40,   43,   44,   45,   40,   45,   43,  256,
   45,   45,  125,  116,   46,  123,   46,   46,  125,   59,
   60,   61,   62,   39,  256,   60,  125,   62,  260,   45,
   62,   25,   44,  125,   28,   29,   30,  140,   40,   44,
  263,  106,  265,  256,   46,   42,   40,   59,  280,   61,
   47,  283,  284,  285,   59,   44,   61,   44,   90,   44,
   76,  126,  285,   40,  129,   44,   44,   61,  257,  258,
   59,  122,   61,   40,   61,   69,   61,   43,   94,   45,
  112,   59,   61,   41,  135,   43,   41,   45,   43,   83,
   45,   41,   40,   43,   41,   45,   41,   44,   40,   44,
  281,  282,   72,   73,  120,   74,   75,   59,   59,  270,
  256,  256,   44,  256,  256,   40,  285,  260,   41,   41,
  261,  256,  256,   44,  256,   41,  262,  256,  256,  256,
  123,  260,  123,   41,  282,   40,   15,  280,   41,   59,
  283,  284,  285,  256,   59,   59,   41,  260,   38,  256,
  112,  280,   -1,  260,  283,  284,  285,  256,   -1,   -1,
   -1,  260,   -1,   -1,  256,   -1,   -1,  280,  260,   11,
  283,  284,  285,  280,   -1,   -1,  283,  284,  285,   -1,
   -1,  280,    3,   -1,  283,  284,  285,   -1,  280,   -1,
   11,  283,  284,  285,   15,   -1,   -1,   -1,   -1,  271,
  272,  273,  274,  275,  271,  272,  273,  274,  275,  271,
  272,  273,  274,  275,   -1,  270,  275,   38,  256,  257,
  258,  259,  256,  257,  258,   -1,  264,   -1,   -1,   -1,
  264,  271,  272,  273,  274,  275,  271,  272,  273,  274,
  270,  270,   84,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   84,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,  121,
  122,   -1,   -1,   -1,   -1,  106,   -1,   -1,   -1,   -1,
   -1,  133,  134,  135,   -1,   -1,   -1,   -1,   -1,   -1,
  121,  122,   -1,   -1,   -1,  126,   -1,   -1,  129,   -1,
   -1,   -1,  133,  134,  135,
};
}
final static short YYFINAL=2;
final static short YYMAXTOKEN=287;
final static String yyname[] = {
"end-of-file",null,null,null,null,null,null,null,null,null,null,null,null,null,
null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,
null,null,null,null,null,null,null,null,null,null,"'('","')'","'*'","'+'","','",
"'-'","'.'","'/'",null,null,null,null,null,null,null,null,null,null,null,"';'",
"'<'","ASIGN","'>'",null,null,null,null,null,null,null,null,null,null,null,null,
null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,
null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,
null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,
"'{'",null,"'}'",null,null,null,null,null,null,null,null,null,null,null,null,
null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,
null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,
null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,
null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,
null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,
null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,
null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,
null,null,null,null,null,null,"IDENTIFICADOR","ENTERO_I","FLOAT_F","CADENA",
"FOR","FROM","TO","LAMBDA","TRUNC","CR","MAS","MENOS","POR","DIV","ASIGN_DOBLE",
"IGUAL","DISTINTO","MAYOR_IGUAL","MENOR_IGUAL","FLECHA","MAYOR","MENOR",
"UMINUS",null,"IF","ELSE","ENDIF","PRINT","RETURN","INT","FLOAT","VAR",
};
final static String yyrule[] = {
"$accept : programa",
"programa : IDENTIFICADOR '{' lista_sentencias '}'",
"programa : IDENTIFICADOR '{' '}'",
"lista_sentencias : lista_sentencias sentencia",
"lista_sentencias : sentencia",
"sentencia : declarativa ';'",
"sentencia : ejecutable ';'",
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

//#line 270 "Gramitica.y"

//#line 380 "Parser.java"
//###############################################################
// method: yylexdebug : check lexer state
//###############################################################
void yylexdebug(int state,int ch)
{
String s=null;
  if (ch < 0) ch=0;
  if (ch <= YYMAXTOKEN) //check index bounds
     s = yyname[ch];    //now get it
  if (s==null)
    s = "illegal-symbol";
  debug("state "+state+", reading "+ch+" ("+s+")");
}





//The following are now global, to aid in error reporting
int yyn;       //next next thing to do
int yym;       //
int yystate;   //current parsing state from state table
String yys;    //current token string


//###############################################################
// method: yyparse : parse input and execute indicated items
//###############################################################
int yyparse()
{
boolean doaction;
  init_stacks();
  yynerrs = 0;
  yyerrflag = 0;
  yychar = -1;          //impossible char forces a read
  yystate=0;            //initial state
  state_push(yystate);  //save it
  val_push(yylval);     //save empty value
  while (true) //until parsing is done, either correctly, or w/error
    {
    doaction=true;
    if (yydebug) debug("loop"); 
    //#### NEXT ACTION (from reduction table)
    for (yyn=yydefred[yystate];yyn==0;yyn=yydefred[yystate])
      {
      if (yydebug) debug("yyn:"+yyn+"  state:"+yystate+"  yychar:"+yychar);
      if (yychar < 0)      //we want a char?
        {
        yychar = a_lexico.yylex();  //get next token
        if (yydebug) debug(" next yychar:"+yychar);
        //#### ERROR CHECK ####
        if (yychar < 0)    //it it didn't work/error
          {
          yychar = 0;      //change it to default string (no -1!)
          if (yydebug)
            yylexdebug(yystate,yychar);
          }
        }//yychar<0
      yyn = yysindex[yystate];  //get amount to shift by (shift index)
      if ((yyn != 0) && (yyn += yychar) >= 0 &&
          yyn <= YYTABLESIZE && yycheck[yyn] == yychar)
        {
        if (yydebug)
          debug("state "+yystate+", shifting to state "+yytable[yyn]);
        //#### NEXT STATE ####
        yystate = yytable[yyn];//we are in a new state
        state_push(yystate);   //save it
        val_push(yylval);      //push our lval as the input for next rule
        yychar = -1;           //since we have 'eaten' a token, say we need another
        if (yyerrflag > 0)     //have we recovered an error?
           --yyerrflag;        //give ourselves credit
        doaction=false;        //but don't process yet
        break;   //quit the yyn=0 loop
        }

    yyn = yyrindex[yystate];  //reduce
    if ((yyn !=0 ) && (yyn += yychar) >= 0 &&
            yyn <= YYTABLESIZE && yycheck[yyn] == yychar)
      {   //we reduced!
      if (yydebug) debug("reduce");
      yyn = yytable[yyn];
      doaction=true; //get ready to execute
      break;         //drop down to actions
      }
    else //ERROR RECOVERY
      {
      if (yyerrflag==0)
        {
        a_lexico.yyerror("syntax error");
        yynerrs++;
        }
      if (yyerrflag < 3) //low error count?
        {
        yyerrflag = 3;
        while (true)   //do until break
          {
          if (stateptr<0)   //check for under & overflow here
            {
            a_lexico.yyerror("stack underflow. aborting...");  //note lower case 's'
            return 1;
            }
          yyn = yysindex[state_peek(0)];
          if ((yyn != 0) && (yyn += YYERRCODE) >= 0 &&
                    yyn <= YYTABLESIZE && yycheck[yyn] == YYERRCODE)
            {
            if (yydebug)
              debug("state "+state_peek(0)+", error recovery shifting to state "+yytable[yyn]+" ");
            yystate = yytable[yyn];
            state_push(yystate);
            val_push(yylval);
            doaction=false;
            break;
            }
          else
            {
            if (yydebug)
              debug("error recovery discarding state "+state_peek(0)+" ");
            if (stateptr<0)   //check for under & overflow here
              {
              a_lexico.yyerror("Stack underflow. aborting...");  //capital 'S'
              return 1;
              }
            state_pop();
            val_pop();
            }
          }
        }
      else            //discard this token
        {
        if (yychar == 0)
          return 1; //yyabort
        if (yydebug)
          {
          yys = null;
          if (yychar <= YYMAXTOKEN) yys = yyname[yychar];
          if (yys == null) yys = "illegal-symbol";
          debug("state "+yystate+", error recovery discards token "+yychar+" ("+yys+")");
          }
        yychar = -1;  //read another
        }
      }//end error recovery
    }//yyn=0 loop
    if (!doaction)   //any reason not to proceed?
      continue;      //skip action
    yym = yylen[yyn];          //get count of terminals on rhs
    if (yydebug)
      debug("state "+yystate+", reducing "+yym+" by rule "+yyn+" ("+yyrule[yyn]+")");
    if (yym>0)                 //if count of rhs not 'nil'
      yyval = val_peek(yym-1); //get current semantic value
    yyval = dup_yyval(yyval); //duplicate yyval if ParserVal is used as semantic value
    switch(yyn)
      {
//########## USER-SUPPLIED ACTIONS ##########
case 7:
//#line 65 "Gramitica.y"
{
        System.out.println("asignacion declarativa" + val_peek(1).obj.getTipo());
    }
break;
case 12:
//#line 82 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Declaracion detectada");
        yyval = val_peek(0);
    }
break;
case 13:
//#line 87 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Declaracion Prefija detectada");
    }
break;
case 14:
//#line 91 "Gramitica.y"
{
        System.out.println("asignacion con identificador");
    }
break;
case 27:
//#line 128 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación detectada: ");
        yyval.obj.setValor(val_peek(0).obj.getValor());
        TablaSimbolo tablaSimbolo = TablaSimbolo.getInstance();
        tablaSimbolo.mostrar();

    }
break;
case 28:
//#line 133 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación prefijada detectada: ");
    }
break;
case 29:
//#line 137 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación múltiple detectada");
        yyval.obj.setValor(val_peek(0).obj.getValor());
        System.out.println("A se asigno el valor "+ val_peek(2).obj.getValor());
    }
break;
case 32:
//#line 151 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF-ELSE detectada");
    }
break;
case 33:
//#line 155 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF detectada");
    }
break;
case 34:
//#line 162 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia FOR detectada");
    }
break;
case 35:
//#line 169 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de cadena detectada");
    }
break;
case 36:
//#line 173 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de expresión detectada");
    }
break;
case 37:
//#line 180 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia RETURN detectada");
    }
break;
case 38:
//#line 188 "Gramitica.y"
{
        yyval.obj.setValor(val_peek(0).obj.getValor());
    }
break;
case 39:
//#line 192 "Gramitica.y"
{
        yyval = new ParserVal(new EntradaTablaSimbolos("Entero",null,"constante",0));
        System.out.println("El valor de yval es "+yyval.obj.getValor());
        yyval.obj.setValor((int)val_peek(2).obj.getValor()+(int)val_peek(0).obj.getValor());
        System.out.println("Se sumaron los valores "+val_peek(2).obj.getValor()+" y "+val_peek(0).obj.getValor());
    }
break;
case 40:
//#line 197 "Gramitica.y"
{
        yyval.obj.setValor((int)val_peek(2).obj.getValor()-(int)val_peek(0).obj.getValor());
        System.out.println("Se restaron los valores "+val_peek(2).obj.getValor()+ " y "+val_peek(0).obj.getValor());
    }
break;
case 41:
//#line 205 "Gramitica.y"
{
        yyval.obj.setValor(val_peek(0).obj.getValor());
    }
break;
case 45:
//#line 215 "Gramitica.y"
{
        yyval.obj.setValor(val_peek(0).obj.getValor());
    }
break;
//#line 643 "Parser.java"
//########## END OF USER-SUPPLIED ACTIONS ##########
    }//switch
    //#### Now let's reduce... ####
    if (yydebug) debug("reduce");
    state_drop(yym);             //we just reduced yylen states
    yystate = state_peek(0);     //get new state
    val_drop(yym);               //corresponding value drop
    yym = yylhs[yyn];            //select next TERMINAL(on lhs)
    if (yystate == 0 && yym == 0)//done? 'rest' state and at first TERMINAL
      {
      if (yydebug) debug("After reduction, shifting from state 0 to state "+YYFINAL+"");
      yystate = YYFINAL;         //explicitly say we're done
      state_push(YYFINAL);       //and save it
      val_push(yyval);           //also save the semantic value of parsing
      if (yychar < 0)            //we want another character?
        {
        yychar = a_lexico.yylex();        //get next character
        if (yychar<0) yychar=0;  //clean, if necessary
        if (yydebug)
          yylexdebug(yystate,yychar);
        }
      if (yychar == 0)          //Good exit (if lex returns 0 ;-)
         break;                 //quit the loop--all DONE
      }//if yystate
    else                        //else not done yet
      {                         //get next state and push, for next yydefred[]
      yyn = yygindex[yym];      //find out where to go
      if ((yyn != 0) && (yyn += yystate) >= 0 &&
            yyn <= YYTABLESIZE && yycheck[yyn] == yystate)
        yystate = yytable[yyn]; //get new state
      else
        yystate = yydgoto[yym]; //else go to new defred
      if (yydebug) debug("after reduction, shifting from state "+state_peek(0)+" to state "+yystate+"");
      state_push(yystate);     //going again, so push state & val...
      val_push(yyval);         //for next action
      }
    }//main loop
  return 0;//yyaccept!!
}
//## end of method parse() ######################################



//## run() --- for Thread #######################################
/**
 * A default run method, used for operating this parser
 * object in the background.  It is intended for extending Thread
 * or implementing Runnable.  Turn off with -Jnorun .
 */
public void run()
{
  yyparse();
}
//## end of method run() ########################################



//## Constructors ###############################################
/**
 * Default constructor.  Turn off with -Jnoconstruct .

 */
private AnalizadorLexico a_lexico;
public Parser(AnalizadorLexico a_lexico)
{
  //nothing to do
    this.a_lexico = a_lexico;
}


/**
 * Create a parser, setting the debug to true or false.
 * @param debugMe true for debugging, false for no debug.
 */
public Parser(boolean debugMe)
{
  yydebug=debugMe;
}
//###############################################################



}
//################### END OF CLASS ##############################
