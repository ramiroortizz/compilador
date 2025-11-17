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
   36,   36,   36,   36,   37,   40,   40,   41,   41,   42,
   42,   39,   39,   39,   39,   39,   39,   43,   38,   30,
   30,   45,   45,   45,   44,   44,   44,   44,   44,   44,
   27,   27,   27,   46,   46,   46,   47,   47,   25,   25,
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
    1,    1,    1,    2,    4,    1,    3,    3,    1,    2,
    1,    4,    4,    3,    3,    4,    1,    2,   10,    3,
    1,    2,    3,    3,    1,    1,    1,    1,    1,    1,
    2,    3,    1,    3,    2,    3,    2,    3,    1,    1,
};
final static short yydefred[] = {                         0,
    0,    0,    0,    3,    0,    0,    0,    0,    0,    0,
   17,    0,    0,    9,   10,    0,    0,    0,   58,    0,
    0,   44,   45,   46,   47,   48,    0,   62,   85,    0,
    0,    0,    0,    0,    0,    0,   76,    0,    0,  149,
  150,    0,    0,    0,  105,  106,    0,  111,    0,    0,
    0,  100,  110,  112,  113,  127,    0,  137,  138,  139,
  140,  135,  136,    0,    0,    0,    0,    0,  131,    0,
    0,    2,    0,    5,    8,   12,   11,    0,    0,    0,
   18,   22,   16,   15,    0,    0,    0,    0,    0,   24,
    0,   32,   37,   38,    0,    0,    4,   52,    0,   23,
    0,    0,    0,    0,    0,    0,    0,    0,    0,   71,
  143,    0,    0,    0,  128,    0,    0,    0,  109,    0,
    0,    0,  114,    0,    0,    0,    0,    0,    0,    0,
   66,    0,    0,   86,    0,   88,    0,    1,    0,   25,
    0,   14,    0,   13,    0,    0,    0,   43,   36,    0,
   34,    0,    0,    0,   59,    0,   55,    0,    0,   82,
    0,    0,    0,  147,    0,    0,    0,  141,    0,  103,
  104,    0,    0,  116,  119,    0,  124,    0,  125,    0,
   95,   97,   96,    0,   92,    0,   93,  101,   98,  102,
   99,  134,   65,    0,    0,   70,   63,   64,    0,   83,
   84,   87,    0,    0,   19,   20,   35,   29,   33,   30,
    0,    0,   57,   27,    0,    0,    0,    0,    0,  148,
  145,  142,    0,    0,    0,  115,  126,  123,  122,    0,
    0,   26,    0,   56,    0,    0,    0,    0,    0,    0,
  146,  144,  118,  117,    0,   69,   60,   31,   28,   75,
   78,   80,    0,   81,   79,   77,    0,   72,    0,    0,
    0,  129,
};
final static short yydgoto[] = {                          3,
   13,    4,   14,   15,   16,   17,   80,   18,   19,   48,
   21,   90,   91,   92,   93,   94,   22,   23,   24,   25,
   26,  172,   27,  156,   50,   66,  110,  199,   28,   67,
   36,   37,   29,   51,  185,   52,   53,   54,   55,  173,
  174,  175,   56,   68,   69,  167,  111,
};
final static short yysindex[] = {                       -72,
  271,  527,    0,    0,   10,  -34,  440,  252,   -7,   17,
    0,  466,  475,    0,    0,  -49,  -26,  -42,    0, -234,
 -122,    0,    0,    0,    0,    0,   58,    0,    0,  492,
  411, -183, -122, -160,  -84,  288,    0,  134,  119,    0,
    0,  420,  444, -147,    0,    0, -150,    0,  195, -147,
  157,    0,    0,    0,    0,    0,   -8,    0,    0,    0,
    0,    0,    0,  -38,  102,  288,  101,  440,    0,  387,
  431,    0,  501,    0,    0,    0,    0,   13, -122,   45,
    0,    0,    0,    0,  440,  117,  -77, -150,  -69,    0,
   -4,    0,    0,    0,  -60, -147,    0,    0,  195,    0,
  161,  -44,  198, -103,   -9,  -43,  508,  191,   12,    0,
    0,  279,  279,  440,    0,  -15,  105,  157,    0,   21,
  402,  402,    0,  453,  453,   22,  228,  440,  440, -153,
    0,  195,  280,    0,  180,    0,  291,    0,  440,    0,
  171,    0,  214,    0,  -60,   66,  195,    0,    0,   89,
    0,  208, -122,  -68,    0,   -3,    0,  230,   92,    0,
   93,  -51,   97,    0,  238,  306,  538,    0,  107,    0,
    0,  -30,  246,    0,    0,  144,    0,   26,    0,  326,
    0,    0,    0,  157,    0,  157,    0,    0,    0,    0,
    0,    0,    0,  195,  195,    0,    0,    0,  288,    0,
    0,    0,  195,  249,    0,    0,    0,    0,    0,    0,
  527, -147,    0,    0,  128,  132,  -33,  140,  141,    0,
    0,    0,  -40,  150,  440,    0,    0,    0,    0,  273,
 -151,    0,  458,    0,  366,  367,  377,  -20,  380,  384,
    0,    0,    0,    0,  527,    0,    0,    0,    0,    0,
    0,    0,  390,    0,    0,    0,  545,    0,  395,  440,
  396,    0,
};
final static short yyrindex[] = {                         0,
    0,    0,    0,    0,   72,    0,    0,    0,    0,    0,
    0,    0,  438,    0,    0,    0,    0,    0,    0,   94,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    1,    0,
    0,    0,    0,    0,    0,    0,    0,    0,  -28,   33,
   55,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,  310,    0,    0,    0,
    0,    0,  448,    0,    0,    0,    0,   53,    0,    0,
    0,    0,    0,    0,    0,   40,   42,    0,   44,    0,
    0,    0,    0,    0,    0,    0,    0,    0,  -10,    0,
    0,    0,    0,    0,    0,   72,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,   77,    0,    0,
    0,    0,    0,    0,    0,    0,  322,    0,    0,    0,
    0,   86,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,   64,    0,    0,    0,    3,    0,    0,   46,
    0,    0,    0,    0,    0,   32,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,  343,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,  108,    0,  130,    0,    0,    0,    0,
    0,    0,    0,  139,  156,    0,    0,    0,   54,    0,
    0,    0,   67,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,  376,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,  329,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,  369,    0,    0,    0,    0,    0,    0,    0,
    0,    0,
};
final static short yygindex[] = {                         0,
    6,    0,   34,  348,    2,  481,    0,    0,  113,   -1,
    0,    0,  -13,  297,    0,    0,    0,    0,    0,    0,
    0,  732,    0,    0,  425,    0,    4,    0,    0,  393,
    0,    0,    0,   39,  219,   70,    0,    0,    0,    0,
 -202,    0,    0,   75,    0,    0,    0,
};
final static int YYTABLESIZE=871;
static short yytable[];
static { yytable();}
static void yytable(){
yytable = new short[]{                         20,
   20,   47,   32,   45,   43,   35,   44,   30,   46,   77,
   20,   20,  121,   79,  122,   82,   84,   73,  242,  101,
  254,   63,  244,   62,   47,  177,   45,   43,   20,   44,
   53,   46,   70,  112,   20,   85,  154,  108,  113,  153,
  212,  107,  107,  107,  107,  107,   75,  107,   49,   33,
    2,   63,  140,   62,  211,   32,   71,  261,   32,  107,
  107,   50,  107,   75,   20,  141,  229,  108,  121,  130,
  122,   20,  100,  108,  108,  108,  108,  108,   82,  108,
   42,  118,   41,   42,   39,   41,   40,   39,  145,   40,
   51,  108,  108,   82,  108,   91,   21,   91,   91,   91,
  102,   95,  196,  144,  246,   20,   75,   21,  166,   40,
   41,   21,   61,   91,   91,   21,   91,   94,   96,   94,
   94,   94,   21,  107,   21,   54,  132,  197,  198,   81,
  247,  126,   21,   86,   11,   94,   94,   22,   94,  129,
   87,  131,   88,   82,  121,  179,  122,  121,   89,  122,
   89,   89,   89,  161,   22,  108,  148,  162,  114,  184,
  186,   63,   11,   62,   32,   20,   89,   89,  223,   89,
   90,  104,   90,   90,   90,  112,  105,   91,  149,  133,
  113,  170,  171,    1,  227,  112,  151,  210,   90,   90,
  113,   90,  146,  189,  191,  143,  130,   20,  124,   94,
  108,  158,  231,  125,  153,  217,   76,  155,  132,   20,
  218,  204,  159,   83,  153,  241,  233,   39,   40,   41,
  201,   34,  121,  237,  122,   42,   31,   53,  238,   78,
   89,   20,   58,   59,   60,   61,  253,  121,  160,  122,
   39,   40,   41,   20,  224,   49,   11,  163,   42,  168,
  257,  152,   90,   40,   41,   20,  107,  205,   50,   32,
  107,  133,   58,   59,   60,   61,   75,  169,  193,   11,
  107,  107,  107,  107,  107,  107,  180,  192,  130,   31,
  107,  228,  139,  107,  107,  107,  226,   51,  108,  225,
   75,   64,  108,   45,   43,   42,   44,   41,   46,   39,
  143,   40,  108,  108,  108,  108,  108,  108,   21,   61,
   91,   63,  108,   62,   91,  108,  108,  108,   47,   21,
  200,  206,   54,   44,   91,   91,   91,   91,   91,   91,
  208,  202,   94,  121,   91,  122,   94,   91,   91,   91,
  187,  132,  188,  190,  207,  132,   94,   94,   94,   94,
   94,   94,  214,  215,  216,  132,   94,  128,  219,   94,
   94,   94,  220,   89,  221,  132,  230,   89,  132,  132,
  132,  232,   58,   59,   60,   61,  139,   89,   89,   89,
   89,   89,   89,  121,  235,   90,  121,   89,  236,   90,
   89,   89,   89,   12,  133,  245,  239,  240,  133,   90,
   90,   90,   90,   90,   90,  243,  250,  251,  133,   90,
  107,  130,   90,   90,   90,  130,  120,  252,  133,  120,
  255,  133,  133,  133,  256,  130,   47,  134,   45,   43,
  258,   44,   68,   46,  260,  130,  262,    7,  130,  130,
  130,   47,  183,   45,   67,  182,   44,    6,   46,  209,
   47,   73,   45,   43,  165,   44,  127,   46,    0,  116,
  181,   45,   43,    0,   44,    0,   46,    0,  119,   98,
   47,  136,   45,   43,  123,   44,    0,   46,  115,   47,
    0,   45,   43,   47,   44,   45,   46,    0,   44,    0,
   46,   74,   47,  183,    0,    0,  182,   44,    0,    0,
    0,   89,    0,    0,    0,    0,    0,   39,   40,   41,
    0,  181,    0,   89,    0,   42,  109,    0,    0,    0,
  157,    0,   58,   59,   60,   61,    5,  120,    0,    0,
    6,    0,    0,    0,   39,   40,   41,    0,    0,    0,
    7,    0,   42,  106,  120,    0,  109,    6,    0,    0,
    8,    0,    0,    9,   10,   11,    0,    7,    0,   89,
    0,    0,    0,    0,    0,   68,    0,    8,  150,   68,
    9,   10,   11,    0,    0,    0,    0,   67,    0,   68,
  213,   67,  249,    0,   73,    0,    0,    0,   73,   68,
   72,   67,   68,   68,   68,    0,  120,    0,   73,   74,
    0,   67,    0,    0,   67,   67,   67,    0,   73,    0,
    0,   73,   73,   73,    0,    0,   97,    0,    0,    0,
    0,    0,    0,    0,   74,  138,    0,    0,   74,    0,
    0,    0,  164,   89,    0,    0,  234,    0,   74,    0,
    0,    0,   39,   40,   41,  133,    0,  109,   74,    0,
   42,   74,   74,   74,    0,    0,    0,   39,   40,   41,
    0,    0,  222,    0,    0,   42,   39,   40,   41,  259,
    0,    0,    0,    0,   42,   39,   40,   41,    0,  109,
    0,    0,    0,   42,    0,    0,   39,   40,   41,    0,
    0,    0,    0,    0,   42,   39,   40,   41,    0,   39,
   40,   41,    0,   42,    0,    0,    0,   42,   39,   40,
   41,    0,    0,    5,    0,    0,   42,    6,    0,    0,
    0,    5,    0,    0,    0,    6,    0,    7,    0,    0,
    5,    0,    0,    0,    6,    7,    0,    8,   49,   65,
    9,   10,   11,    0,    7,    8,    0,    5,    9,   10,
   11,    6,    0,    0,    8,    0,    5,    9,   10,   11,
    6,    7,   99,    5,    0,    0,    0,    6,    0,    0,
    7,    8,    0,  117,    9,   10,   11,    7,    0,    0,
    8,    0,    5,    9,   10,   11,    6,    8,    0,    0,
    9,   10,   11,  106,    0,   65,    7,    6,    0,  132,
    5,  135,  137,    0,    6,    0,    8,    7,    0,    9,
   10,   11,    0,    0,    7,    0,  147,    8,    0,    0,
    9,   10,   11,    0,    8,    0,    0,    9,   10,   11,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,  178,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,  194,
  195,    0,    0,    0,    0,    0,    0,    0,    0,    0,
  203,
};
}
static short yycheck[];
static { yycheck(); }
static void yycheck() {
yycheck = new short[] {                          1,
    2,   40,   46,   42,   43,   40,   45,    2,   47,   59,
   12,   13,   43,   40,   45,   17,   59,   12,   59,   33,
   41,   60,  225,   62,   40,   41,   42,   43,   30,   45,
   59,   47,   40,   42,   36,  270,   41,   36,   47,   44,
   44,   41,   42,   43,   44,   45,   13,   47,   59,   40,
  123,   60,   40,   62,  123,   46,   40,  260,   46,   59,
   60,   59,   62,   30,   66,   79,   41,   66,   43,   66,
   45,   73,  256,   41,   42,   43,   44,   45,   80,   47,
   41,   43,   41,   44,   41,   44,   41,   44,   44,   44,
   59,   59,   60,   95,   62,   41,   44,   43,   44,   45,
  261,   44,  256,   59,  256,  107,   73,   44,  107,  257,
  258,   59,   59,   59,   60,   44,   62,   41,   61,   43,
   44,   45,   59,  123,   61,   59,   41,  281,  282,   17,
  282,   57,   61,  256,  285,   59,   60,   44,   62,   65,
  263,   41,  265,  145,   43,   41,   45,   43,   41,   45,
   43,   44,   45,  257,   61,  123,   40,  261,   40,  121,
  122,   60,  285,   62,   46,  167,   59,   60,  167,   62,
   41,  256,   43,   44,   45,   42,  261,  123,  256,   41,
   47,  112,  113,  256,   41,   42,  256,  256,   59,   60,
   47,   62,   80,  124,  125,  256,   41,  199,   42,  123,
  199,   41,  199,   47,   44,  257,  256,   95,  123,  211,
  262,   41,  257,  256,   44,  256,  211,  256,  257,  258,
   41,  256,   43,  257,   45,  264,  270,  256,  262,  256,
  123,  233,  271,  272,  273,  274,  257,   43,   41,   45,
  256,  257,  258,  245,  275,  256,  285,  257,  264,   59,
  245,  256,  123,  257,  258,  257,  256,  145,  256,   46,
  260,  123,  271,  272,  273,  274,  233,  256,   41,  285,
  270,  271,  272,  273,  274,  275,  256,  256,  123,  270,
  280,  256,  270,  283,  284,  285,   41,  256,  256,   44,
  257,   40,  260,   42,   43,  256,   45,  256,   47,  256,
  256,  256,  270,  271,  272,  273,  274,  275,  256,  256,
  256,   60,  280,   62,  260,  283,  284,  285,   40,  256,
   41,  256,  256,   45,  270,  271,  272,  273,  274,  275,
  123,   41,  256,   43,  280,   45,  260,  283,  284,  285,
  122,  256,  124,  125,  256,  260,  270,  271,  272,  273,
  274,  275,  123,  262,  262,  270,  280,  256,  262,  283,
  284,  285,  125,  256,   59,  280,   41,  260,  283,  284,
  285,  123,  271,  272,  273,  274,  270,  270,  271,  272,
  273,  274,  275,   41,  257,  256,   44,  280,  257,  260,
  283,  284,  285,  123,  256,  123,  257,  257,  260,  270,
  271,  272,  273,  274,  275,  256,   41,   41,  270,  280,
  123,  256,  283,  284,  285,  260,   41,   41,  280,   44,
   41,  283,  284,  285,   41,  270,   40,   41,   42,   43,
   41,   45,  123,   47,   40,  280,   41,    0,  283,  284,
  285,   40,   41,   42,  123,   44,   45,    0,   47,  153,
   40,  123,   42,   43,  107,   45,   64,   47,   -1,   40,
   59,   42,   43,   -1,   45,   -1,   47,   -1,   44,   59,
   40,   41,   42,   43,   50,   45,   -1,   47,   59,   40,
   -1,   42,   43,   40,   45,   42,   47,   -1,   45,   -1,
   47,  123,   40,   41,   -1,   -1,   44,   45,   -1,   -1,
   -1,   21,   -1,   -1,   -1,   -1,   -1,  256,  257,  258,
   -1,   59,   -1,   33,   -1,  264,   36,   -1,   -1,   -1,
   96,   -1,  271,  272,  273,  274,  256,   47,   -1,   -1,
  260,   -1,   -1,   -1,  256,  257,  258,   -1,   -1,   -1,
  270,   -1,  264,  256,   64,   -1,   66,  260,   -1,   -1,
  280,   -1,   -1,  283,  284,  285,   -1,  270,   -1,   79,
   -1,   -1,   -1,   -1,   -1,  256,   -1,  280,   88,  260,
  283,  284,  285,   -1,   -1,   -1,   -1,  256,   -1,  270,
  156,  260,  125,   -1,  256,   -1,   -1,   -1,  260,  280,
  125,  270,  283,  284,  285,   -1,  116,   -1,  270,  125,
   -1,  280,   -1,   -1,  283,  284,  285,   -1,  280,   -1,
   -1,  283,  284,  285,   -1,   -1,  125,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,  256,  125,   -1,   -1,  260,   -1,
   -1,   -1,  125,  153,   -1,   -1,  212,   -1,  270,   -1,
   -1,   -1,  256,  257,  258,  259,   -1,  167,  280,   -1,
  264,  283,  284,  285,   -1,   -1,   -1,  256,  257,  258,
   -1,   -1,  125,   -1,   -1,  264,  256,  257,  258,  125,
   -1,   -1,   -1,   -1,  264,  256,  257,  258,   -1,  199,
   -1,   -1,   -1,  264,   -1,   -1,  256,  257,  258,   -1,
   -1,   -1,   -1,   -1,  264,  256,  257,  258,   -1,  256,
  257,  258,   -1,  264,   -1,   -1,   -1,  264,  256,  257,
  258,   -1,   -1,  256,   -1,   -1,  264,  260,   -1,   -1,
   -1,  256,   -1,   -1,   -1,  260,   -1,  270,   -1,   -1,
  256,   -1,   -1,   -1,  260,  270,   -1,  280,    7,    8,
  283,  284,  285,   -1,  270,  280,   -1,  256,  283,  284,
  285,  260,   -1,   -1,  280,   -1,  256,  283,  284,  285,
  260,  270,   31,  256,   -1,   -1,   -1,  260,   -1,   -1,
  270,  280,   -1,   42,  283,  284,  285,  270,   -1,   -1,
  280,   -1,  256,  283,  284,  285,  260,  280,   -1,   -1,
  283,  284,  285,  256,   -1,   64,  270,  260,   -1,   68,
  256,   70,   71,   -1,  260,   -1,  280,  270,   -1,  283,
  284,  285,   -1,   -1,  270,   -1,   85,  280,   -1,   -1,
  283,  284,  285,   -1,  280,   -1,   -1,  283,  284,  285,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,  116,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,  128,
  129,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
  139,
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

//#line 971 ".\Gramitica.y"
	private AnalizadorLexico a_lexico;
	private int zona_funcion = 0;
	public Parser(AnalizadorLexico a_lexico){
        this.a_lexico = a_lexico;
    }


//#line 637 "Parser.java"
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
{ System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Declaracion detectada"); }
break;
case 22:
//#line 162 ".\Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Declaracion Prefija detectada");
        /*no se que se hacen con los prefijados*/
    }
break;
case 24:
//#line 176 ".\Gramitica.y"
{
                                                                    String ambitoActual = ManejadorAmbitos.getInstance().getAmbitoActual();
                                                                    EntradaTablaSimbolos entrada = TablaSimbolo.getInstance().get(val_peek(1).sval + ":" + ambitoActual);
                                                                    entrada.setCantParametros(val_peek(0).ival);
                                                                    ManejadorTerceto.getInstance().nuevo(val_peek(1).sval + "_END", null, null);
                                                                }
break;
case 25:
//#line 187 ".\Gramitica.y"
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
//#line 221 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 27:
//#line 222 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta el tipo en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 28:
//#line 226 ".\Gramitica.y"
{
                                                                        String ambitoActual = ManejadorAmbitos.getInstance().getAmbitoActual();
                                                                        yyval.ival = TablaSimbolo.getInstance().getCantidadParametros(ambitoActual);
                                                                        System.out.println("Linea "+ AnalizadorLexico.getcontador_lineas().get() + ": Funcion detectada");
                                                                        zona_funcion--;
                                                                        ManejadorAmbitos.getInstance().cerrarAmbito();
    }
break;
case 29:
//#line 233 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta ')' en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 30:
//#line 234 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta '{' en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 31:
//#line 235 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta '}' en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 34:
//#line 246 ".\Gramitica.y"
{
                                                                        EntradaTablaSimbolos entrada = (EntradaTablaSimbolos) val_peek(0).obj;


                                                                         if (entrada != null){
                                                                            entrada.setUso("parametro");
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
//#line 273 ".\Gramitica.y"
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
//#line 300 ".\Gramitica.y"
{
    }
break;
case 39:
//#line 307 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre del parámetro (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 40:
//#line 308 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre del parámetro con CR (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 41:
//#line 309 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre del parámetro lambda (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 42:
//#line 312 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta el tipo del parámetro (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 43:
//#line 313 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta el tipo del parámetro lambda (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 49:
//#line 327 ".\Gramitica.y"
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
//#line 365 ".\Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación prefijada detectada: ");
        /* En este no se que hacer, si es prefijado habria que hacer una nueva entrada en la tabla de simbolos? y borrar la que tenga los dos identificadores separados?*/
    }
break;
case 51:
//#line 370 ".\Gramitica.y"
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
//#line 404 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta la expresión en la asignación (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 53:
//#line 405 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta el IDENTIFICADOR en la asignación (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 54:
//#line 406 ".\Gramitica.y"
{ System.err.println("Error sintáctico: No se puede asignar en una declaracion (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 55:
//#line 411 ".\Gramitica.y"
{
                                                                          EntradaTablaSimbolos entrada = (EntradaTablaSimbolos) val_peek(0).obj;
                                                                          OperandoPuntero op_puntero= new OperandoPuntero(entrada);
                                                                          Operando[] resultado = {op_puntero};
                                                                          yyval.obj = resultado;
    }
break;
case 56:
//#line 418 ".\Gramitica.y"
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
//#line 427 ".\Gramitica.y"
{ System.err.println("Error sintactico : Faltan , entre las constantes( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 58:
//#line 430 ".\Gramitica.y"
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
//#line 462 ".\Gramitica.y"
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
//#line 497 ".\Gramitica.y"
{
                                                                        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF-ELSE detectada");
                                                                        ManejadorTerceto.getInstance().completarSalto(true,val_peek(4).ival,val_peek(2).ival + 1);
                                                                        ManejadorTerceto.getInstance().completarSalto(false,val_peek(2).ival,ManejadorTerceto.getInstance().getProx());
    }
break;
case 61:
//#line 503 ".\Gramitica.y"
{
                                                                        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF detectada");
                                                                        ManejadorTerceto.getInstance().completarSalto(true,val_peek(2).ival,ManejadorTerceto.getInstance().getProx());
    }
break;
case 63:
//#line 510 ".\Gramitica.y"
{ yyval.ival = ManejadorTerceto.getInstance().nuevo("BI",null,null); }
break;
case 65:
//#line 515 ".\Gramitica.y"
{
                                                                        /*Si se llamo esta regla es porque hay un if*/
                                                                        Operando op1 = (Operando) val_peek(1).obj;
                                                                        yyval.ival = ManejadorTerceto.getInstance().nuevo("BF", op1, null);
    }
break;
case 66:
//#line 520 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el '(' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 67:
//#line 521 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el ')' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 68:
//#line 522 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta los parentesis en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 69:
//#line 525 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el ENDIF en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 70:
//#line 526 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el ENDIF en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 71:
//#line 531 ".\Gramitica.y"
{
                                                                        Operando op1 = (Operando) val_peek(1).obj;
                                                                        ManejadorTerceto.getInstance().nuevo("BI", op1, null);
                                                                        ManejadorTerceto.getInstance().completarSalto(true, val_peek(1).ival, ManejadorTerceto.getInstance().getProx());
    }
break;
case 72:
//#line 539 ".\Gramitica.y"
{
                                                                        EntradaTablaSimbolos entrada1 = (EntradaTablaSimbolos) val_peek(3).obj;
                                                                        EntradaTablaSimbolos entrada2 = (EntradaTablaSimbolos) val_peek(1).obj;
                                                                        entrada1.setTipo("int");
                                                                        entrada2.setTipo("int");
                                                                        OperandoPuntero op1 = new OperandoPuntero(entrada1);
                                                                        OperandoPuntero op2 = new OperandoPuntero(entrada2);
                                                                        if (Integer.parseInt(entrada1.getLexema().toString()) > Integer.parseInt(entrada2.getLexema().toString())){
                                                                            yyval.obj = new OperandoTerceto(ManejadorTerceto.getInstance().nuevo(">",op1,op2)); /*A este valor es donde se tiene que volver cada vez que termine el ciclo*/
                                                                        } else if(Integer.parseInt(entrada1.getLexema().toString()) < Integer.parseInt(entrada2.getLexema().toString())){
                                                                            yyval.obj = new OperandoTerceto(ManejadorTerceto.getInstance().nuevo("<",op1,op2)); /*A este valor es donde se tiene que volver cada vez que termine el ciclo*/
                                                                        } else {
                                                                            System.err.println("Warning: Las constantes en el ciclo son iguales, nunca se va a ejecutar( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                            yyval.obj = new OperandoTerceto(ManejadorTerceto.getInstance().nuevo("=",op1,op2)); /*A este valor es donde se tiene que volver cada vez que termine el ciclo*/
                                                                        }
                                                                        Operando ope1 = (Operando) yyval.obj;
                                                                        yyval.ival = ManejadorTerceto.getInstance().nuevo("BF", ope1, null);
    }
break;
case 73:
//#line 557 ".\Gramitica.y"
{ System.err.println("Error sintactico : Faltan los ( ) en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 74:
//#line 558 ".\Gramitica.y"
{ System.err.println("Error sintactico : Faltan  ) en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;  }
break;
case 75:
//#line 559 ".\Gramitica.y"
{ System.err.println("Error sintactico : Faltan  ( en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 77:
//#line 564 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el IDENTIFICADOR en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;  }
break;
case 78:
//#line 565 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el FROM en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 79:
//#line 566 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta la primer constante en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;  }
break;
case 80:
//#line 567 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el TO en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;  }
break;
case 81:
//#line 568 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta la segunda constante en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 82:
//#line 569 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta algun elemento del FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 83:
//#line 574 ".\Gramitica.y"
{
                                                                        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de cadena detectada");
                                                                        OperandoString cadena = new OperandoString(val_peek(1).sval);
                                                                        ManejadorTerceto.getInstance().nuevo("print",cadena,null);
    }
break;
case 84:
//#line 580 ".\Gramitica.y"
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
//#line 593 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el argumento en la impresion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 87:
//#line 598 ".\Gramitica.y"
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
//#line 612 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el argumento en el retorno( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 89:
//#line 619 ".\Gramitica.y"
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
//#line 636 ".\Gramitica.y"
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
//#line 652 ".\Gramitica.y"
{ yyval = val_peek(0);}
break;
case 92:
//#line 653 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion de la derecha en el + ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 93:
//#line 654 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion de la derecha en el - ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 94:
//#line 655 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta la expresión a la izquierda del '+' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 98:
//#line 665 ".\Gramitica.y"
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
//#line 683 ".\Gramitica.y"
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
//#line 699 ".\Gramitica.y"
{ yyval = val_peek(0);}
break;
case 101:
//#line 700 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el termino en el * ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 102:
//#line 701 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el termino en el / ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 103:
//#line 702 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta el término a la izquierda del '*' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 104:
//#line 703 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta el término a la izquierda del '/' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 105:
//#line 704 ".\Gramitica.y"
{ System.err.println("Error sintactico : Faltan los terminos en el * ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 106:
//#line 705 ".\Gramitica.y"
{ System.err.println("Error sintactico : Faltan los terminos en el / ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 107:
//#line 710 ".\Gramitica.y"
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
                                                                        }else{
                                                                            yyval.obj = null;
                                                                            System.err.println("Error: No se encuentra la variable  en el ambito( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                            yynerrs++;
                                                                        }
    }
break;
case 108:
//#line 738 ".\Gramitica.y"
{
                                                                        TablaSimbolo ts = TablaSimbolo.getInstance();

                                                                        /* Obtenemos la constante positiva (la reconoció el analizador léxico)*/
                                                                        EntradaTablaSimbolos entradaPos = (EntradaTablaSimbolos) val_peek(0).obj;
                                                                        String lexemaPos = entradaPos.getLexema().toString();
                                                                        String tipo = entradaPos.getTipo();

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
//#line 757 ".\Gramitica.y"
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
//#line 793 ".\Gramitica.y"
{ System.err.println("Error sintactico : Faltan operador entre las constantes ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 115:
//#line 796 ".\Gramitica.y"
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
                                                                        if (entrada_existente != null || ManejadorAmbitos.getInstance().ambitoMasCercano(lex, ambito)!= null){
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
                                                                            System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación detectada: ");
                                                                            yyval.obj = id_llamada;
                                                                        }
                                                                     	else{
                                                                     		System.err.println("Error: La funcion que se quiere llamar no esta dentro del alcance o no esta definida + ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                     		 yynerrs++;
                                                                     	}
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
break;
case 116:
//#line 858 ".\Gramitica.y"
{
                                                                        /*Aca agarro lo que me trajo argumento (Que es un operandoPuntero apuntando a la entrada de la tabla de simbolos) y lo pongo en un arreglo de 1 elemento para que despues la proxima regla lo use para unirlo al arreglo acumulado*/
                                                                        Operando arg = (Operando) val_peek(0).obj;
                                                                        Operando[] resultado = {arg};
                                                                        yyval.obj = resultado;
    }
break;
case 117:
//#line 864 ".\Gramitica.y"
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
//#line 877 ".\Gramitica.y"
{
                                                                        /*Aca hay que chequear que el identificador pertenezca al ambito de la funcion y este en la tabla de simbolos*/
                                                                        /*Ademas de chequear que si la expresion contiene variables, que estas esten en el rango de la llamada de la funcion*/
                                                                        /*Como no le puedo hacer llegar el ambito de la funcion que se esta llamando, se lo paso a la llamada y que lo verifique ella*/
                                                                        /*Del chequeo de lo que ponga del lado izquierdo de la flecha se encarga la regla de expresion*/

                                                                        EntradaTablaSimbolos entrada = (EntradaTablaSimbolos) val_peek(0).obj;
                                                                        OperandoPuntero nuevoOperando = new OperandoPuntero(entrada);
                                                                        yyval.obj = nuevoOperando;
                                                                        }
break;
case 120:
//#line 890 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el parametro formal( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 121:
//#line 891 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta la flecha que indica a que parametro real pertenece( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 122:
//#line 894 ".\Gramitica.y"
{
                                                                            if (val_peek(1).obj != null){
                                                                                Operando op1 = (Operando) val_peek(1).obj;
                                                                                ManejadorTerceto.getInstance().nuevo("trunc",op1,null);
                                                                                System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia TRUNC de expresión detectada");
                                                                            }else{
                                                                                System.err.println("Error: Estas queriendo truncar una variable o una expresion que contiene una variable que no existe o no esta definida en ese entorno ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                yynerrs++;
                                                                            }
                                                                        }
break;
case 123:
//#line 906 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el ')' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 124:
//#line 907 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion dentro de trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 125:
//#line 908 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el '(' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 126:
//#line 909 ".\Gramitica.y"
{ System.err.println("Error sintactico : Expresion invalida dentro de trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 128:
//#line 914 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta '(' y ')' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 129:
//#line 918 ".\Gramitica.y"
{ System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Expresion Lambda detectada"); }
break;
case 130:
//#line 925 ".\Gramitica.y"
{
                                                                        Operando op1 = (Operando) val_peek(2).obj;
                                                                        Operando op2 = (Operando) val_peek(0).obj;
                                                                        yyval.obj = new OperandoTerceto(ManejadorTerceto.getInstance().nuevo(val_peek(1).sval, op1, op2));
     }
break;
case 132:
//#line 933 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta una expresion en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 133:
//#line 934 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el comparador en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 134:
//#line 935 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el comparador en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 146:
//#line 957 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta ';' en la sentencia ejecutable (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 147:
//#line 960 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el contenido del bloque( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 148:
//#line 961 ".\Gramitica.y"
{ System.err.println("Error sintactico : Hay una declaracion en el contenido del bloque( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
//#line 1792 "Parser.java"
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
