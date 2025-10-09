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
    0,    0,    0,    2,    2,    2,    2,    1,    1,    3,
    3,    3,    4,    4,    6,    7,    7,    7,    9,    9,
   10,    8,    8,    8,    8,    8,   12,   12,   11,   11,
   13,   13,   13,   13,   13,   14,   14,   14,   15,   15,
    5,    5,    5,    5,    5,   16,   16,   16,   16,   16,
   16,   16,   22,   22,   17,   17,   17,   17,   17,   24,
   24,   24,   26,   26,   18,   18,   28,   28,   28,   28,
   28,   29,   29,   29,   29,   29,   29,   19,   19,   19,
   19,   19,   30,   20,   20,   21,   21,   21,   21,   21,
   21,   21,   21,   21,   31,   31,   31,   31,   31,   31,
   31,   31,   31,   32,   32,   32,   32,   32,   32,   32,
   33,   36,   36,   37,   37,   38,   38,   35,   35,   35,
   35,   35,   35,   39,   34,   27,   27,   41,   41,   41,
   40,   40,   40,   40,   40,   40,   25,   25,   25,   42,
   23,   23,
};
final static short yylen[] = {                            2,
    4,    3,    1,    3,    3,    3,    2,    2,    1,    2,
    1,    2,    2,    1,    1,    1,    3,    2,    1,    1,
    3,    8,    8,    8,    8,    1,    7,    7,    1,    3,
    2,    3,    2,    1,    1,    1,    2,    1,    1,    2,
    1,    1,    1,    1,    1,    4,    4,    4,    4,    4,
    4,    3,    1,    3,    7,    5,    7,    5,    1,    3,
    2,    2,    6,    4,    4,    4,    7,    5,    6,    6,
    1,    6,    6,    6,    6,    6,    3,    5,    5,    5,
    5,    1,    4,    5,    5,    3,    3,    1,    3,    3,
    3,    3,    1,    1,    3,    3,    1,    3,    3,    3,
    3,    1,    1,    1,    1,    2,    1,    1,    1,    1,
    4,    1,    3,    3,    1,    2,    1,    4,    4,    3,
    3,    4,    1,    2,   10,    3,    1,    2,    3,    3,
    1,    1,    1,    1,    1,    1,    1,    3,    1,    2,
    1,    1,
};
final static short yydefred[] = {                         0,
    0,    0,    0,    3,    0,    0,    0,    0,    0,   15,
    0,    0,    9,    0,   11,    0,    0,   14,   16,    0,
   26,   41,   42,   43,   44,   45,   59,   82,    0,    0,
    0,    0,    0,    0,    0,   71,    0,    0,  141,  142,
    0,  133,  134,  135,  136,   93,    0,  102,  103,  131,
  132,    0,  108,    0,  105,    0,    0,    0,   97,  107,
  109,  110,  123,    0,  127,    0,    0,    2,    0,    5,
    8,   12,   10,    0,    0,    0,   20,    0,    0,    0,
   18,    0,    4,    0,   52,    0,    0,   21,    0,    0,
    0,    0,    0,   29,   34,   35,    0,    0,    0,    0,
    0,  137,    0,  139,    0,    0,    0,    0,    0,    0,
  124,    0,    0,  106,    0,    0,    0,    0,    0,    0,
    0,   61,    0,    0,    0,    0,    0,    0,    0,    1,
    0,    0,   17,    0,   53,    0,   47,   46,   40,   33,
    0,   31,    0,    0,    0,   77,    0,    0,    0,  140,
    0,   66,   65,    0,    0,    0,    0,  100,  101,  130,
    0,    0,  112,  115,    0,  120,    0,  121,    0,   60,
    0,    0,    0,    0,    0,    0,    0,    0,   64,   98,
   95,   99,   96,    0,   83,    0,    0,    0,    0,   51,
   50,    0,   49,   48,   32,   30,    0,    0,    0,    0,
    0,    0,  138,    0,    0,  111,  122,  119,  118,    0,
    0,   58,   56,   80,   78,   81,   79,   85,   84,    0,
    0,    0,   54,    0,    0,    0,    0,    0,    0,    0,
  114,  113,    0,    0,   63,    0,    0,    0,    0,   28,
   70,   74,   76,    0,   75,   73,   72,    0,   57,   55,
    0,    0,    0,   27,   67,    0,   23,   24,   25,   22,
    0,    0,  125,
};
final static short yydgoto[] = {                          3,
   12,    4,   13,   14,   15,   16,   17,   18,   19,   20,
   93,   21,   94,   95,   96,   22,   23,   24,   25,   26,
  161,  134,   55,   56,  103,   27,   57,   35,   36,   28,
   58,   59,   60,   61,   62,  162,  163,  164,   63,   64,
   65,  104,
};
final static short yysindex[] = {                       -96,
  338, -103,    0,    0,  -11,  -25,  398,  -15,    3,    0,
  368,  405,    0,  -40,    0,  -20,   58,    0,    0, -197,
    0,    0,    0,    0,    0,    0,    0,    0,  543,  474,
 -172,  -89,  -88, -126,  456,    0,  -21,   -8,    0,    0,
  527,    0,    0,    0,    0,    0, -115,    0,    0,    0,
    0,  -29,    0,   25,    0,  456,  148,  112,    0,    0,
    0,    0,    0,   11,    0,  287,   11,    0,  549,    0,
    0,    0,    0,  157,  -89,   38,    0,  162,  -63, -115,
    0,   11,    0,  428,    0,  -73,   82,    0,  181,  -26,
  -73,   -9,   63,    0,    0,    0, -115,  208,  -86, -115,
  556,    0,  -23,    0,  326,  326,  350,  350,   17,   11,
    0,  -39,  221,    0,   26,  217,   11,  402,  531,   11,
    2,    0,  159,  339,  168,  246,  241,  313,  436,    0,
  -89,  111,    0,   37,    0,   86,    0,    0,    0,    0,
   61,    0,  -89,  213,   69,    0,  144,   85,   93,    0,
  562,    0,    0,  163, -115,  112,  112,    0,    0,    0,
  -38,  272,    0,    0,  447,    0,   -1,    0,  329,    0,
  168,  163,  112,  163,  112,  168,  456,  -22,    0,    0,
    0,    0,    0,    4,    0,   55,   56,   30,  249,    0,
    0, -115,    0,    0,    0,    0, -103, -115, -115,  167,
 -115, -115,    0,  126,   11,    0,    0,    0,    0,  289,
  -42,    0,    0,    0,    0,    0,    0,    0,    0,  303,
  -95, -103,    0,  592,  372,  387,   14,  392,  393,  395,
    0,    0, -103,   67,    0, -103, -103, -103,  598,    0,
    0,    0,    0,  396,    0,    0,    0,  604,    0,    0,
  610,  636,  255,    0,    0,  406,    0,    0,    0,    0,
   11,  407,    0,
};
final static short yyrindex[] = {                         0,
    0,    0,    0,    0,   88,    0,    0,    0,    0,    0,
    0,  455,    0,    0,    0,    0,    0,    0,    0,   90,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    5,    0,    0,
    0,    0,    0,    0,    0,    0,   35,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,   77,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,  457,    0,
    0,    0,    0,   18,    0,   97,    0,   79,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,   47,   48,
    0,   49,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,  468,    0,    0,    0,    0,
    0,    0,    0,    0,  109,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
   65,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,  103,  125,    0,    0,    0,
  323,    0,    0,    0,    0,    0,    0,    0,    0,    0,
  216,  147,  179,  281,  424,  222,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,  370,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,  494,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,  513,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,
};
final static short yygindex[] = {                         0,
  290,    0,  462,    0,    0,  848,  440,    0,  107,   -7,
  -45,    0,  337,    0,    0,    0,    0,    0,    0,    0,
  861,    0,  545,    0,  -44,    0,  414,    0,    0,    0,
   96,   71,    0,    0,    0,    0,  -97,    0,    0,   29,
    0,    0,
};
final static int YYTABLESIZE=991;
static short yytable[];
static { yytable();}
static void yytable(){
yytable = new short[]{                         53,
   86,  166,   48,   46,  118,   47,  119,   49,   77,   77,
   86,  121,   48,   46,   34,   47,  235,   49,   73,   75,
  107,  105,   53,  106,   66,  108,    2,  238,   32,  132,
   51,  110,   50,   53,   31,  153,  213,   31,   51,  209,
   50,  118,   67,  119,   53,  104,  104,  104,  104,  104,
   86,  104,   48,   46,  243,   47,   53,   49,   53,   53,
  179,   19,  215,  104,  104,  109,  104,  118,   77,  119,
  221,   77,   82,  143,   53,   94,   19,   94,   94,   94,
  192,   79,  120,   88,   51,  188,   50,   39,   38,   36,
   39,   38,   36,   94,   94,  191,   94,   53,   53,   53,
   53,   79,   53,  144,   53,   37,  143,  232,   37,   53,
   53,   53,   53,  217,  219,   53,   53,   88,   80,   88,
   88,   88,   19,   81,  118,  250,  119,  104,  118,   99,
  119,   19,  211,   20,  100,   88,   88,   19,   88,   19,
  138,   39,   40,   91,  194,   91,   91,   91,   19,  128,
   20,  189,    5,  123,  143,   13,    6,   94,  124,    1,
  237,   91,   91,  262,   91,   92,   89,   92,   92,   92,
   39,   40,   97,   90,  147,   91,    7,  158,  159,    8,
    9,   10,   81,   92,   92,  133,   92,   89,  122,   89,
   89,   89,   78,  181,  183,   10,  131,   53,   86,   88,
  156,  157,   31,  155,  107,   89,   89,   31,   89,  108,
  118,   10,  119,  173,  175,   72,   38,   39,   40,   86,
  139,   86,   86,   86,   41,   91,   38,   39,   40,  140,
   33,  128,  152,  212,   41,   74,  204,   86,   86,  234,
   86,   42,   43,   44,   45,   10,  142,   92,  146,   42,
   43,   44,   45,   53,  208,   10,  129,  170,   30,  214,
  104,  168,  126,  118,  104,  119,   38,   39,   40,   89,
   39,   40,  160,   19,   41,  104,  104,  104,  104,  104,
  117,  169,  177,  178,  104,  220,  184,  104,  104,  104,
   94,   29,  190,   78,   94,   42,   43,   44,   45,  185,
   69,   86,   39,   38,   36,   94,   94,   94,   94,   94,
  216,  218,  206,   78,   94,  205,  195,   94,   94,   94,
   37,   90,  249,   90,   90,   90,   86,  127,   48,   46,
  198,   47,   88,   49,   19,  197,   88,  137,  129,   90,
   90,  193,   90,   19,  126,   20,  201,   88,   88,   88,
   88,   88,   13,  186,  202,  118,   88,  119,   91,   88,
   88,   88,   91,  117,  128,   86,  117,   48,  128,  210,
  155,  222,   49,   91,   91,   91,   91,   91,   86,  260,
   92,  231,   91,  155,   92,   91,   91,   91,  128,   86,
  151,  128,  128,  128,  155,   92,   92,   92,   92,   92,
   39,   40,   89,   90,   92,  199,   89,   92,   92,   92,
  116,  233,  241,  116,   38,   39,   40,   89,   89,   89,
   89,   89,   41,   39,   40,  236,   89,  242,  227,   89,
   89,   89,  245,  246,   86,  247,  255,   52,   86,   48,
   46,   86,   47,   48,   49,  261,  155,  263,   49,   86,
   86,   86,   86,   86,    7,   76,    6,   51,   86,   50,
   11,   86,   86,   86,   87,  116,   87,   87,   87,  107,
  105,  129,  106,   71,  108,  129,  187,  126,  118,  196,
  119,  126,   87,   87,    0,   87,  224,  207,  107,  105,
   71,  106,   68,  108,    0,  129,  102,    0,  129,  129,
  129,  126,    0,    0,  126,  126,  126,    0,    0,    0,
    5,  239,    0,   86,    6,   48,   46,  102,   47,    0,
   49,    0,  248,    0,    0,  251,  252,  253,    0,   70,
   71,    0,   85,    0,    7,    0,   90,    8,    9,   10,
   90,    0,   38,   39,   40,  126,   87,    0,    0,    0,
   41,   90,   90,   90,   90,   90,    0,    0,    0,    0,
   90,    0,    0,   90,   90,   90,  112,    0,   48,   46,
   86,   47,   48,   49,    0,  155,    0,   49,  101,    0,
    0,   38,   39,   40,    0,  111,    0,    0,    0,   41,
   62,  114,    0,    5,   38,   39,   40,    6,    0,    0,
    0,    0,   41,    0,    0,   38,   39,   40,    0,    0,
    0,    0,   71,   41,    0,    0,   68,    7,    0,    0,
    8,    9,   10,    5,  135,    0,    0,    6,    0,    0,
    0,    0,    0,    0,    0,   69,    0,    0,  102,    0,
    0,  145,    0,  148,  149,    0,    0,    7,    0,    0,
    8,    9,   10,   38,   39,   40,    0,   38,   39,   40,
    5,   41,    0,    0,    6,   41,    0,   83,   42,   43,
   44,   45,    0,  130,    0,    0,    0,    0,    0,   87,
  150,    0,    0,   87,    7,   71,  203,    8,    9,   10,
    0,  200,    0,    0,   87,   87,   87,   87,   87,  114,
   71,    0,    0,   87,    0,    0,   87,   87,   87,   71,
    0,    5,   71,   71,   71,    6,  240,    0,    0,    0,
    0,    0,  254,   62,    0,    0,    0,   62,  256,   38,
   39,   40,    0,    0,  257,    7,  223,   41,    8,    9,
   10,    0,  225,  226,  228,  229,  230,   62,    0,   68,
   62,   62,   62,   68,    0,    0,    0,    0,    0,    0,
  258,    0,    0,    0,    0,    0,    0,    0,   69,    0,
    0,  244,   69,   68,    0,    0,   68,   68,   68,    0,
    0,    0,   38,   39,   40,    0,   38,   39,   40,    0,
   41,    0,   69,    0,   41,   69,   69,   69,    5,    0,
    0,    0,    6,    0,    5,    0,    0,    0,    6,    0,
    0,    5,    0,    0,    0,    6,    0,    5,    0,    0,
    0,    6,    7,    0,    0,    8,    9,   10,    7,    0,
    0,    8,    9,   10,    0,    7,    0,    0,    8,    9,
   10,    7,    0,    0,    8,    9,   10,    5,    0,    0,
    0,    6,    0,    5,    0,    0,    0,    6,    0,    5,
    0,    0,    0,    6,    0,    5,    0,   54,    0,    6,
    0,    7,    0,    0,    8,    9,   10,    7,    0,   92,
    8,    9,   10,    7,    0,    0,    8,    9,   10,    7,
   87,    5,    8,    9,   10,    6,    0,    0,    0,  115,
    0,  113,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,   54,    0,    0,    7,    0,    0,    8,    9,
   10,    0,   92,    0,  125,    0,  128,  129,    0,    0,
    0,    0,    0,  115,    0,    0,    0,    0,  141,    0,
    0,    0,  136,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,  115,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,  167,    0,    0,    0,    0,  171,   92,    0,
  176,    0,    0,    0,    0,    0,    0,    0,    0,    0,
   92,
};
}
static short yycheck[];
static { yycheck(); }
static void yycheck() {
yycheck = new short[] {                          7,
   40,   41,   42,   43,   43,   45,   45,   47,   16,   17,
   40,   56,   42,   43,   40,   45,   59,   47,   59,   40,
   42,   43,   30,   45,   40,   47,  123,  123,   40,   75,
   60,   40,   62,   41,   46,   59,   59,   46,   60,   41,
   62,   43,   40,   45,   52,   41,   42,   43,   44,   45,
   40,   47,   42,   43,   41,   45,   64,   47,   66,   67,
   59,   44,   59,   59,   60,   37,   62,   43,   76,   45,
   41,   79,  270,   44,   82,   41,   59,   43,   44,   45,
   44,   44,   54,  256,   60,  131,   62,   41,   41,   41,
   44,   44,   44,   59,   60,   59,   62,  105,  106,  107,
  108,   44,  110,   41,  112,   41,   44,  205,   44,  117,
  118,  119,  120,   59,   59,  123,  124,   41,   61,   43,
   44,   45,   44,   17,   43,   59,   45,  123,   43,  256,
   45,   44,  177,   44,  261,   59,   60,   59,   62,   61,
   59,  257,  258,   41,   59,   43,   44,   45,   61,   41,
   61,   41,  256,   42,   44,   59,  260,  123,   47,  256,
  256,   59,   60,  261,   62,   41,  256,   43,   44,   45,
  257,  258,  261,  263,  261,  265,  280,  107,  108,  283,
  284,  285,   76,   59,   60,   79,   62,   41,   41,   43,
   44,   45,  256,  123,  124,  285,   40,  205,   40,  123,
  105,  106,   46,   45,   42,   59,   60,   46,   62,   47,
   43,  285,   45,  118,  119,  256,  256,  257,  258,   41,
   40,   43,   44,   45,  264,  123,  256,  257,  258,  256,
  256,  123,  256,  256,  264,  256,  275,   59,   60,  282,
   62,  271,  272,  273,  274,  285,  256,  123,   41,  271,
  272,  273,  274,  261,  256,  285,   41,   41,  270,  256,
  256,   41,   41,   43,  260,   45,  256,  257,  258,  123,
  257,  258,  256,  256,  264,  271,  272,  273,  274,  275,
  256,  256,  281,  282,  280,  256,   41,  283,  284,  285,
  256,    2,  256,  256,  260,  271,  272,  273,  274,   59,
   11,  123,  256,  256,  256,  271,  272,  273,  274,  275,
  256,  256,   41,  256,  280,   44,  256,  283,  284,  285,
  256,   41,  256,   43,   44,   45,   40,   41,   42,   43,
  262,   45,  256,   47,  256,  123,  260,  256,  123,   59,
   60,  256,   62,  256,  123,  256,  262,  271,  272,  273,
  274,  275,  256,   41,  262,   43,  280,   45,  256,  283,
  284,  285,  260,   41,  256,   40,   44,   42,  260,   41,
   45,  123,   47,  271,  272,  273,  274,  275,   40,  125,
  256,  256,  280,   45,  260,  283,  284,  285,  280,   40,
  101,  283,  284,  285,   45,  271,  272,  273,  274,  275,
  257,  258,  256,  123,  280,  262,  260,  283,  284,  285,
   41,  123,   41,   44,  256,  257,  258,  271,  272,  273,
  274,  275,  264,  257,  258,  123,  280,   41,  262,  283,
  284,  285,   41,   41,  256,   41,   41,   40,  260,   42,
   43,   40,   45,   42,   47,   40,   45,   41,   47,  271,
  272,  273,  274,  275,    0,   16,    0,   60,  280,   62,
  123,  283,  284,  285,   41,   52,   43,   44,   45,   42,
   43,  256,   45,   12,   47,  260,   41,  256,   43,  143,
   45,  260,   59,   60,   -1,   62,  197,   41,   42,   43,
   29,   45,  125,   47,   -1,  280,   35,   -1,  283,  284,
  285,  280,   -1,   -1,  283,  284,  285,   -1,   -1,   -1,
  256,  222,   -1,   40,  260,   42,   43,   56,   45,   -1,
   47,   -1,  233,   -1,   -1,  236,  237,  238,   -1,  125,
   69,   -1,   59,   -1,  280,   -1,  256,  283,  284,  285,
  260,   -1,  256,  257,  258,  259,  123,   -1,   -1,   -1,
  264,  271,  272,  273,  274,  275,   -1,   -1,   -1,   -1,
  280,   -1,   -1,  283,  284,  285,   40,   -1,   42,   43,
   40,   45,   42,   47,   -1,   45,   -1,   47,  123,   -1,
   -1,  256,  257,  258,   -1,   59,   -1,   -1,   -1,  264,
  123,   47,   -1,  256,  256,  257,  258,  260,   -1,   -1,
   -1,   -1,  264,   -1,   -1,  256,  257,  258,   -1,   -1,
   -1,   -1,  151,  264,   -1,   -1,  123,  280,   -1,   -1,
  283,  284,  285,  256,   80,   -1,   -1,  260,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,  123,   -1,   -1,  177,   -1,
   -1,   97,   -1,   99,  100,   -1,   -1,  280,   -1,   -1,
  283,  284,  285,  256,  257,  258,   -1,  256,  257,  258,
  256,  264,   -1,   -1,  260,  264,   -1,  125,  271,  272,
  273,  274,   -1,  125,   -1,   -1,   -1,   -1,   -1,  256,
  125,   -1,   -1,  260,  280,  224,  125,  283,  284,  285,
   -1,  147,   -1,   -1,  271,  272,  273,  274,  275,  155,
  239,   -1,   -1,  280,   -1,   -1,  283,  284,  285,  248,
   -1,  256,  251,  252,  253,  260,  125,   -1,   -1,   -1,
   -1,   -1,  125,  256,   -1,   -1,   -1,  260,  125,  256,
  257,  258,   -1,   -1,  125,  280,  192,  264,  283,  284,
  285,   -1,  198,  199,  200,  201,  202,  280,   -1,  256,
  283,  284,  285,  260,   -1,   -1,   -1,   -1,   -1,   -1,
  125,   -1,   -1,   -1,   -1,   -1,   -1,   -1,  256,   -1,
   -1,  227,  260,  280,   -1,   -1,  283,  284,  285,   -1,
   -1,   -1,  256,  257,  258,   -1,  256,  257,  258,   -1,
  264,   -1,  280,   -1,  264,  283,  284,  285,  256,   -1,
   -1,   -1,  260,   -1,  256,   -1,   -1,   -1,  260,   -1,
   -1,  256,   -1,   -1,   -1,  260,   -1,  256,   -1,   -1,
   -1,  260,  280,   -1,   -1,  283,  284,  285,  280,   -1,
   -1,  283,  284,  285,   -1,  280,   -1,   -1,  283,  284,
  285,  280,   -1,   -1,  283,  284,  285,  256,   -1,   -1,
   -1,  260,   -1,  256,   -1,   -1,   -1,  260,   -1,  256,
   -1,   -1,   -1,  260,   -1,  256,   -1,    7,   -1,  260,
   -1,  280,   -1,   -1,  283,  284,  285,  280,   -1,   32,
  283,  284,  285,  280,   -1,   -1,  283,  284,  285,  280,
   30,  256,  283,  284,  285,  260,   -1,   -1,   -1,   52,
   -1,   41,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   52,   -1,   -1,  280,   -1,   -1,  283,  284,
  285,   -1,   75,   -1,   64,   -1,   66,   67,   -1,   -1,
   -1,   -1,   -1,   86,   -1,   -1,   -1,   -1,   91,   -1,
   -1,   -1,   82,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,  112,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,  112,   -1,   -1,   -1,   -1,  117,  131,   -1,
  120,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
  143,
};
}
final static short YYFINAL=3;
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
"programa : error_programa",
"error_programa : '{' lista_sentencias '}'",
"error_programa : IDENTIFICADOR lista_sentencias '}'",
"error_programa : IDENTIFICADOR '{' lista_sentencias",
"error_programa : IDENTIFICADOR lista_sentencias",
"lista_sentencias : lista_sentencias sentencia",
"lista_sentencias : sentencia",
"sentencia : declarativa ';'",
"sentencia : ejecutable",
"sentencia : declarativa error",
"declarativa : tipo lista_variables",
"declarativa : funcion",
"tipo : INT",
"lista_variables : var",
"lista_variables : lista_variables ',' var",
"lista_variables : lista_variables var",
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
"asignacion : IDENTIFICADOR ASIGN_DOBLE expresion ';'",
"asignacion : IDENTIFICADOR ASIGN_DOBLE expresion error",
"asignacion : prefijado ASIGN_DOBLE expresion ';'",
"asignacion : prefijado ASIGN_DOBLE expresion error",
"asignacion : lista_variables '=' lista_constantes ';'",
"asignacion : lista_variables '=' lista_constantes error",
"asignacion : IDENTIFICADOR ASIGN_DOBLE ';'",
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
"impresion : PRINT '(' CADENA ')' ';'",
"impresion : PRINT '(' expresion ')' ';'",
"impresion : PRINT '(' CADENA ')' error",
"impresion : PRINT '(' expresion ')' error",
"impresion : error_impresion",
"error_impresion : PRINT '(' ')' ';'",
"retorno : RETURN '(' expresion ')' ';'",
"retorno : RETURN '(' expresion ')' error",
"expresion : expresion '+' termino",
"expresion : expresion '-' termino",
"expresion : termino",
"expresion : expresion '+' error",
"expresion : expresion '-' error",
"expresion : error '+' termino",
"expresion : error '-' termino",
"expresion : '+'",
"expresion : '-'",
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

