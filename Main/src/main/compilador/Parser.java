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
	import java.util.Objects;

//#line 25 "Parser.java"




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
   36,   36,   36,   36,   37,   40,   40,   41,   41,   41,
   42,   39,   39,   39,   39,   39,   39,   43,   38,   44,
   45,   30,   30,   47,   47,   47,   46,   46,   46,   46,
   46,   46,   27,   27,   27,   48,   48,   48,   49,   49,
   25,   25,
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
    3,    3,    3,    3,    1,    1,    1,    1,    2,    1,
    1,    1,    1,    2,    4,    1,    3,    3,    1,    1,
    2,    4,    4,    3,    3,    4,    1,    2,    2,    5,
    2,    3,    1,    2,    3,    3,    1,    1,    1,    1,
    1,    1,    2,    3,    1,    3,    2,    3,    2,    3,
    1,    1,
};
final static short yydefred[] = {                         0,
    0,    0,    0,    3,    0,    0,    0,    0,    0,    0,
   17,    0,    0,    9,   10,    0,    0,    0,   58,    0,
    0,   44,   45,   46,   47,   48,    0,   62,   85,    0,
    0,    0,    0,    0,    0,    0,   76,    0,    0,  151,
  152,    0,    0,    0,  105,  106,    0,  111,    0,    0,
    0,  100,  110,  112,  113,  127,    0,    0,  139,  140,
  141,  142,  137,  138,    0,    0,    0,    0,    0,  133,
    0,    0,    2,    0,    5,    8,   12,   11,    0,    0,
    0,   18,   22,   16,   15,    0,    0,    0,    0,    0,
   24,    0,   32,   37,   38,    0,    0,    4,   52,    0,
   23,    0,    0,    0,    0,    0,    0,    0,    0,    0,
   71,  145,    0,    0,    0,  128,    0,    0,    0,  109,
    0,    0,    0,  114,    0,    0,    0,  129,    0,    0,
    0,    0,    0,   66,    0,    0,   86,    0,   88,    0,
    1,    0,   25,    0,   14,    0,   13,    0,    0,    0,
   43,   36,    0,   34,    0,    0,    0,   59,    0,   55,
    0,    0,   82,    0,    0,    0,  149,    0,    0,    0,
  143,    0,  103,  104,    0,    0,  116,  120,    0,  124,
    0,  125,    0,   95,   97,   96,    0,   92,    0,   93,
  101,   98,  102,   99,  131,  136,   65,    0,    0,   70,
   63,   64,    0,   83,   84,   87,    0,    0,   19,   20,
   35,   29,   33,   30,    0,    0,   57,   27,    0,    0,
    0,    0,    0,  150,  147,  144,    0,    0,    0,  115,
  126,  123,  122,    0,    0,   26,    0,   56,    0,    0,
    0,    0,    0,    0,  148,  146,  118,  117,  130,   69,
   60,   31,   28,   75,   78,   80,    0,   81,   79,   77,
   72,
};
final static short yydgoto[] = {                          3,
   13,    4,   14,   15,   16,   17,   81,   18,   19,   48,
   21,   91,   92,   93,   94,   95,   22,   23,   24,   25,
   26,   66,   27,  159,   50,   67,  111,  203,   28,   68,
   36,   37,   29,   51,  188,   52,   53,   54,   55,  176,
  177,  178,   56,   57,  128,   69,   70,  170,  112,
};
final static short yysindex[] = {                       -86,
  255,  -95,    0,    0,  -31,  -30,  450,  391,   15,   33,
    0,  465,  474,    0,    0,  -42,   -5,  -15,    0, -249,
  -72,    0,    0,    0,    0,    0,   -4,    0,    0,  481,
  416, -164,  -72, -135, -152,  285,    0,  101,   90,    0,
    0,  425,  429,  116,    0,    0, -140,    0,  134,  116,
  111,    0,    0,    0,    0,    0,  -95,  120,    0,    0,
    0,    0,    0,    0,  -40,  -19,  285,   92,  450,    0,
  402,  440,    0,  507,    0,    0,    0,    0,  -21,  -72,
   62,    0,    0,    0,    0,  450,  109, -101, -140,  -90,
    0,   -8,    0,    0,    0,  -84,  116,    0,    0,  134,
    0,  167,  -74,  153, -234,  -54,  -45,  516,  164,  -44,
    0,    0,  245,  245,  450,    0,  -29,  154,  111,    0,
  -26,  160,  160,    0,  382,  382,  525,    0,  -18,  199,
  450,  450, -154,    0,  134,  203,    0,  289,    0,  298,
    0,  450,    0,  222,    0,  200,    0,  -84,   21,  134,
    0,    0,   44,    0,  189,  -72,  -85,    0,  -36,    0,
  194,   60,    0,   67,  -88,   78,    0,  217,  293,  542,
    0,   74,    0,    0,  -39,  266,    0,    0,  168,    0,
   17,    0,  315,    0,    0,    0,  111,    0,  111,    0,
    0,    0,    0,    0,    0,    0,    0,  134,  134,    0,
    0,    0,  285,    0,    0,    0,  134,  243,    0,    0,
    0,    0,    0,    0,  -95,  116,    0,    0,  129,  131,
  -70,  133,  141,    0,    0,    0,   18,  150,  450,    0,
    0,    0,    0,  253, -168,    0,  341,    0,  368,  373,
  379,    7,  380,  394,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,  396,    0,    0,    0,
    0,
};
final static short yyrindex[] = {                         0,
    0,    0,    0,    0,   -2,    0,    0,    0,    0,    0,
    0,    0,  432,    0,    0,    0,    0,    0,    0,   56,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,  -13,    0,
    0,    0,    0,    0,    0,    0,    0,    0,   19,    9,
   31,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,  325,    0,    0,
    0,    0,    0,  439,    0,    0,    0,    0,   63,    0,
    0,    0,    0,    0,    0,    0,   22,   39,    0,   41,
    0,    0,    0,    0,    0,    0,    0,    0,    0,   20,
    0,    0,    0,    0,    0,    0,   -2,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,   53,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,  332,
    0,    0,    0,    0,  119,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,   42,    0,    0,    0,   30,
    0,    0,   43,    0,    0,    0,    0,    0,   40,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,  310,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,   75,    0,   97,    0,
    0,    0,    0,    0,    0,    0,    0,  127,  145,    0,
    0,    0,   64,    0,    0,    0,   65,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,  321,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,  435,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,  443,    0,    0,    0,
    0,
};
final static short yygindex[] = {                         0,
   93,    0,   51,  338,    3,  487,    0,    0,   48,  383,
    0,    0,   28,  296,    0,    0,    0,    0,    0,    0,
    0,  447,    0,    0,  454,    0,  -22,    0,    0,  395,
    0,    0,    0,   24,  238,   38,    0,    0,    0,    0,
  233,    0,    0,    0,    0,   73,    0,    0,    0,
};
final static int YYTABLESIZE=827;
static short yytable[];
static { yytable();}
static void yytable(){
yytable = new short[]{                         47,
   32,   45,   43,  122,   44,  123,   46,  216,   33,   35,
   47,  180,   45,   43,   32,   44,   78,   46,  143,   64,
   86,   63,  164,  122,   32,  123,  165,  107,  107,  107,
  107,  107,  157,  107,   80,  156,    2,  215,  109,   96,
   64,   21,   63,   85,  133,  107,  107,  258,  107,  108,
  108,  108,  108,  108,   71,  108,   97,  233,   21,  122,
  102,  123,   42,   76,   82,   42,  119,  108,  108,  109,
  108,   91,   72,   91,   91,   91,  246,   53,   49,   41,
   76,   39,   41,   40,   39,   21,   40,  250,   50,   91,
   91,  101,   91,   94,   30,   94,   94,   94,   51,   22,
   21,  200,   21,  105,   74,  148,   21,  144,  106,  107,
  169,   94,   94,  251,   94,   89,   22,   89,   89,   89,
  147,   21,   61,   54,   76,  103,  201,  202,  149,  115,
  129,  108,  134,   89,   89,   32,   89,   90,  132,   90,
   90,   90,  113,  158,   11,  187,  189,  114,  151,  127,
  173,  174,  125,   91,  152,   90,   90,  126,   90,  134,
    5,  113,  192,  194,    6,  154,  114,  135,  221,    1,
  214,  146,  227,  222,    7,   94,  122,   76,  123,   64,
  235,   63,  162,   87,    8,  132,  241,    9,   10,   11,
   88,  242,   89,  163,  182,  209,  122,   89,  123,   47,
  186,   45,  166,  185,   44,  109,   46,  161,  231,  113,
  156,  172,   11,   77,  114,   39,   40,   41,  184,   90,
   40,   41,  171,   42,   31,   34,   39,   40,   41,  183,
   59,   60,   61,   62,   42,  228,  131,  196,   31,  197,
   84,  134,  107,  204,   11,   32,  107,  155,  142,  135,
   79,   59,   60,   61,   62,   11,  107,  107,  107,  107,
  107,  107,  208,  257,  108,  156,  107,  132,  108,  107,
  107,  107,  232,  245,   53,   49,  210,   42,  108,  108,
  108,  108,  108,  108,   47,   50,   91,   76,  108,   44,
   91,  108,  108,  108,   41,   51,   39,   21,   40,  211,
   91,   91,   91,   91,   91,   91,  230,  237,   94,  229,
   91,  212,   94,   91,   91,   91,  218,  146,   21,   61,
   54,  219,   94,   94,   94,   94,   94,   94,  220,  205,
   89,  122,   94,  123,   89,   94,   94,   94,  206,  223,
  122,  224,  123,  142,   89,   89,   89,   89,   89,   89,
  119,  225,   90,  119,   89,  234,   90,   89,   89,   89,
  190,  121,  191,  193,  121,  236,   90,   90,   90,   90,
   90,   90,   40,   41,  134,  249,   90,   12,  134,   90,
   90,   90,  135,   20,   20,  239,  135,  240,  134,  243,
   59,   60,   61,   62,   20,   20,  135,  244,  134,   83,
  132,  134,  134,  134,  132,  247,  135,  108,  254,  135,
  135,  135,   20,  255,  132,   39,   40,   41,   20,  256,
  259,   47,  186,   42,  132,  185,   44,  132,  132,  132,
   65,    7,   45,   43,  260,   44,  261,   46,    6,   20,
  184,   47,  137,   45,   43,  168,   44,   68,   46,   20,
   64,  213,   63,   49,   67,   47,   20,   45,   43,  130,
   44,  248,   46,   83,  117,  253,   45,   43,   47,   44,
   45,   46,    0,   44,   99,   46,    0,  100,   83,   47,
  139,   45,   43,  116,   44,    0,   46,    0,  118,   47,
   20,   45,   43,    0,   44,    0,   46,  120,    0,    0,
   39,   40,   41,  124,    0,    0,    0,   90,   42,   20,
    5,    0,    0,    0,    6,  135,    0,  138,  140,   90,
    0,    0,  110,    0,    7,    0,    0,    0,    0,    0,
   83,    0,  150,  121,    8,    0,    0,    9,   10,   11,
  107,    0,    0,    0,    6,    0,    0,    0,    0,    0,
  160,  121,   20,  110,    7,    0,    0,   73,    0,    0,
    0,  175,    0,  181,    8,   74,   90,    9,   10,   11,
    0,    0,    0,    0,    0,  153,    0,  198,  199,    0,
   68,    0,    0,    0,   68,   20,    0,   67,  207,   73,
    0,   67,    0,    0,   68,    0,    5,   20,   75,    0,
    6,   67,    0,  121,   68,   98,    0,   68,   68,   68,
    7,   67,  217,    0,   67,   67,   67,    0,    0,   20,
    8,    0,    0,    9,   10,   11,    0,    0,    0,    0,
    0,  141,    0,    0,    0,    0,    0,   39,   40,   41,
  167,    0,   90,    0,    0,   42,   39,   40,   41,  195,
    0,    0,    0,    0,   42,    0,  110,   39,   40,   41,
  136,   59,   60,   61,   62,   42,  226,    0,    0,  238,
    0,   39,   40,   41,    0,  175,    0,    0,    0,   42,
   39,   40,   41,    0,   39,   40,   41,    0,   42,  110,
   73,    0,   42,    0,   73,   39,   40,   41,   74,    0,
    0,    0,   74,   42,   73,   39,   40,   41,    0,    0,
    0,    0,   74,   42,   73,    0,    0,   73,   73,   73,
    5,    0,   74,    0,    6,   74,   74,   74,    0,    5,
    0,    0,    0,    6,    7,    0,    5,    0,    0,    0,
    6,    0,    0,    7,    8,    0,    0,    9,   10,   11,
    7,    0,    0,    8,    0,    0,    9,   10,   11,    0,
    8,    0,    5,    9,   10,   11,    6,    0,    0,    0,
    0,    5,    0,    0,    0,    6,    7,    0,    0,    0,
    5,    0,    0,    0,    6,    7,    8,    0,    0,    9,
   10,   11,    0,    0,    7,    8,    0,  107,    9,   10,
   11,    6,    0,    0,    8,    0,    0,    9,   10,   11,
    0,    7,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    8,    0,    0,    9,   10,   11,
};
}
static short yycheck[];
static { yycheck(); }
static void yycheck() {
yycheck = new short[] {                         40,
   46,   42,   43,   43,   45,   45,   47,   44,   40,   40,
   40,   41,   42,   43,   46,   45,   59,   47,   40,   60,
  270,   62,  257,   43,   46,   45,  261,   41,   42,   43,
   44,   45,   41,   47,   40,   44,  123,  123,   36,   44,
   60,   44,   62,   59,   67,   59,   60,   41,   62,   41,
   42,   43,   44,   45,   40,   47,   61,   41,   61,   43,
   33,   45,   41,   13,   17,   44,   43,   59,   60,   67,
   62,   41,   40,   43,   44,   45,   59,   59,   59,   41,
   30,   41,   44,   41,   44,   44,   44,  256,   59,   59,
   60,  256,   62,   41,    2,   43,   44,   45,   59,   44,
   59,  256,   61,  256,   12,   44,   44,   80,  261,  123,
  108,   59,   60,  282,   62,   41,   61,   43,   44,   45,
   59,   59,   59,   59,   74,  261,  281,  282,   81,   40,
   58,  123,   41,   59,   60,   46,   62,   41,   66,   43,
   44,   45,   42,   96,  285,  122,  123,   47,   40,   57,
  113,  114,   42,  123,  256,   59,   60,   47,   62,   41,
  256,   42,  125,  126,  260,  256,   47,   41,  257,  256,
  256,  256,  170,  262,  270,  123,   43,  127,   45,   60,
  203,   62,  257,  256,  280,   41,  257,  283,  284,  285,
  263,  262,  265,   41,   41,  148,   43,  123,   45,   40,
   41,   42,  257,   44,   45,  203,   47,   41,   41,   42,
   44,  256,  285,  256,   47,  256,  257,  258,   59,  123,
  257,  258,   59,  264,  270,  256,  256,  257,  258,  256,
  271,  272,  273,  274,  264,  275,  256,  256,  270,   41,
  256,  123,  256,   41,  285,   46,  260,  256,  270,  123,
  256,  271,  272,  273,  274,  285,  270,  271,  272,  273,
  274,  275,   41,  257,  256,   44,  280,  123,  260,  283,
  284,  285,  256,  256,  256,  256,  256,  256,  270,  271,
  272,  273,  274,  275,   40,  256,  256,  237,  280,   45,
  260,  283,  284,  285,  256,  256,  256,  256,  256,  256,
  270,  271,  272,  273,  274,  275,   41,  215,  256,   44,
  280,  123,  260,  283,  284,  285,  123,  256,  256,  256,
  256,  262,  270,  271,  272,  273,  274,  275,  262,   41,
  256,   43,  280,   45,  260,  283,  284,  285,   41,  262,
   43,  125,   45,  270,  270,  271,  272,  273,  274,  275,
   41,   59,  256,   44,  280,   41,  260,  283,  284,  285,
  123,   41,  125,  126,   44,  123,  270,  271,  272,  273,
  274,  275,  257,  258,  256,  123,  280,  123,  260,  283,
  284,  285,  256,    1,    2,  257,  260,  257,  270,  257,
  271,  272,  273,  274,   12,   13,  270,  257,  280,   17,
  256,  283,  284,  285,  260,  256,  280,  123,   41,  283,
  284,  285,   30,   41,  270,  256,  257,  258,   36,   41,
   41,   40,   41,  264,  280,   44,   45,  283,  284,  285,
   40,    0,   42,   43,   41,   45,   41,   47,    0,   57,
   59,   40,   41,   42,   43,  108,   45,  123,   47,   67,
   60,  156,   62,    7,  123,   40,   74,   42,   43,   65,
   45,  229,   47,   81,   40,  125,   42,   43,   40,   45,
   42,   47,   -1,   45,   59,   47,   -1,   31,   96,   40,
   41,   42,   43,   59,   45,   -1,   47,   -1,   42,   40,
  108,   42,   43,   -1,   45,   -1,   47,   44,   -1,   -1,
  256,  257,  258,   50,   -1,   -1,   -1,   21,  264,  127,
  256,   -1,   -1,   -1,  260,   69,   -1,   71,   72,   33,
   -1,   -1,   36,   -1,  270,   -1,   -1,   -1,   -1,   -1,
  148,   -1,   86,   47,  280,   -1,   -1,  283,  284,  285,
  256,   -1,   -1,   -1,  260,   -1,   -1,   -1,   -1,   -1,
   97,   65,  170,   67,  270,   -1,   -1,  123,   -1,   -1,
   -1,  115,   -1,  117,  280,  123,   80,  283,  284,  285,
   -1,   -1,   -1,   -1,   -1,   89,   -1,  131,  132,   -1,
  256,   -1,   -1,   -1,  260,  203,   -1,  256,  142,  125,
   -1,  260,   -1,   -1,  270,   -1,  256,  215,  125,   -1,
  260,  270,   -1,  117,  280,  125,   -1,  283,  284,  285,
  270,  280,  159,   -1,  283,  284,  285,   -1,   -1,  237,
  280,   -1,   -1,  283,  284,  285,   -1,   -1,   -1,   -1,
   -1,  125,   -1,   -1,   -1,   -1,   -1,  256,  257,  258,
  125,   -1,  156,   -1,   -1,  264,  256,  257,  258,  125,
   -1,   -1,   -1,   -1,  264,   -1,  170,  256,  257,  258,
  259,  271,  272,  273,  274,  264,  125,   -1,   -1,  216,
   -1,  256,  257,  258,   -1,  229,   -1,   -1,   -1,  264,
  256,  257,  258,   -1,  256,  257,  258,   -1,  264,  203,
  256,   -1,  264,   -1,  260,  256,  257,  258,  256,   -1,
   -1,   -1,  260,  264,  270,  256,  257,  258,   -1,   -1,
   -1,   -1,  270,  264,  280,   -1,   -1,  283,  284,  285,
  256,   -1,  280,   -1,  260,  283,  284,  285,   -1,  256,
   -1,   -1,   -1,  260,  270,   -1,  256,   -1,   -1,   -1,
  260,   -1,   -1,  270,  280,   -1,   -1,  283,  284,  285,
  270,   -1,   -1,  280,   -1,   -1,  283,  284,  285,   -1,
  280,   -1,  256,  283,  284,  285,  260,   -1,   -1,   -1,
   -1,  256,   -1,   -1,   -1,  260,  270,   -1,   -1,   -1,
  256,   -1,   -1,   -1,  260,  270,  280,   -1,   -1,  283,
  284,  285,   -1,   -1,  270,  280,   -1,  256,  283,  284,
  285,  260,   -1,   -1,  280,   -1,   -1,  283,  284,  285,
   -1,  270,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,  280,   -1,   -1,  283,  284,  285,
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
"lista_constantes : constante",
"lista_constantes : lista_constantes ',' constante",
"lista_constantes : lista_constantes constante",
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
"constante : ENTERO_I",
"constante : FLOAT_F",
};

//#line 1097 ".\Gramitica.y"
	private AnalizadorLexico a_lexico;
	private int zona_funcion = 0;
	public Parser(AnalizadorLexico a_lexico){
        this.a_lexico = a_lexico;
    }


//#line 631 "Parser.java"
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
//#line 59 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el nombre del programa( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 5:
//#line 60 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta la primer '{' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 6:
//#line 61 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta la ultima '}' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 7:
//#line 62 ".\Gramitica.y"
{ System.err.println("Error sintactico : Faltan las '{' '}' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 12:
//#line 71 ".\Gramitica.y"
{ System.err.println("Error sintactico : Faltan el ; en la sentencia ejecutable( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 14:
//#line 77 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta ';' en la declaracion (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 16:
//#line 79 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta ';' en la declaracion de funcion (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 18:
//#line 88 ".\Gramitica.y"
{
                                                             EntradaTablaSimbolos entrada = (EntradaTablaSimbolos) val_peek(0).obj;
                                                             if (entrada != null){
                                                                /* Creamos la clave con el lexama y el ambiente actual*/
                                                                String clave = (String) entrada.getLexema() + ":" + ManejadorAmbitos.getInstance().getAmbitoActual();
                                                                /* Primero se fija si existe en la tabla de simbolos*/
                                                                if (TablaSimbolo.getInstance().contiene(clave)){
                                                                    /*Si existe se fija si el ambito es el mismo*/
                                                                    if (Objects.equals(TablaSimbolo.getInstance().get(clave).getAmbito(), ManejadorAmbitos.getInstance().getAmbitoActual())){
                                                                        System.err.println("Error: Intentaste declarar una variable que ya esta declarada en ese ambito + (Linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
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
//#line 117 ".\Gramitica.y"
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
                                                                        System.err.println("Error: Intentaste declarar una variable que ya esta declarada en ese ambito + (Linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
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
//#line 156 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta la ',' y/o ';' en la declaración de variables (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 21:
//#line 160 ".\Gramitica.y"
{ System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Declaracion detectada"); yynerrs++; }
break;
case 22:
//#line 162 ".\Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Declaracion Prefija detectada");
    }
break;
case 23:
//#line 168 ".\Gramitica.y"
{
                                                                EntradaTablaSimbolos identificador = (EntradaTablaSimbolos) val_peek(0).obj;
                                                                EntradaTablaSimbolos prefijo = (EntradaTablaSimbolos) val_peek(2).obj;
                                                                TablaSimbolo tablaSimbolo = TablaSimbolo.getInstance();
                                                                ManejadorAmbitos manejadorAmbitos = ManejadorAmbitos.getInstance();
                                                                String ambito = manejadorAmbitos.ambitoMasCercano(prefijo.getLexema().toString());
                                                                if (ambito != null){
                                                                    EntradaTablaSimbolos entradaBuscada = tablaSimbolo.get(identificador.getLexema().toString() + ":" + ambito);
                                                                    if (entradaBuscada != null){
                                                                        yyval.obj = entradaBuscada;
                                                                    } else{
                                                                        yyval.obj = null;
                                                                        System.err.println("Error sintactico: No se encuentra la variable " + identificador.getLexema().toString() + " en el ambito "+prefijo.getLexema().toString()+" Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Declaracion detectada"); yynerrs++;
                                                                    }
                                                                } else {
                                                                    yyval.obj = null;
                                                                    System.err.println("Error sintactico: No se encuentra el ambito "+prefijo.getLexema().toString()+" Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Declaracion detectada"); yynerrs++;

    }                                                           }
break;
case 24:
//#line 193 ".\Gramitica.y"
{
                                                                    String ambitoActual = ManejadorAmbitos.getInstance().getAmbitoActual();
                                                                    EntradaTablaSimbolos entrada = TablaSimbolo.getInstance().get(val_peek(1).sval + ":" + ambitoActual);
                                                                    entrada.setCantParametros(val_peek(0).ival);
                                                                    ManejadorTerceto.getInstance().nuevo(val_peek(1).sval + "_END", null, null);
                                                                }
break;
case 25:
//#line 204 ".\Gramitica.y"
{
                                                             EntradaTablaSimbolos entrada = (EntradaTablaSimbolos) val_peek(1).obj;
                                                             if (entrada != null){
                                                                /* Aca creamos la clave con el lexama y el ambito*/
                                                                String clave = (String) entrada.getLexema() + ":" + ManejadorAmbitos.getInstance().getAmbitoActual();
                                                                /* Primero se fija si existe en la tabla de simbolos*/
                                                                if (TablaSimbolo.getInstance().contiene(clave)){
                                                                    /* Si existe se fija si el ambito es el mismo*/
                                                                    if (Objects.equals(TablaSimbolo.getInstance().get(clave).getAmbito(), ManejadorAmbitos.getInstance().getAmbitoActual())){
                                                                        System.err.println("Error: Intentaste declarar una funcion que ya esta declarada en ese ambito");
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
//#line 238 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 27:
//#line 239 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta el tipo en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 28:
//#line 243 ".\Gramitica.y"
{
                                                                        String ambitoActual = ManejadorAmbitos.getInstance().getAmbitoActual();
                                                                        yyval.ival = TablaSimbolo.getInstance().getCantidadParametros(ambitoActual);
                                                                        System.out.println("Linea "+ AnalizadorLexico.getcontador_lineas().get() + ": Funcion detectada");
                                                                        zona_funcion--;
                                                                        ManejadorAmbitos.getInstance().cerrarAmbito();
    }
break;
case 29:
//#line 250 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta ')' en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 30:
//#line 251 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta '{' en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 31:
//#line 252 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta '}' en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 34:
//#line 263 ".\Gramitica.y"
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
                                                                                    System.err.println("Error: Intentaste declarar una variable que ya esta declarada en ese ambito + (Linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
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
//#line 291 ".\Gramitica.y"
{
                                                                            EntradaTablaSimbolos entrada = (EntradaTablaSimbolos) val_peek(0).obj;


                                                                             if (entrada != null){
                                                                                entrada.setUso("parametro");
                                                                                entrada.setTipoParametro("copia-resultado");
                                                                                /* Creamos la clave con el lexema y el ambito actual*/
                                                                                String clave = (String) entrada.getLexema() + ":" + ManejadorAmbitos.getInstance().getAmbitoActual();
                                                                                /* Primero se fija si existe en la tabla de simbolos*/
                                                                                if (TablaSimbolo.getInstance().contiene(clave)){
                                                                                    /* Si existe se fija si el ambito es el mismo*/
                                                                                    if (Objects.equals(TablaSimbolo.getInstance().get(clave).getAmbito(), ManejadorAmbitos.getInstance().getAmbitoActual())){
                                                                                        System.err.println("Error: Intentaste declarar una variable que ya esta declarada en ese ambito + (Linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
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
//#line 318 ".\Gramitica.y"
{
                                                                            EntradaTablaSimbolos identificador = (EntradaTablaSimbolos) val_peek(0).obj;
                                                                            TablaSimbolo tablaSimbolo = TablaSimbolo.getInstance();
                                                                            ManejadorAmbitos manejadorAmbitos = ManejadorAmbitos.getInstance();
                                                                            identificador.setUso("parametro");
                                                                            identificador.setTipoParametro("lambda");
                                                                            identificador.setTipo("int");
                                                                            String clave = (String) identificador.getLexema() + ":" + manejadorAmbitos.getAmbitoActual();
                                                                            if (tablaSimbolo.contiene(clave)){
                                                                                if (Objects.equals(tablaSimbolo.get(clave).getAmbito(), manejadorAmbitos.getAmbitoActual())){
                                                                                    System.err.println("Error: Intentaste declarar una variable que ya esta declarada en ese ambito + (Linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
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
//#line 347 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre del parámetro (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 40:
//#line 348 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre del parámetro con CR (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 41:
//#line 349 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre del parámetro lambda (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 42:
//#line 352 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta el tipo del parámetro (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 43:
//#line 353 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta el tipo del parámetro lambda (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 49:
//#line 367 ".\Gramitica.y"
{
                                                                    EntradaTablaSimbolos identificador = (EntradaTablaSimbolos) val_peek(2).obj;
                                                                    if (identificador != null){
                                                                        identificador.setTipo("int");
                                                                        String lex = (String) identificador.getLexema();
                                                                        String ambito = ManejadorAmbitos.getInstance().getAmbitoActual();
                                                                        String clave = lex + ":" + ambito;
                                                                        EntradaTablaSimbolos entrada_existente = TablaSimbolo.getInstance().get(clave);
                                                                        if (entrada_existente != null || ManejadorAmbitos.getInstance().ambitoMasCercano(lex, ambito)!= null){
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
                                                                            	System.err.println( "Error semantico ( linea " + AnalizadorLexico.getcontador_lineas().get() + " ): Los tipos no son compatibles");
                                                                            	 yynerrs++;
                                                                            }
                                                                        }
                                                                        else{
                                                                        	System.err.println("Error: La variable a la que se quiere asignar no esta dentro del alcance o no esta definida + ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                yynerrs++;

                                                                        }
                                                                    }else{
                                                                        System.err.println("Error: La variable a la que se quiere asignar no esta dentro del alcance o no esta definida + ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                        yynerrs++;
                                                                    }
                                                                    }
break;
case 50:
//#line 405 ".\Gramitica.y"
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
                                                                                    	System.err.println( "Error semantico ( linea " + AnalizadorLexico.getcontador_lineas().get() + " ): Los tipos no son compatibles");
                                                                                    	 yynerrs++;
                                                                                    }
                                                                                }
                                                                                else{
                                                                                	System.err.println("Error sintactico: La variable a la que se quiere asignar no esta dentro del alcance o no esta definida + ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                    yynerrs++;
                                                                                }
    }
break;
case 51:
//#line 431 ".\Gramitica.y"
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
                                                                                    		System.err.println ("Error de tipo en la asignacion multiple en linea " + AnalizadorLexico.getcontador_lineas().get());
                                                                                    		yynerrs++;
                                                                                    	}
                                                                                }
                                                                            }else{
                                                                                manejador.nuevo("=",arr_identificadores[i],new OperandoString("0"));
                                                                                System.out.println("WARNING: hay menos elementos del lado derecha en la asignacion multiple");
                                                                            }
                                                                        }
                                                                    }else{
                                                                        System.err.println("Error sintanctico: Hay mas constantes que variables + ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                        yynerrs++;
                                                                    }
    }
break;
case 52:
//#line 465 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta la expresión en la asignación (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 53:
//#line 466 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta el IDENTIFICADOR en la asignación (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 54:
//#line 467 ".\Gramitica.y"
{ System.err.println("Error sintáctico: No se puede asignar en una declaracion (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 55:
//#line 472 ".\Gramitica.y"
{
                                                                          EntradaTablaSimbolos entrada = (EntradaTablaSimbolos) val_peek(0).obj;
                                                                          OperandoPuntero op_puntero= new OperandoPuntero(entrada);
                                                                          Operando[] resultado = {op_puntero};
                                                                          yyval.obj = resultado;
    }
break;
case 56:
//#line 479 ".\Gramitica.y"
{
                                                                          Operando[] acumulada = (Operando[]) val_peek(2).obj;
                                                                          EntradaTablaSimbolos entrada = (EntradaTablaSimbolos) val_peek(0).obj;
                                                                          OperandoPuntero op1 = new OperandoPuntero(entrada);
                                                                          Operando[] resultado = new Operando[acumulada.length+1];
                                                                          System.arraycopy(acumulada, 0, resultado, 0, acumulada.length);
                                                                          resultado[acumulada.length] = op1;
                                                                          yyval.obj = resultado;
    }
break;
case 57:
//#line 488 ".\Gramitica.y"
{ System.err.println("Error sintactico : Faltan , entre las constantes( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 58:
//#line 491 ".\Gramitica.y"
{

                                                                         EntradaTablaSimbolos identificador = (EntradaTablaSimbolos) val_peek(0).obj;
                                                                         if (identificador != null){
                                                                            String lex = (String) identificador.getLexema();
                                                                            String ambito = ManejadorAmbitos.getInstance().getAmbitoActual();
                                                                            String clave = lex + ":" + ambito;
                                                                            EntradaTablaSimbolos entrada_existente = TablaSimbolo.getInstance().get(clave);
                                                                            if (entrada_existente != null || ManejadorAmbitos.getInstance().ambitoMasCercano(lex, ambito)!= null){
                                                                                /*Si existe la variable en el ambito devuelvo un arreglo con un solo elemento que luego se unira al acumulado de la lista*/

                                                                                /*Aca sabemos que todos los identificadores que reconozcamos van a ser de tipo entero*/
                                                                                identificador.setTipo("int");
                                                                                OperandoPuntero op_puntero= new OperandoPuntero(identificador);
                                                                                Operando[] resultado = {op_puntero};
                                                                                yyval.obj = resultado;
                                                                            }else{
                                                                                System.err.println("Error: La variable a la que se quiere asignar no esta dentro del alcance o no esta definida + ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                OperandoString res = new OperandoString("null");
                                                                                Operando[] resultado = {res};
                                                                                yyval.obj = resultado;
                                                                                yynerrs++;
                                                                                }
                                                                         }else{
                                                                            System.err.println("Error: La variable a la que se quiere asignar no esta dentro del alcance o no esta definida + ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                            OperandoString res = new OperandoString("null");
                                                                            Operando[] resultado = {res};
                                                                            yyval.obj = resultado;
                                                                            yynerrs++;
                                                                         }
                                                                         }
break;
case 59:
//#line 523 ".\Gramitica.y"
{
                                                                         Operando[] acumulada = (Operando[]) val_peek(2).obj;
                                                                         EntradaTablaSimbolos identificador = (EntradaTablaSimbolos) val_peek(0).obj;
                                                                         if (identificador != null){
                                                                            identificador.setTipo("int");
                                                                            String lex = (String) identificador.getLexema();
                                                                            String ambito = ManejadorAmbitos.getInstance().getAmbitoActual();
                                                                            String clave = lex + ":" + ambito;
                                                                            EntradaTablaSimbolos entrada_existente = TablaSimbolo.getInstance().get(clave);
                                                                            if (entrada_existente != null || ManejadorAmbitos.getInstance().ambitoMasCercano(lex, ambito)!= null){
                                                                                /*Si existe la variable en el ambito devuelvo un arreglo con un solo elemento que luego se unira al acumulado de la lista*/
                                                                                OperandoPuntero op_puntero = new OperandoPuntero(identificador);
                                                                                Operando[] resultado = new Operando[acumulada.length+1];
                                                                                System.arraycopy(acumulada, 0, resultado, 0, acumulada.length);
                                                                                resultado[acumulada.length] = op_puntero;
                                                                                yyval.obj = resultado;
                                                                            }else{
                                                                                System.err.println("Error: La variable a la que se quiere asignar no esta dentro del alcance o no esta definida + ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                OperandoString res = new OperandoString("null");
                                                                                Operando[] resultado = {res};
                                                                                yyval.obj = resultado;
                                                                                yynerrs++;
                                                                         }
                                                                         }else{
                                                                            System.err.println("Error: La variable a la que se quiere asignar no esta dentro del alcance o no esta definida + ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                            OperandoString res = new OperandoString("null");
                                                                            Operando[] resultado = {res};
                                                                            yyval.obj = resultado;
                                                                            yynerrs++;
                                                                         }

}
break;
case 60:
//#line 558 ".\Gramitica.y"
{
                                                                        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF-ELSE detectada");
                                                                        ManejadorTerceto.getInstance().completarSalto(true,val_peek(4).ival,val_peek(2).ival + 1);
                                                                        ManejadorTerceto.getInstance().completarSalto(false,val_peek(2).ival,ManejadorTerceto.getInstance().getProx());
    }
break;
case 61:
//#line 564 ".\Gramitica.y"
{
                                                                        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF detectada");
                                                                        ManejadorTerceto.getInstance().completarSalto(true,val_peek(2).ival,ManejadorTerceto.getInstance().getProx());
    }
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
//#line 592 ".\Gramitica.y"
{
                                                                        Operando op1 = (Operando) val_peek(1).obj;
                                                                        ManejadorTerceto.getInstance().nuevo("BI", op1, null);
                                                                        ManejadorTerceto.getInstance().completarSalto(true, val_peek(1).ival, ManejadorTerceto.getInstance().getProx());
    }
break;
case 72:
//#line 600 ".\Gramitica.y"
{
                                                                        EntradaTablaSimbolos entrada1 = (EntradaTablaSimbolos) val_peek(3).obj;
                                                                        EntradaTablaSimbolos entrada2 = (EntradaTablaSimbolos) val_peek(1).obj;

                                                                        OperandoPuntero op1 = new OperandoPuntero(entrada1);
                                                                        OperandoPuntero op2 = new OperandoPuntero(entrada2);
                                                                        if (Integer.parseInt(entrada1.getLexema().toString()) > Integer.parseInt(entrada2.getLexema().toString())){
                                                                            yyval.obj = new OperandoTerceto(ManejadorTerceto.getInstance().nuevo(">",op1,op2)); /*A este valor es donde se tiene que volver cada vez que termine el ciclo*/
                                                                        } else if(Integer.parseInt(entrada1.getLexema().toString()) < Integer.parseInt(entrada2.getLexema().toString())){
                                                                            yyval.obj = new OperandoTerceto(ManejadorTerceto.getInstance().nuevo("<",op1,op2)); /*A este valor es donde se tiene que volver cada vez que termine el ciclo*/
                                                                        } else {
                                                                            System.err.println("Warning: Las constantes en el ciclo son iguales, nunca se va a ejecutar( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                            yyval.obj = new OperandoTerceto(ManejadorTerceto.getInstance().nuevo("==",op1,op2)); /*A este valor es donde se tiene que volver cada vez que termine el ciclo*/
                                                                        }
                                                                        Operando ope1 = (Operando) yyval.obj;
                                                                        yyval.ival = ManejadorTerceto.getInstance().nuevo("BF", ope1, null);
    }
break;
case 73:
//#line 617 ".\Gramitica.y"
{ System.err.println("Error sintactico : Faltan los ( ) en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 74:
//#line 618 ".\Gramitica.y"
{ System.err.println("Error sintactico : Faltan  ) en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;  }
break;
case 75:
//#line 619 ".\Gramitica.y"
{ System.err.println("Error sintactico : Faltan  ( en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 77:
//#line 624 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el IDENTIFICADOR en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;  }
break;
case 78:
//#line 625 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el FROM en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 79:
//#line 626 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta la primer constante en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;  }
break;
case 80:
//#line 627 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el TO en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;  }
break;
case 81:
//#line 628 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta la segunda constante en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 82:
//#line 629 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta algun elemento del FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 83:
//#line 634 ".\Gramitica.y"
{
                                                                        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de cadena detectada");
                                                                        OperandoString cadena = new OperandoString(val_peek(1).sval);
                                                                        ManejadorTerceto.getInstance().nuevo("print",cadena,null);
    }
break;
case 84:
//#line 640 ".\Gramitica.y"
{
                                                                        if (val_peek(1).obj != null){
                                                                            Operando op1 = (Operando) val_peek(1).obj;
                                                                            ManejadorTerceto.getInstance().nuevo("print",op1,null);
                                                                            System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de expresión detectada");
                                                                        }else{
                                                                            System.err.println("Error: Estas queriendo imprimir una variable o una expresion que contiene una variable que no existe o no esta definida en ese entorno ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                            yynerrs++;
                                                                        }
    }
break;
case 86:
//#line 653 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el argumento en la impresion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 87:
//#line 658 ".\Gramitica.y"
{							if (zona_funcion > 0) {
                                                                        if (val_peek(1).obj != null){
                                                                            Operando op1 = (Operando) val_peek(1).obj;
                                                                            ManejadorTerceto.getInstance().nuevo("return",op1,null);
                                                                            System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia RETURN detectada");
                                                                        }else{
                                                                            System.err.println("Error: Estas queriendo retornar una variable o una expresion que contiene una variable que no existe o no esta definida en ese entorno ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                            yynerrs++;
                                                                        }
                                                                        } else {
                                                                        	System.err.println("Error sintactico estas haciendo un retorno fuera de una funcion");
                                                                        	yynerrs++;
                                                                        }
    }
break;
case 88:
//#line 672 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el argumento en el retorno( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 89:
//#line 679 ".\Gramitica.y"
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
                                                                            System.err.println("Error sintactico : Los tipos de la operacion son incompatibles ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;
                                                                            yyval = null;
                                                                        }
    }
break;
case 90:
//#line 696 ".\Gramitica.y"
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
                                                                            System.err.println("Error sintactico : Los tipos de la operacion son incompatibles ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;
                                                                            yyval = null;
                                                                        }
    }
break;
case 91:
//#line 712 ".\Gramitica.y"
{ yyval = val_peek(0);}
break;
case 92:
//#line 713 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion de la derecha en el + ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 93:
//#line 714 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion de la derecha en el - ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 94:
//#line 715 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta la expresión a la izquierda del '+' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 98:
//#line 725 ".\Gramitica.y"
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
                                                                            System.err.println("Error sintactico : Los tipos de la operacion son incompatibles ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;
                                                                            yyval = null;
                                                                        }

    }
break;
case 99:
//#line 743 ".\Gramitica.y"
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
                                                                            System.err.println("Error sintactico : Los tipos de la operacion son incompatibles ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;
                                                                            yyval = null;
                                                                        }
    }
break;
case 100:
//#line 759 ".\Gramitica.y"
{ yyval = val_peek(0);}
break;
case 101:
//#line 760 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el termino en el * ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 102:
//#line 761 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el termino en el / ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 103:
//#line 762 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta el término a la izquierda del '*' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 104:
//#line 763 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta el término a la izquierda del '/' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 105:
//#line 764 ".\Gramitica.y"
{ System.err.println("Error sintactico : Faltan los terminos en el * ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 106:
//#line 765 ".\Gramitica.y"
{ System.err.println("Error sintactico : Faltan los terminos en el / ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 107:
//#line 770 ".\Gramitica.y"
{
                                                                        /*Aca agarras lo que te da la accion semantica en el yylval al detectar un identificador (osea una entrada a la tabla de simbolos) y la pones en*/
                                                                        /*un nuevo objeto para construir con ese un operador para pasarlo arriba con $$*/
                                                                        /*ANTES IGUAL VAMOS A CHEQUAR QUE EXISTA EN EL AMBITO Y EN LA TABLA DE SIMBOLOS*/

                                                                        EntradaTablaSimbolos identificador = (EntradaTablaSimbolos) val_peek(0).obj;

                                                                        if (identificador != null){
                                                                            String lex = (String) identificador.getLexema();
                                                                            String ambito = ManejadorAmbitos.getInstance().getAmbitoActual();
                                                                            String clave = lex + ":" + ambito;
                                                                            EntradaTablaSimbolos entrada_existente = TablaSimbolo.getInstance().get(clave);
                                                                            /*Si esta en la tabla de simbolos (Con el mismo ambito) o esta en otro ambito del padre o abuelo...*/
                                                                            if (entrada_existente != null || ManejadorAmbitos.getInstance().ambitoMasCercano(lex, ambito)!= null){
                                                                                OperandoPuntero resultado = new OperandoPuntero(entrada_existente);
                                                                                yyval = new ParserVal(resultado);
                                                                            }else{
                                                                                yyval.obj = null;
                                                                                System.err.println("Error: No se encuentra la variable "+lex+" en el ambito( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                yynerrs++;
                                                                            }
                                                                        }
                                                                        else{
                                                                            yyval.obj = null;
                                                                            System.err.println("Error: No se encuentra la variable  en el ambito( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                            yynerrs++;
                                                                        }
    }
break;
case 108:
//#line 799 ".\Gramitica.y"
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
case 109:
//#line 817 ".\Gramitica.y"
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
case 114:
//#line 853 ".\Gramitica.y"
{ System.err.println("Error sintactico : Faltan operador entre las constantes ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 115:
//#line 857 ".\Gramitica.y"
{
                                                                    /* Aca se verifica que el identificador de la llamada de la funcion exista y este dentro del rango*/
                                                                    EntradaTablaSimbolos identificador = (EntradaTablaSimbolos) val_peek(3).obj;
                                                                    TablaSimbolo tablaSimbolo = TablaSimbolo.getInstance();
                                                                    Operando[] arr_argumentos = (Operando[]) val_peek(1).obj;
                                                                    if (identificador != null){
                                                                        String lex = (String) identificador.getLexema();
                                                                        String ambito = ManejadorAmbitos.getInstance().getAmbitoActual();
                                                                        String clave = lex + ":" + ambito;
                                                                        EntradaTablaSimbolos entrada_existente = tablaSimbolo.get(clave);
                                                                        if (entrada_existente != null && Objects.equals(entrada_existente.getTipoParametro(), "lambda")){
                                                                            if (Objects.equals(val_peek(1).sval, "lambda")){
                                                                                /*Llamada a una funcion lambda*/
                                                                                Operando op1 = new OperandoPuntero(entrada_existente);
                                                                                Operando[] op2 = (Operando[]) val_peek(1).obj;
                                                                                OperandoTerceto id_llamada = new OperandoTerceto(ManejadorTerceto.getInstance().nuevo("CALL_lambda",op1,op2[0]));
                                                                                System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Llamada a funcion lambda detectada: ");
                                                                                yyval.obj = id_llamada;
                                                                            }else{
                                                                                System.err.println("Error: Las funciones lambda se llaman sin flecha + ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                yynerrs++;
                                                                            }
                                                                        }else if (entrada_existente != null || ManejadorAmbitos.getInstance().ambitoMasCercano(lex, ambito)!= null){
                                                                            /*Y aca la meto en el operador 1 del terceto*/
                                                                            Operando op1 = new OperandoPuntero(identificador);
                                                                            /*Por ultimo creo el terceto nuevo*/
                                                                            StringBuilder variables = new StringBuilder();
                                                                            variables.append(arr_argumentos[0].toString());
                                                                            for (int i = 1; i < arr_argumentos.length; i++){
                                                                                variables.append('-').append(arr_argumentos[i].toString());
                                                                            }
                                                                            OperandoString operandoString = new OperandoString(variables.toString());
                                                                            OperandoTerceto id_llamada = new OperandoTerceto(ManejadorTerceto.getInstance().nuevo("CALL",op1,operandoString));
                                                                            System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Llamada a funcion detectada: ");
                                                                            yyval.obj = id_llamada;

                                                                            /*A partir de aca se hace el chequeo de los parametros formales que se pasan a la funcion*/
                                                                            /*Ahora como hacemos para encontrar donde esta definida la funcion para saber en que ambito buscar, Esto lo podria solucionar con lo que se hace primero de buscar el identificador, osea va a ser el mismo ambito que el identificador, mas el mismo*/


                                                                            String ambito_parametro = ambito + ":" + lex;
                                                                            int cantParametrosPasados = 0;
                                                                            for (int i=0; i < arr_argumentos.length; i++){
                                                                                Operando argumento_actual = arr_argumentos[i];
                                                                                EntradaTablaSimbolos entrada = tablaSimbolo.get(argumento_actual + ":" + ambito_parametro);
                                                                                if (entrada == null || !Objects.equals(entrada.getUso(), "parametro")){
                                                                                    System.err.println("Error: El parametro formal que estas buscando no esta definido en la funcion + ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                    yynerrs++;
                                                                                } else {
                                                                                    cantParametrosPasados++;
                                                                                }
                                                                            }
                                                                            if ( entrada_existente != null && entrada_existente.getCantParametros() != cantParametrosPasados){
                                                                                System.err.println("Error: La cantidad de parametros reales no coincide con la declaracion de la funcion + ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                yynerrs++;
                                                                            }

                                                                        }else{
                                                                            System.err.println("Error: La funcion que se quiere llamar no esta dentro del alcance o no esta definida + ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                            yynerrs++;
                                                                        }
                                                                    }
                                                                    else{
                                                                        System.err.println("Error: La funcion que se quiere llamar no esta dentro del alcance o no esta definida + ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                        yynerrs++;
                                                                    }
                                                                }
break;
case 116:
//#line 936 ".\Gramitica.y"
{
                                                                        /*Aca agarro lo que me trajo argumento (Que es un operandoPuntero apuntando a la entrada de la tabla de simbolos) y lo pongo en un arreglo de 1 elemento para que despues la proxima regla lo use para unirlo al arreglo acumulado*/
                                                                        Operando arg = (Operando) val_peek(0).obj;
                                                                        Operando[] resultado = {arg};
                                                                        yyval.obj = resultado;
    }
break;
case 117:
//#line 942 ".\Gramitica.y"
{   Operando[] acumulada = (Operando[]) val_peek(2).obj;
                                                                        Operando arg = (Operando) val_peek(0).obj;
                                                                        Operando[] nueva = {arg};
                                                                        Operando[] resultado = new Operando[acumulada.length + 1];
                                                                        System.arraycopy(acumulada, 0, resultado, 0, acumulada.length);
                                                                        resultado[acumulada.length] = nueva[0];
                                                                        yyval.obj = resultado;


    }
break;
case 118:
//#line 955 ".\Gramitica.y"
{
                                                                        /*Aca hay que chequear que el identificador pertenezca al ambito de la funcion y este en la tabla de simbolos*/
                                                                        /*Ademas de chequear que si la expresion contiene variables, que estas esten en el rango de la llamada de la funcion*/
                                                                        /*Como no le puedo hacer llegar el ambito de la funcion que se esta llamando, se lo paso a la llamada y que lo verifique ella*/
                                                                        /*Del chequeo de lo que ponga del lado izquierdo de la flecha se encarga la regla de expresion*/

                                                                        EntradaTablaSimbolos identificador = (EntradaTablaSimbolos) val_peek(0).obj;
                                                                        OperandoPuntero nuevoOperando = new OperandoPuntero(identificador);
                                                                        yyval.obj = nuevoOperando;
                                                                        /*Chequeamos que la expresion no sea un float*/
                                                                        Operando expresion = (Operando) val_peek(2).obj;
                                                                        if (expresion.getTipo() == "float"){
                                                                            System.err.println("Error sintactico : El tipo del parametro real no puede ser float ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;
                                                                        }
                                                                        }
break;
case 119:
//#line 970 ".\Gramitica.y"
{
                                                                            /*Aca, por si estas llamando una lambda, todavia no lo tomamos como error, lo pasamos a la regla de arriba y que ella (teniendo el identificador) se fije si era una lambda o no.*/

                                                                            /*Chequeamos que la expresion no sea un float*/
                                                                            Operando expresion = (Operando) val_peek(0).obj;

                                                                            if (expresion.getTipo() == "float"){
                                                                                System.err.println("Error sintactico : El tipo del parametro real no puede ser float ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;
                                                                            }else{
                                                                                yyval.sval = "lambda";
                                                                                yyval.obj = expresion;
                                                                            }
                                                                        }
break;
case 121:
//#line 986 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el parametro formal( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 122:
//#line 989 ".\Gramitica.y"
{
                                                                            if (val_peek(1).obj != null){
                                                                                Operando op1 = (Operando) val_peek(1).obj;
                                                                                op1.setTipo("int");
                                                                                yyval.obj = op1;
                                                                                ManejadorTerceto.getInstance().nuevo("trunc",op1,null);
                                                                                System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia TRUNC de expresión detectada");
                                                                            }else{
                                                                                System.err.println("Error: Estas queriendo truncar una variable o una expresion que contiene una variable que no existe o no esta definida en ese entorno ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                yynerrs++;
                                                                            }
                                                                        }
break;
case 123:
//#line 1003 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el ')' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 124:
//#line 1004 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion dentro de trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 125:
//#line 1005 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el '(' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 126:
//#line 1006 ".\Gramitica.y"
{ System.err.println("Error sintactico : Expresion invalida dentro de trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 128:
//#line 1011 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta '(' y ')' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 129:
//#line 1015 ".\Gramitica.y"
{ System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Expresion Lambda detectada");
                                                                          ManejadorAmbitos manejadorAmbitos = ManejadorAmbitos.getInstance();
                                                                          ManejadorTerceto.getInstance().nuevo("lamda-"+manejadorAmbitos.getCant_lambdas()+"_END", null, null);

     }
break;
case 130:
//#line 1022 ".\Gramitica.y"
{
                                                                         EntradaTablaSimbolos entrada = (EntradaTablaSimbolos) val_peek(2).obj;
                                                                         ManejadorAmbitos manejadorAmbitos = ManejadorAmbitos.getInstance();
                                                                         manejadorAmbitos.aumentarLambdas();
                                                                         String ambito = manejadorAmbitos.getAmbitoActual();
                                                                         manejadorAmbitos.nuevoAmbito(ambito + ":" + "lambda-" + manejadorAmbitos.getCant_lambdas());
                                                                         /*Agregamos el parametro a la tabla de simbolo*/
                                                                         entrada.setTipo("int");
                                                                         entrada.setUso("parametro");
                                                                         entrada.setAmbito(manejadorAmbitos.getAmbitoActual());
                                                                         TablaSimbolo.getInstance().agregarSimbolo(entrada.getLexema().toString() + ":" + manejadorAmbitos.getAmbitoActual(), entrada);
                                                                         OperandoPuntero retorno = new OperandoPuntero(entrada);
                                                                         yyval.obj = retorno;
                                                                         ManejadorTerceto.getInstance().nuevo("lambda-" + manejadorAmbitos.getCant_lambdas(), null, null);
    }
break;
case 131:
//#line 1039 ".\Gramitica.y"
{
                                                                             ManejadorAmbitos manejadorAmbitos = ManejadorAmbitos.getInstance();
                                                                             manejadorAmbitos.cerrarAmbito();
    }
break;
case 132:
//#line 1047 ".\Gramitica.y"
{
                                                                        Operando op1 = (Operando) val_peek(2).obj;
                                                                        Operando op2 = (Operando) val_peek(0).obj;
                                                                        yyval.obj = new OperandoTerceto(ManejadorTerceto.getInstance().nuevo(val_peek(1).sval, op1, op2));
     }
break;
case 134:
//#line 1055 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta una expresion en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 135:
//#line 1056 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el comparador en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 136:
//#line 1057 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el comparador en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 148:
//#line 1079 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta ';' en la sentencia ejecutable (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 149:
//#line 1082 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el contenido del bloque( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 150:
//#line 1083 ".\Gramitica.y"
{ System.err.println("Error sintactico : Hay una declaracion en el contenido del bloque( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 151:
//#line 1088 ".\Gramitica.y"
{ EntradaTablaSimbolos s = (EntradaTablaSimbolos) val_peek(0).obj;
                                                                              s.setTipo("int");
                                                                              }
break;
case 152:
//#line 1091 ".\Gramitica.y"
{ EntradaTablaSimbolos s = (EntradaTablaSimbolos) val_peek(0).obj;
                                                                              s.setTipo("float");
                                                                              }
break;
//#line 1915 "Parser.java"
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
