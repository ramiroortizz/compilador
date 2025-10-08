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
    0,    0,    0,    2,    2,    2,    2,    1,    1,    3,
    3,    3,    4,    4,    6,    7,    7,    7,    9,    9,
   10,    8,    8,    8,    8,    8,   12,   12,   11,   11,
   13,   13,   13,   13,   13,   14,   14,   14,   15,   15,
    5,    5,    5,    5,    5,   16,   16,   16,   16,   16,
   16,   22,   22,   17,   17,   17,   17,   17,   24,   24,
   24,   26,   26,   18,   18,   28,   28,   28,   28,   28,
   29,   29,   29,   29,   29,   29,   19,   19,   19,   19,
   19,   30,   20,   20,   21,   21,   21,   21,   21,   21,
   21,   31,   31,   31,   31,   31,   31,   31,   32,   32,
   32,   32,   32,   32,   32,   33,   36,   36,   37,   37,
   38,   38,   35,   35,   35,   35,   35,   35,   39,   34,
   27,   27,   41,   41,   41,   40,   40,   40,   40,   40,
   40,   25,   25,   25,   42,   23,   23,
};
final static short yylen[] = {                            2,
    4,    3,    1,    3,    3,    3,    2,    2,    1,    2,
    1,    2,    2,    1,    1,    1,    3,    2,    1,    1,
    3,    8,    8,    8,    8,    1,    7,    7,    1,    3,
    2,    3,    2,    1,    1,    1,    2,    1,    1,    2,
    1,    1,    1,    1,    1,    4,    4,    4,    4,    4,
    4,    1,    3,    7,    5,    7,    5,    1,    3,    2,
    2,    6,    4,    4,    4,    7,    5,    6,    6,    1,
    6,    6,    6,    6,    6,    3,    5,    5,    5,    5,
    1,    4,    5,    5,    3,    3,    1,    3,    3,    3,
    3,    3,    3,    1,    3,    3,    3,    3,    1,    1,
    2,    1,    1,    1,    1,    4,    1,    3,    3,    1,
    2,    1,    4,    4,    3,    3,    4,    1,    2,   10,
    3,    1,    2,    3,    3,    1,    1,    1,    1,    1,
    1,    1,    3,    1,    2,    1,    1,
};
final static short yydefred[] = {                         0,
    0,    0,    0,    3,    0,    0,    0,    0,    0,   15,
    0,    0,    9,    0,   11,    0,    0,   14,   16,    0,
   26,   41,   42,   43,   44,   45,   58,   81,    0,    0,
    0,    0,    0,    0,    0,   70,    0,    0,  136,  137,
    0,  128,  129,  130,  131,    0,  126,  127,    0,  103,
    0,  100,    0,    0,    0,   94,  102,  104,  105,  118,
    0,  122,    0,    0,    2,    0,    5,    8,   12,   10,
    0,    0,    0,   20,    0,    0,    0,   18,    0,    4,
    0,    0,    0,   21,    0,    0,    0,    0,    0,   29,
   34,   35,    0,    0,    0,    0,    0,  132,    0,  134,
    0,    0,    0,    0,    0,    0,  119,    0,    0,  101,
    0,    0,    0,    0,    0,    0,    0,   60,    0,    0,
    0,    0,    0,    0,    0,    1,    0,    0,   17,    0,
   52,    0,   47,   46,   40,   33,    0,   31,    0,    0,
    0,   76,    0,    0,    0,  135,    0,   65,   64,   88,
   89,   95,   96,  125,    0,    0,  107,  110,    0,  115,
    0,  116,    0,   59,    0,    0,    0,    0,    0,    0,
    0,    0,   63,   97,   92,   98,   93,    0,   82,    0,
    0,    0,    0,   51,   50,    0,   49,   48,   32,   30,
    0,    0,    0,    0,    0,    0,  133,    0,    0,  106,
  117,  114,  113,    0,    0,   57,   55,   79,   77,   80,
   78,   84,   83,    0,    0,    0,   53,    0,    0,    0,
    0,    0,    0,    0,  109,  108,    0,    0,   62,    0,
    0,    0,    0,   28,   69,   73,   75,    0,   74,   72,
   71,    0,   56,   54,    0,    0,    0,   27,   66,    0,
   23,   24,   25,   22,    0,    0,  120,
};
final static short yydgoto[] = {                          3,
   12,    4,   13,   14,   15,   16,   17,   18,   19,   20,
   89,   21,   90,   91,   92,   22,   23,   24,   25,   26,
  155,  130,   52,   53,   99,   27,   54,   35,   36,   28,
   55,   56,   57,   58,   59,  156,  157,  158,   60,   61,
   62,  100,
};
final static short yysindex[] = {                       -84,
  213,  204,    0,    0,  -20,  -34,  183,  -19,   31,    0,
  352,  360,    0,  -55,    0,  -12,   85,    0,    0, -180,
    0,    0,    0,    0,    0,    0,    0,    0,  378,  187,
 -159, -169, -151, -172,  304,    0,  237,   91,    0,    0,
   95,    0,    0,    0,    0, -228,    0,    0,  -38,    0,
   -2,    0,  304,   70,   78,    0,    0,    0,    0,    0,
  187,    0,  269,  187,    0,  390,    0,    0,    0,    0,
  147, -169,  -41,    0,   82, -120, -228,    0,  187,    0,
  379, -147,    8,    0,  110,  -95, -147,  -90,   -4,    0,
    0,    0, -228,  143,  149, -228,  396,    0,  -54,    0,
  -50,  -46,  -31,  -17,  -16,  187,    0,  -27,  355,    0,
   17,  156,  187,  256,  283,  187,  -21,    0,  295,  310,
   16,  176,  222,  392,  405,    0, -169,  170,    0,  115,
    0,  112,    0,    0,    0,    0,   29,    0, -169,  167,
   41,    0,  -82,   49,   75,    0,  409,    0,    0,    0,
    0,    0,    0,    0,  -26,  280,    0,    0,  433,    0,
  -10,    0,  297,    0,   16,  105,   78,  105,   78,   16,
  304,  -48,    0,    0,    0,    0,    0,  -47,    0,  -43,
   39,   38,  223,    0,    0, -228,    0,    0,    0,    0,
  204, -228, -228,  -59, -228, -228,    0,   92,  187,    0,
    0,    0,    0,  224,  -58,    0,    0,    0,    0,    0,
    0,    0,    0,  243,  -71,  204,    0,  430,  326,  335,
   34,  344,  346,  356,    0,    0,  204,   56,    0,  204,
  204,  204,  440,    0,    0,    0,    0,  368,    0,    0,
    0,  446,    0,    0,  452,  478,  345,    0,    0,  374,
    0,    0,    0,    0,  187,  382,    0,
};
final static short yyrindex[] = {                         0,
    0,    0,    0,    0,  133,    0,    0,    0,    0,    0,
    0,  415,    0,    0,    0,    0,    0,    0,    0,  139,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    3,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,   33,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,  431,    0,    0,    0,    0,
  114,    0,   64,    0,  109,    0,    0,    0,    0,    0,
    0,    0,    0,    0,   44,   73,    0,  100,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,  313,    0,    0,    0,    0,    0,    0,    0,    0,
   42,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,  101,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,  336,    0,    0,    0,    0,    0,
    0,    0,    0,    0,   98,   59,   89,  119,  145,  128,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,  408,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,  330,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,  339,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,
};
final static short yygindex[] = {                         0,
   25,    0,   20,    0,    0,  577,  370,    0,   51,   -7,
  -57,    0,  299,    0,    0,    0,    0,    0,    0,    0,
  692,    0,  386,    0,  -28,    0,  385,    0,    0,    0,
   81,  -39,    0,    0,    0,    0, -191,    0,    0,   54,
    0,    0,
};
final static int YYTABLESIZE=808;
static short yytable[];
static { yytable();}
static void yytable(){
yytable = new short[]{                         50,
  229,   82,   76,   70,  149,   34,   46,  226,   74,   74,
  207,  209,   82,  160,  128,  211,  114,   46,  115,   32,
   63,   48,   50,   47,  117,   31,   29,   72,   39,   40,
  203,   68,  114,   50,  115,   66,  140,  173,    2,  139,
  114,   50,  115,   99,   99,   99,   99,   99,   68,   99,
  114,  232,  115,   50,   98,   50,   50,   48,  114,   47,
  115,   99,   99,  256,   99,   74,  134,   78,   74,  182,
   64,   50,   98,   87,  237,   87,   87,   87,  215,  175,
  177,  139,  123,   95,   39,   68,   85,   39,   96,   79,
  105,   87,   87,   86,   87,   87,   84,  213,   50,   90,
   50,   90,   90,   90,  116,   50,   50,   50,   50,   93,
  118,   50,   50,   38,  244,   10,   38,   90,   90,  119,
   90,  147,   13,   78,  120,   99,  129,   31,   76,   85,
  106,   85,   85,   85,  108,   75,   31,   10,  124,   46,
   36,   37,  205,   36,   37,   77,  103,   85,   85,  135,
   85,  104,   19,  107,  114,   87,  115,   19,  186,   91,
  136,   91,   91,   91,  123,  138,   68,   19,  121,   19,
  188,    1,   19,  185,   39,   40,   19,   91,   91,  193,
   91,   90,   20,  142,  231,   86,  127,   86,   86,   86,
   98,   50,   31,   19,  167,  169,  164,   39,   40,   20,
   69,  148,  221,   86,   86,  150,   86,  206,  208,  151,
  183,   85,  210,  139,   75,  218,  178,   38,   39,   40,
  124,   33,   49,  228,  152,   41,   82,   46,   38,   39,
   40,   46,   42,   43,   44,   45,   41,   68,  153,  154,
  233,   91,   48,   71,   47,  202,   10,   50,  198,   30,
  121,  242,   68,  113,  245,  246,  247,   10,   99,  171,
  172,   68,   99,  133,   68,   68,   68,   86,   42,   43,
   44,   45,  163,   99,   99,   99,   99,   99,  103,  101,
  179,  102,   99,  104,  189,   99,   99,   99,   87,  191,
   39,   40,   87,  214,  212,   82,   48,  123,   47,   39,
   46,  123,  192,   87,   87,   87,   87,   87,   82,  123,
  195,  243,   87,   46,   90,   87,   87,   87,   90,   13,
  200,  123,   82,  199,  123,  123,  123,   46,   38,   90,
   90,   90,   90,   90,   82,   11,  196,  204,   90,   46,
   75,   90,   90,   90,   85,  216,  227,  225,   85,   82,
   38,   39,   40,  124,   46,   36,   37,  124,   41,   85,
   85,   85,   85,   85,   19,  230,  235,  187,   85,   19,
  184,   85,   85,   85,   91,  236,  112,  124,   91,  112,
  124,  124,  124,  121,  239,   73,  240,  121,   19,   91,
   91,   91,   91,   91,   20,  162,  241,  114,   91,  115,
   86,   91,   91,   91,   86,   39,   40,  121,  249,  143,
  121,  121,  121,  255,    7,   86,   86,   86,   86,   86,
  103,  101,  257,  102,   86,  104,   97,   86,   86,   86,
    6,  110,  180,  112,  114,   61,  115,  190,   38,   39,
   40,    0,   38,   39,   40,  181,   41,  114,  111,  115,
   41,  111,   67,   42,   43,   44,   45,    0,    0,    5,
    0,   68,  131,    6,    0,    0,    0,    0,    5,  254,
    0,    0,    6,  201,  103,  101,   65,  102,  141,  104,
  144,  145,    0,    7,   67,    0,    8,    9,   10,    0,
    0,    0,    7,    0,    0,    8,    9,   10,    0,    0,
    0,    0,   80,    0,    0,    0,    0,   42,   43,   44,
   45,   38,   39,   40,  126,    0,    0,    0,    0,   41,
  146,    0,    0,    0,   38,   39,   40,  122,  194,    0,
    0,    0,   41,  197,    0,    0,    0,    0,   38,   39,
   40,    0,    0,    0,    0,    0,   41,    0,    0,    0,
   38,   39,   40,    0,  234,    0,    0,    0,   41,    5,
    0,    0,    0,    6,  248,   38,   39,   40,   61,    0,
  250,  217,   61,   41,    0,    0,  251,  219,  220,  222,
  223,  224,    0,    7,    0,   67,    8,    9,   10,   67,
    0,    0,   61,    0,   68,   61,   61,   61,   68,    0,
    5,    0,  252,    0,    6,    0,  238,    5,   88,   67,
    0,    6,   67,   67,   67,    5,    0,    0,   68,    6,
    0,   68,   68,   68,    7,  111,    0,    8,    9,   10,
    0,    7,    0,    5,    8,    9,   10,    6,    0,    7,
    0,    0,    8,    9,   10,    5,    0,    0,   88,    6,
    0,    5,    0,    0,    0,    6,    0,    7,  111,    0,
    8,    9,   10,  137,    5,    0,    0,    0,    6,    7,
    0,    0,    8,    9,   10,    7,    0,    0,    8,    9,
   10,    0,    0,    0,  111,    5,    0,    0,    7,    6,
    0,    8,    9,   10,    0,    5,    0,    0,   51,    6,
    0,    5,    0,   88,    0,    6,    0,    5,    0,    7,
    0,    6,    8,    9,   10,   88,    0,    0,    0,    7,
    0,   83,    8,    9,   10,    7,    0,    0,    8,    9,
   10,    7,  109,    5,    8,    9,   10,    6,    0,    0,
   51,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,  121,    0,  124,  125,    0,    7,    0,    0,
    8,    9,   10,    0,    0,    0,    0,    0,    0,    0,
  132,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,  161,
    0,    0,    0,    0,  165,    0,    0,  170,
};
}
static short yycheck[];
static { yycheck(); }
static void yycheck() {
yycheck = new short[] {                          7,
   59,   40,   44,   59,   59,   40,   45,  199,   16,   17,
   59,   59,   40,   41,   72,   59,   43,   45,   45,   40,
   40,   60,   30,   62,   53,   46,    2,   40,  257,  258,
   41,   12,   43,   41,   45,   11,   41,   59,  123,   44,
   43,   49,   45,   41,   42,   43,   44,   45,   29,   47,
   43,  123,   45,   61,   35,   63,   64,   60,   43,   62,
   45,   59,   60,  255,   62,   73,   59,   17,   76,  127,
   40,   79,   53,   41,   41,   43,   44,   45,   41,  119,
  120,   44,   41,  256,   41,   66,  256,   44,  261,  270,
   37,   59,   60,  263,   62,  265,  256,   59,  106,   41,
  108,   43,   44,   45,   51,  113,  114,  115,  116,  261,
   41,  119,  120,   41,   59,  285,   44,   59,   60,   42,
   62,   97,   59,   73,   47,  123,   76,   46,   44,   41,
   40,   43,   44,   45,   40,  256,   46,  285,   41,   45,
   41,   41,  171,   44,   44,   61,   42,   59,   60,   40,
   62,   47,   44,   59,   43,  123,   45,   44,   44,   41,
  256,   43,   44,   45,  123,  256,  147,   59,   41,   61,
   59,  256,   59,   59,  257,  258,   44,   59,   60,  262,
   62,  123,   44,   41,  256,   41,   40,   43,   44,   45,
  171,  199,   46,   61,  114,  115,   41,  257,  258,   61,
  256,  256,  262,   59,   60,  256,   62,  256,  256,  256,
   41,  123,  256,   44,  256,  191,   41,  256,  257,  258,
  123,  256,   40,  282,  256,  264,   40,   45,  256,  257,
  258,   45,  271,  272,  273,  274,  264,  218,  256,  256,
  216,  123,   60,  256,   62,  256,  285,  255,  275,  270,
  123,  227,  233,  256,  230,  231,  232,  285,  256,  281,
  282,  242,  260,  256,  245,  246,  247,  123,  271,  272,
  273,  274,  256,  271,  272,  273,  274,  275,   42,   43,
   59,   45,  280,   47,  256,  283,  284,  285,  256,  123,
  257,  258,  260,  256,  256,   40,   60,  256,   62,  256,
   45,  260,  262,  271,  272,  273,  274,  275,   40,   41,
  262,  256,  280,   45,  256,  283,  284,  285,  260,  256,
   41,  280,   40,   44,  283,  284,  285,   45,  256,  271,
  272,  273,  274,  275,   40,  123,  262,   41,  280,   45,
  256,  283,  284,  285,  256,  123,  123,  256,  260,   40,
  256,  257,  258,  256,   45,  256,  256,  260,  264,  271,
  272,  273,  274,  275,  256,  123,   41,  256,  280,  256,
  256,  283,  284,  285,  256,   41,   41,  280,  260,   44,
  283,  284,  285,  256,   41,   16,   41,  260,  256,  271,
  272,  273,  274,  275,  256,   41,   41,   43,  280,   45,
  256,  283,  284,  285,  260,  257,  258,  280,   41,  261,
  283,  284,  285,   40,    0,  271,  272,  273,  274,  275,
   42,   43,   41,   45,  280,   47,  123,  283,  284,  285,
    0,   46,   41,   49,   43,  123,   45,  139,  256,  257,
  258,   -1,  256,  257,  258,   41,  264,   43,   41,   45,
  264,   44,  123,  271,  272,  273,  274,   -1,   -1,  256,
   -1,  123,   77,  260,   -1,   -1,   -1,   -1,  256,  125,
   -1,   -1,  260,   41,   42,   43,  125,   45,   93,   47,
   95,   96,   -1,  280,  125,   -1,  283,  284,  285,   -1,
   -1,   -1,  280,   -1,   -1,  283,  284,  285,   -1,   -1,
   -1,   -1,  125,   -1,   -1,   -1,   -1,  271,  272,  273,
  274,  256,  257,  258,  125,   -1,   -1,   -1,   -1,  264,
  125,   -1,   -1,   -1,  256,  257,  258,  259,  143,   -1,
   -1,   -1,  264,  125,   -1,   -1,   -1,   -1,  256,  257,
  258,   -1,   -1,   -1,   -1,   -1,  264,   -1,   -1,   -1,
  256,  257,  258,   -1,  125,   -1,   -1,   -1,  264,  256,
   -1,   -1,   -1,  260,  125,  256,  257,  258,  256,   -1,
  125,  186,  260,  264,   -1,   -1,  125,  192,  193,  194,
  195,  196,   -1,  280,   -1,  256,  283,  284,  285,  260,
   -1,   -1,  280,   -1,  256,  283,  284,  285,  260,   -1,
  256,   -1,  125,   -1,  260,   -1,  221,  256,   32,  280,
   -1,  260,  283,  284,  285,  256,   -1,   -1,  280,  260,
   -1,  283,  284,  285,  280,   49,   -1,  283,  284,  285,
   -1,  280,   -1,  256,  283,  284,  285,  260,   -1,  280,
   -1,   -1,  283,  284,  285,  256,   -1,   -1,   72,  260,
   -1,  256,   -1,   -1,   -1,  260,   -1,  280,   82,   -1,
  283,  284,  285,   87,  256,   -1,   -1,   -1,  260,  280,
   -1,   -1,  283,  284,  285,  280,   -1,   -1,  283,  284,
  285,   -1,   -1,   -1,  108,  256,   -1,   -1,  280,  260,
   -1,  283,  284,  285,   -1,  256,   -1,   -1,    7,  260,
   -1,  256,   -1,  127,   -1,  260,   -1,  256,   -1,  280,
   -1,  260,  283,  284,  285,  139,   -1,   -1,   -1,  280,
   -1,   30,  283,  284,  285,  280,   -1,   -1,  283,  284,
  285,  280,   41,  256,  283,  284,  285,  260,   -1,   -1,
   49,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   61,   -1,   63,   64,   -1,  280,   -1,   -1,
  283,  284,  285,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   79,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,  108,
   -1,   -1,   -1,   -1,  113,   -1,   -1,  116,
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
"expresion : error '+' error",
"expresion : error '-' error",
"expresion : expresion '+' error",
"expresion : expresion '-' error",
"termino : termino '*' factor",
"termino : termino '/' factor",
"termino : factor",
"termino : error '*' error",
"termino : error '/' error",
"termino : termino '*' error",
"termino : termino '/' error",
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

//#line 368 "Gramitica.y"

//#line 594 "Parser.java"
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
case 54:
//#line 179 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF-ELSE detectada");
      }
break;
case 55:
//#line 183 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF detectada");
      }
