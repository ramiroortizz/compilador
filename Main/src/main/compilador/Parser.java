//### This file created by BYACC 1.8(/Java extension  1.15)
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






//#line 2 ".\Gramitica.y"
	package main.compilador;
	import main.compilador.AnalizadorLexico;
	import java.io.*;
    import main.utilidades.*;
	import main.compilador.ManejadorAmbitos;
	import java.util.*;




//#line 28 "Parser.java"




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
    3,    3,    4,    4,    4,    4,    6,    7,    7,    7,
    9,    9,   10,    8,   11,   11,   11,   12,   12,   12,
   12,   13,   13,   14,   14,   14,   14,   14,   15,   15,
   15,   16,   16,    5,    5,    5,    5,    5,   17,   17,
   17,   17,   17,   17,   24,   24,   24,   23,   23,   18,
   18,   18,   28,   28,   26,   26,   26,   26,   29,   29,
   19,   31,   31,   31,   31,   31,   32,   32,   32,   32,
   32,   32,   20,   20,   20,   33,   21,   21,   22,   22,
   22,   22,   22,   22,   35,   35,   35,   34,   34,   34,
   34,   34,   34,   34,   34,   34,   36,   36,   36,   36,
   36,   36,   37,   40,   40,   41,   41,   41,   42,   39,
   39,   39,   39,   39,   39,   43,   38,   44,   45,   30,
   30,   47,   47,   47,   46,   46,   46,   46,   46,   46,
   27,   27,   27,   48,   48,   48,   49,   49,   25,   25,
   50,   50,
};
final static short yylen[] = {                            2,
    4,    3,    1,    3,    3,    3,    2,    2,    1,    1,
    2,    2,    3,    3,    2,    2,    1,    1,    3,    3,
    1,    1,    3,    2,    3,    5,    5,    5,    3,    3,
    5,    1,    3,    2,    3,    2,    1,    1,    1,    2,
    1,    1,    2,    1,    1,    1,    1,    1,    3,    3,
    3,    3,    2,    4,    1,    3,    2,    1,    3,    6,
    4,    1,    1,    1,    3,    2,    2,    1,    6,    4,
    3,    7,    5,    6,    6,    1,    6,    6,    6,    6,
    6,    3,    4,    4,    1,    3,    4,    3,    3,    3,
    1,    3,    3,    2,    1,    1,    1,    3,    3,    1,
    3,    3,    3,    3,    1,    1,    1,    1,    1,    1,
    1,    1,    4,    1,    3,    3,    1,    1,    2,    4,
    4,    3,    3,    4,    1,    2,    2,    5,    2,    3,
    1,    2,    3,    3,    1,    1,    1,    1,    1,    1,
    2,    3,    1,    3,    2,    3,    2,    3,    1,    2,
    1,    1,
};
final static short yydefred[] = {                         0,
    0,    0,    0,    3,    0,    0,    0,    0,    0,    0,
   17,    0,    0,    9,   10,    0,    0,    0,   58,    0,
    0,   44,   45,   46,   47,   48,    0,   62,   85,    0,
    0,    0,    0,    0,    0,    0,   76,    0,    0,  151,
  152,    0,    0,    0,  105,  106,    0,  110,    0,  108,
    0,  100,  109,  111,  112,  125,    0,  149,    0,  137,
  138,  139,  140,  135,  136,    0,    0,    0,    0,    0,
  131,    0,    0,    2,    0,    5,    8,   12,   11,    0,
    0,    0,   18,   22,   16,   15,    0,    0,    0,    0,
    0,   24,    0,   32,   37,   38,    0,    0,    4,   52,
    0,   23,    0,    0,    0,    0,    0,    0,    0,    0,
    0,   71,  143,    0,    0,    0,  126,    0,    0,    0,
  150,    0,    0,    0,    0,    0,    0,  127,    0,    0,
    0,    0,    0,   66,    0,    0,   86,    0,   88,    0,
    1,    0,   25,    0,   14,    0,   13,    0,    0,    0,
   43,   36,    0,   34,    0,    0,    0,   59,    0,   55,
    0,    0,   82,    0,    0,    0,  147,    0,    0,    0,
  141,    0,  103,  104,    0,    0,  114,  118,    0,  122,
    0,  123,    0,   95,   97,   96,    0,   92,    0,   93,
  101,   98,  102,   99,  129,  134,   65,    0,    0,   70,
   63,   64,    0,   83,   84,   87,    0,    0,   19,   20,
   35,   29,   33,   30,    0,    0,   57,   27,    0,    0,
    0,    0,    0,  148,  145,  142,    0,    0,    0,  113,
  124,  121,  120,    0,    0,   26,    0,   56,    0,    0,
    0,    0,    0,    0,  146,  144,  116,  115,  128,   69,
   60,   31,   28,   75,   78,   80,    0,   81,   79,   77,
   72,
};
final static short yydgoto[] = {                          3,
   13,    4,   14,   15,   16,   17,   82,   18,   19,   48,
   21,   92,   93,   94,   95,   96,   22,   23,   24,   25,
   26,   67,   27,  159,   50,   68,  112,  203,   28,   69,
   36,   37,   29,   51,  188,   52,   53,   54,   55,  176,
  177,  178,   56,   57,  128,   70,   71,  170,  113,   58,
};
final static short yysindex[] = {                       -88,
  242, -114,    0,    0,  -31,  -30,  375,  152,  -19,   47,
    0,  461,  472,    0,    0,  -26,  -15,  -14,    0, -171,
 -120,    0,    0,    0,    0,    0,   67,    0,    0,  478,
  410, -150, -120, -112, -123,  328,    0,  117,  111,    0,
    0,  420,  338,   -5,    0,    0, -122,    0,   96,    0,
  125,    0,    0,    0,    0,    0, -114,    0,  -23,    0,
    0,    0,    0,    0,    0,  -40,  115,  328,  132,  375,
    0,  387,  430,    0,  494,    0,    0,    0,    0,   -4,
 -120,   42,    0,    0,    0,    0,  375,  142,  -68, -122,
  -67,    0,  -18,    0,    0,    0,  -63,  -37,    0,    0,
   96,    0,   36,  -61,  167,  -78,  -42,  -45,  510,  164,
  -10,    0,    0,  233,  233,  375,    0,  -29,  159,  125,
    0,   12,  397,  397,  440,  440,  516,    0,   34,  199,
  375,  375, -152,    0,   96,  258,    0,  160,    0,  166,
    0,  375,    0,  146,    0,  271,    0,  -63,   56,   96,
    0,    0,   65,    0,  206, -120,  -82,    0,   38,    0,
  207,   60,    0,   72,  -77,   80,    0,  219,  273,  527,
    0,   84,    0,    0,  -39,  169,    0,    0,  106,    0,
   18,    0,  316,    0,    0,    0,  125,    0,  125,    0,
    0,    0,    0,    0,    0,    0,    0,   96,   96,    0,
    0,    0,  328,    0,    0,    0,   96,  241,    0,    0,
    0,    0,    0,    0, -114,  -37,    0,    0,  119,  122,
  -76,  133,  135,    0,    0,    0,    8,  126,  375,    0,
    0,    0,    0,  270, -198,    0,  380,    0,  354,  359,
  361,   -3,  370,  371,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,  372,    0,    0,    0,
    0,
};
final static short yyrindex[] = {                         0,
    0,    0,    0,    0,   70,    0,    0,    0,    0,    0,
    0,    0,  419,    0,    0,    0,    0,    0,    0,  100,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,  -13,    0,
    0,    0,    0,    0,    0,    0,    0,    0,   19,    0,
    9,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,  345,    0,
    0,    0,    0,    0,  431,    0,    0,    0,    0,   44,
    0,    0,    0,    0,    0,    0,    0,   -1,    7,    0,
   21,    0,    0,    0,    0,    0,    0,    0,    0,    0,
   20,    0,    0,    0,    0,    0,    0,   70,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,   31,
    0,    0,    0,    0,    0,    0,    0,    0,    0,  423,
    0,    0,    0,    0,   83,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,   41,    0,    0,    0,   30,
    0,    0,   29,    0,    0,    0,    0,    0,   62,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,  178,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,   53,    0,   75,    0,
    0,    0,    0,    0,    0,    0,    0,  114,  121,    0,
    0,    0,   63,    0,    0,    0,   64,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,  266,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,  429,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,  435,    0,    0,    0,
    0,
};
final static short yygindex[] = {                         0,
   93,    0,   51,  324,  367,  467,    0,    0,   43,  339,
    0,    0,   11,  284,    0,    0,    0,    0,    0,    0,
    0,  451,    0,    0,  -32,    0,  -51,    0,    0,  377,
    0,    0,    0,  -16,  -69,  247,    0,    0,    0,    0,
  216,    0,    0,    0,    0,   50,    0,    0,    0,  402,
};
final static int YYTABLESIZE=812;
static short yytable[];
static { yytable();}
static void yytable(){
yytable = new short[]{                         47,
   32,   45,   43,  123,   44,  124,   46,   44,   33,   35,
   47,  180,   45,   43,   32,   44,  133,   46,  114,   65,
   72,   64,  157,  115,   81,  156,  120,  107,  107,  107,
  107,  107,   79,  107,    2,  143,   65,  258,   64,   42,
  215,   32,   42,  103,   86,  107,  107,   41,  107,   91,
   41,   91,   91,   91,  190,  191,  193,  250,  233,   83,
  123,   39,  124,   77,   39,  160,  246,   91,   91,   40,
   91,   94,   40,   94,   94,   94,  161,   53,   49,  156,
   77,  216,   44,  251,   21,  148,   73,   21,   50,   94,
   94,  144,   94,   89,   30,   89,   89,   89,   87,   21,
  147,   21,   21,  200,   75,  102,  187,  189,  129,  107,
   97,   89,   89,   21,   89,   90,  132,   90,   90,   90,
   51,   61,   54,  132,  149,   77,  217,   98,  201,  202,
   21,   91,  106,   90,   90,   88,   90,  107,  123,  158,
  124,    5,   89,   22,   90,    6,  231,  114,  104,  127,
  116,  235,  115,   94,  133,    7,   32,  123,  114,  124,
   22,  130,   11,  115,   11,    8,  125,    1,    9,   10,
   11,  126,  134,  214,   65,   89,   64,   77,  164,  221,
  241,  151,  165,  238,  222,  242,  208,  152,  154,  156,
  209,   66,  146,   45,   43,  162,   44,   90,   46,  182,
  205,  123,  123,  124,  124,  132,  206,  163,  123,  230,
  124,   65,  229,   64,  166,   39,   40,   41,  117,   40,
   41,  117,  171,   42,   31,   34,   39,   40,   41,   78,
   60,   61,   62,   63,   42,  228,  133,  155,   31,  197,
   80,   85,  107,  130,   11,  172,  107,   60,   61,   62,
   63,   40,   41,  257,   42,   11,  107,  107,  107,  107,
  107,  107,   41,  245,   91,  142,  107,  183,   91,  107,
  107,  107,   47,  232,   53,   49,   39,   44,   91,   91,
   91,   91,   91,   91,   40,   50,   94,   77,   91,  196,
   94,   91,   91,   91,   40,   41,   21,  146,  204,   21,
   94,   94,   94,   94,   94,   94,  119,  237,   89,  119,
   94,  210,   89,   94,   94,   94,   32,   51,   61,   54,
  211,  219,   89,   89,   89,   89,   89,   89,  212,  218,
   90,  225,   89,  220,   90,   89,   89,   89,  132,   20,
   20,  223,  132,  224,   90,   90,   90,   90,   90,   90,
   20,   20,  132,  142,   90,   84,  234,   90,   90,   90,
  173,  174,  132,  236,   12,  132,  132,  132,   20,  133,
  131,  192,  194,  133,   20,  239,  130,   47,  240,   45,
  130,  247,   44,  133,   46,   60,   61,   62,   63,  243,
  130,  244,  249,  133,  254,   20,  133,  133,  133,  255,
  130,  256,  110,  130,  130,  130,   20,   39,   40,   41,
  259,  260,  261,   20,   47,   42,   45,   43,    7,   44,
   84,   46,   60,   61,   62,   63,   47,  137,   45,   43,
    6,   44,  168,   46,  110,   84,   47,  186,   45,  213,
  185,   44,  130,   46,  248,  121,    0,   20,    0,   47,
  109,   45,   43,    0,   44,  184,   46,   49,    0,  118,
    0,   45,   43,    0,   44,   20,   46,   68,  100,   47,
  139,   45,   43,    0,   44,  169,   46,    0,  117,   47,
  186,  101,    0,  185,   44,    0,   84,   91,   39,   40,
   41,    0,  119,    0,    0,    0,   42,    5,  184,   91,
    0,    6,  111,    0,  253,    0,    0,    0,   20,    0,
    0,    7,    0,  122,    0,    0,    0,    0,    0,    0,
  135,    8,  138,  140,    9,   10,   11,    0,    0,    0,
    0,    0,  122,    0,  111,    0,  227,  150,    0,    0,
    0,   20,    0,    0,    0,   67,    0,   91,    0,    0,
    0,   73,    0,   20,    0,    0,  153,   74,    0,    0,
    0,    0,    0,    0,    0,    0,  175,    0,  181,  110,
    0,    0,    0,    0,    0,   20,    0,    0,    0,    0,
    0,  198,  199,  108,  122,   74,    0,    6,    0,    0,
    0,    0,  207,   39,   40,   41,   76,    7,    0,    0,
   68,   42,   99,    0,   68,    0,    0,    8,    0,    0,
    9,   10,   11,    0,   68,    0,    0,    0,  141,    0,
    0,    0,   91,    0,   68,    0,    0,   68,   68,   68,
   39,   40,   41,    0,  167,    5,  111,    0,   42,    6,
  195,    0,   39,   40,   41,  136,    0,    0,    0,    7,
   42,  226,   39,   40,   41,    0,    0,    0,    0,    8,
   42,    0,    9,   10,   11,   39,   40,   41,    0,  111,
    0,    0,    0,   42,    0,   39,   40,   41,   67,  175,
    0,    0,   67,   42,   73,   39,   40,   41,   73,    0,
   74,    0,   67,   42,   74,   39,   40,   41,   73,    0,
    0,    0,   67,   42,   74,   67,   67,   67,   73,    0,
    0,   73,   73,   73,   74,    0,    5,   74,   74,   74,
    6,    0,    0,    0,    0,    0,    0,    5,    0,    0,
    7,    6,    0,    5,    0,    0,    0,    6,    0,    0,
    8,    7,    0,    9,   10,   11,    0,    7,    0,    5,
    0,    8,    0,    6,    9,   10,   11,    8,    0,    0,
    9,   10,   11,    7,    0,    5,    0,    0,    0,    6,
    0,    5,    0,    8,    0,    6,    9,   10,   11,    7,
    0,    0,  108,    0,    0,    7,    6,    0,    0,    8,
    0,    0,    9,   10,   11,    8,    7,    0,    9,   10,
   11,    0,    0,    0,    0,    0,    8,    0,    0,    9,
   10,   11,
};
}
static short yycheck[];
static { yycheck(); }
static void yycheck() {
yycheck = new short[] {                         40,
   46,   42,   43,   43,   45,   45,   47,   45,   40,   40,
   40,   41,   42,   43,   46,   45,   68,   47,   42,   60,
   40,   62,   41,   47,   40,   44,   43,   41,   42,   43,
   44,   45,   59,   47,  123,   40,   60,   41,   62,   41,
  123,   46,   44,   33,   59,   59,   60,   41,   62,   41,
   44,   43,   44,   45,  124,  125,  126,  256,   41,   17,
   43,   41,   45,   13,   44,   98,   59,   59,   60,   41,
   62,   41,   44,   43,   44,   45,   41,   59,   59,   44,
   30,   44,   45,  282,   44,   44,   40,   44,   59,   59,
   60,   81,   62,   41,    2,   43,   44,   45,  270,   59,
   59,   61,   59,  256,   12,  256,  123,  124,   59,  123,
   44,   59,   60,   44,   62,   41,   67,   43,   44,   45,
   59,   59,   59,   41,   82,   75,  159,   61,  281,  282,
   61,  123,  256,   59,   60,  256,   62,  261,   43,   97,
   45,  256,  263,   44,  265,  260,   41,   42,  261,   57,
   40,  203,   47,  123,   41,  270,   46,   43,   42,   45,
   61,   41,  285,   47,  285,  280,   42,  256,  283,  284,
  285,   47,   41,  256,   60,  123,   62,  127,  257,  257,
  257,   40,  261,  216,  262,  262,   41,  256,  256,   44,
  148,   40,  256,   42,   43,  257,   45,  123,   47,   41,
   41,   43,   43,   45,   45,  123,   41,   41,   43,   41,
   45,   60,   44,   62,  257,  256,  257,  258,   41,  257,
  258,   44,   59,  264,  270,  256,  256,  257,  258,  256,
  271,  272,  273,  274,  264,  275,  123,  256,  270,   41,
  256,  256,  256,  123,  285,  256,  260,  271,  272,  273,
  274,  257,  258,  257,  256,  285,  270,  271,  272,  273,
  274,  275,  256,  256,  256,  270,  280,  256,  260,  283,
  284,  285,   40,  256,  256,  256,  256,   45,  270,  271,
  272,  273,  274,  275,  256,  256,  256,  237,  280,  256,
  260,  283,  284,  285,  257,  258,  256,  256,   41,  256,
  270,  271,  272,  273,  274,  275,   41,  215,  256,   44,
  280,  256,  260,  283,  284,  285,   46,  256,  256,  256,
  256,  262,  270,  271,  272,  273,  274,  275,  123,  123,
  256,   59,  280,  262,  260,  283,  284,  285,  256,    1,
    2,  262,  260,  125,  270,  271,  272,  273,  274,  275,
   12,   13,  270,  270,  280,   17,   41,  283,  284,  285,
  114,  115,  280,  123,  123,  283,  284,  285,   30,  256,
  256,  125,  126,  260,   36,  257,  256,   40,  257,   42,
  260,  256,   45,  270,   47,  271,  272,  273,  274,  257,
  270,  257,  123,  280,   41,   57,  283,  284,  285,   41,
  280,   41,   36,  283,  284,  285,   68,  256,  257,  258,
   41,   41,   41,   75,   40,  264,   42,   43,    0,   45,
   82,   47,  271,  272,  273,  274,   40,   41,   42,   43,
    0,   45,  109,   47,   68,   97,   40,   41,   42,  156,
   44,   45,   66,   47,  229,   44,   -1,  109,   -1,   40,
  123,   42,   43,   -1,   45,   59,   47,    7,   -1,   40,
   -1,   42,   43,   -1,   45,  127,   47,  123,   59,   40,
   41,   42,   43,   -1,   45,  109,   47,   -1,   59,   40,
   41,   31,   -1,   44,   45,   -1,  148,   21,  256,  257,
  258,   -1,   42,   -1,   -1,   -1,  264,  256,   59,   33,
   -1,  260,   36,   -1,  125,   -1,   -1,   -1,  170,   -1,
   -1,  270,   -1,   47,   -1,   -1,   -1,   -1,   -1,   -1,
   70,  280,   72,   73,  283,  284,  285,   -1,   -1,   -1,
   -1,   -1,   66,   -1,   68,   -1,  170,   87,   -1,   -1,
   -1,  203,   -1,   -1,   -1,  123,   -1,   81,   -1,   -1,
   -1,  123,   -1,  215,   -1,   -1,   90,  123,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,  116,   -1,  118,  203,
   -1,   -1,   -1,   -1,   -1,  237,   -1,   -1,   -1,   -1,
   -1,  131,  132,  256,  118,  125,   -1,  260,   -1,   -1,
   -1,   -1,  142,  256,  257,  258,  125,  270,   -1,   -1,
  256,  264,  125,   -1,  260,   -1,   -1,  280,   -1,   -1,
  283,  284,  285,   -1,  270,   -1,   -1,   -1,  125,   -1,
   -1,   -1,  156,   -1,  280,   -1,   -1,  283,  284,  285,
  256,  257,  258,   -1,  125,  256,  170,   -1,  264,  260,
  125,   -1,  256,  257,  258,  259,   -1,   -1,   -1,  270,
  264,  125,  256,  257,  258,   -1,   -1,   -1,   -1,  280,
  264,   -1,  283,  284,  285,  256,  257,  258,   -1,  203,
   -1,   -1,   -1,  264,   -1,  256,  257,  258,  256,  229,
   -1,   -1,  260,  264,  256,  256,  257,  258,  260,   -1,
  256,   -1,  270,  264,  260,  256,  257,  258,  270,   -1,
   -1,   -1,  280,  264,  270,  283,  284,  285,  280,   -1,
   -1,  283,  284,  285,  280,   -1,  256,  283,  284,  285,
  260,   -1,   -1,   -1,   -1,   -1,   -1,  256,   -1,   -1,
  270,  260,   -1,  256,   -1,   -1,   -1,  260,   -1,   -1,
  280,  270,   -1,  283,  284,  285,   -1,  270,   -1,  256,
   -1,  280,   -1,  260,  283,  284,  285,  280,   -1,   -1,
  283,  284,  285,  270,   -1,  256,   -1,   -1,   -1,  260,
   -1,  256,   -1,  280,   -1,  260,  283,  284,  285,  270,
   -1,   -1,  256,   -1,   -1,  270,  260,   -1,   -1,  280,
   -1,   -1,  283,  284,  285,  280,  270,   -1,  283,  284,
  285,   -1,   -1,   -1,   -1,   -1,  280,   -1,   -1,  283,
  284,  285,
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
"funcion : inicio_funcion fin_funcion",
"inicio_funcion : tipo IDENTIFICADOR '('",
"inicio_funcion : tipo '(' lista_parametros ')' '{'",
"inicio_funcion : IDENTIFICADOR '(' lista_parametros ')' '{'",
"fin_funcion : lista_parametros ')' '{' lista_sentencias '}'",
"fin_funcion : lista_parametros error '{'",
"fin_funcion : lista_parametros ')' error",
"fin_funcion : lista_parametros ')' '{' lista_sentencias error",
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
"asignacion : lista_multiples '=' lista_constantes",
"asignacion : IDENTIFICADOR ASIGN_DOBLE ';'",
"asignacion : ASIGN_DOBLE expresion",
"asignacion : tipo IDENTIFICADOR ASIGN_DOBLE expresion",
"lista_constantes : constantes",
"lista_constantes : lista_constantes ',' constantes",
"lista_constantes : lista_constantes constantes",
"lista_multiples : var",
"lista_multiples : lista_multiples ',' var",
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
"encabezado_for : '(' IDENTIFICADOR FROM ENTERO_I TO ENTERO_I ')'",
"encabezado_for : IDENTIFICADOR FROM ENTERO_I TO ENTERO_I",
"encabezado_for : '(' IDENTIFICADOR FROM ENTERO_I TO ENTERO_I",
"encabezado_for : IDENTIFICADOR FROM ENTERO_I TO ENTERO_I ')'",
"encabezado_for : error_encabezado_for",
"error_encabezado_for : '(' FROM ENTERO_I TO ENTERO_I ')'",
"error_encabezado_for : '(' IDENTIFICADOR ENTERO_I TO ENTERO_I ')'",
"error_encabezado_for : '(' IDENTIFICADOR FROM TO ENTERO_I ')'",
"error_encabezado_for : '(' IDENTIFICADOR FROM ENTERO_I ENTERO_I ')'",
"error_encabezado_for : '(' IDENTIFICADOR FROM ENTERO_I TO ')'",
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
"factor : constantes",
"factor : llamada_funcion",
"factor : prefijado",
"factor : lambda_expr",
"factor : trunc",
"llamada_funcion : IDENTIFICADOR '(' lista_argumentos ')'",
"lista_argumentos : argumento",
"lista_argumentos : lista_argumentos ',' argumento",
"argumento : expresion FLECHA IDENTIFICADOR",
"argumento : expresion",
"argumento : error_argumento",
"error_argumento : expresion FLECHA",
"trunc : TRUNC '(' expresion ')'",
"trunc : TRUNC '(' expresion error",
"trunc : TRUNC '(' ')'",
"trunc : TRUNC expresion ')'",
"trunc : TRUNC '(' error ')'",
"trunc : error_trunc",
"error_trunc : TRUNC ';'",
"lambda_expr : inicio_lambda fin_lambda",
"inicio_lambda : '(' tipo IDENTIFICADOR ')' '{'",
"fin_lambda : lista_sentencias '}'",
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
"bloque : ejecutable ';'",
"bloque : '{' lista_sentencias_ejecutables '}'",
"bloque : error_bloque",
"lista_sentencias_ejecutables : lista_sentencias_ejecutables ejecutable ';'",
"lista_sentencias_ejecutables : ejecutable ';'",
"lista_sentencias_ejecutables : lista_sentencias_ejecutables ejecutable error",
"error_bloque : '{' '}'",
"error_bloque : '{' declarativa '}'",
"constantes : constante",
"constantes : '-' constante",
"constante : ENTERO_I",
"constante : FLOAT_F",
};

//#line 1204 ".\Gramitica.y"
	private AnalizadorLexico a_lexico;
	private int zona_funcion = 0;
	private Map<String, Boolean> mapaRetornos = new HashMap<>();
	public Parser(AnalizadorLexico a_lexico){
        this.a_lexico = a_lexico;
    }


//#line 633 "Parser.java"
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
//#line 62 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el nombre del programa ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 5:
//#line 63 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta la primer '{' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 6:
//#line 64 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta la ultima '}' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 7:
//#line 65 ".\Gramitica.y"
{ System.err.println("Error sintactico : Faltan las '{' '}' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 8:
//#line 69 ".\Gramitica.y"
{
                                                                                                                            /* Propagamos si se garantiza retorno: (Anterior || Actual)*/
                                                                                                                            boolean anterior = (val_peek(1).obj instanceof Boolean) ? (Boolean)val_peek(1).obj : false;
                                                                                                                            boolean actual = (val_peek(0).obj instanceof Boolean) ? (Boolean)val_peek(0).obj : false;
                                                                                                                            yyval.obj = anterior || actual;
                                                                                                                        }
break;
case 9:
//#line 76 ".\Gramitica.y"
{
                                                                                                                            yyval.obj = (val_peek(0).obj instanceof Boolean) ? (Boolean)val_peek(0).obj : false;
                                                                                                                        }
break;
case 10:
//#line 81 ".\Gramitica.y"
{ yyval.obj = false; }
break;
case 11:
//#line 82 ".\Gramitica.y"
{ yyval.obj = (val_peek(1).obj instanceof Boolean) ? val_peek(1).obj : false; }
break;
case 12:
//#line 83 ".\Gramitica.y"
{ System.err.println("Error sintactico : Faltan el ; en la sentencia ejecutable( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; yyval.obj = false; }
break;
case 14:
//#line 89 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta ';' en la declaracion (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 16:
//#line 91 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta ';' en la declaracion de funcion (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 18:
//#line 100 ".\Gramitica.y"
{
                                                                                                                             EntradaTablaSimbolos entrada = (EntradaTablaSimbolos) val_peek(0).obj;
                                                                                                                             if (entrada != null){
                                                                                                                                /* Creamos la clave con el lexama y el ambiente actual*/
                                                                                                                                String clave = (String) entrada.getLexema() + ":" + ManejadorAmbitos.getInstance().getAmbitoActual();
                                                                                                                                /* Primero se fija si existe en la tabla de simbolos*/
                                                                                                                                if (TablaSimbolo.getInstance().contiene(clave)){
                                                                                                                                    /*Si existe se fija si el ambito es el mismo*/
                                                                                                                                    if (Objects.equals(TablaSimbolo.getInstance().get(clave).getAmbito(), ManejadorAmbitos.getInstance().getAmbitoActual())){
                                                                                                                                        System.err.println("Error semantico: Intentaste declarar una variable que ya esta declarada en ese ambito (Linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                        yynerrs++;
                                                                                                                                    }else{  /* Si no es el mismo se agrega a la tabla de simbolos*/
                                                                                                                                        entrada.setAmbito(ManejadorAmbitos.getInstance().getAmbitoActual());
                                                                                                                                        entrada.setTipo("int");
                                                                                                                                        entrada.setUso("variable");
                                                                                                                                        TablaSimbolo.getInstance().agregarSimbolo(clave , entrada);
                                                                                                                                    }
                                                                                                                                }else{  /* Si no existia esa entrada se agrega*/
                                                                                                                                    entrada.setAmbito(ManejadorAmbitos.getInstance().getAmbitoActual());
                                                                                                                                    entrada.setTipo("int");
                                                                                                                                    entrada.setUso("variable");
                                                                                                                                    TablaSimbolo.getInstance().agregarSimbolo(clave , entrada);
                                                                                                                                }
                                                                                                                             }
                                                                                                                             OperandoPuntero op_puntero= new OperandoPuntero(entrada);
                                                                                                                             Operando[] resultado = {op_puntero};
                                                                                                                             yyval.obj = resultado;
                                                                                                                        }
break;
case 19:
//#line 129 ".\Gramitica.y"
{
                                                                                                                             EntradaTablaSimbolos entrada = (EntradaTablaSimbolos) val_peek(0).obj;
                                                                                                                             OperandoPuntero op1= new OperandoPuntero(entrada);
                                                                                                                             Operando[] arr_var = {op1};
                                                                                                                             Operando[] acumulada = (Operando[]) val_peek(2).obj;
                                                                                                                             entrada.setAmbito(ManejadorAmbitos.getInstance().getAmbitoActual());
                                                                                                                             Operando[] resultado = new Operando[acumulada.length+1];
                                                                                                                             if (entrada != null){
                                                                                                                                /* Creamos la clave con el lexama y el ambiente actual*/
                                                                                                                                String clave = (String) entrada.getLexema() + ":" + ManejadorAmbitos.getInstance().getAmbitoActual();
                                                                                                                                /* Primero se fija si existe en la tabla de simbolos*/
                                                                                                                                if (TablaSimbolo.getInstance().contiene(clave)){
                                                                                                                                    /*Si existe se fija si el ambito es el mismo*/
                                                                                                                                    if (Objects.equals(TablaSimbolo.getInstance().get(clave).getAmbito(), ManejadorAmbitos.getInstance().getAmbitoActual())){
                                                                                                                                        System.err.println("Error semantico: Intentaste declarar una variable que ya esta declarada en ese ambito (Linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                        yynerrs++;
                                                                                                                                        yyval.obj = acumulada;
                                                                                                                                    }else{  /* Si no es el mismo se agrega a la tabla de simbolos*/
                                                                                                                                        entrada.setAmbito(ManejadorAmbitos.getInstance().getAmbitoActual());
                                                                                                                                        entrada.setTipo("int");
                                                                                                                                        entrada.setUso("variable");
                                                                                                                                        TablaSimbolo.getInstance().agregarSimbolo(clave , entrada);
                                                                                                                                        System.arraycopy(acumulada, 0, resultado, 0, acumulada.length);
                                                                                                                                        resultado[acumulada.length] = op1;
                                                                                                                                        yyval.obj = resultado;
                                                                                                                                    }
                                                                                                                                }else{  /* Si no existia esa entrada se agrega*/
                                                                                                                                    entrada.setAmbito(ManejadorAmbitos.getInstance().getAmbitoActual());
                                                                                                                                    entrada.setTipo("int");
                                                                                                                                    entrada.setUso("variable");
                                                                                                                                    TablaSimbolo.getInstance().agregarSimbolo(clave , entrada);
                                                                                                                                    System.arraycopy(acumulada, 0, resultado, 0, acumulada.length);
                                                                                                                                    resultado[acumulada.length] = op1;
                                                                                                                                    yyval.obj = resultado;
                                                                                                                                }
                                                                                                                             }
                                                                                                                        }
break;
case 20:
//#line 166 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta la ',' y/o ';' en la declaración de variables (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 21:
//#line 169 ".\Gramitica.y"
{ System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Declaracion detectada"); }
break;
case 22:
//#line 170 ".\Gramitica.y"
{ System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Declaracion Prefija detectada"); }
break;
case 23:
//#line 173 ".\Gramitica.y"
{
                                                                                                                            EntradaTablaSimbolos identificador = (EntradaTablaSimbolos) val_peek(0).obj;
                                                                                                                            EntradaTablaSimbolos prefijo = (EntradaTablaSimbolos) val_peek(2).obj;
                                                                                                                            TablaSimbolo tablaSimbolo = TablaSimbolo.getInstance();
                                                                                                                            ManejadorAmbitos manejadorAmbitos = ManejadorAmbitos.getInstance();
                                                                                                                            String ambito = manejadorAmbitos.ambitoMasCercanoPrefijado(prefijo.getLexema().toString());
                                                                                                                            if (ambito != null){
                                                                                                                                EntradaTablaSimbolos entradaBuscada = tablaSimbolo.get(identificador.getLexema().toString() + ":" + ambito);
                                                                                                                                if (entradaBuscada != null){
                                                                                                                                    yyval.obj = entradaBuscada;
                                                                                                                                } else{
                                                                                                                                    yyval.obj = null;
                                                                                                                                    System.err.println("Error semantico: No se encuentra la variable " + identificador.getLexema().toString() + " en el ambito "+prefijo.getLexema().toString()+" ( línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                yyval.obj = null;
                                                                                                                                System.err.println("Error semantico: No se encuentra el ambito "  + prefijo.getLexema().toString() +  " ( línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;
                                                                                                                            }
                                                                                                                        }
break;
case 24:
//#line 196 ".\Gramitica.y"
{
                                                                                                                            String ambitoActual = ManejadorAmbitos.getInstance().getAmbitoActual();
                                                                                                                            EntradaTablaSimbolos entrada = TablaSimbolo.getInstance().get(val_peek(1).sval + ":" + ambitoActual);
                                                                                                                            if (entrada != null) {
                                                                                                                                entrada.setCantParametros(val_peek(0).ival);
                                                                                                                            }
                                                                                                                            ManejadorTerceto.getInstance().nuevo(val_peek(1).sval + "_END", null, null);
                                                                                                                        }
break;
case 25:
//#line 205 ".\Gramitica.y"
{
                                                                                                                             EntradaTablaSimbolos entrada = (EntradaTablaSimbolos) val_peek(1).obj;
                                                                                                                             if (entrada != null){
                                                                                                                                /* Aca creamos la clave con el lexama y el ambito*/
                                                                                                                                String clave = (String) entrada.getLexema() + ":" + ManejadorAmbitos.getInstance().getAmbitoActual();
                                                                                                                                /* Primero se fija si existe en la tabla de simbolos*/
                                                                                                                                if (TablaSimbolo.getInstance().contiene(clave)){
                                                                                                                                    /* Si existe se fija si el ambito es el mismo*/
                                                                                                                                    if (Objects.equals(TablaSimbolo.getInstance().get(clave).getAmbito(), ManejadorAmbitos.getInstance().getAmbitoActual())){
                                                                                                                                        System.err.println("Error semantico: Intentaste declarar una funcion que ya esta declarada en ese ambito" + " ( línea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                        yynerrs++;
                                                                                                                                    }else{  /* Si no es el mismo ambito y existe en la tabla se agrega a la tabla de simbolos*/
                                                                                                                                        String ambitoActual = ManejadorAmbitos.getInstance().getAmbitoActual();
                                                                                                                                        entrada.setTipo("int");
                                                                                                                                        entrada.setUso("funcion");
                                                                                                                                        entrada.setAmbito(ManejadorAmbitos.getInstance().getAmbitoActual());
                                                                                                                                        TablaSimbolo.getInstance().agregarSimbolo(clave , entrada);
                                                                                                                                        ManejadorAmbitos.getInstance().nuevoAmbito(ambitoActual + ":" + (String) entrada.getLexema());
                                                                                                                                        ManejadorTerceto.getInstance().nuevo(entrada.getLexema().toString(), null, null);
                                                                                                                                        zona_funcion++;
                                                                                                                                        yyval.sval = entrada.getLexema().toString();
                                                                                                                                    }
                                                                                                                                }else{ /* Si no existia esa entrada se agrega*/
                                                                                                                                    String ambitoActual = ManejadorAmbitos.getInstance().getAmbitoActual();
                                                                                                                                    entrada.setAmbito(ManejadorAmbitos.getInstance().getAmbitoActual());
                                                                                                                                    entrada.setTipo("int");
                                                                                                                                    entrada.setUso("funcion");
                                                                                                                                    TablaSimbolo.getInstance().agregarSimbolo(clave , entrada);
                                                                                                                                    ManejadorAmbitos.getInstance().nuevoAmbito(ambitoActual + ":" + (String) entrada.getLexema());
                                                                                                                                    ManejadorTerceto.getInstance().nuevo(entrada.getLexema().toString(), null, null);
                                                                                                                                    zona_funcion++;
                                                                                                                                    yyval.sval = entrada.getLexema().toString();
                                                                                                                                }
                                                                                                                             }
                                                                                                                        }
break;
case 26:
//#line 240 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 27:
//#line 241 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta el tipo en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 28:
//#line 245 ".\Gramitica.y"
{
                                                                                                                            String ambitoActual = ManejadorAmbitos.getInstance().getAmbitoActual();
                                                                                                                            yyval.ival = TablaSimbolo.getInstance().getCantidadParametros(ambitoActual);

                                                                                                                            /* Se chequea que haya al menos un retorno*/
                                                                                                                            boolean retornoGarantizado = (val_peek(1).obj instanceof Boolean) ? (Boolean)val_peek(1).obj : false;
                                                                                                                            if (!retornoGarantizado) {
                                                                                                                                 System.err.println("Error semantico: La función '" + ambitoActual + "' tiene caminos que no retornan valor (Linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                 yynerrs++;
                                                                                                                            }
                                                                                                                            zona_funcion--;
                                                                                                                            ManejadorAmbitos.getInstance().cerrarAmbito();
                                                                                                                        }
break;
case 29:
//#line 258 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta ')' en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 30:
//#line 259 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta '{' en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 31:
//#line 260 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta '}' en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 34:
//#line 268 ".\Gramitica.y"
{
                                                                                                                            EntradaTablaSimbolos entrada = (EntradaTablaSimbolos) val_peek(0).obj;
                                                                                                                             if (entrada != null){
                                                                                                                                entrada.setUso("parametro");
                                                                                                                                entrada.setTipo("int");
                                                                                                                                entrada.setTipoParametro("copia");
                                                                                                                                /* Creamos la clave con el lexema y el ambito actual*/
                                                                                                                                String clave = (String) entrada.getLexema() + ":" + ManejadorAmbitos.getInstance().getAmbitoActual();
                                                                                                                                /* Primero se fija si existe en la tabla de simbolos*/
                                                                                                                                if (TablaSimbolo.getInstance().contiene(clave)){
                                                                                                                                    /* Si existe se fija si el ambito es el mismo*/
                                                                                                                                    if (Objects.equals(TablaSimbolo.getInstance().get(clave).getAmbito(), ManejadorAmbitos.getInstance().getAmbitoActual())){
                                                                                                                                        System.err.println("Error semantico: Intentaste declarar una variable que ya esta declarada en ese ambito (Linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                        yynerrs++;
                                                                                                                                    }else{ /* Si no es el mismo se agrega a la tabla de simbolos*/
                                                                                                                                        entrada.setAmbito(ManejadorAmbitos.getInstance().getAmbitoActual());
                                                                                                                                        TablaSimbolo.getInstance().agregarSimbolo(clave , entrada);
                                                                                                                                    }
                                                                                                                                }else{ /* Si no existia esa entrada se agrega*/
                                                                                                                                    entrada.setAmbito(ManejadorAmbitos.getInstance().getAmbitoActual());
                                                                                                                                    TablaSimbolo.getInstance().agregarSimbolo(clave , entrada);

                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
break;
case 35:
//#line 294 ".\Gramitica.y"
{
                                                                                                                             EntradaTablaSimbolos entrada = (EntradaTablaSimbolos) val_peek(0).obj;
                                                                                                                             if (entrada != null){
                                                                                                                                entrada.setUso("parametro");
                                                                                                                                entrada.setTipo("int");
                                                                                                                                entrada.setTipoParametro("copia-resultado");
                                                                                                                                /* Creamos la clave con el lexema y el ambito actual*/
                                                                                                                                String clave = (String) entrada.getLexema() + ":" + ManejadorAmbitos.getInstance().getAmbitoActual();
                                                                                                                                /* Primero se fija si existe en la tabla de simbolos*/
                                                                                                                                if (TablaSimbolo.getInstance().contiene(clave)){
                                                                                                                                    /* Si existe se fija si el ambito es el mismo*/
                                                                                                                                    if (Objects.equals(TablaSimbolo.getInstance().get(clave).getAmbito(), ManejadorAmbitos.getInstance().getAmbitoActual())){
                                                                                                                                        System.err.println("Error semantico: Intentaste declarar una variable que ya esta declarada en ese ambito ( Linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                        yynerrs++;
                                                                                                                                    }else{ /* Si no es el mismo se agrega a la tabla de simbolos*/
                                                                                                                                        entrada.setAmbito(ManejadorAmbitos.getInstance().getAmbitoActual());
                                                                                                                                        TablaSimbolo.getInstance().agregarSimbolo(clave , entrada);
                                                                                                                                    }
                                                                                                                                }else{ /* Si no existia esa entrada se agrega*/
                                                                                                                                    entrada.setAmbito(ManejadorAmbitos.getInstance().getAmbitoActual());
                                                                                                                                    TablaSimbolo.getInstance().agregarSimbolo(clave , entrada);
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
break;
case 36:
//#line 319 ".\Gramitica.y"
{
                                                                                                                            EntradaTablaSimbolos identificador = (EntradaTablaSimbolos) val_peek(0).obj;
                                                                                                                            TablaSimbolo tablaSimbolo = TablaSimbolo.getInstance();
                                                                                                                            ManejadorAmbitos manejadorAmbitos = ManejadorAmbitos.getInstance();
                                                                                                                            identificador.setUso("parametro");
                                                                                                                            identificador.setTipoParametro("lambda");
                                                                                                                            identificador.setTipo("lambda");
                                                                                                                            String clave = (String) identificador.getLexema() + ":" + manejadorAmbitos.getAmbitoActual();
                                                                                                                            if (tablaSimbolo.contiene(clave)){
                                                                                                                                if (Objects.equals(tablaSimbolo.get(clave).getAmbito(), manejadorAmbitos.getAmbitoActual())){
                                                                                                                                    System.err.println("Error semantico: Intentaste declarar una variable que ya esta declarada en ese ambito ( Linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                    yynerrs++;
                                                                                                                                } else{
                                                                                                                                    identificador.setAmbito(manejadorAmbitos.getAmbitoActual());
                                                                                                                                    tablaSimbolo.agregarSimbolo(clave, identificador);
                                                                                                                                }
                                                                                                                            } else{
                                                                                                                                identificador.setAmbito(manejadorAmbitos.getAmbitoActual());
                                                                                                                                tablaSimbolo.agregarSimbolo(clave, identificador);
                                                                                                                                }
                                                                                                                        }
break;
case 39:
//#line 344 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre del parámetro (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 40:
//#line 345 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre del parámetro con CR (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 41:
//#line 346 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre del parámetro lambda (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 42:
//#line 349 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta el tipo del parámetro (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 43:
//#line 350 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta el tipo del parámetro lambda (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 44:
//#line 354 ".\Gramitica.y"
{ yyval.obj = false; }
break;
case 45:
//#line 355 ".\Gramitica.y"
{ yyval.obj = val_peek(0).obj; }
break;
case 46:
//#line 356 ".\Gramitica.y"
{ yyval.obj = false; }
break;
case 47:
//#line 357 ".\Gramitica.y"
{ yyval.obj = false; }
break;
case 48:
//#line 358 ".\Gramitica.y"
{ yyval.obj = true; }
break;
case 49:
//#line 362 ".\Gramitica.y"
{
                                                                                                                            EntradaTablaSimbolos identificador = (EntradaTablaSimbolos) val_peek(2).obj;
                                                                                                                            if (identificador != null){
                                                                                                                                identificador.setTipo("int");
                                                                                                                                String lex = (String) identificador.getLexema();
                                                                                                                                String ambito = ManejadorAmbitos.getInstance().getAmbitoActual();
                                                                                                                                String clave = lex + ":" + ambito;
                                                                                                                                /* Busco si existe la entrada*/
                                                                                                                                EntradaTablaSimbolos entrada_existente = TablaSimbolo.getInstance().get(clave);
                                                                                                                                if (entrada_existente != null || ManejadorAmbitos.getInstance().ambitoMasCercano(lex) != null){
                                                                                                                                    /* Si no existe el ID en el ambito actual*/
                                                                                                                                    /*Y aca la meto en el operador 1 del terceto*/
                                                                                                                                    Operando op1 = new OperandoPuntero(identificador);
                                                                                                                                    /*Para la expresion hay que tomar lo que nos de "expresion" que como viene de abajo lo puedo obligar a que traiga un objeto de tipo Operando*/
                                                                                                                                    Operando op2 = (Operando) val_peek(0).obj;
                                                                                                                                    /*Por ultimo creo el terceto nuevo*/
                                                                                                                                    ManejadorTerceto manejadorTerceto = ManejadorTerceto.getInstance();
                                                                                                                                    int int_terceto = manejadorTerceto.nuevo(":=",op1,op2);
                                                                                                                                    Operando resultado = new OperandoTerceto(int_terceto);
                                                                                                                                    Terceto terceto = ManejadorTerceto.getInstance().getTerceto(int_terceto);
                                                                                                                                    if (terceto != null){
                                                                                                                                        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación detectada: ");
                                                                                                                                    }
                                                                                                                                    else {
                                                                                                                                        System.err.println( "Error semantico: Los tipos no son compatibles ( linea " + AnalizadorLexico.getcontador_lineas().get() + " )");
                                                                                                                                        yynerrs++;
                                                                                                                                    }
                                                                                                                                }else{
                                                                                                                                    System.err.println("Error semantico: La variable a la que se quiere asignar no esta dentro del alcance o no esta definida ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                        yynerrs++;
                                                                                                                                }
                                                                                                                            }else{
                                                                                                                                System.err.println("Error semantico: La variable a la que se quiere asignar no esta dentro del alcance o no esta definida ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                yynerrs++;
                                                                                                                            }
                                                                                                                        }
break;
case 50:
//#line 399 ".\Gramitica.y"
{
                                                                                                                            EntradaTablaSimbolos entrada_existente = (EntradaTablaSimbolos) val_peek(2).obj;
                                                                                                                            if (entrada_existente != null){
                                                                                                                                /*Y aca la meto en el operador 1 del terceto*/
                                                                                                                                Operando op1 = new OperandoPuntero(entrada_existente);
                                                                                                                                /*Para la expresion hay que tomar lo que nos de "expresion" que como viene de abajo lo puedo obligar a que traiga un objeto de tipo Operando*/
                                                                                                                                Operando op2 = (Operando) val_peek(0).obj;
                                                                                                                                /*Por ultimo creo el terceto nuevo*/
                                                                                                                                ManejadorTerceto manejadorTerceto = ManejadorTerceto.getInstance();
                                                                                                                                int int_terceto = manejadorTerceto.nuevo(":=",op1,op2);
                                                                                                                                Operando resultado = new OperandoTerceto(int_terceto);
                                                                                                                                Terceto terceto = ManejadorTerceto.getInstance().getTerceto(int_terceto);
                                                                                                                                if (terceto != null){
                                                                                                                                    System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación prefijada detectada: ");
                                                                                                                                }
                                                                                                                                else {
                                                                                                                                    System.err.println( "Error semantico: Los tipos no son compatibles ( linea " + AnalizadorLexico.getcontador_lineas().get() + " )");
                                                                                                                                    yynerrs++;
                                                                                                                                }
                                                                                                                            }
                                                                                                                            else{
                                                                                                                                System.err.println( "Error sintactico: La variable a la que se quiere asignar no esta dentro del alcance o no esta definida ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                yynerrs++;
                                                                                                                            }
                                                                                                                        }
break;
case 51:
//#line 425 ".\Gramitica.y"
{
                                                                                                                            System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación múltiple detectada");
                                                                                                                            /*Esto a chequear completamente.*/
                                                                                                                            Operando[] arr_identificadores = (Operando[]) val_peek(2).obj;
                                                                                                                            Operando[] arr_constantes = (Operando[]) val_peek(0).obj;
                                                                                                                            ManejadorTerceto manejador = ManejadorTerceto.getInstance();
                                                                                                                            if (arr_identificadores.length >= arr_constantes.length){
                                                                                                                                for (int i = 0; i<arr_identificadores.length; i++){
                                                                                                                                    if (arr_constantes.length > i){
                                                                                                                                        if (arr_identificadores[i].toString() != "null"){
                                                                                                                                            ManejadorTerceto manejadorTerceto = ManejadorTerceto.getInstance();
                                                                                                                                            int int_terceto = manejadorTerceto.nuevo("=",arr_identificadores[i],arr_constantes[i]);
                                                                                                                                            Operando resultado = new OperandoTerceto(int_terceto);
                                                                                                                                            Terceto terceto = ManejadorTerceto.getInstance().getTerceto(int_terceto);
                                                                                                                                            /*Si el terceto que le pediste al manejador no existe, es que no se agrego porque los tipos eran imcompatibles*/
                                                                                                                                            if (terceto != null){
                                                                                                                                                System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación multiple detectada: ");
                                                                                                                                            }
                                                                                                                                                else {
                                                                                                                                                    System.err.println( "Error semantico: Los tipos no son compatibles en la asignacion multiple ( linea " + AnalizadorLexico.getcontador_lineas().get() + " )");
                                                                                                                                                    yynerrs++;
                                                                                                                                                }
                                                                                                                                        }
                                                                                                                                    }else{
                                                                                                                                        manejador.nuevo("=",arr_identificadores[i],new OperandoString("0"));
                                                                                                                                        System.out.println("WARNING: hay menos elementos del lado derecha en la asignacion multiple");
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }else{
                                                                                                                                System.err.println("Error sintanctico: Hay mas constantes que variables ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                yynerrs++;
                                                                                                                            }
                                                                                                                        }
break;
case 52:
//#line 458 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta la expresión en la asignación (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 53:
//#line 459 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta el IDENTIFICADOR en la asignación (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 54:
//#line 460 ".\Gramitica.y"
{ System.err.println("Error sintáctico: No se puede asignar en una declaracion (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 55:
//#line 464 ".\Gramitica.y"
{
                                                                                                                            Operando op_puntero= (Operando) val_peek(0).obj;
                                                                                                                            Operando[] resultado = {op_puntero};
                                                                                                                            yyval.obj = resultado;
                                                                                                                        }
break;
case 56:
//#line 470 ".\Gramitica.y"
{
                                                                                                                            Operando[] acumulada = (Operando[]) val_peek(2).obj;
                                                                                                                            Operando entrada = (Operando) val_peek(0).obj;
                                                                                                                            Operando[] resultado = new Operando[acumulada.length+1];
                                                                                                                            System.arraycopy(acumulada, 0, resultado, 0, acumulada.length);
                                                                                                                            resultado[acumulada.length] = entrada;
                                                                                                                            yyval.obj = resultado;
                                                                                                                        }
break;
case 57:
//#line 478 ".\Gramitica.y"
{ System.err.println("Error sintactico : Faltan , entre las constantes( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 58:
//#line 482 ".\Gramitica.y"
{
                                                                                                                             EntradaTablaSimbolos identificador = (EntradaTablaSimbolos) val_peek(0).obj;
                                                                                                                             if (identificador != null){
                                                                                                                                String lex = (String) identificador.getLexema();
                                                                                                                                String ambito = ManejadorAmbitos.getInstance().getAmbitoActual();
                                                                                                                                String clave = lex + ":" + ambito;
                                                                                                                                EntradaTablaSimbolos entrada_existente = TablaSimbolo.getInstance().get(clave);
                                                                                                                                if (entrada_existente != null || ManejadorAmbitos.getInstance().ambitoMasCercano(lex)!= null){
                                                                                                                                    /*Si existe la variable en el ambito devuelvo un arreglo con un solo elemento que luego se unira al acumulado de la lista*/

                                                                                                                                    /*Aca sabemos que todos los identificadores que reconozcamos van a ser de tipo entero*/
                                                                                                                                    identificador.setTipo("int");
                                                                                                                                    OperandoPuntero op_puntero= new OperandoPuntero(identificador);
                                                                                                                                    Operando[] resultado = {op_puntero};
                                                                                                                                    yyval.obj = resultado;
                                                                                                                                }else{
                                                                                                                                    System.err.println("Error semantico: La variable a la que se quiere asignar no esta dentro del alcance o no esta definida ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                    OperandoString res = new OperandoString("null");
                                                                                                                                    Operando[] resultado = {res};
                                                                                                                                    yyval.obj = resultado;
                                                                                                                                    yynerrs++;
                                                                                                                                    }
                                                                                                                             }else{
                                                                                                                                System.err.println("Error semantico: La variable a la que se quiere asignar no esta dentro del alcance o no esta definida ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                OperandoString res = new OperandoString("null");
                                                                                                                                Operando[] resultado = {res};
                                                                                                                                yyval.obj = resultado;
                                                                                                                                yynerrs++;
                                                                                                                             }
                                                                                                                        }
break;
case 59:
//#line 513 ".\Gramitica.y"
{
                                                                                                                             Operando[] acumulada = (Operando[]) val_peek(2).obj;
                                                                                                                             EntradaTablaSimbolos identificador = (EntradaTablaSimbolos) val_peek(0).obj;
                                                                                                                             if (identificador != null){
                                                                                                                                identificador.setTipo("int");
                                                                                                                                String lex = (String) identificador.getLexema();
                                                                                                                                String ambito = ManejadorAmbitos.getInstance().getAmbitoActual();
                                                                                                                                String clave = lex + ":" + ambito;
                                                                                                                                EntradaTablaSimbolos entrada_existente = TablaSimbolo.getInstance().get(clave);
                                                                                                                                if (entrada_existente != null || ManejadorAmbitos.getInstance().ambitoMasCercano(lex)!= null){
                                                                                                                                    /*Si existe la variable en el ambito devuelvo un arreglo con un solo elemento que luego se unira al acumulado de la lista*/
                                                                                                                                    OperandoPuntero op_puntero = new OperandoPuntero(identificador);
                                                                                                                                    Operando[] resultado = new Operando[acumulada.length+1];
                                                                                                                                    System.arraycopy(acumulada, 0, resultado, 0, acumulada.length);
                                                                                                                                    resultado[acumulada.length] = op_puntero;
                                                                                                                                    yyval.obj = resultado;
                                                                                                                                }else{
                                                                                                                                    System.err.println("Error semantico: La variable a la que se quiere asignar no esta dentro del alcance o no esta definida ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                    OperandoString res = new OperandoString("null");
                                                                                                                                    Operando[] resultado = {res};
                                                                                                                                    yyval.obj = resultado;
                                                                                                                                    yynerrs++;
                                                                                                                             }
                                                                                                                             }else{
                                                                                                                                System.err.println("Error semantico: La variable a la que se quiere asignar no esta dentro del alcance o no esta definida ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                OperandoString res = new OperandoString("null");
                                                                                                                                Operando[] resultado = {res};
                                                                                                                                yyval.obj = resultado;
                                                                                                                                yynerrs++;
                                                                                                                             }
                                                                                                                        }
break;
case 60:
//#line 547 ".\Gramitica.y"
{
                                                                                                                            System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF-ELSE detectada");
                                                                                                                            ManejadorTerceto.getInstance().completarSalto(true,val_peek(4).ival,val_peek(2).ival + 1);
                                                                                                                            ManejadorTerceto.getInstance().completarSalto(false,val_peek(2).ival,ManejadorTerceto.getInstance().getProx());

                                                                                                                            /* --- VALIDACIÓN DE FLUJO ---*/
                                                                                                                            /* Chequeamos si las ramas garantizan retorno*/
                                                                                                                            boolean ramaIf = (val_peek(3).obj instanceof Boolean) ? (Boolean)val_peek(3).obj : false;
                                                                                                                            boolean ramaElse = (val_peek(1).obj instanceof Boolean) ? (Boolean)val_peek(1).obj : false;

                                                                                                                            /* La estructura completa garantiza retorno SOLO SI ambas ramas lo hacen*/
                                                                                                                            yyval.obj = ramaIf && ramaElse;
                                                                                                                        }
break;
case 61:
//#line 561 ".\Gramitica.y"
{
                                                                                                                            System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF detectada");
                                                                                                                            ManejadorTerceto.getInstance().completarSalto(true,val_peek(2).ival,ManejadorTerceto.getInstance().getProx());

                                                                                                                            /* Un IF solo NUNCA garantiza retorno completo (porque puede no entrar)*/
                                                                                                                            yyval.obj = false;
                                                                                                                        }
break;
case 62:
//#line 568 ".\Gramitica.y"
{ yyval.obj = false; }
break;
case 63:
//#line 571 ".\Gramitica.y"
{ yyval.ival = ManejadorTerceto.getInstance().nuevo("BI",null,null); }
break;
case 65:
//#line 576 ".\Gramitica.y"
{
                                                                                                                            /*Si se llamo esta regla es porque hay un if*/
                                                                                                                            Operando op1 = (Operando) val_peek(1).obj;
                                                                                                                            yyval.ival = ManejadorTerceto.getInstance().nuevo("BF", op1, null);
                                                                                                                        }
break;
case 66:
//#line 581 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el '(' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 67:
//#line 582 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el ')' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 68:
//#line 583 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta los parentesis en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 69:
//#line 586 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el ENDIF en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 70:
//#line 587 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el ENDIF en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 71:
//#line 591 ".\Gramitica.y"
{
                                                                                                                          ManejadorTerceto manejadorTerceto = ManejadorTerceto.getInstance();
                                                                                                                          Operando op1 = (Operando) val_peek(1).obj;
                                                                                                                          OperandoPuntero identificador_op = new OperandoPuntero(TablaSimbolo.getInstance().get(val_peek(1).sval));
                                                                                                                          int id_suma = manejadorTerceto.nuevo("+",identificador_op, new OperandoString("1"));
                                                                                                                          manejadorTerceto.nuevo(":=", identificador_op, new OperandoTerceto(id_suma));
                                                                                                                          ManejadorTerceto.getInstance().nuevo("BI", op1, null);
                                                                                                                          ManejadorTerceto.getInstance().completarSalto(true, val_peek(1).ival, ManejadorTerceto.getInstance().getProx());
                                                                                                                        }
break;
case 72:
//#line 603 ".\Gramitica.y"
{
                                                                                                                            EntradaTablaSimbolos entrada1 = (EntradaTablaSimbolos) val_peek(3).obj;
                                                                                                                            EntradaTablaSimbolos entrada2 = (EntradaTablaSimbolos) val_peek(1).obj;
                                                                                                                            EntradaTablaSimbolos identificador = (EntradaTablaSimbolos) val_peek(5).obj;

                                                                                                                            ManejadorAmbitos manejadorAmbitos = ManejadorAmbitos.getInstance();
                                                                                                                            TablaSimbolo tablaSimbolo = TablaSimbolo.getInstance();
                                                                                                                            ManejadorTerceto manejadorTerceto = ManejadorTerceto.getInstance();
                                                                                                                            String lexema = identificador.getLexema().toString();
                                                                                                                            String ambito = manejadorAmbitos.ambitoMasCercano(lexema);

                                                                                                                            if (ambito != null) {
                                                                                                                                OperandoPuntero op1 = new OperandoPuntero(entrada1);
                                                                                                                                OperandoPuntero op2 = new OperandoPuntero(entrada2);
                                                                                                                                OperandoPuntero identificador_op = new OperandoPuntero(tablaSimbolo.get(lexema + ":" + ambito));

                                                                                                                                yyval.sval = lexema + ":" + ambito;
                                                                                                                                manejadorTerceto.nuevo(":=", identificador_op, op1);
                                                                                                                                if (Integer.parseInt(entrada1.getLexema().toString()) > Integer.parseInt(entrada2.getLexema().toString())){
                                                                                                                                    yyval.obj = new OperandoTerceto(manejadorTerceto.nuevo(">",identificador_op,op2)); /*A este valor es donde se tiene que volver cada vez que termine el ciclo*/
                                                                                                                                } else if(Integer.parseInt(entrada1.getLexema().toString()) < Integer.parseInt(entrada2.getLexema().toString())){
                                                                                                                                    yyval.obj = new OperandoTerceto(manejadorTerceto.nuevo("<",identificador_op,op2)); /*A este valor es donde se tiene que volver cada vez que termine el ciclo*/
                                                                                                                                } else {
                                                                                                                                    System.out.println("Warning: Las constantes en el ciclo son iguales, nunca se va a ejecutar ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                    yyval.obj = new OperandoTerceto(manejadorTerceto.nuevo("==",identificador_op,op2)); /*A este valor es donde se tiene que volver cada vez que termine el ciclo*/
                                                                                                                                }
                                                                                                                                Operando ope1 = (Operando) yyval.obj;
                                                                                                                                yyval.ival = manejadorTerceto.nuevo("BF", ope1, null);

                                                                                                                            } else {
                                                                                                                                System.err.println("Error semantico : El identificador pasado al for no existe en ese ambito ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;
                                                                                                                            }
                                                                                                                        }
break;
case 73:
//#line 636 ".\Gramitica.y"
{ System.err.println("Error sintactico : Faltan los ( ) en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 74:
//#line 637 ".\Gramitica.y"
{ System.err.println("Error sintactico : Faltan  ) en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;  }
break;
case 75:
//#line 638 ".\Gramitica.y"
{ System.err.println("Error sintactico : Faltan  ( en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 77:
//#line 642 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el IDENTIFICADOR en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;  }
break;
case 78:
//#line 643 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el FROM en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 79:
//#line 644 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta la primer constante en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;  }
break;
case 80:
//#line 645 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el TO en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;  }
break;
case 81:
//#line 646 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta la segunda constante en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 82:
//#line 647 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta algun elemento del FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 83:
//#line 651 ".\Gramitica.y"
{
                                                                                                                            System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de cadena detectada");
                                                                                                                            OperandoString cadena = new OperandoString(val_peek(1).sval);
                                                                                                                            ManejadorTerceto.getInstance().nuevo("print",cadena,null);
                                                                                                                        }
break;
case 84:
//#line 657 ".\Gramitica.y"
{
                                                                                                                            if (val_peek(1).obj != null){
                                                                                                                                Operando op1 = (Operando) val_peek(1).obj;
                                                                                                                                ManejadorTerceto.getInstance().nuevo("print",op1,null);
                                                                                                                                System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de expresión detectada");
                                                                                                                            }else{
                                                                                                                                System.err.println("Error semantico: Estas queriendo imprimir una variable o una expresion que contiene una variable que no existe o no esta definida en ese entorno ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                yynerrs++;
                                                                                                                            }
                                                                                                                        }
break;
case 86:
//#line 670 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el argumento en la impresion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 87:
//#line 674 ".\Gramitica.y"
{
                                                                                                                            if (zona_funcion > 0) {
                                                                                                                                if (val_peek(1).obj != null){
                                                                                                                                    String ambitoActual = ManejadorAmbitos.getInstance().getAmbitoActual();
                                                                                                                                     mapaRetornos.put(ambitoActual, true);
                                                                                                                                    Operando op1 = (Operando) val_peek(1).obj;
                                                                                                                                    ManejadorTerceto.getInstance().nuevo("return",op1,null);
                                                                                                                                    yyval.ival = 1;            /* Esto indica que el bloque de codigo tiene un return, lo usamos en el caso de que haya un if dentro de una funcion con un return y tengamos que chequear que en el else tambien tiene que haber un return*/

                                                                                                                                    System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia RETURN detectada");
                                                                                                                                }else{
                                                                                                                                    System.err.println("Error semantico: Estas queriendo retornar una variable o una expresion que contiene una variable que no existe o no esta definida en ese entorno ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                    yynerrs++;
                                                                                                                            }
                                                                                                                            } else {
                                                                                                                                System.err.println("Error semantico : Estas haciendo un retorno fuera de una funcion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                yynerrs++;
                                                                                                                            }
                                                                                                                        }
break;
case 88:
//#line 693 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el argumento en el retorno ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 89:
//#line 698 ".\Gramitica.y"
{
                                                                                                                            Operando op1 = (Operando) val_peek(2).obj;
                                                                                                                            Operando op2 = (Operando) val_peek(0).obj;
                                                                                                                            TablaCompatibilidad tablaComp = TablaCompatibilidad.getInstance();
                                                                                                                            ManejadorTerceto manejadorTerceto = ManejadorTerceto.getInstance();
                                                                                                                            int int_terceto = manejadorTerceto.nuevo("+",op1,op2);
                                                                                                                            Operando resultado = new OperandoTerceto(int_terceto);
                                                                                                                            Terceto terceto = ManejadorTerceto.getInstance().getTerceto(int_terceto);
                                                                                                                            if (terceto.getTipo() != "null"){
                                                                                                                                yyval = new ParserVal(resultado);
                                                                                                                            }
                                                                                                                            else{
                                                                                                                                System.err.println("Error semantico : Los tipos de la operacion son incompatibles ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;
                                                                                                                                yyval = null;
                                                                                                                            }
                                                                                                                        }
break;
case 90:
//#line 715 ".\Gramitica.y"
{
                                                                                                                            Operando op1 = (Operando) val_peek(2).obj;
                                                                                                                            Operando op2 = (Operando) val_peek(0).obj;
                                                                                                                            TablaCompatibilidad tablaComp = TablaCompatibilidad.getInstance();
                                                                                                                            ManejadorTerceto manejadorTerceto = ManejadorTerceto.getInstance();
                                                                                                                            int int_terceto = manejadorTerceto.nuevo("-",op1,op2);
                                                                                                                            Operando resultado = new OperandoTerceto(int_terceto);
                                                                                                                            Terceto terceto = ManejadorTerceto.getInstance().getTerceto(int_terceto);
                                                                                                                            if (terceto.getTipo() != "null"){
                                                                                                                                yyval = new ParserVal(resultado);
                                                                                                                            }
                                                                                                                            else{
                                                                                                                                System.err.println("Error semantico : Los tipos de la operacion son incompatibles ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;
                                                                                                                                yyval = null;
                                                                                                                            }
                                                                                                                        }
break;
case 91:
//#line 731 ".\Gramitica.y"
{ yyval = val_peek(0);}
break;
case 92:
//#line 732 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion de la derecha en el + ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 93:
//#line 733 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion de la derecha en el - ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 94:
//#line 734 ".\Gramitica.y"
{ System.err.println("Error sintactico: falta la expresión a la izquierda del '+' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 98:
//#line 743 ".\Gramitica.y"
{
                                                                                                                            Operando op1 = (Operando) val_peek(2).obj;
                                                                                                                            Operando op2 = (Operando) val_peek(0).obj;
                                                                                                                            TablaCompatibilidad tablaComp = TablaCompatibilidad.getInstance();
                                                                                                                            ManejadorTerceto manejadorTerceto = ManejadorTerceto.getInstance();
                                                                                                                            int int_terceto = manejadorTerceto.nuevo("*",op1,op2);
                                                                                                                            Operando resultado = new OperandoTerceto(int_terceto);
                                                                                                                            Terceto terceto = ManejadorTerceto.getInstance().getTerceto(int_terceto);
                                                                                                                            if (terceto.getTipo() != "null"){
                                                                                                                                yyval = new ParserVal(resultado);
                                                                                                                            }
                                                                                                                            else{
                                                                                                                                System.err.println("Error semantico : Los tipos de la operacion son incompatibles ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;
                                                                                                                                yyval = null;
                                                                                                                            }
                                                                                                                        }
break;
case 99:
//#line 760 ".\Gramitica.y"
{
                                                                                                                            Operando op1 = (Operando) val_peek(2).obj;
                                                                                                                            Operando op2 = (Operando) val_peek(0).obj;
                                                                                                                            TablaCompatibilidad tablaComp = TablaCompatibilidad.getInstance();
                                                                                                                            ManejadorTerceto manejadorTerceto = ManejadorTerceto.getInstance();
                                                                                                                            int int_terceto = manejadorTerceto.nuevo("/",op1,op2);
                                                                                                                            Operando resultado = new OperandoTerceto(int_terceto);
                                                                                                                            Terceto terceto = ManejadorTerceto.getInstance().getTerceto(int_terceto);
                                                                                                                            if (terceto.getTipo() != "null"){
                                                                                                                                yyval = new ParserVal(resultado);
                                                                                                                            }
                                                                                                                            else{
                                                                                                                                System.err.println("Error semantico : Los tipos de la operacion son incompatibles ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;
                                                                                                                                yyval = null;
                                                                                                                            }
                                                                                                                        }
break;
case 100:
//#line 776 ".\Gramitica.y"
{ yyval = val_peek(0);}
break;
case 101:
//#line 777 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el termino en el * ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 102:
//#line 778 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el termino en el / ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 103:
//#line 779 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta el término a la izquierda del '*' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 104:
//#line 780 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta el término a la izquierda del '/' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 105:
//#line 781 ".\Gramitica.y"
{ System.err.println("Error sintactico : Faltan los terminos en el * ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 106:
//#line 782 ".\Gramitica.y"
{ System.err.println("Error sintactico : Faltan los terminos en el / ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 107:
//#line 787 ".\Gramitica.y"
{
                                                                                                                            /*Aca agarras lo que te da la accion semantica en el yylval al detectar un identificador (osea una entrada a la tabla de simbolos) y la pones en*/
                                                                                                                            /*un nuevo objeto para construir con ese un operador para pasarlo arriba con $$*/
                                                                                                                            /*ANTES IGUAL VAMOS A CHEQUAR QUE EXISTA EN EL AMBITO Y EN LA TABLA DE SIMBOLOS*/

                                                                                                                            EntradaTablaSimbolos identificador = (EntradaTablaSimbolos) val_peek(0).obj;

                                                                                                                            if (identificador != null){
                                                                                                                                String lex = (String) identificador.getLexema();
                                                                                                                                String ambito = ManejadorAmbitos.getInstance().getAmbitoActual();
                                                                                                                                EntradaTablaSimbolos entrada_existente = TablaSimbolo.getInstance().get(lex +":"+ManejadorAmbitos.getInstance().ambitoMasCercano(lex));
                                                                                                                                /*Si esta en la tabla de simbolos (Con el mismo ambito) o esta en otro ambito del padre o abuelo...*/
                                                                                                                                if (entrada_existente != null || ManejadorAmbitos.getInstance().ambitoMasCercano(lex)!= null){
                                                                                                                                    OperandoPuntero resultado = new OperandoPuntero(entrada_existente);
                                                                                                                                    yyval = new ParserVal(resultado);
                                                                                                                                }else{
                                                                                                                                    yyval.obj = new OperandoString("Error");
                                                                                                                                    System.err.println("Error semantico : No se encuentra la variable "+lex+" en el ambito ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                    yynerrs++;
                                                                                                                                }
                                                                                                                            }
                                                                                                                            else{
                                                                                                                                yyval.obj = new OperandoString("Error");
                                                                                                                                System.err.println("Error semantico : No se encuentra la variable en el ambito ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                yynerrs++;
                                                                                                                            }
                                                                                                                        }
break;
case 113:
//#line 822 ".\Gramitica.y"
{
                                                                                                                            /*Traemos todas las cosas que necesitamos*/
                                                                                                                            EntradaTablaSimbolos nombreFuncion = (EntradaTablaSimbolos) val_peek(3).obj;
                                                                                                                            List<Operando[]> lista_args = (List<Operando[]>) val_peek(1).obj;
                                                                                                                            TablaSimbolo tablaSimbolo = TablaSimbolo.getInstance();
                                                                                                                            ManejadorAmbitos manejadorAmbitos = ManejadorAmbitos.getInstance();
                                                                                                                            ManejadorTerceto manejadorTerceto = ManejadorTerceto.getInstance();
                                                                                                                            String ambitoActual = manejadorAmbitos.getAmbitoActual();

                                                                                                                            if (nombreFuncion != null){
                                                                                                                                String lexemaFuncion = (String) nombreFuncion.getLexema();

                                                                                                                                /* Buscamos en qué ámbito vive la función realmente*/
                                                                                                                                String ambitoDefinicion = manejadorAmbitos.ambitoMasCercano(lexemaFuncion);

                                                                                                                                if (ambitoDefinicion == null) {
                                                                                                                                     System.err.println("Error semantico : La funcion " + lexemaFuncion + " no existe ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                     yynerrs++;
                                                                                                                                     yyval.obj = new OperandoString("Error");
                                                                                                                                }

                                                                                                                                EntradaTablaSimbolos entradaFuncion = tablaSimbolo.get(lexemaFuncion + ":" + ambitoDefinicion);

                                                                                                                                /* Caso de funcion*/
                                                                                                                                if (entradaFuncion != null && Objects.equals(entradaFuncion.getUso(), "funcion")){

                                                                                                                                    Operando op1 = new OperandoPuntero(entradaFuncion);
                                                                                                                                    String ambitoFuncion = ambitoDefinicion + ":" + lexemaFuncion;
                                                                                                                                    int cantParametrosPasados = 0;

                                                                                                                                    for (Operando[] par : lista_args){
                                                                                                                                        Operando opReal = par[0];
                                                                                                                                        Operando opFormal = par[1];

                                                                                                                                        /* Validacion de si se uso flecha*/
                                                                                                                                        if (opFormal == null) {
                                                                                                                                             System.err.println("Error sintactico : Las funciones requieren invocación con nombre (->) ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                             yynerrs++;
                                                                                                                                             continue;
                                                                                                                                        }

                                                                                                                                        /* Buscamos el parametro formal en el ambito de la funcion*/
                                                                                                                                        EntradaTablaSimbolos entradaFormal = tablaSimbolo.get(opFormal.toString() + ":" + ambitoFuncion);

                                                                                                                                        if (entradaFormal != null) {
                                                                                                                                            cantParametrosPasados++;
                                                                                                                                            opFormal = new OperandoPuntero(entradaFormal);

                                                                                                                                            /* Chequeo de Tipos*/
                                                                                                                                            /* Nota: opReal.getTipo() a veces devuelve null si es compleja, asegurate de tener el tipo*/
                                                                                                                                            if (!Objects.equals(entradaFormal.getTipo(), opReal.getTipo())){
                                                                                                                                                 System.err.println("Error semantico : Tipo incompatible en parametro " + entradaFormal.getLexema() + " ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                                 yynerrs++;
                                                                                                                                            }

                                                                                                                                            /* Generacion de Copia de Entrada*/
                                                                                                                                            if (Objects.equals(entradaFormal.getTipoParametro(), "copia") || Objects.equals(entradaFormal.getTipoParametro(), "lambda") ) {
                                                                                                                                                manejadorTerceto.nuevo(":=", opFormal, opReal);
                                                                                                                                            }

                                                                                                                                            /* Inicializamos el copia-resultado en 0*/
                                                                                                                                            if (Objects.equals(entradaFormal.getTipoParametro(), "copia-resultado")) {
                                                                                                                                                manejadorTerceto.nuevo(":=", opFormal, new OperandoString("0"));
                                                                                                                                            }

                                                                                                                                        } else {
                                                                                                                                            System.err.println("Error semantico : El parametro " + par[1].toString() + " no existe en la funcion " + lexemaFuncion + "  ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                            yynerrs++;
                                                                                                                                        }
                                                                                                                                    }

                                                                                                                                    /* Verificamos cantidad*/
                                                                                                                                    if(entradaFuncion.getCantParametros() != cantParametrosPasados){
                                                                                                                                         System.err.println("Error semantico : Cantidad de parametros incorrecta  ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                         yynerrs++;
                                                                                                                                    }

                                                                                                                                    /* Generar el CALL*/
                                                                                                                                    StringJoiner sj = new StringJoiner("-");
                                                                                                                                    for (Operando[] par : lista_args) {
                                                                                                                                        if (par[1] != null) sj.add(par[1].toString());
                                                                                                                                    }

                                                                                                                                    OperandoTerceto id_llamada = new OperandoTerceto(manejadorTerceto.nuevo("CALL", op1, new OperandoString(sj.toString())));
                                                                                                                                    System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Llamada a funcion detectada.");
                                                                                                                                    yyval.obj = id_llamada;

                                                                                                                                    /* Copia de Salida (copia-resultado)*/
                                                                                                                                    for (Operando[] par: lista_args){
                                                                                                                                        if (par[1] == null) continue;
                                                                                                                                        Operando opReal = par[0];
                                                                                                                                        Operando opFormal = new OperandoPuntero(tablaSimbolo.get(par[1].toString() + ":" + ambitoFuncion));
                                                                                                                                        EntradaTablaSimbolos entradaF = tablaSimbolo.get(par[1].toString() + ":" + ambitoFuncion);

                                                                                                                                        if (entradaF != null && Objects.equals(entradaF.getTipoParametro(), "copia-resultado")) {
                                                                                                                                            String amb = manejadorAmbitos.ambitoMasCercano(opReal.toString());
                                                                                                                                            EntradaTablaSimbolos entradaR = tablaSimbolo.get(opReal.toString() + ":" + amb);
                                                                                                                                            if (entradaR != null && Objects.equals(entradaR.getUso(), "variable")) {
                                                                                                                                                manejadorTerceto.nuevo(":=", opReal, opFormal);
                                                                                                                                            }else{
                                                                                                                                                System.err.println("Error sintactico : El parametro real debe ser una variable no una constante ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;
                                                                                                                                            }

                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }

                                                                                                                                /* llamada a lambda*/
                                                                                                                                /* Verificamos que sea un parametro de tipo "lambda"*/
                                                                                                                                else if (entradaFuncion != null && Objects.equals(entradaFuncion.getTipoParametro(), "lambda")){

                                                                                                                                    /* Nos fijamos que no tenga la flecha*/
                                                                                                                                    Operando[] primerArgumento = lista_args.get(0);
                                                                                                                                    if (primerArgumento[1] != null) {
                                                                                                                                        System.err.println("Error sintactico : Las lambdas se invocan posicionalmente, sin flecha (->)  ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                        yynerrs++;
                                                                                                                                    } else {
                                                                                                                                        Operando op1 = new OperandoPuntero(entradaFuncion);
                                                                                                                                        Operando argumentoReal = primerArgumento[0];

                                                                                                                                        /* CALL especial para lambda*/
                                                                                                                                        OperandoTerceto id_llamada = new OperandoTerceto(manejadorTerceto.nuevo("CALL_lambda", op1, argumentoReal));
                                                                                                                                        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Invocacion de variable lambda detectada.");
                                                                                                                                        yyval.obj = id_llamada;
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    System.err.println("Error semantico : " + lexemaFuncion + " no es una funcion ni una variable lambda invocable  ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                    yynerrs++;
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
break;
case 114:
//#line 954 ".\Gramitica.y"
{
                                                                                                                          /* $1.obj ahora es Operando[] {real, formal} se agrega a una lista de arreglos*/
                                                                                                                          Operando[] par = (Operando[]) val_peek(0).obj;
                                                                                                                          List<Operando[]> lista = new ArrayList<>();
                                                                                                                          lista.add(par);
                                                                                                                          yyval.obj = lista;
                                                                                                                        }
break;
case 115:
//#line 962 ".\Gramitica.y"
{
                                                                                                                            /* Se lee la lista que se trae de lista_argumentos y se agrega el par que viene de argumento*/
                                                                                                                            List<Operando[]> lista = (List<Operando[]>) val_peek(2).obj;
                                                                                                                            Operando[] par = (Operando[]) val_peek(0).obj;
                                                                                                                            lista.add(par);
                                                                                                                            yyval.obj = lista;
                                                                                                                        }
break;
case 116:
//#line 972 ".\Gramitica.y"
{
                                                                                                                            /*Aca hay que chequear que el identificador pertenezca al ambito de la funcion y este en la tabla de simbolos*/
                                                                                                                            /*Ademas de chequear que si la expresion contiene variables, que estas esten en el rango de la llamada de la funcion*/
                                                                                                                            /*Como no le puedo hacer llegar el ambito de la funcion que se esta llamando, se lo paso a la llamada y que lo verifique ella*/
                                                                                                                            /*Del chequeo de lo que ponga del lado izquierdo de la flecha se encarga la regla de expresion*/

                                                                                                                            EntradaTablaSimbolos paramFormal = (EntradaTablaSimbolos) val_peek(0).obj;
                                                                                                                            OperandoPuntero operandoFormal = new OperandoPuntero(paramFormal);

                                                                                                                            /*Chequeamos que la expresion no sea un float*/
                                                                                                                            Operando operandoReal = (Operando) val_peek(2).obj;
                                                                                                                            if (operandoReal != null && operandoReal.getTipo().equals("float")){
                                                                                                                                System.err.println("Error sintactico : El tipo del parametro real no puede ser float ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;
                                                                                                                            }
                                                                                                                            yyval.obj = new Operando[]{operandoReal,operandoFormal};
                                                                                                                        }
break;
case 117:
//#line 989 ".\Gramitica.y"
{
                                                                                                                            /*Aca, por si estas llamando una lambda, todavia no lo tomamos como error, lo pasamos a la regla de arriba y que ella (teniendo el identificador) se fije si era una lambda o no.*/
                                                                                                                            /*Chequeamos que la expresion no sea un float*/
                                                                                                                            Operando expresion = (Operando) val_peek(0).obj;

                                                                                                                            if (expresion != null && Objects.equals(expresion.getTipo(), "float")){
                                                                                                                                System.err.println("Error sintactico : El tipo del parametro real no puede ser float ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;
                                                                                                                            }else{
                                                                                                                                yyval.obj = new Operando[] {expresion,null};
                                                                                                                            }
                                                                                                                        }
break;
case 119:
//#line 1003 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el parametro formal ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 120:
//#line 1007 ".\Gramitica.y"
{
                                                                                                                            if (val_peek(1).obj != null){
                                                                                                                                Operando op1 = (Operando) val_peek(1).obj;
                                                                                                                                op1.setTipo("int");

                                                                                                                                OperandoTerceto op_truncado = new OperandoTerceto(ManejadorTerceto.getInstance().nuevo("trunc",op1,null));
                                                                                                                                yyval.obj = op_truncado;
                                                                                                                                System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia TRUNC de expresión detectada");
                                                                                                                            }else{
                                                                                                                                System.err.println("Error semantico : Estas queriendo truncar una variable o una expresion que contiene una variable que no existe o no esta definida en ese entorno ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                yynerrs++;
                                                                                                                            }
                                                                                                                        }
break;
case 121:
//#line 1020 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el ')' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 122:
//#line 1021 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion dentro de trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 123:
//#line 1022 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el '(' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 124:
//#line 1023 ".\Gramitica.y"
{ System.err.println("Error sintactico : Expresion invalida dentro de trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 126:
//#line 1027 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta '(' y ')' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 127:
//#line 1032 ".\Gramitica.y"
{
                                                                                                                            System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Expresion Lambda detectada");
                                                                                                                            ManejadorAmbitos manejadorAmbitos = ManejadorAmbitos.getInstance();

                                                                                                                            /* Generar el salto para que el flujo principal no entre a la lambda*/
                                                                                                                            ManejadorTerceto.getInstance().nuevo("lambda-"+manejadorAmbitos.getCant_lambdas()+"_END", null, null);

                                                                                                                            /* Propagar la dirección de la lambda hacia arriba*/
                                                                                                                            /* $1 es lo que devolvió inicio_lambda*/
                                                                                                                            yyval = val_peek(1);
                                                                                                                        }
break;
case 128:
//#line 1046 ".\Gramitica.y"
{
                                                                                                                             EntradaTablaSimbolos entrada = (EntradaTablaSimbolos) val_peek(2).obj;
                                                                                                                             ManejadorAmbitos manejadorAmbitos = ManejadorAmbitos.getInstance();
                                                                                                                             zona_funcion++;
                                                                                                                             /* 1. Gestión de Ámbitos*/
                                                                                                                             manejadorAmbitos.aumentarLambdas();
                                                                                                                             String nombreLambda = "lambda-" + manejadorAmbitos.getCant_lambdas();
                                                                                                                             String ambitoActual = manejadorAmbitos.getAmbitoActual();
                                                                                                                             manejadorAmbitos.nuevoAmbito(ambitoActual + ":" + nombreLambda);

                                                                                                                             /* 2. Gestión del Parámetro*/
                                                                                                                             entrada.setTipo("int");
                                                                                                                             entrada.setUso("parametro");
                                                                                                                             entrada.setTipoParametro("lambda");
                                                                                                                             entrada.setAmbito(manejadorAmbitos.getAmbitoActual());
                                                                                                                             TablaSimbolo.getInstance().agregarSimbolo(entrada.getLexema() + ":" + manejadorAmbitos.getAmbitoActual(), entrada);

                                                                                                                             /* 3. Generación del Terceto de Inicio*/
                                                                                                                             /* Creamos el terceto que marca el inicio de la función*/
                                                                                                                             int indiceInicio = ManejadorTerceto.getInstance().nuevo(nombreLambda, null, null);
                                                                                                                             Operando opParametro = new OperandoPuntero(entrada);
                                                                                                                             ManejadorTerceto.getInstance().nuevo("req_param", opParametro, null);
                                                                                                                             /* CRÍTICO: Devolvemos una referencia a ESTE terceto, no al parámetro.*/
                                                                                                                             /* Esto es lo que se guardará en la variable 'A' o se pasará como argumento.*/
                                                                                                                             yyval.obj = new OperandoTerceto(indiceInicio);
                                                                                                                        }
break;
case 129:
//#line 1075 ".\Gramitica.y"
{
                                                                                                                             ManejadorAmbitos manejadorAmbitos = ManejadorAmbitos.getInstance();
                                                                                                                             String ambitoActual = manejadorAmbitos.getAmbitoActual();
                                                                                                                             manejadorAmbitos.cerrarAmbito();
                                                                                                                             zona_funcion--;
                                                                                                                             /* --- VALIDACIÓN FINAL ---*/
                                                                                                                             boolean retornoGarantizado = (val_peek(1).obj instanceof Boolean) ? (Boolean)val_peek(1).obj : false;

                                                                                                                             if (!retornoGarantizado) {
                                                                                                                                System.err.println("Error semantico: La función lambda '" + ambitoActual + "' tiene caminos que no retornan valor (Linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                yynerrs++;
                                                                                                                             }
                                                                                                                        }
break;
case 130:
//#line 1092 ".\Gramitica.y"
{
                                                                                                                            Operando op1 = (Operando) val_peek(2).obj;
                                                                                                                            Operando op2 = (Operando) val_peek(0).obj;
                                                                                                                            yyval.obj = new OperandoTerceto(ManejadorTerceto.getInstance().nuevo(val_peek(1).sval, op1, op2));
                                                                                                                        }
break;
case 132:
//#line 1100 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta una expresion en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 133:
//#line 1101 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el comparador en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 134:
//#line 1102 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el comparador en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 141:
//#line 1114 ".\Gramitica.y"
{ yyval.obj = (val_peek(1).obj instanceof Boolean) ? val_peek(1).obj : false; }
break;
case 142:
//#line 1115 ".\Gramitica.y"
{ yyval.obj = (val_peek(1).obj instanceof Boolean) ? val_peek(1).obj : false; }
break;
case 143:
//#line 1116 ".\Gramitica.y"
{ yyval.obj = false; }
break;
case 144:
//#line 1120 ".\Gramitica.y"
{
                                                                                                                            boolean ant = (val_peek(2).obj instanceof Boolean) ? (Boolean)val_peek(2).obj : false;
                                                                                                                            boolean act = (val_peek(1).obj instanceof Boolean) ? (Boolean)val_peek(1).obj : false;
                                                                                                                            yyval.obj = ant || act;
                                                                                                                        }
break;
case 145:
//#line 1125 ".\Gramitica.y"
{ yyval.obj = (val_peek(1).obj instanceof Boolean) ? val_peek(1).obj : false;}
break;
case 146:
//#line 1126 ".\Gramitica.y"
{
                                                                                                                            yyval.obj = false;
                                                                                                                            System.err.println("Error sintactico : Falta el ; ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                            yynerrs++;
                                                                                                                        }
break;
case 147:
//#line 1133 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el contenido del bloque ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 148:
//#line 1134 ".\Gramitica.y"
{ System.err.println("Error sintactico : Hay una declaracion en el contenido del bloque ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 149:
//#line 1139 ".\Gramitica.y"
{
                                                                                                                            TablaSimbolo ts = TablaSimbolo.getInstance();

                                                                                                                            /* Obtenemos la constante positiva (la reconoció el analizador léxico)*/
                                                                                                                            EntradaTablaSimbolos entradaPos = (EntradaTablaSimbolos) val_peek(0).obj;
                                                                                                                            String lexemaPos = entradaPos.getLexema().toString();

                                                                                                                            if (!UtilidadesConstantes.validarPositivo(lexemaPos)){
                                                                                                                                System.err.println("Error semantico: constante positiva " + lexemaPos + " fuera de rango (linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                                                                entradaPos.setLexema(32767);
                                                                                                                                Operando resultado_error = new OperandoPuntero(entradaPos);
                                                                                                                                yyval = new ParserVal(resultado_error);
                                                                                                                            }else{
                                                                                                                                Operando resultado = new OperandoPuntero(entradaPos);
                                                                                                                                yyval = new ParserVal(resultado);
                                                                                                                            }
                                                                                                                        }
break;
case 150:
//#line 1157 ".\Gramitica.y"
{
                                                                                                                            TablaSimbolo ts = TablaSimbolo.getInstance();

                                                                                                                            /* Obtenemos la constante positiva (la reconoció el analizador léxico)*/
                                                                                                                            EntradaTablaSimbolos entradaPos = (EntradaTablaSimbolos) val_peek(0).obj;
                                                                                                                            String lexemaPos = entradaPos.getLexema().toString();
                                                                                                                            String tipo = entradaPos.getTipo();

                                                                                                                            /* Validamos rango solo para negativos*/
                                                                                                                            if (!UtilidadesConstantes.validarNegativo(lexemaPos)) {
                                                                                                                                System.err.println(
                                                                                                                                "Error semántico: constante negativa -" + lexemaPos +
                                                                                                                                " fuera de rango (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"
                                                                                                                                );
                                                                                                                                yynerrs++;
                                                                                                                            }else{
                                                                                                                                String lexemaNeg = "-" + lexemaPos;

                                                                                                                                /* Evitamos duplicados en la tabla*/
                                                                                                                                if (!ts.contiene(lexemaNeg)){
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
case 151:
//#line 1193 ".\Gramitica.y"
{
                                                                                                                            EntradaTablaSimbolos s = (EntradaTablaSimbolos) val_peek(0).obj;
                                                                                                                            s.setTipo("int");
                                                                                                                        }
break;
case 152:
//#line 1198 ".\Gramitica.y"
{
                                                                                                                            EntradaTablaSimbolos s = (EntradaTablaSimbolos) val_peek(0).obj;
                                                                                                                            s.setTipo("float");
                                                                                                                        }
break;
//#line 2107 "Parser.java"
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
  if (yynerrs != 0){
    return 1;
  }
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
public Parser()
{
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