//#line 355 "Gramitica.y"

//#line 642 "Parser.java"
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
case 4:
//#line 53 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el nombre del programa( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 5:
//#line 54 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la primer '{' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 6:
//#line 55 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la ultima '}' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 7:
//#line 56 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan las '{' '}' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 12:
//#line 66 "Gramitica.y"
{ System.err.println("Error sintáctico: falta ';' en la declaracion (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 18:
//#line 82 "Gramitica.y"
{ System.err.println("Error sintáctico: falta la ',' y/o ';' en la declaración de variables (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 19:
//#line 87 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Declaracion detectada");
        yyval = val_peek(0);
    }
break;
case 20:
//#line 92 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Declaracion Prefija detectada");
    }
break;
case 22:
//#line 105 "Gramitica.y"
{ System.out.println("Linea "+ AnalizadorLexico.getcontador_lineas().get() + ": Funcion detectada");}
break;
case 23:
//#line 107 "Gramitica.y"
{ System.err.println("Error sintáctico: falta ')' en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 24:
//#line 109 "Gramitica.y"
{ System.err.println("Error sintáctico: falta '{' en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 25:
//#line 111 "Gramitica.y"
{ System.err.println("Error sintáctico: falta '}' en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 27:
//#line 117 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 28:
//#line 118 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el tipo en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 36:
//#line 135 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre del parámetro (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 37:
//#line 136 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre del parámetro con CR (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 38:
//#line 137 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre del parámetro lambda (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 39:
//#line 140 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el tipo del parámetro (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");  }
break;
case 40:
//#line 141 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el tipo del parámetro lambda (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 46:
//#line 155 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación detectada: ");
        yyval.obj.setValor(val_peek(1).obj.getValor());
      }
break;
case 47:
//#line 159 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ';' en la asignacion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 48:
//#line 161 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación prefijada detectada: ");
      }
break;
case 49:
//#line 164 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ';' en la asignacion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 50:
//#line 166 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación múltiple detectada");
      }
break;
case 51:
//#line 169 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ';' en la asignacion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 52:
//#line 170 "Gramitica.y"
{ System.err.println("Error sintáctico: falta la expresión en la asignación (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 55:
//#line 180 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF-ELSE detectada");
      }
break;
case 56:
//#line 184 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF detectada");
      }
break;
case 57:
//#line 188 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ';' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 58:
//#line 189 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ';' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 61:
//#line 194 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el '(' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 62:
//#line 195 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ')' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 63:
//#line 198 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ENDIF en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 64:
//#line 199 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ENDIF en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 65:
//#line 203 "Gramitica.y"
{ System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia FOR detectada"); }
break;
case 66:
//#line 204 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ';' en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 68:
//#line 208 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan los ( ) en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 69:
//#line 209 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan  ) en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 70:
//#line 210 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan  ( en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 72:
//#line 215 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el IDENTIFICADOR en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 73:
//#line 216 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el FROM en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 74:
//#line 217 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la primer constante en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 75:
//#line 218 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el TO en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 76:
//#line 219 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la segunda constante en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 77:
//#line 220 "Gramitica.y"
{ System.err.println("Error sintactico : Falta algun elemento del FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 78:
//#line 225 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de cadena detectada");
      }
break;
case 79:
//#line 229 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de expresión detectada");
      }
break;
case 80:
//#line 232 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ';' en la impresion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 81:
//#line 233 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ';' en la impresion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 83:
//#line 237 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el argumento en la impresion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 84:
//#line 242 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia RETURN detectada");
      }
break;
case 85:
//#line 245 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ';' en el return( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 89:
//#line 254 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion de la derecha en el + ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 90:
//#line 255 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion de la derecha en el - ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 91:
//#line 256 "Gramitica.y"
{ System.err.println("Error sintáctico: falta la expresión a la izquierda del '+' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 92:
//#line 257 "Gramitica.y"
{ System.err.println("Error sintáctico: falta la expresión a la izquierda del '-' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 93:
//#line 258 "Gramitica.y"
{ System.err.println("Error sintáctico: falta toda la expresión del operador '+' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 94:
//#line 259 "Gramitica.y"
{ System.err.println("Error sintáctico: falta toda la expresión del operador '-' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 98:
//#line 265 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el termino en el * ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 99:
//#line 266 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el termino en el / ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 100:
//#line 267 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el término a la izquierda del '*' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 101:
//#line 268 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el término a la izquierda del '/' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 102:
//#line 269 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan los terminos en el * ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 103:
//#line 270 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan los terminos en el / ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 116:
//#line 297 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el parametro real( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 117:
//#line 298 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la flecha que indica a que parametro real pertenece( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 118:
//#line 301 "Gramitica.y"
{ System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia TRUNC detectada correctamente"); }
break;
case 119:
//#line 302 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ')' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 120:
//#line 303 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion dentro de trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 121:
//#line 304 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el '(' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 122:
//#line 305 "Gramitica.y"
{ System.err.println("Error sintactico : Expresion invalida dentro de trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 124:
//#line 310 "Gramitica.y"
{ System.err.println("Error sintactico : Falta '(' y ')' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 128:
//#line 324 "Gramitica.y"
{ System.err.println("Error sintactico : Falta una expresion en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 129:
//#line 325 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el comparador en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 130:
//#line 326 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el comparador en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 140:
//#line 346 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el contenido del bloque( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
//#line 1117 "Parser.java"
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
    this.a_lexico = a_lexico;
  //nothing to do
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