break;
case 56:
//#line 187 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ';' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 57:
//#line 188 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ';' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 60:
//#line 193 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el '(' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 61:
//#line 194 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ')' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 62:
//#line 197 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ENDIF en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 63:
//#line 198 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ENDIF en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 64:
//#line 202 "Gramitica.y"
{ System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia FOR detectada"); }
break;
case 65:
//#line 203 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ';' en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 67:
//#line 207 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan los ( ) en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 68:
//#line 208 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan  ) en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 69:
//#line 209 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan  ( en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 71:
//#line 214 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el IDENTIFICADOR en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 72:
//#line 215 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el FROM en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 73:
//#line 216 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la primer constante en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 74:
//#line 217 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el TO en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 75:
//#line 218 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la segunda constante en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 76:
//#line 219 "Gramitica.y"
{ System.err.println("Error sintactico : Falta algun elemento del FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 77:
//#line 224 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de cadena detectada");
      }
break;
case 78:
//#line 228 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de expresión detectada");
      }
break;
case 79:
//#line 231 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ';' en la impresion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 80:
//#line 232 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ';' en la impresion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 82:
//#line 236 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el argumento en la impresion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 83:
//#line 241 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia RETURN detectada");
      }
break;
case 84:
//#line 244 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ';' en el return( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 85:
//#line 251 "Gramitica.y"
{
        yyval = new ParserVal(new EntradaTablaSimbolos("Entero",null,"constante",0));
        yyval.obj.setValor((int)val_peek(2).obj.getValor()+(int)val_peek(0).obj.getValor());
        System.out.println("Se sumaron los valores "+val_peek(2).obj.getValor()+" y "+val_peek(0).obj.getValor());
    }
