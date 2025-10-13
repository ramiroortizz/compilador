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






//#line 2 "Gramitica.y"
	package main.compilador;
	import main.compilador.AnalizadorLexico;
	import java.io.*;
	import main.utilidades.EntradaTablaSimbolos;

//#line 23 "Parser.java"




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
    9,    9,   10,    8,    8,    8,    8,    8,   12,   12,
   11,   11,   13,   13,   13,   13,   13,   14,   14,   14,
   15,   15,    5,    5,    5,    5,    5,   16,   16,   16,
   16,   16,   22,   22,   22,   17,   17,   17,   24,   24,
   24,   24,   26,   26,   18,   28,   28,   28,   28,   28,
   29,   29,   29,   29,   29,   29,   19,   19,   19,   30,
   20,   20,   21,   21,   21,   21,   21,   21,   32,   32,
   32,   31,   31,   31,   31,   31,   31,   31,   31,   31,
   33,   33,   33,   33,   33,   33,   33,   33,   34,   37,
   37,   38,   38,   39,   39,   36,   36,   36,   36,   36,
   36,   40,   35,   27,   27,   42,   42,   42,   41,   41,
   41,   41,   41,   41,   25,   25,   25,   43,   23,   23,
};
final static short yylen[] = {                            2,
    4,    3,    1,    3,    3,    3,    2,    2,    1,    1,
    2,    2,    3,    3,    2,    2,    1,    1,    3,    3,
    1,    1,    3,    8,    8,    8,    8,    1,    7,    7,
    1,    3,    2,    3,    2,    1,    1,    1,    2,    1,
    1,    2,    1,    1,    1,    1,    1,    3,    3,    3,
    3,    2,    1,    3,    2,    6,    4,    1,    3,    2,
    2,    1,    6,    4,    3,    7,    5,    6,    6,    1,
    6,    6,    6,    6,    6,    3,    4,    4,    1,    3,
    4,    3,    3,    3,    1,    3,    3,    2,    1,    1,
    1,    3,    3,    1,    3,    3,    3,    3,    1,    1,
    1,    1,    2,    1,    1,    1,    1,    2,    4,    1,
    3,    3,    1,    2,    1,    4,    4,    3,    3,    4,
    1,    2,   10,    3,    1,    2,    3,    3,    1,    1,
    1,    1,    1,    1,    1,    3,    1,    2,    1,    1,
};
final static short yydefred[] = {                         0,
    0,    0,    0,    3,    0,    0,    0,    0,    0,    0,
   17,    0,    0,    9,   10,    0,    0,    0,    0,   18,
    0,   28,   43,   44,   45,   46,   47,   58,   79,    0,
    0,    0,    0,    0,    0,    0,   70,    0,    0,  139,
  140,    0,    0,    0,   99,  100,    0,  105,    0,    0,
    0,   94,  104,  106,  107,  121,    0,  131,  132,  133,
  134,  129,  130,    0,    0,    0,    0,    0,  125,    0,
    0,    2,    0,    5,    8,   12,   11,    0,    0,    0,
   22,    0,    0,    0,    0,   16,   15,    0,    4,   51,
    0,   23,    0,    0,    0,    0,    0,   31,   36,   37,
    0,    0,    0,    0,    0,  135,   65,  137,    0,    0,
    0,  122,    0,    0,    0,  103,    0,    0,    0,  108,
    0,    0,    0,    0,    0,    0,    0,   60,    0,    0,
   80,    0,   82,    0,    1,    0,    0,   14,   13,   19,
    0,   53,   20,    0,   42,   35,    0,   33,    0,    0,
    0,   76,    0,    0,    0,  138,    0,   97,   98,    0,
    0,  110,  113,    0,  118,    0,  119,    0,   89,   91,
   90,    0,   86,    0,   87,   95,   92,   96,   93,  128,
   59,    0,    0,   64,    0,   57,   77,   78,   81,    0,
    0,    0,   55,   34,   32,    0,    0,    0,    0,    0,
    0,  136,    0,    0,  109,  120,  117,  116,    0,    0,
    0,    0,    0,   54,    0,    0,    0,    0,    0,    0,
    0,  112,  111,    0,   63,   56,    0,    0,    0,    0,
   30,   69,   73,   75,    0,   74,   72,   71,    0,    0,
    0,    0,   29,   66,    0,   25,   26,   27,   24,    0,
    0,  123,
};
final static short yydgoto[] = {                          3,
   13,    4,   14,   15,   16,   17,   18,   19,   20,   21,
   97,   22,   98,   99,  100,   23,   24,   25,   26,   27,
  160,  141,   50,   66,  107,   28,   67,   36,   37,   29,
   51,  173,   52,   53,   54,   55,  161,  162,  163,   56,
   68,   69,  108,
};
final static short yysindex[] = {                      -106,
  293,  -89,    0,    0,  -31,  -30,  497,  391,   -2,    5,
    0,  398,  517,    0,    0,  -51,  -15,   42,    8,    0,
 -247,    0,    0,    0,    0,    0,    0,    0,    0,  549,
  479, -229, -139, -169, -113,  309,    0,  102,   55,    0,
    0,  488,  395, -199,    0,    0, -183,    0,  163, -199,
  111,    0,    0,    0,    0,    0,  150,    0,    0,    0,
    0,    0,    0,  -40,  -19,  309,   88,  497,    0,  428,
  438,    0,  566,    0,    0,    0,    0,   99, -139,   40,
    0,   90, -109, -199, -105,    0,    0,  497,    0,    0,
  163,    0,  115,  -86, -183,  -68,   36,    0,    0,    0,
 -199,  148,  -95, -199,  582,    0,    0,    0,  294,  294,
  497,    0,  -29,  158,  111,    0,  -66,  466,  466,    0,
  134,  134,  -33,  172,  497,  497, -174,    0,  163,  184,
    0,  159,    0,  166,    0, -139,  136,    0,    0,    0,
  -43,    0,    0,  163,    0,    0,  -26,    0, -139,  117,
  -18,    0,  -93,   33,   50,    0,  600,    0,    0,  -39,
  205,    0,    0,   86,    0,   -8,    0,  197,    0,    0,
    0,  111,    0,  111,    0,    0,    0,    0,    0,    0,
    0,  163,  163,    0,  309,    0,    0,    0,    0,   -5,
  165, -199,    0,    0,    0,  -89, -199, -199,  -75, -199,
 -199,    0,   65,  497,    0,    0,    0,    0,  196, -168,
  199, -104,  -89,    0,  608,  289,  291,   16,  299,  300,
  301,    0,    0,  -89,    0,    0,  -89,  -89,  -89,  616,
    0,    0,    0,    0,  302,    0,    0,    0,  634,  642,
  650,  352,    0,    0,  304,    0,    0,    0,    0,  497,
  310,    0,
};
final static short yyrindex[] = {                         0,
    0,    0,    0,    0,   43,    0,    0,    0,    0,    0,
    0,    0,  329,    0,    0,    0,    0,    0,    0,    0,
   61,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,  -13,    0,
    0,    0,    0,    0,    0,    0,    0,    0,   30,    9,
   31,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,  326,    0,    0,    0,
    0,    0,  354,    0,    0,    0,    0,   41,    0,    0,
    0,   22,    0,    0,    0,    0,    0,    0,    0,    0,
   52,    0,   19,   20,    0,   21,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,   53,    0,    0,    0,    0,    0,
    0,    0,    0,  420,    0,    0,    0,    0,  119,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
   62,    0,    0,   64,    0,    0,   29,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,  222,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,   75,    0,   97,    0,    0,    0,    0,    0,    0,
    0,  127,  145,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,  266,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,  500,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,  506,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,
};
final static short yygindex[] = {                         0,
  288,    0,  431,    0,    0,  876,  335,    0,   26,  377,
  -58,    0,  207,    0,    0,    0,    0,    0,    0,    0,
  874,    0,  516,    0,  -24,    0,  297,    0,    0,    0,
   12,  100,   63,    0,    0,    0,    0, -125,    0,    0,
  -17,    0,    0,
};
final static int YYTABLESIZE=1025;
static short yytable[];
static { yytable();}
static void yytable(){
yytable = new short[]{                         47,
  192,   45,   43,  118,   44,  119,   46,   77,   33,   35,
   47,  165,   45,   43,   32,   44,    2,   46,  229,   63,
  137,   62,   88,  118,   79,  119,   92,  101,  101,  101,
  101,  101,  208,  101,  118,  212,  119,   70,  149,  123,
   63,  127,   62,   85,   71,  101,  101,  126,  101,  102,
  102,  102,  102,  102,  115,  102,  234,   40,   41,   41,
   40,   38,   41,   40,   38,   21,   87,  102,  102,   39,
  102,   85,   39,   85,   85,   85,  150,  190,  223,  149,
   21,  184,   21,   83,   21,   83,   21,  225,   52,   85,
   85,  101,   85,   88,  111,   88,   88,   88,  139,   21,
   32,   11,   84,   21,   22,   85,  185,  186,  140,  101,
   48,   88,   88,  226,   88,   83,   93,   83,   83,   83,
   50,   22,   49,   94,  251,   95,  206,  109,  128,  172,
  174,  102,  110,   83,   83,   32,   83,   84,  136,   84,
   84,   84,  103,  109,   32,   11,   82,  104,  110,    1,
  143,  228,  121,   85,  145,   84,   84,  122,   84,  126,
  210,   40,   41,   40,   41,  153,    5,  127,  198,  146,
    6,  158,  159,   47,  171,   88,  191,  170,   44,  149,
    7,   40,   41,  177,  179,  124,  218,  148,  152,  168,
    8,  109,  169,    9,   10,   11,  110,   83,  167,  188,
  118,  118,  119,  119,   76,  118,  189,  119,  118,   63,
  119,   62,  181,   40,   41,   39,   40,   41,  175,   84,
  176,  178,  180,   42,  187,   34,   39,   40,   41,  194,
   58,   59,   60,   61,   42,  203,  125,  209,   31,  196,
   78,  126,  101,  197,   11,  205,  101,  207,  204,  127,
  211,   58,   59,   60,   61,   11,  101,  101,  101,  101,
  101,  101,  115,   86,  102,  115,  101,  124,  102,  101,
  101,  101,   40,   41,   41,   40,   38,   21,  102,  102,
  102,  102,  102,  102,   39,   52,   85,  213,  102,   30,
   85,  102,  102,  102,  200,   82,   21,   82,   21,   73,
   85,   85,   85,   85,   85,   85,  114,   48,   88,  114,
   85,  201,   88,   85,   85,   85,   22,   50,  224,   49,
  222,  227,   88,   88,   88,   88,   88,   88,    7,  232,
   83,  233,   88,   47,   83,   88,   88,   88,   44,  236,
  237,  238,  244,  250,   83,   83,   83,   83,   83,   83,
  252,   80,   84,    6,   83,  195,   84,   83,   83,   83,
  124,    0,    0,    0,    0,    0,   84,   84,   84,   84,
   84,   84,    0,    0,  126,    0,   84,    0,  126,   84,
   84,   84,  127,   48,   48,    0,  127,    0,  126,   39,
   40,   41,  157,   81,   81,    0,  127,   42,  126,    0,
  124,  126,  126,  126,  124,    0,  127,   48,    0,  127,
  127,  127,    0,    0,  124,   12,    0,    0,   48,   48,
   58,   59,   60,   61,  124,    0,    0,  124,  124,  124,
   64,  105,   45,   43,   47,   44,   45,   46,    0,   44,
   48,   46,    0,   75,   48,    0,   48,   48,   62,    0,
   63,    0,   62,    0,    0,    0,   81,    0,    0,   81,
   75,    0,    0,    0,   48,    0,  106,   47,  131,   45,
   43,    0,   44,    0,   46,    0,  249,   47,  133,   45,
   43,    0,   44,  215,   46,   48,   48,   48,    0,   48,
    0,    0,    0,    0,   48,   48,  106,   48,   48,    0,
  230,   48,   48,   75,    0,   47,  171,   45,    0,  170,
   44,  239,   46,    0,  240,  241,  242,    0,   47,    0,
   45,   43,   72,   44,  169,   46,    0,  113,    0,   45,
   43,    0,   44,    0,   46,    0,   47,   90,   45,   43,
    0,   44,   61,   46,    0,    0,  112,    0,    5,   39,
   40,   41,    6,    0,    0,    0,    0,   42,    0,  116,
    0,    0,    7,    0,    5,  120,    0,    0,    6,    0,
    0,    0,    8,    0,    0,    9,   10,   11,    7,    0,
   48,   62,    0,    0,    0,   62,    0,   75,    8,    0,
    0,    9,   10,   11,    0,   62,    0,    0,    0,  142,
    0,    0,    0,    0,    0,   62,    0,    5,   62,   62,
   62,    6,    0,    0,    0,  106,  151,    0,  154,  155,
    0,    7,   67,    0,    0,    0,   48,    0,   68,    0,
    0,    8,    0,    0,    9,   10,   11,    0,    0,    0,
    0,   74,    0,    0,    0,   75,   39,   40,   41,    0,
   39,   40,   41,    5,   42,    0,  193,    6,   42,    0,
   75,   58,   59,   60,   61,    0,    0,    7,  199,   75,
   75,   75,   75,   89,    0,   61,    0,    8,    0,   61,
    9,   10,   11,   39,   40,   41,  130,    0,    0,   61,
  135,   42,    0,   39,   40,   41,    0,    0,    0,   61,
    0,   42,   61,   61,   61,    0,  156,  214,    0,    0,
    0,    0,  216,  217,  219,  220,  221,    0,    0,    0,
    0,   39,   40,   41,  202,    0,    0,    0,    0,   42,
    0,    0,  231,  235,   39,   40,   41,    0,    0,    0,
  243,    0,   42,   39,   40,   41,    0,    0,    0,    0,
    0,   42,   39,   40,   41,   67,    0,    0,  245,   67,
   42,   68,    0,    0,    0,   68,  246,    0,    0,   67,
    0,    0,    5,    0,  247,   68,    6,    0,    0,   67,
    0,    0,   67,   67,   67,   68,    7,    0,   68,   68,
   68,    0,    0,    0,    0,    0,    8,    0,    0,    9,
   10,   11,    0,    0,    5,    0,    0,    0,    6,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    7,    0,
    0,    5,    0,    0,    0,    6,    0,    0,    8,    0,
    0,    9,   10,   11,    0,    7,    0,    5,    0,    0,
    0,    6,    0,    0,    0,    8,    0,    0,    9,   10,
   11,    7,    0,    0,    0,    5,    0,    0,    0,    6,
    0,    8,    0,    5,    9,   10,   11,    6,    0,    7,
    0,    5,    0,    0,    0,    6,    0,    7,    0,    8,
   49,   65,    9,   10,   11,    7,    0,    8,    0,    5,
    9,   10,   11,    6,    0,    8,    0,    5,    9,   10,
   11,    6,    0,    7,   91,    5,    0,    0,   96,    6,
    0,    7,    0,    8,    0,  114,    9,   10,   11,    7,
    0,    8,  117,    0,    9,   10,   11,    0,    0,    8,
    0,    0,    9,   10,   11,    0,    0,   65,    0,  117,
    0,  129,    0,  132,  134,    0,    0,    0,    0,    0,
    0,    0,    0,    0,   96,    0,    0,    0,    0,    0,
    0,  144,    0,    0,    0,    0,    0,    0,    0,    0,
  147,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,  166,    0,  117,    0,
    0,    0,    0,    0,    0,    0,    0,    0,  182,  183,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,   96,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,   96,
};
}
static short yycheck[];
static { yycheck(); }
static void yycheck() {
yycheck = new short[] {                         40,
   44,   42,   43,   43,   45,   45,   47,   59,   40,   40,
   40,   41,   42,   43,   46,   45,  123,   47,  123,   60,
   79,   62,  270,   43,   40,   45,  256,   41,   42,   43,
   44,   45,   41,   47,   43,   41,   45,   40,   44,   57,
   60,   66,   62,   18,   40,   59,   60,   65,   62,   41,
   42,   43,   44,   45,   43,   47,   41,  257,  258,   41,
   41,   41,   44,   44,   44,   44,   59,   59,   60,   41,
   62,   41,   44,   43,   44,   45,   41,  136,  204,   44,
   59,  256,   61,   44,   44,   44,   44,  256,   59,   59,
   60,  261,   62,   41,   40,   43,   44,   45,   59,   59,
   46,  285,   61,   61,   44,   80,  281,  282,   83,  123,
   59,   59,   60,  282,   62,   41,  256,   43,   44,   45,
   59,   61,   59,  263,  250,  265,   41,   42,   41,  118,
  119,  123,   47,   59,   60,   46,   62,   41,   40,   43,
   44,   45,  256,   42,   46,  285,  256,  261,   47,  256,
  256,  256,   42,  123,   40,   59,   60,   47,   62,   41,
  185,  257,  258,  257,  258,  261,  256,   41,  262,  256,
  260,  109,  110,   40,   41,  123,   41,   44,   45,   44,
  270,  257,  258,  121,  122,   41,  262,  256,   41,  256,
  280,   42,   59,  283,  284,  285,   47,  123,   41,   41,
   43,   43,   45,   45,  256,   43,   41,   45,   43,   60,
   45,   62,   41,  257,  258,  256,  257,  258,  119,  123,
  121,  122,  256,  264,   41,  256,  256,  257,  258,  256,
  271,  272,  273,  274,  264,  275,  256,   41,  270,  123,
  256,  123,  256,  262,  285,   41,  260,  256,   44,  123,
  256,  271,  272,  273,  274,  285,  270,  271,  272,  273,
  274,  275,   41,  256,  256,   44,  280,  123,  260,  283,
  284,  285,  257,  258,  256,  256,  256,  256,  270,  271,
  272,  273,  274,  275,  256,  256,  256,  123,  280,    2,
  260,  283,  284,  285,  262,  256,  256,  256,  256,   12,
  270,  271,  272,  273,  274,  275,   41,  256,  256,   44,
  280,  262,  260,  283,  284,  285,  256,  256,  123,  256,
  256,  123,  270,  271,  272,  273,  274,  275,    0,   41,
  256,   41,  280,   40,  260,  283,  284,  285,   45,   41,
   41,   41,   41,   40,  270,  271,  272,  273,  274,  275,
   41,   17,  256,    0,  280,  149,  260,  283,  284,  285,
   64,   -1,   -1,   -1,   -1,   -1,  270,  271,  272,  273,
  274,  275,   -1,   -1,  256,   -1,  280,   -1,  260,  283,
  284,  285,  256,    7,    8,   -1,  260,   -1,  270,  256,
  257,  258,  105,   17,   18,   -1,  270,  264,  280,   -1,
  256,  283,  284,  285,  260,   -1,  280,   31,   -1,  283,
  284,  285,   -1,   -1,  270,  123,   -1,   -1,   42,   43,
  271,  272,  273,  274,  280,   -1,   -1,  283,  284,  285,
   40,  123,   42,   43,   40,   45,   42,   47,   -1,   45,
   64,   47,   -1,   13,   68,   -1,   70,   71,  123,   -1,
   60,   -1,   62,   -1,   -1,   -1,   80,   -1,   -1,   83,
   30,   -1,   -1,   -1,   88,   -1,   36,   40,   41,   42,
   43,   -1,   45,   -1,   47,   -1,  125,   40,   41,   42,
   43,   -1,   45,  196,   47,  109,  110,  111,   -1,  113,
   -1,   -1,   -1,   -1,  118,  119,   66,  121,  122,   -1,
  213,  125,  126,   73,   -1,   40,   41,   42,   -1,   44,
   45,  224,   47,   -1,  227,  228,  229,   -1,   40,   -1,
   42,   43,  125,   45,   59,   47,   -1,   40,   -1,   42,
   43,   -1,   45,   -1,   47,   -1,   40,   59,   42,   43,
   -1,   45,  123,   47,   -1,   -1,   59,   -1,  256,  256,
  257,  258,  260,   -1,   -1,   -1,   -1,  264,   -1,   44,
   -1,   -1,  270,   -1,  256,   50,   -1,   -1,  260,   -1,
   -1,   -1,  280,   -1,   -1,  283,  284,  285,  270,   -1,
  204,  256,   -1,   -1,   -1,  260,   -1,  157,  280,   -1,
   -1,  283,  284,  285,   -1,  270,   -1,   -1,   -1,   84,
   -1,   -1,   -1,   -1,   -1,  280,   -1,  256,  283,  284,
  285,  260,   -1,   -1,   -1,  185,  101,   -1,  103,  104,
   -1,  270,  123,   -1,   -1,   -1,  250,   -1,  123,   -1,
   -1,  280,   -1,   -1,  283,  284,  285,   -1,   -1,   -1,
   -1,  125,   -1,   -1,   -1,  215,  256,  257,  258,   -1,
  256,  257,  258,  256,  264,   -1,  141,  260,  264,   -1,
  230,  271,  272,  273,  274,   -1,   -1,  270,  153,  239,
  240,  241,  242,  125,   -1,  256,   -1,  280,   -1,  260,
  283,  284,  285,  256,  257,  258,  259,   -1,   -1,  270,
  125,  264,   -1,  256,  257,  258,   -1,   -1,   -1,  280,
   -1,  264,  283,  284,  285,   -1,  125,  192,   -1,   -1,
   -1,   -1,  197,  198,  199,  200,  201,   -1,   -1,   -1,
   -1,  256,  257,  258,  125,   -1,   -1,   -1,   -1,  264,
   -1,   -1,  125,  218,  256,  257,  258,   -1,   -1,   -1,
  125,   -1,  264,  256,  257,  258,   -1,   -1,   -1,   -1,
   -1,  264,  256,  257,  258,  256,   -1,   -1,  125,  260,
  264,  256,   -1,   -1,   -1,  260,  125,   -1,   -1,  270,
   -1,   -1,  256,   -1,  125,  270,  260,   -1,   -1,  280,
   -1,   -1,  283,  284,  285,  280,  270,   -1,  283,  284,
  285,   -1,   -1,   -1,   -1,   -1,  280,   -1,   -1,  283,
  284,  285,   -1,   -1,  256,   -1,   -1,   -1,  260,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,  270,   -1,
   -1,  256,   -1,   -1,   -1,  260,   -1,   -1,  280,   -1,
   -1,  283,  284,  285,   -1,  270,   -1,  256,   -1,   -1,
   -1,  260,   -1,   -1,   -1,  280,   -1,   -1,  283,  284,
  285,  270,   -1,   -1,   -1,  256,   -1,   -1,   -1,  260,
   -1,  280,   -1,  256,  283,  284,  285,  260,   -1,  270,
   -1,  256,   -1,   -1,   -1,  260,   -1,  270,   -1,  280,
    7,    8,  283,  284,  285,  270,   -1,  280,   -1,  256,
  283,  284,  285,  260,   -1,  280,   -1,  256,  283,  284,
  285,  260,   -1,  270,   31,  256,   -1,   -1,   33,  260,
   -1,  270,   -1,  280,   -1,   42,  283,  284,  285,  270,
   -1,  280,   47,   -1,  283,  284,  285,   -1,   -1,  280,
   -1,   -1,  283,  284,  285,   -1,   -1,   64,   -1,   64,
   -1,   68,   -1,   70,   71,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   79,   -1,   -1,   -1,   -1,   -1,
   -1,   88,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   95,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,  113,   -1,  113,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,  125,  126,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,  136,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,  149,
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

//#line 363 "Gramitica.y"
	private AnalizadorLexico a_lexico;
	public Parser(AnalizadorLexico a_lexico){
        this.a_lexico = a_lexico;
    }


//#line 649 "Parser.java"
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
//#line 57 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el nombre del programa( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 5:
//#line 58 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la primer '{' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 6:
//#line 59 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la ultima '}' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 7:
//#line 60 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan las '{' '}' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 12:
//#line 70 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan el ; en la sentencia ejecutable( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 14:
//#line 76 "Gramitica.y"
{ System.err.println("Error sintáctico: falta ';' en la declaracion (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 16:
//#line 78 "Gramitica.y"
{ System.err.println("Error sintáctico: falta ';' en la declaracion de funcion (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 20:
//#line 88 "Gramitica.y"
{ System.err.println("Error sintáctico: falta la ',' y/o ';' en la declaración de variables (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 21:
//#line 93 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Declaracion detectada");
        yyval = val_peek(0);
    }
break;
case 22:
//#line 98 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Declaracion Prefija detectada");
    }
break;
case 24:
//#line 111 "Gramitica.y"
{ System.out.println("Linea "+ AnalizadorLexico.getcontador_lineas().get() + ": Funcion detectada");}
break;
case 25:
//#line 113 "Gramitica.y"
{ System.err.println("Error sintáctico: falta ')' en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 26:
//#line 115 "Gramitica.y"
{ System.err.println("Error sintáctico: falta '{' en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 27:
//#line 117 "Gramitica.y"
{ System.err.println("Error sintáctico: falta '}' en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 29:
//#line 123 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 30:
//#line 124 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el tipo en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 38:
//#line 141 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre del parámetro (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 39:
//#line 142 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre del parámetro con CR (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 40:
//#line 143 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre del parámetro lambda (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 41:
//#line 146 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el tipo del parámetro (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");  }
break;
case 42:
//#line 147 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el tipo del parámetro lambda (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 48:
//#line 161 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación detectada: ");
        yyval.obj.setValor(val_peek(0).obj.getValor());
      }
break;
case 49:
//#line 166 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación prefijada detectada: ");
      }
break;
case 50:
//#line 170 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación múltiple detectada");
      }
break;
case 51:
//#line 173 "Gramitica.y"
{ System.err.println("Error sintáctico: falta la expresión en la asignación (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 52:
//#line 174 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el IDENTIFICADOR en la asignación (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 55:
//#line 181 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan , entre las constantes( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 56:
//#line 186 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF-ELSE detectada");
      }
break;
case 57:
//#line 190 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF detectada");
      }
break;
case 60:
//#line 197 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el '(' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 61:
//#line 198 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ')' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 62:
//#line 199 "Gramitica.y"
{ System.err.println("Error sintactico : Falta los parentesis en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 63:
//#line 202 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ENDIF en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 64:
//#line 203 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ENDIF en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 65:
//#line 207 "Gramitica.y"
{ System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia FOR detectada"); }
break;
case 67:
//#line 211 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan los ( ) en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 68:
//#line 212 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan  ) en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 69:
//#line 213 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan  ( en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 71:
//#line 218 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el IDENTIFICADOR en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 72:
//#line 219 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el FROM en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 73:
//#line 220 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la primer constante en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 74:
//#line 221 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el TO en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 75:
//#line 222 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la segunda constante en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 76:
//#line 223 "Gramitica.y"
{ System.err.println("Error sintactico : Falta algun elemento del FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 77:
//#line 228 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de cadena detectada");
      }
break;
case 78:
//#line 232 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de expresión detectada");
      }
break;
case 80:
//#line 238 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el argumento en la impresion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 81:
//#line 243 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia RETURN detectada");
      }
break;
case 82:
//#line 246 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el argumento en el retorno( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 86:
//#line 255 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion de la derecha en el + ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 87:
//#line 256 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion de la derecha en el - ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 88:
//#line 257 "Gramitica.y"
{ System.err.println("Error sintáctico: falta la expresión a la izquierda del '+' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 95:
//#line 269 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el termino en el * ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 96:
//#line 270 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el termino en el / ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 97:
//#line 271 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el término a la izquierda del '*' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 98:
//#line 272 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el término a la izquierda del '/' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 99:
//#line 273 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan los terminos en el * ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 100:
//#line 274 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan los terminos en el / ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 108:
//#line 285 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan operador entre las constantes ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 114:
//#line 301 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el parametro formal( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 115:
//#line 302 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la flecha que indica a que parametro real pertenece( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 116:
//#line 305 "Gramitica.y"
{ System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia TRUNC detectada correctamente"); }
break;
case 117:
//#line 306 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ')' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 118:
//#line 307 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion dentro de trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 119:
//#line 308 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el '(' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 120:
//#line 309 "Gramitica.y"
{ System.err.println("Error sintactico : Expresion invalida dentro de trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 122:
//#line 314 "Gramitica.y"
{ System.err.println("Error sintactico : Falta '(' y ')' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 123:
//#line 319 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Expresion Lambda detectada");
    }
break;
case 126:
//#line 331 "Gramitica.y"
{ System.err.println("Error sintactico : Falta una expresion en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 127:
//#line 332 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el comparador en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 128:
//#line 333 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el comparador en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 138:
//#line 353 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el contenido del bloque( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
//#line 1110 "Parser.java"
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
