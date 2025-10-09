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
private AnalizadorLexico a_lexico;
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
    3,    4,    4,    4,    4,    6,    7,    7,    7,    9,
    9,   10,    8,    8,    8,    8,    8,   12,   12,   11,
   11,   13,   13,   13,   13,   13,   14,   14,   14,   15,
   15,    5,    5,    5,    5,    5,   16,   16,   16,   16,
   16,   16,   16,   16,   16,   22,   22,   17,   17,   17,
   17,   17,   24,   24,   24,   26,   26,   18,   18,   28,
   28,   28,   28,   28,   29,   29,   29,   29,   29,   29,
   19,   19,   19,   19,   19,   30,   20,   20,   21,   21,
   21,   21,   21,   21,   32,   32,   32,   31,   31,   31,
   31,   31,   31,   31,   31,   31,   33,   33,   33,   33,
   33,   33,   33,   33,   34,   37,   37,   38,   38,   39,
   39,   36,   36,   36,   36,   36,   36,   40,   35,   27,
   27,   42,   42,   42,   41,   41,   41,   41,   41,   41,
   25,   25,   25,   43,   23,   23,
};
final static short yylen[] = {                            2,
    4,    3,    1,    3,    3,    3,    2,    2,    1,    1,
    1,    3,    3,    2,    2,    1,    1,    3,    3,    1,
    1,    3,    8,    8,    8,    8,    1,    7,    7,    1,
    3,    2,    3,    2,    1,    1,    1,    2,    1,    1,
    2,    1,    1,    1,    1,    1,    4,    4,    4,    4,
    4,    4,    3,    3,    4,    1,    3,    7,    5,    7,
    5,    1,    3,    2,    2,    6,    4,    4,    4,    7,
    5,    6,    6,    1,    6,    6,    6,    6,    6,    3,
    5,    5,    5,    5,    1,    4,    5,    5,    3,    3,
    1,    3,    3,    2,    1,    1,    1,    3,    3,    1,
    3,    3,    3,    3,    1,    1,    1,    1,    2,    1,
    1,    1,    1,    2,    4,    1,    3,    3,    1,    2,
    1,    4,    4,    3,    3,    4,    1,    2,   10,    3,
    1,    2,    3,    3,    1,    1,    1,    1,    1,    1,
    1,    3,    1,    2,    1,    1,
};
final static short yydefred[] = {                         0,
    0,    0,    0,    3,    0,    0,    0,    0,    0,    0,
   16,    0,    0,    9,   10,   11,    0,    0,    0,   17,
    0,   27,   42,   43,   44,   45,   46,   62,   85,    0,
    0,    0,    0,    0,    0,    0,   74,    0,    0,  145,
  146,    0,    0,    0,  105,  106,    0,  111,    0,    0,
    0,  100,  110,  112,  113,  127,    0,  137,  138,  139,
  140,  135,  136,    0,    0,    0,    0,    0,  131,    0,
    0,    2,    0,    5,    8,    0,    0,    0,   21,    0,
    0,    0,    0,   15,   14,    0,    4,    0,   53,    0,
   22,    0,    0,    0,    0,    0,   30,   35,   36,    0,
    0,    0,    0,    0,  141,    0,  143,    0,    0,    0,
  128,    0,    0,    0,  109,    0,    0,    0,   54,  114,
    0,    0,    0,    0,    0,    0,    0,   64,    0,    0,
    0,    0,    0,    1,    0,    0,   13,   12,   18,    0,
   56,   19,    0,   55,   48,   47,   41,   34,    0,   32,
    0,    0,    0,   80,    0,    0,    0,  144,    0,   69,
   68,  103,  104,    0,    0,  116,  119,    0,  124,    0,
  125,    0,   95,   97,   96,    0,   92,    0,   93,  101,
   98,  102,   99,  134,   63,    0,    0,    0,    0,   67,
    0,   86,    0,    0,    0,    0,   52,   51,    0,   50,
   49,   33,   31,    0,    0,    0,    0,    0,    0,  142,
    0,    0,  115,  126,  123,  122,    0,    0,   61,   59,
   83,   81,   84,   82,   88,   87,    0,    0,    0,   57,
    0,    0,    0,    0,    0,    0,    0,  118,  117,    0,
    0,   66,    0,    0,    0,    0,   29,   73,   77,   79,
    0,   78,   76,   75,    0,   60,   58,    0,    0,    0,
   28,   70,    0,   24,   25,   26,   23,    0,    0,  129,
};
final static short yydgoto[] = {                          3,
   13,    4,   14,   15,   16,   17,   18,   19,   20,   21,
   96,   22,   97,   98,   99,   23,   24,   25,   26,   27,
  164,  140,   50,   66,  106,   28,   67,   36,   37,   29,
   51,  177,   52,   53,   54,   55,  165,  166,  167,   56,
   68,   69,  107,
};
final static short yysindex[] = {                      -100,
  295,  590,    0,    0,  -19,  -35,  454,  372,  -32,   -8,
    0,  354,  444,    0,    0,    0,  -34,   60,  -47,    0,
 -195,    0,    0,    0,    0,    0,    0,    0,    0,  460,
   38, -174,  -75, -153, -222,  306,    0,   86,   19,    0,
    0,  445,  399,  163,    0,    0, -154,    0,  133,  163,
  157,    0,    0,    0,    0,    0,  176,    0,    0,    0,
    0,    0,    0,   -2,  263,  306,  117,  454,    0,  421,
  454,    0,  478,    0,    0,  147,  -75,  -13,    0,   89,
  -61,  163,  -53,    0,    0,  454,    0,  127,    0,   41,
    0,  167,  -39, -154,  -28,  113,    0,    0,    0,  163,
  191,  131,  163,  490,    0,  -37,    0,  288,  288,  454,
    0,  -27,  359,  157,    0,    4,  430,  430,    0,    0,
  260,  284,    8,  225,  454,  454,  -56,    0,  146,  232,
  216,  411,  450,    0,  -75,  170,    0,    0,    0,   81,
    0,    0,   84,    0,    0,    0,    0,    0,   30,    0,
  -75,  178,   31,    0,  -78,   42,   53,    0,  496,    0,
    0,    0,    0,  -36,  201,    0,    0,  159,    0,  -15,
    0,  285,    0,    0,    0,  157,    0,  157,    0,    0,
    0,    0,    0,    0,    0,  146,  146,  306,    9,    0,
   18,    0,   78,   91,    3,  213,    0,    0,  163,    0,
    0,    0,    0,  590,  163,  163,   -5,  163,  163,    0,
   82,  454,    0,    0,    0,    0,  220,  -55,    0,    0,
    0,    0,    0,    0,    0,    0,  235,  -94,  590,    0,
  508,  319,  325,  -24,  339,  341,  346,    0,    0,  590,
  100,    0,  590,  590,  590,  527,    0,    0,    0,    0,
  358,    0,    0,    0,  534,    0,    0,  564,  571,  242,
    0,    0,  361,    0,    0,    0,    0,  454,  364,    0,
};
final static short yyrindex[] = {                         0,
    0,    0,    0,    0,   90,    0,    0,    0,    0,    0,
    0,    0,  410,    0,    0,    0,    0,    0,    0,    0,
   92,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    7,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,   47,
   79,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,  416,    0,    0,   28,    0,    0,    0,   88,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,   12,   32,    0,   54,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,  101,    0,    0,    0,    0,    0,    0,
    0,    0,    0,  317,    0,    0,    0,    0,   29,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,   55,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,  432,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,  123,    0,  153,    0,    0,
    0,    0,    0,    0,    0,   85,  175,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
  459,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,  328,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
  391,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
};
final static short yygindex[] = {                         0,
  238,    0,  -11,    0,    0,  749,  394,    0,   94,   -7,
   36,    0,  271,    0,    0,    0,    0,    0,    0,    0,
  794,    0,  461,    0,  -33,    0,  366,    0,    0,    0,
   -1,  335,  269,    0,    0,    0,    0, -175,    0,    0,
  108,    0,    0,
};
final static int YYTABLESIZE=920;
static short yytable[];
static { yytable();}
static void yytable(){
yytable = new short[]{                         48,
   48,   75,  190,  242,   35,   77,  117,   70,  118,   79,
   79,   85,   47,  169,   45,   43,  250,   44,   75,   46,
   33,  161,    2,   48,  105,  216,   32,  117,  245,  118,
   81,   71,  127,  102,   48,   48,  239,   47,  103,   45,
   43,  114,   44,  228,   46,  138,  151,  107,  107,  107,
  107,  107,   40,  107,  105,   40,   48,   63,  110,   62,
   48,   75,   48,   48,   32,  107,  107,  220,  107,  132,
   79,   20,   39,   79,   86,   39,  222,   47,   48,   45,
   43,   91,   44,  117,   46,  118,   20,  108,  108,  108,
  108,  108,  269,  108,   37,   38,   89,   37,   38,  146,
   48,   48,   48,   81,   48,  108,  108,  100,  108,   48,
   48,   83,  136,   48,   48,  176,  178,   48,   48,   91,
   82,   91,   91,   91,  199,  133,  117,  108,  118,  107,
   11,   20,  109,   20,   32,   21,  224,   91,   91,  198,
   91,   94,  201,   94,   94,   94,   20,   75,   20,  226,
   20,  132,   21,  152,  218,    1,  151,  128,  257,   94,
   94,  244,   94,   89,  123,   89,   89,   89,  108,  108,
  195,   83,  126,  109,  139,  117,  105,  118,   40,   41,
   92,   89,   89,  206,   89,  144,  135,   93,  117,   94,
  118,  119,   32,   90,   80,   90,   90,   90,  121,  214,
  108,   91,  142,  122,   48,  109,  147,  133,   84,   11,
  196,   90,   90,  151,   90,  130,  148,  108,  160,   75,
   34,   76,  109,   94,  188,  189,  241,  150,   39,   40,
   41,  154,   40,   41,   75,   63,   42,   62,  211,   30,
  215,  213,   80,   75,  212,   89,   75,   75,   75,   73,
   31,   40,   41,   39,   40,   41,  234,   11,  227,  172,
   48,   42,  107,  184,  219,  185,  107,   40,   58,   59,
   60,   61,  191,  221,  192,   90,  107,  107,  107,  107,
  107,  107,   11,   20,  132,  202,  107,   39,  132,  107,
  107,  107,  205,   39,   40,   41,  145,  130,  132,   47,
  204,   42,  108,  208,   44,  117,  108,  118,  132,   37,
   38,  132,  132,  132,  209,   80,  108,  108,  108,  108,
  108,  108,   63,   47,   62,  217,  108,   47,   44,  108,
  108,  108,   44,  223,   91,  229,  197,  238,   91,  200,
  133,  159,  240,   20,  133,   20,  225,   21,   91,   91,
   91,   91,   91,   91,  133,  256,   94,  243,   91,  248,
   94,   91,   91,   91,  133,  249,  267,  133,  133,  133,
   94,   94,   94,   94,   94,   94,  162,  163,   89,  252,
   94,  253,   89,   94,   94,   94,  254,   40,   41,  181,
  183,  155,   89,   89,   89,   89,   89,   89,  262,  171,
  268,  117,   89,  118,  270,   89,   89,   89,   90,    7,
   78,   64,   90,   45,   43,    6,   44,   12,   46,   40,
   41,  203,   90,   90,   90,   90,   90,   90,  104,  124,
  130,   63,   90,   62,  130,   90,   90,   90,   47,   65,
   45,  231,    0,   44,  130,   46,   58,   59,   60,   61,
   71,  193,  179,  117,  130,  118,    0,  130,  130,  130,
   47,  131,   45,   43,    0,   44,  246,   46,    0,   47,
  175,   45,  121,  174,   44,  121,   46,  255,   72,    0,
  258,  259,  260,    0,  112,    0,   45,   43,  173,   44,
  194,   46,  117,   47,  118,   45,   43,    5,   44,  120,
   46,    6,  120,  111,  115,    0,    0,    0,    0,    0,
  120,    7,    0,   72,    0,   39,   40,   41,  125,    0,
    0,    8,    0,   42,    9,   10,   11,    0,    0,    0,
    0,    0,    0,   58,   59,   60,   61,    0,    0,   39,
   40,   41,  141,   39,   40,   41,    0,   42,    0,    0,
    5,   42,    0,    0,    6,    0,    0,    0,    0,    0,
  153,    5,  156,  157,    7,    6,    0,    0,   74,    0,
    0,    0,   65,    0,    8,    7,   65,    9,   10,   11,
    0,    0,    0,   71,   87,    8,   65,   71,    9,   10,
   11,    0,    0,    0,    0,    0,   65,   71,    0,   65,
   65,   65,  134,    0,    0,    0,    0,   71,    0,    5,
   71,   71,   71,    6,  158,  207,    0,    0,    0,    0,
  210,    0,    0,    7,    0,    0,    0,   39,   40,   41,
    0,    0,  247,    8,    0,   42,    9,   10,   11,    0,
    0,    0,   58,   59,   60,   61,   72,    0,    0,    0,
   72,  261,    0,    0,   39,   40,   41,    0,  263,  230,
   72,    0,   42,    0,    0,  232,  233,  235,  236,  237,
   72,    0,    0,   72,   72,   72,   39,   40,   41,  130,
    0,    0,    0,    0,   42,   39,   40,   41,  264,    0,
    0,    0,    0,   42,  251,  265,    0,    0,    0,    5,
   39,   40,   41,    6,    0,    0,    0,    0,   42,   39,
   40,   41,    0,    7,    0,    5,    0,   42,    0,    6,
    0,    0,    0,    8,    0,    0,    9,   10,   11,    7,
    0,    0,    0,    5,    0,    0,    0,    6,    0,    8,
    0,    0,    9,   10,   11,    5,    0,    7,    0,    6,
    0,    5,    0,    0,    0,    6,    0,    8,    0,    7,
    9,   10,   11,    5,    0,    7,    0,    6,    0,    8,
    0,    0,    9,   10,   11,    8,    0,    7,    9,   10,
   11,   95,    5,    0,    0,    0,    6,    8,    0,    5,
    9,   10,   11,    6,    0,  116,    7,    0,    0,    0,
   49,   65,    0,    7,    0,    0,    8,    0,    0,    9,
   10,   11,  116,    8,    0,    0,    9,   10,   11,    5,
    0,    0,    0,    6,   90,   95,    5,    0,    0,    0,
    6,    0,    0,    7,    0,  113,    0,    0,    0,    0,
    7,    0,  149,    8,    0,    5,    9,   10,   11,    6,
    8,    0,    0,    9,   10,   11,    0,   65,    0,    7,
  116,  129,    0,  132,  133,    0,    0,    0,    0,    8,
    0,    0,    9,   10,   11,    0,    0,    0,    0,  143,
    0,    0,    0,   95,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,   95,
    0,    0,    0,    0,    0,  170,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,  186,  187,
};
}
static short yycheck[];
static { yycheck(); }
static void yycheck() {
yycheck = new short[] {                          7,
    8,   13,   59,   59,   40,   40,   43,   40,   45,   17,
   18,   59,   40,   41,   42,   43,   41,   45,   30,   47,
   40,   59,  123,   31,   36,   41,   46,   43,  123,   45,
   44,   40,   66,  256,   42,   43,  212,   40,  261,   42,
   43,   43,   45,   41,   47,   59,   44,   41,   42,   43,
   44,   45,   41,   47,   66,   44,   64,   60,   40,   62,
   68,   73,   70,   71,   46,   59,   60,   59,   62,   41,
   78,   44,   41,   81,  270,   44,   59,   40,   86,   42,
   43,  256,   45,   43,   47,   45,   59,   41,   42,   43,
   44,   45,  268,   47,   41,   41,   59,   44,   44,   59,
  108,  109,  110,   44,  112,   59,   60,  261,   62,  117,
  118,   18,   77,  121,  122,  117,  118,  125,  126,   41,
   61,   43,   44,   45,   44,   41,   43,   42,   45,  123,
  285,   44,   47,   44,   46,   44,   59,   59,   60,   59,
   62,   41,   59,   43,   44,   45,   59,  159,   61,   59,
   61,  123,   61,   41,  188,  256,   44,   41,   59,   59,
   60,  256,   62,   41,   57,   43,   44,   45,   42,  123,
  135,   78,   65,   47,   81,   43,  188,   45,  257,  258,
  256,   59,   60,  262,   62,   59,   40,  263,   43,  265,
   45,   59,   46,   41,  256,   43,   44,   45,   42,   41,
   42,  123,  256,   47,  212,   47,   40,  123,  256,  285,
   41,   59,   60,   44,   62,   41,  256,   42,  256,  231,
  256,  256,   47,  123,  281,  282,  282,  256,  256,  257,
  258,   41,  257,  258,  246,   60,  264,   62,  275,    2,
  256,   41,  256,  255,   44,  123,  258,  259,  260,   12,
  270,  257,  258,  256,  257,  258,  262,  285,  256,  256,
  268,  264,  256,  256,  256,   41,  260,  256,  271,  272,
  273,  274,   41,  256,   59,  123,  270,  271,  272,  273,
  274,  275,  285,  256,  256,  256,  280,  256,  260,  283,
  284,  285,  262,  256,  257,  258,  256,  123,  270,   40,
  123,  264,  256,  262,   45,   43,  260,   45,  280,  256,
  256,  283,  284,  285,  262,  256,  270,  271,  272,  273,
  274,  275,   60,   40,   62,   41,  280,   40,   45,  283,
  284,  285,   45,  256,  256,  123,  256,  256,  260,  256,
  256,  104,  123,  256,  260,  256,  256,  256,  270,  271,
  272,  273,  274,  275,  270,  256,  256,  123,  280,   41,
  260,  283,  284,  285,  280,   41,  125,  283,  284,  285,
  270,  271,  272,  273,  274,  275,  108,  109,  256,   41,
  280,   41,  260,  283,  284,  285,   41,  257,  258,  121,
  122,  261,  270,  271,  272,  273,  274,  275,   41,   41,
   40,   43,  280,   45,   41,  283,  284,  285,  256,    0,
   17,   40,  260,   42,   43,    0,   45,  123,   47,  257,
  258,  151,  270,  271,  272,  273,  274,  275,  123,   64,
  256,   60,  280,   62,  260,  283,  284,  285,   40,  123,
   42,  204,   -1,   45,  270,   47,  271,  272,  273,  274,
  123,   41,  118,   43,  280,   45,   -1,  283,  284,  285,
   40,   41,   42,   43,   -1,   45,  229,   47,   -1,   40,
   41,   42,   41,   44,   45,   44,   47,  240,  125,   -1,
  243,  244,  245,   -1,   40,   -1,   42,   43,   59,   45,
   41,   47,   43,   40,   45,   42,   43,  256,   45,   41,
   47,  260,   44,   59,   44,   -1,   -1,   -1,   -1,   -1,
   50,  270,   -1,  123,   -1,  256,  257,  258,  256,   -1,
   -1,  280,   -1,  264,  283,  284,  285,   -1,   -1,   -1,
   -1,   -1,   -1,  271,  272,  273,  274,   -1,   -1,  256,
  257,  258,   82,  256,  257,  258,   -1,  264,   -1,   -1,
  256,  264,   -1,   -1,  260,   -1,   -1,   -1,   -1,   -1,
  100,  256,  102,  103,  270,  260,   -1,   -1,  125,   -1,
   -1,   -1,  256,   -1,  280,  270,  260,  283,  284,  285,
   -1,   -1,   -1,  256,  125,  280,  270,  260,  283,  284,
  285,   -1,   -1,   -1,   -1,   -1,  280,  270,   -1,  283,
  284,  285,  125,   -1,   -1,   -1,   -1,  280,   -1,  256,
  283,  284,  285,  260,  125,  155,   -1,   -1,   -1,   -1,
  125,   -1,   -1,  270,   -1,   -1,   -1,  256,  257,  258,
   -1,   -1,  125,  280,   -1,  264,  283,  284,  285,   -1,
   -1,   -1,  271,  272,  273,  274,  256,   -1,   -1,   -1,
  260,  125,   -1,   -1,  256,  257,  258,   -1,  125,  199,
  270,   -1,  264,   -1,   -1,  205,  206,  207,  208,  209,
  280,   -1,   -1,  283,  284,  285,  256,  257,  258,  259,
   -1,   -1,   -1,   -1,  264,  256,  257,  258,  125,   -1,
   -1,   -1,   -1,  264,  234,  125,   -1,   -1,   -1,  256,
  256,  257,  258,  260,   -1,   -1,   -1,   -1,  264,  256,
  257,  258,   -1,  270,   -1,  256,   -1,  264,   -1,  260,
   -1,   -1,   -1,  280,   -1,   -1,  283,  284,  285,  270,
   -1,   -1,   -1,  256,   -1,   -1,   -1,  260,   -1,  280,
   -1,   -1,  283,  284,  285,  256,   -1,  270,   -1,  260,
   -1,  256,   -1,   -1,   -1,  260,   -1,  280,   -1,  270,
  283,  284,  285,  256,   -1,  270,   -1,  260,   -1,  280,
   -1,   -1,  283,  284,  285,  280,   -1,  270,  283,  284,
  285,   33,  256,   -1,   -1,   -1,  260,  280,   -1,  256,
  283,  284,  285,  260,   -1,   47,  270,   -1,   -1,   -1,
    7,    8,   -1,  270,   -1,   -1,  280,   -1,   -1,  283,
  284,  285,   64,  280,   -1,   -1,  283,  284,  285,  256,
   -1,   -1,   -1,  260,   31,   77,  256,   -1,   -1,   -1,
  260,   -1,   -1,  270,   -1,   42,   -1,   -1,   -1,   -1,
  270,   -1,   94,  280,   -1,  256,  283,  284,  285,  260,
  280,   -1,   -1,  283,  284,  285,   -1,   64,   -1,  270,
  112,   68,   -1,   70,   71,   -1,   -1,   -1,   -1,  280,
   -1,   -1,  283,  284,  285,   -1,   -1,   -1,   -1,   86,
   -1,   -1,   -1,  135,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,  151,
   -1,   -1,   -1,   -1,   -1,  112,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,  125,  126,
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
"sentencia : ejecutable",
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
"asignacion : IDENTIFICADOR ASIGN_DOBLE expresion ';'",
"asignacion : IDENTIFICADOR ASIGN_DOBLE expresion error",
"asignacion : prefijado ASIGN_DOBLE expresion ';'",
"asignacion : prefijado ASIGN_DOBLE expresion error",
"asignacion : lista_variables '=' lista_constantes ';'",
"asignacion : lista_variables '=' lista_constantes error",
"asignacion : IDENTIFICADOR ASIGN_DOBLE ';'",
"asignacion : ASIGN_DOBLE expresion ';'",
"asignacion : IDENTIFICADOR ASIGN_DOBLE error ';'",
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

//#line 368 "Gramitica.y"

//#line 630 "Parser.java"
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
//#line 54 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el nombre del programa( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 5:
//#line 55 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la primer '{' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 6:
//#line 56 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la ultima '}' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 7:
//#line 57 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan las '{' '}' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 13:
//#line 72 "Gramitica.y"
{ System.err.println("Error sintáctico: falta ';' en la declaracion (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 15:
//#line 74 "Gramitica.y"
{ System.err.println("Error sintáctico: falta ';' en la declaracion de funcion (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 19:
//#line 84 "Gramitica.y"
{ System.err.println("Error sintáctico: falta la ',' y/o ';' en la declaración de variables (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 20:
//#line 89 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Declaracion detectada");
        yyval = val_peek(0);
    }
break;
case 21:
//#line 94 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Declaracion Prefija detectada");
    }
break;
case 23:
//#line 107 "Gramitica.y"
{ System.out.println("Linea "+ AnalizadorLexico.getcontador_lineas().get() + ": Funcion detectada");}
break;
case 24:
//#line 109 "Gramitica.y"
{ System.err.println("Error sintáctico: falta ')' en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 25:
//#line 111 "Gramitica.y"
{ System.err.println("Error sintáctico: falta '{' en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 26:
//#line 113 "Gramitica.y"
{ System.err.println("Error sintáctico: falta '}' en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 28:
//#line 119 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 29:
//#line 120 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el tipo en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 37:
//#line 137 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre del parámetro (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 38:
//#line 138 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre del parámetro con CR (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 39:
//#line 139 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre del parámetro lambda (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 40:
//#line 142 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el tipo del parámetro (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");  }
break;
case 41:
//#line 143 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el tipo del parámetro lambda (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 47:
//#line 157 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación detectada: ");
        yyval.obj.setValor(val_peek(1).obj.getValor());
      }
break;
case 48:
//#line 161 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ';' en la asignacion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 49:
//#line 163 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación prefijada detectada: ");
      }
break;
case 50:
//#line 166 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ';' en la asignacion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 51:
//#line 168 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación múltiple detectada");
      }
break;
case 52:
//#line 171 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ';' en la asignacion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 53:
//#line 172 "Gramitica.y"
{ System.err.println("Error sintáctico: falta la expresión en la asignación (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 54:
//#line 173 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el IDENTIFICADOR en la asignación (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 55:
//#line 174 "Gramitica.y"
{ System.err.println("Error sintáctico: hay un error del lado derecho de la asignacion (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 58:
//#line 184 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF-ELSE detectada");
      }
break;
case 59:
//#line 188 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF detectada");
      }
break;
case 60:
//#line 192 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ';' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 61:
//#line 193 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ';' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 64:
//#line 198 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el '(' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 65:
//#line 199 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ')' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 66:
//#line 202 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ENDIF en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 67:
//#line 203 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ENDIF en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 68:
//#line 207 "Gramitica.y"
{ System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia FOR detectada"); }
break;
case 69:
//#line 208 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ';' en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 71:
//#line 212 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan los ( ) en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 72:
//#line 213 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan  ) en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 73:
//#line 214 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan  ( en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 75:
//#line 219 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el IDENTIFICADOR en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 76:
//#line 220 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el FROM en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 77:
//#line 221 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la primer constante en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 78:
//#line 222 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el TO en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 79:
//#line 223 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la segunda constante en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 80:
//#line 224 "Gramitica.y"
{ System.err.println("Error sintactico : Falta algun elemento del FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 81:
//#line 229 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de cadena detectada");
      }
break;
case 82:
//#line 233 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de expresión detectada");
      }
break;
case 83:
//#line 236 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ';' en la impresion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 84:
//#line 237 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ';' en la impresion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 86:
//#line 241 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el argumento en la impresion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 87:
//#line 246 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia RETURN detectada");
      }
break;
case 88:
//#line 249 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ';' en el return( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 92:
//#line 259 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion de la derecha en el + ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 93:
//#line 260 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion de la derecha en el - ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 94:
//#line 261 "Gramitica.y"
{ System.err.println("Error sintáctico: falta la expresión a la izquierda del '+' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 101:
//#line 278 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el termino en el * ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 102:
//#line 279 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el termino en el / ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 103:
//#line 280 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el término a la izquierda del '*' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 104:
//#line 281 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el término a la izquierda del '/' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 105:
//#line 282 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan los terminos en el * ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 106:
//#line 283 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan los terminos en el / ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 114:
//#line 294 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan operador entre las constantes ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 120:
//#line 310 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el parametro real( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 121:
//#line 311 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la flecha que indica a que parametro real pertenece( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 122:
//#line 314 "Gramitica.y"
{ System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia TRUNC detectada correctamente"); }
break;
case 123:
//#line 315 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ')' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 124:
//#line 316 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion dentro de trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 125:
//#line 317 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el '(' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 126:
//#line 318 "Gramitica.y"
{ System.err.println("Error sintactico : Expresion invalida dentro de trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 128:
//#line 323 "Gramitica.y"
{ System.err.println("Error sintactico : Falta '(' y ')' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 132:
//#line 337 "Gramitica.y"
{ System.err.println("Error sintactico : Falta una expresion en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 133:
//#line 338 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el comparador en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 134:
//#line 339 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el comparador en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 144:
//#line 359 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el contenido del bloque( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
//#line 1109 "Parser.java"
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
public Parser(AnalizadorLexico a_lexico)
{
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