break;
case 86:
//#line 257 "Gramitica.y"
{
        yyval.obj.setValor((int)val_peek(2).obj.getValor()-(int)val_peek(0).obj.getValor());
        System.out.println("Se restaron los valores "+val_peek(2).obj.getValor()+ " y "+val_peek(0).obj.getValor());
    }
break;
case 87:
//#line 262 "Gramitica.y"
{
            yyval.obj.setValor(val_peek(0).obj.getValor());
        }
break;
case 88:
//#line 265 "Gramitica.y"
{ System.err.println("Error sintactico : Falta alguna expresion en el + ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 89:
//#line 266 "Gramitica.y"
{ System.err.println("Error sintactico : Falta alguna expresion en el - ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 90:
//#line 267 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion de la derecha en el + ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 91:
//#line 268 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion de la derecha en el - ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 94:
//#line 274 "Gramitica.y"
{
        yyval.obj.setValor(val_peek(0).obj.getValor());
    }
break;
case 95:
//#line 277 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el termino en el * ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 96:
//#line 278 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el termino en el / ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 97:
//#line 279 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el termino en el * ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 98:
//#line 280 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el termino en el / ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 100:
//#line 286 "Gramitica.y"
{
        yyval.obj.setValor(val_peek(0).obj.getValor());
    }
break;
case 111:
//#line 310 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el parametro real( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 112:
//#line 311 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la flecha que indica a que parametro real pertenece( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 113:
//#line 314 "Gramitica.y"
{ System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia TRUNC detectada correctamente"); }
break;
case 114:
//#line 315 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ')' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 115:
//#line 316 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion dentro de trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 116:
//#line 317 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el '(' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 117:
//#line 318 "Gramitica.y"
{ System.err.println("Error sintactico : Expresion invalida dentro de trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 119:
//#line 323 "Gramitica.y"
{ System.err.println("Error sintactico : Falta '(' y ')' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 123:
//#line 337 "Gramitica.y"
{ System.err.println("Error sintactico : Falta una expresion en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 124:
//#line 338 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el comparador en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 125:
//#line 339 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el comparador en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 135:
//#line 359 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el contenido del bloque( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
//#line 1082 "Parser.java"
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
