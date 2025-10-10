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
   16,   16,   16,   22,   22,   22,   17,   17,   17,   24,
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
    3,    2,    4,    1,    3,    2,    6,    4,    1,    3,
    2,    2,    6,    4,    3,    7,    5,    6,    6,    1,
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
    0,   28,   43,   44,   45,   46,   47,   59,   79,    0,
    0,    0,    0,    0,    0,    0,   70,    0,    0,  139,
  140,    0,    0,    0,   99,  100,    0,  105,    0,    0,
    0,   94,  104,  106,  107,  121,    0,  131,  132,  133,
  134,  129,  130,    0,    0,    0,    0,    0,  125,    0,
    0,    2,    0,    5,    8,   12,   11,    0,    0,    0,
   22,    0,    0,    0,    0,   16,   15,    0,    4,   51,
    0,   23,    0,    0,    0,    0,    0,   31,   36,   37,
    0,    0,    0,    0,    0,  135,   65,  137,    0,    0,
    0,  122,    0,    0,    0,  103,    0,    0,    0,  108,
    0,    0,    0,    0,    0,    0,    0,   61,    0,    0,
   80,    0,   82,    0,    1,    0,    0,    0,   14,   13,
   19,    0,   54,   20,    0,   42,   35,    0,   33,    0,
    0,    0,   76,    0,    0,    0,  138,    0,   97,   98,
    0,    0,  110,  113,    0,  118,    0,  119,    0,   89,
   91,   90,    0,   86,    0,   87,   95,   92,   96,   93,
  128,   60,    0,    0,   64,    0,   58,   77,   78,   81,
    0,    0,    0,    0,   56,   34,   32,    0,    0,    0,
    0,    0,    0,  136,    0,    0,  109,  120,  117,  116,
    0,    0,    0,    0,    0,   55,    0,    0,    0,    0,
    0,    0,    0,  112,  111,    0,   63,   57,    0,    0,
    0,    0,   30,   69,   73,   75,    0,   74,   72,   71,
    0,    0,    0,    0,   29,   66,    0,   25,   26,   27,
   24,    0,    0,  123,
};
final static short yydgoto[] = {                          3,
   13,    4,   14,   15,   16,   17,   18,   19,   20,   21,
   97,   22,   98,   99,  100,   23,   24,   25,   26,   27,
  161,  142,   50,   66,  107,   28,   67,   36,   37,   29,
   51,  174,   52,   53,   54,   55,  162,  163,  164,   56,
   68,   69,  108,
};
final static short yysindex[] = {                      -101,
  288,  626,    0,    0,   -9,  -28,  476,  395,   65,   81,
    0,  356,  489,    0,    0,  -43,  -25,    4,  -42,    0,
 -192,    0,    0,    0,    0,    0,    0,    0,    0,  500,
  447, -131, -129, -118, -128,  305,    0,  153,   20,    0,
    0,  456,  399, -215,    0,    0, -148,    0,  293, -215,
  154,    0,    0,    0,    0,    0,  -34,    0,    0,    0,
    0,    0,    0,  -22,  143,  305,  110,  476,    0,  418,
  467,    0,  521,    0,    0,    0,    0,   -1, -129,  -12,
    0,  106,  -97, -215,  -91,    0,    0,  476,    0,    0,
  293,    0,  135,  -77, -148,  -59,  171,    0,    0,    0,
 -215,  157,  -51, -215,  533,    0,    0,    0,  289,  289,
  476,    0,  -38,  146,  154,    0,  -52,  429,  429,    0,
  386,  386,  -39,  180,  476,  476, -124,    0,  293,  191,
    0,  325,    0,  337,    0,  476, -129,  226,    0,    0,
    0,   18,    0,    0,  293,    0,    0,  -31,    0, -129,
  125,   -8,    0, -109,   12,   27,    0,  539,    0,    0,
  -16,  270,    0,    0,  131,    0,   34,    0,  221,    0,
    0,    0,  154,    0,  154,    0,    0,    0,    0,    0,
    0,    0,  293,  293,    0,  305,    0,    0,    0,    0,
  293,   15,  173, -215,    0,    0,    0,  626, -215, -215,
  -81, -215, -215,    0,   10,  476,    0,    0,    0,    0,
  186, -147,  187,  -82,  626,    0,  555,  274,  275,  -35,
  285,  306,  324,    0,    0,  626,    0,    0,  626,  626,
  626,  571,    0,    0,    0,    0,  328,    0,    0,    0,
  577,  593,  610,  347,    0,    0,  348,    0,    0,    0,
    0,  476,  336,    0,
};
final static short yyrindex[] = {                         0,
    0,    0,    0,    0,   56,    0,    0,    0,    0,    0,
    0,    0,  389,    0,    0,    0,    0,    0,    0,    0,
   69,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    8,    0,
    0,    0,    0,    0,    0,    0,    0,    0,  -40,   48,
   79,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,  391,    0,    0,    0,    0,   42,    0,    0,
    0,   38,    0,    0,    0,    0,    0,    0,    0,    0,
  -29,    0,   28,   30,    0,   39,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,  101,    0,    0,    0,    0,    0,
    0,    0,    0,  339,    0,    0,    0,    0,  -27,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,  -26,    0,    0,  -15,    0,    0,   43,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
  304,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,  123,    0,  149,    0,    0,    0,    0,    0,
    0,    0,   17,   57,    0,    0,    0,    0,    0,    0,
   29,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,  346,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,  459,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,  481,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,
};
final static short yygindex[] = {                         0,
  253,    0,  294,    0,    0,  534,  329,    0,   67,   -7,
   47,    0,  242,    0,    0,    0,    0,    0,    0,    0,
  837,    0,  507,    0,  -32,    0,  338,    0,    0,    0,
   51,  184,  234,    0,    0,    0,    0,  -90,    0,    0,
  -11,    0,    0,
};
final static int YYTABLESIZE=973;
static short yytable[];
static { yytable();}
static void yytable(){
yytable = new short[]{                         48,
   48,   47,  166,   45,   43,  236,   44,  109,   46,   81,
   81,   35,  110,  126,   79,   77,   87,   47,   52,   45,
   43,    2,   44,   48,   46,   63,  118,   62,  119,   48,
   33,   83,   50,  127,   48,   48,   32,   63,  137,   62,
  231,   40,   41,   49,   32,  123,  140,   83,  101,  101,
  101,  101,  101,  126,  101,  214,   48,  127,  150,  111,
   48,  194,   48,   48,   84,   32,  101,  101,   41,  101,
   40,   41,   81,   40,  210,   81,  118,   88,  119,   38,
   48,   21,   38,   39,   85,   21,   39,   53,  102,  102,
  102,  102,  102,  115,  102,  126,   21,  124,   21,   21,
   21,   48,   48,   48,   70,   48,  102,  102,  227,  102,
   48,   48,   22,   48,   48,  225,   21,   48,   48,   85,
   71,   85,   85,   85,   92,  138,   93,  103,   48,   22,
  101,  185,  104,   94,  228,   95,   11,   85,   85,  127,
   85,   88,  101,   88,   88,   88,   85,   40,   41,  141,
  128,   32,  200,  212,    1,   11,  186,  187,   82,   88,
   88,  253,   88,   83,  144,   83,   83,   83,  173,  175,
  102,  208,  109,  230,  146,   40,   41,  110,  147,  124,
  220,   83,   83,  192,   83,  118,  168,  119,  118,   84,
  119,   84,   84,   84,  109,  121,  149,  153,   48,  110,
  122,   85,   63,  169,   62,   40,   41,   84,   84,  154,
   84,  151,   76,   86,  150,   52,  181,   39,   40,   41,
  182,   40,   41,   88,  196,   42,   48,   34,  126,   50,
   78,  188,  126,   39,   40,   41,   58,   59,   60,   61,
   49,   42,  126,   82,   48,   83,   11,  198,   58,   59,
   60,   61,  126,  199,   30,  126,  126,  126,  205,   82,
   31,  211,   11,  101,   73,  224,  193,  101,  136,  150,
  213,   84,  127,  202,   40,   41,  127,  101,  101,  101,
  101,  101,  101,   41,   53,   40,  127,  101,  203,  209,
  101,  101,  101,   21,   38,  215,  127,   21,   39,  127,
  127,  127,  176,  102,  177,  179,   75,  102,  226,  229,
  207,   21,  124,  206,  234,  235,  124,  102,  102,  102,
  102,  102,  102,   75,   22,  238,  124,  102,   47,  106,
  102,  102,  102,   44,   85,  118,  124,  119,   85,  124,
  124,  124,  159,  160,  115,   80,  239,  115,   85,   85,
   85,   85,   85,   85,  178,  180,   88,  158,   85,  106,
   88,   85,   85,   85,  240,  189,   75,  118,  246,  119,
   88,   88,   88,   88,   88,   88,  254,  190,   83,  118,
   88,  119,   83,   88,   88,   88,  114,  252,    7,  114,
    6,  197,   83,   83,   83,   83,   83,   83,  125,    0,
    0,  124,   83,    0,   84,   83,   83,   83,   84,    0,
   12,    0,    0,   58,   59,   60,   61,    0,   84,   84,
   84,   84,   84,   84,    0,   47,  172,  105,   84,  171,
   44,   84,   84,   84,   64,    0,   45,   43,   47,   44,
   45,   46,    0,   44,  170,   46,    0,    0,    0,    0,
  217,   75,    0,    0,   63,    0,   62,   47,  131,   45,
   43,   62,   44,    0,   46,    0,    0,  232,   47,  172,
   45,  251,  171,   44,    0,   46,    0,    0,  241,  106,
   72,  242,  243,  244,    0,    0,   47,  170,   45,   43,
    0,   44,    0,   46,    0,  113,    0,   45,   43,    0,
   44,    0,   46,    0,    0,   90,   47,  133,   45,   43,
   75,   44,    0,   46,  112,   47,    0,   45,   43,    0,
   44,    0,   46,    0,    0,   75,    0,    0,    0,    0,
    0,    0,    0,    0,   75,   75,   75,   75,    0,    0,
    0,    0,    0,    5,   39,   40,   41,    6,    0,    0,
  116,    0,   42,    0,    0,    0,  120,    7,    0,    0,
    5,    0,    0,    0,    6,    0,   96,    8,    0,    0,
    9,   10,   11,    0,    7,    0,    0,    0,    0,    0,
  117,   67,    0,    0,    8,    0,    0,    9,   10,   11,
  143,    0,    0,    0,   62,    0,    0,  117,   62,    0,
    0,    0,    5,   68,    0,    0,    6,  152,   62,  155,
  156,    5,   96,   74,    0,    6,    7,    0,   62,    0,
    0,   62,   62,   62,   89,    7,    8,    0,  148,    9,
   10,   11,    0,    0,    0,    8,    0,    0,    9,   10,
   11,   39,   40,   41,    0,  135,  117,    0,  195,   42,
   39,   40,   41,    0,   39,   40,   41,  157,   42,    0,
  201,    0,   42,  204,    0,   58,   59,   60,   61,    0,
   96,    0,    0,   39,   40,   41,  130,    0,    0,  233,
    0,   42,    0,   96,   39,   40,   41,    0,    0,    0,
    0,    0,   42,    0,    0,  245,    0,    0,    0,    0,
  216,  247,   39,   40,   41,  218,  219,  221,  222,  223,
   42,   39,   40,   41,   67,    0,    0,  248,   67,   42,
    0,    0,   39,   40,   41,    0,  237,    0,   67,    0,
   42,   39,   40,   41,  249,    0,   68,    0,   67,   42,
   68,   67,   67,   67,    5,    0,    0,    0,    6,    0,
   68,    0,    0,    0,    0,    5,    0,    0,    7,    6,
   68,    0,    0,   68,   68,   68,    0,    0,    8,    7,
    0,    9,   10,   11,    0,    0,    5,    0,    0,    8,
    6,    0,    9,   10,   11,    0,    0,    0,    5,    0,
    7,    0,    6,    0,    5,    0,    0,    0,    6,    0,
    8,    0,    7,    9,   10,   11,    0,    0,    7,    0,
    5,    0,    8,    0,    6,    9,   10,   11,    8,    0,
    0,    9,   10,   11,    7,    0,    5,    0,    0,    0,
    6,    0,    5,    0,    8,    0,    6,    9,   10,   11,
    7,    0,    0,   49,   65,    0,    7,    0,    5,    0,
    8,    0,    6,    9,   10,   11,    8,    0,    0,    9,
   10,   11,    7,    0,    0,    5,    0,   91,    0,    6,
    0,    0,    8,    0,    0,    9,   10,   11,  114,    7,
    0,    5,    0,    0,    0,    6,    0,    0,    0,    8,
    0,    0,    9,   10,   11,    7,    0,    0,    0,    0,
   65,    0,    0,    0,  129,    8,  132,  134,    9,   10,
   11,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,  145,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,  167,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,  183,  184,    0,    0,    0,    0,    0,    0,    0,
    0,    0,  191,
};
}
static short yycheck[];
static { yycheck(); }
static void yycheck() {
yycheck = new short[] {                          7,
    8,   40,   41,   42,   43,   41,   45,   42,   47,   17,
   18,   40,   47,   41,   40,   59,   59,   40,   59,   42,
   43,  123,   45,   31,   47,   60,   43,   62,   45,   59,
   40,   44,   59,   66,   42,   43,   46,   60,   40,   62,
  123,  257,  258,   59,   46,   57,   59,   44,   41,   42,
   43,   44,   45,   65,   47,   41,   64,   41,   44,   40,
   68,   44,   70,   71,   61,   46,   59,   60,   41,   62,
   41,   44,   80,   44,   41,   83,   43,  270,   45,   41,
   88,   44,   44,   41,   18,   44,   44,   59,   41,   42,
   43,   44,   45,   43,   47,  123,   59,   41,   61,   44,
   59,  109,  110,  111,   40,  113,   59,   60,  256,   62,
  118,  119,   44,  121,  122,  206,   61,  125,  126,   41,
   40,   43,   44,   45,  256,   79,  256,  256,  136,   61,
  123,  256,  261,  263,  282,  265,  285,   59,   60,  123,
   62,   41,  261,   43,   44,   45,   80,  257,  258,   83,
   41,   46,  262,  186,  256,  285,  281,  282,  256,   59,
   60,  252,   62,   41,  256,   43,   44,   45,  118,  119,
  123,   41,   42,  256,   40,  257,  258,   47,  256,  123,
  262,   59,   60,  137,   62,   43,   41,   45,   43,   41,
   45,   43,   44,   45,   42,   42,  256,   41,  206,   47,
   47,  123,   60,  256,   62,  257,  258,   59,   60,  261,
   62,   41,  256,  256,   44,  256,  256,  256,  257,  258,
   41,  257,  258,  123,  256,  264,  256,  256,  256,  256,
  256,   41,  260,  256,  257,  258,  271,  272,  273,  274,
  256,  264,  270,  256,  252,  123,  285,  123,  271,  272,
  273,  274,  280,  262,    2,  283,  284,  285,  275,  256,
  270,   41,  285,  256,   12,  256,   41,  260,  270,   44,
  256,  123,  256,  262,  257,  258,  260,  270,  271,  272,
  273,  274,  275,  256,  256,  256,  270,  280,  262,  256,
  283,  284,  285,  256,  256,  123,  280,  256,  256,  283,
  284,  285,  119,  256,  121,  122,   13,  260,  123,  123,
   41,  256,  256,   44,   41,   41,  260,  270,  271,  272,
  273,  274,  275,   30,  256,   41,  270,  280,   40,   36,
  283,  284,  285,   45,  256,   43,  280,   45,  260,  283,
  284,  285,  109,  110,   41,   17,   41,   44,  270,  271,
  272,  273,  274,  275,  121,  122,  256,  105,  280,   66,
  260,  283,  284,  285,   41,   41,   73,   43,   41,   45,
  270,  271,  272,  273,  274,  275,   41,   41,  256,   43,
  280,   45,  260,  283,  284,  285,   41,   40,    0,   44,
    0,  150,  270,  271,  272,  273,  274,  275,  256,   -1,
   -1,   64,  280,   -1,  256,  283,  284,  285,  260,   -1,
  123,   -1,   -1,  271,  272,  273,  274,   -1,  270,  271,
  272,  273,  274,  275,   -1,   40,   41,  123,  280,   44,
   45,  283,  284,  285,   40,   -1,   42,   43,   40,   45,
   42,   47,   -1,   45,   59,   47,   -1,   -1,   -1,   -1,
  198,  158,   -1,   -1,   60,   -1,   62,   40,   41,   42,
   43,  123,   45,   -1,   47,   -1,   -1,  215,   40,   41,
   42,  125,   44,   45,   -1,   47,   -1,   -1,  226,  186,
  125,  229,  230,  231,   -1,   -1,   40,   59,   42,   43,
   -1,   45,   -1,   47,   -1,   40,   -1,   42,   43,   -1,
   45,   -1,   47,   -1,   -1,   59,   40,   41,   42,   43,
  217,   45,   -1,   47,   59,   40,   -1,   42,   43,   -1,
   45,   -1,   47,   -1,   -1,  232,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,  241,  242,  243,  244,   -1,   -1,
   -1,   -1,   -1,  256,  256,  257,  258,  260,   -1,   -1,
   44,   -1,  264,   -1,   -1,   -1,   50,  270,   -1,   -1,
  256,   -1,   -1,   -1,  260,   -1,   33,  280,   -1,   -1,
  283,  284,  285,   -1,  270,   -1,   -1,   -1,   -1,   -1,
   47,  123,   -1,   -1,  280,   -1,   -1,  283,  284,  285,
   84,   -1,   -1,   -1,  256,   -1,   -1,   64,  260,   -1,
   -1,   -1,  256,  123,   -1,   -1,  260,  101,  270,  103,
  104,  256,   79,  125,   -1,  260,  270,   -1,  280,   -1,
   -1,  283,  284,  285,  125,  270,  280,   -1,   95,  283,
  284,  285,   -1,   -1,   -1,  280,   -1,   -1,  283,  284,
  285,  256,  257,  258,   -1,  125,  113,   -1,  142,  264,
  256,  257,  258,   -1,  256,  257,  258,  125,  264,   -1,
  154,   -1,  264,  125,   -1,  271,  272,  273,  274,   -1,
  137,   -1,   -1,  256,  257,  258,  259,   -1,   -1,  125,
   -1,  264,   -1,  150,  256,  257,  258,   -1,   -1,   -1,
   -1,   -1,  264,   -1,   -1,  125,   -1,   -1,   -1,   -1,
  194,  125,  256,  257,  258,  199,  200,  201,  202,  203,
  264,  256,  257,  258,  256,   -1,   -1,  125,  260,  264,
   -1,   -1,  256,  257,  258,   -1,  220,   -1,  270,   -1,
  264,  256,  257,  258,  125,   -1,  256,   -1,  280,  264,
  260,  283,  284,  285,  256,   -1,   -1,   -1,  260,   -1,
  270,   -1,   -1,   -1,   -1,  256,   -1,   -1,  270,  260,
  280,   -1,   -1,  283,  284,  285,   -1,   -1,  280,  270,
   -1,  283,  284,  285,   -1,   -1,  256,   -1,   -1,  280,
  260,   -1,  283,  284,  285,   -1,   -1,   -1,  256,   -1,
  270,   -1,  260,   -1,  256,   -1,   -1,   -1,  260,   -1,
  280,   -1,  270,  283,  284,  285,   -1,   -1,  270,   -1,
  256,   -1,  280,   -1,  260,  283,  284,  285,  280,   -1,
   -1,  283,  284,  285,  270,   -1,  256,   -1,   -1,   -1,
  260,   -1,  256,   -1,  280,   -1,  260,  283,  284,  285,
  270,   -1,   -1,    7,    8,   -1,  270,   -1,  256,   -1,
  280,   -1,  260,  283,  284,  285,  280,   -1,   -1,  283,
  284,  285,  270,   -1,   -1,  256,   -1,   31,   -1,  260,
   -1,   -1,  280,   -1,   -1,  283,  284,  285,   42,  270,
   -1,  256,   -1,   -1,   -1,  260,   -1,   -1,   -1,  280,
   -1,   -1,  283,  284,  285,  270,   -1,   -1,   -1,   -1,
   64,   -1,   -1,   -1,   68,  280,   70,   71,  283,  284,
  285,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   88,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,  113,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,  125,  126,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,  136,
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
"asignacion : tipo IDENTIFICADOR ASIGN_DOBLE expresion",
"lista_constantes : constante",
"lista_constantes : lista_constantes ',' constante",
"lista_constantes : lista_constantes constante",
"seleccion : IF bloque_condicion_if bloque ELSE bloque ENDIF",
"seleccion : IF bloque_condicion_if bloque ENDIF",
"seleccion : seleccion_error",
"bloque_condicion_if : '(' condicion ')'",
"bloque_condicion_if : condicion ')'",
"bloque_condicion_if : '(' condicion",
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

//#line 359 "Gramitica.y"
	private AnalizadorLexico a_lexico;
	public Parser(AnalizadorLexico a_lexico){
        this.a_lexico = a_lexico;
    }


//#line 639 "Parser.java"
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
case 53:
//#line 175 "Gramitica.y"
{ System.err.println("Error sintáctico: No se puede asignar en una declaracion (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 56:
//#line 181 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan , entre las constantes( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 57:
//#line 186 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF-ELSE detectada");
      }
break;
case 58:
//#line 190 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF detectada");
      }
break;
case 61:
//#line 197 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el '(' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 62:
//#line 198 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ')' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 63:
//#line 201 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ENDIF en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 64:
//#line 202 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ENDIF en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 65:
//#line 206 "Gramitica.y"
{ System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia FOR detectada"); }
break;
case 67:
//#line 210 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan los ( ) en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 68:
//#line 211 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan  ) en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 69:
//#line 212 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan  ( en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 71:
//#line 217 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el IDENTIFICADOR en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 72:
//#line 218 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el FROM en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 73:
//#line 219 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la primer constante en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 74:
//#line 220 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el TO en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 75:
//#line 221 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la segunda constante en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 76:
//#line 222 "Gramitica.y"
{ System.err.println("Error sintactico : Falta algun elemento del FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 77:
//#line 227 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de cadena detectada");
      }
break;
case 78:
//#line 231 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de expresión detectada");
      }
break;
case 80:
//#line 237 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el argumento en la impresion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 81:
//#line 242 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia RETURN detectada");
      }
break;
case 82:
//#line 245 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el argumento en el retorno( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 86:
//#line 254 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion de la derecha en el + ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 87:
//#line 255 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion de la derecha en el - ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 88:
//#line 256 "Gramitica.y"
{ System.err.println("Error sintáctico: falta la expresión a la izquierda del '+' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 95:
//#line 268 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el termino en el * ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 96:
//#line 269 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el termino en el / ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 97:
//#line 270 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el término a la izquierda del '*' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 98:
//#line 271 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el término a la izquierda del '/' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 99:
//#line 272 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan los terminos en el * ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 100:
//#line 273 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan los terminos en el / ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 108:
//#line 284 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan operador entre las constantes ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 114:
//#line 300 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el parametro real( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 115:
//#line 301 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la flecha que indica a que parametro real pertenece( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 116:
//#line 304 "Gramitica.y"
{ System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia TRUNC detectada correctamente"); }
break;
case 117:
//#line 305 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ')' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 118:
//#line 306 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion dentro de trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 119:
//#line 307 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el '(' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 120:
//#line 308 "Gramitica.y"
{ System.err.println("Error sintactico : Expresion invalida dentro de trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 122:
//#line 313 "Gramitica.y"
{ System.err.println("Error sintactico : Falta '(' y ')' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 126:
//#line 327 "Gramitica.y"
{ System.err.println("Error sintactico : Falta una expresion en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 127:
//#line 328 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el comparador en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 128:
//#line 329 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el comparador en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 138:
//#line 349 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el contenido del bloque( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
//#line 1094 "Parser.java"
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
