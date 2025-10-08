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
    9,   10,    8,    8,    8,    8,    8,   13,   13,   12,
   12,   14,   14,   14,   14,   14,   15,   15,   15,   16,
   16,    5,    5,    5,    5,    5,   17,   17,   17,   17,
   17,   17,   22,   22,   18,   18,   18,   18,   18,   24,
   24,   24,   26,   26,   19,   19,   28,   28,   28,   28,
   28,   29,   29,   29,   29,   29,   29,   20,   20,   20,
   20,   20,   30,   21,   21,   11,   11,   11,   11,   11,
   11,   32,   32,   31,   31,   31,   31,   31,   31,   34,
   34,   33,   33,   33,   33,   33,   33,   33,   35,   38,
   38,   39,   39,   40,   40,   37,   37,   37,   37,   37,
   37,   41,   36,   36,   42,   42,   42,   42,   42,   42,
   42,   42,   42,   27,   27,   27,   43,   43,   43,   43,
   43,   43,   25,   25,   25,   44,   23,   23,
};
final static short yylen[] = {                            2,
    4,    3,    1,    3,    3,    3,    2,    2,    1,    2,
    1,    2,    2,    1,    1,    1,    3,    2,    1,    1,
    3,    3,    8,    8,    8,    8,    1,    7,    7,    1,
    3,    2,    3,    2,    1,    1,    1,    2,    1,    1,
    2,    1,    1,    1,    1,    1,    4,    4,    4,    4,
    4,    4,    1,    3,    7,    5,    7,    5,    1,    3,
    2,    2,    6,    4,    4,    4,    7,    5,    6,    6,
    1,    6,    6,    6,    6,    6,    3,    5,    5,    5,
    5,    1,    4,    5,    5,    1,    3,    3,    3,    3,
    1,    1,    1,    1,    3,    3,    3,    3,    1,    1,
    1,    1,    1,    2,    1,    1,    1,    1,    4,    1,
    3,    3,    1,    2,    1,    4,    4,    3,    3,    4,
    1,    2,   10,    1,   10,    9,    9,    9,    9,    9,
   10,    9,   10,    3,    3,    3,    1,    1,    1,    1,
    1,    1,    1,    3,    1,    2,    1,    1,
};
final static short yydefred[] = {                         0,
    0,    0,    0,    3,    0,    0,    0,    0,    0,   15,
    0,    0,    9,    0,   11,    0,    0,   14,   16,    0,
   27,   42,   43,   44,   45,   46,   59,   82,    0,    0,
    0,    0,    0,    0,    0,   71,    0,    0,  147,  148,
    0,   92,    0,  100,  101,    0,  106,    0,  103,    0,
    0,    0,   91,   94,   99,  105,  107,  108,  121,  124,
    0,    0,    2,    0,    5,    8,   12,   10,    0,    0,
    0,   20,    0,    0,    0,   18,    0,    4,    0,    0,
    0,   22,    0,    0,    0,    0,    0,   30,   35,   36,
    0,    0,    0,    0,    0,  143,    0,  145,  139,  140,
  141,  142,    0,    0,    0,    0,  137,  138,    0,    0,
    0,  122,    0,    0,  104,    0,    0,    0,    0,    0,
    0,    0,    0,   61,    0,    0,    0,    0,    0,    0,
    1,    0,    0,    0,   17,    0,   53,    0,    0,   48,
   47,   41,   34,    0,   32,    0,    0,    0,   77,    0,
    0,    0,  146,    0,   66,   65,    0,    0,    0,    0,
    0,   97,   98,    0,    0,    0,    0,  110,  113,    0,
  118,    0,  119,    0,    0,    0,   60,    0,    0,    0,
    0,    0,    0,   64,   95,   96,    0,   83,    0,    0,
    0,    0,    0,   52,   51,    0,   50,   49,   33,   31,
    0,    0,    0,    0,    0,    0,  144,    0,    0,    0,
  109,  120,  117,  116,    0,    0,    0,    0,    0,   58,
   56,   80,   78,   81,   79,   85,   84,    0,    0,    0,
   54,    0,    0,    0,    0,    0,    0,    0,    0,  112,
  111,    0,    0,    0,    0,    0,    0,   63,    0,    0,
    0,    0,   29,   70,   74,   76,    0,   75,   73,   72,
    0,    0,    0,    0,    0,    0,    0,   57,   55,    0,
    0,    0,   28,   67,    0,    0,    0,    0,    0,    0,
    0,    0,   24,   25,   26,   23,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,  130,  129,    0,
    0,  126,  127,  128,  132,  131,  133,  125,  123,
};
final static short yydgoto[] = {                          3,
   12,    4,   13,   14,   15,   16,   17,   18,   19,   20,
  166,   87,   21,   88,   89,   90,   22,   23,   24,   25,
   26,  136,   49,   50,   97,   27,   51,   35,   36,   28,
   52,   53,   54,   55,   56,   57,   58,  167,  168,  169,
   59,   60,  110,   98,
};
final static short yysindex[] = {                       -87,
  354,  361,    0,    0,  -27,  -26,  514,  -10,   23,    0,
  572,  585,    0,  -47,    0,  -22,  126,    0,    0, -199,
    0,    0,    0,    0,    0,    0,    0,    0,  594,  539,
 -174, -213, -177, -223,  376,    0,  444,  -11,    0,    0,
  450,    0,   67,    0,    0,   45,    0,  244,    0,  376,
   48,   26,    0,    0,    0,    0,    0,    0,    0,    0,
  488,  539,    0,  602,    0,    0,    0,    0,  -25, -213,
  -38,    0,  -44, -161,   67,    0,  539,    0,   14, -219,
   94,    0,   69, -140, -105,  -70,  163,    0,    0,    0,
   67,  149,  194,   67,  611,    0,   32,    0,    0,    0,
    0,    0,  552,  552,  165,  165,    0,    0,  -64,  539,
  539,    0,   36,  426,    0,  357,  -36,  170,  539,  552,
  552,  539,  -31,    0,  165,  165,  178,  179,  453,  460,
    0,  539, -213,  241,    0,   58,    0,  136,   -3,    0,
    0,    0,    0,    3,    0, -213,  106,   15,    0,  -69,
   53,   70,    0,  624,    0,    0,   -2,   67,   26,   26,
 -105,    0,    0,  211,   -1,  -42,  302,    0,    0,    6,
    0,  -19,    0,  292,  -30,  224,    0,   -1,   26,   26,
   -1,  376,   62,    0,    0,    0,   63,    0,   64,   75,
   -1,   66,  235,    0,    0,   67,    0,    0,    0,    0,
  361,   67,   67,  187,   67,   67,    0,  237,  109,  539,
    0,    0,    0,    0,  248,  361,  482,  361,  -55,    0,
    0,    0,    0,    0,    0,    0,    0,  268,  -65,  361,
    0,  633,  326,  352,   21,  360,  364,  369,  361,    0,
    0,  361,  643,  650,  664,  676,  100,    0,  361,  361,
  361,  682,    0,    0,    0,    0,  377,    0,    0,    0,
  690,  698,  390,  394,  -20,  395,  400,    0,    0,  708,
  734,  564,    0,    0,  407,  408,  539,  539,  548,  539,
  539,  539,    0,    0,    0,    0,  539,  539,  412,  413,
   84,  415,  421,  425,  427,  431,  435,    0,    0,   93,
  -24,    0,    0,    0,    0,    0,    0,    0,    0,
};
final static short yyrindex[] = {                         0,
    0,    0,    0,    0,  155,    0,    0,    0,    0,    0,
    0,  478,    0,    0,    0,    0,    0,    0,    0,  156,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,  101,    0,    0,
    0,    0,  123,    0,    0,    0,    0,    0,    0,    0,
    0,  153,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,  483,    0,    0,    0,    0,   42,    0,
  112,    0,   88,    0,    0,    0,    0,    0,    0,    0,
  164,    0,   89,  110,    0,  114,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,  501,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,  131,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,  267,  293,
    0,    0,    0,    0,   79,  132,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,  190,  398,  420,
  228,    0,    0,    0,    0,    0,    0,    0,    0,    0,
  246,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,  133,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,  534,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,  542,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,
};
final static short yygindex[] = {                         0,
    5,    0,   -4,    0,    0,   -5,  469,    0,  306,   -7,
  965,   24,    0,  368,    0,    0,    0,    0,    0,    0,
    0,    0,  529,    0,   19,    0,  461,    0,    0,    0,
  311,    0,  191,    0,    0,    0,    0,    0,  721,    0,
    0,    0,  462,    0,
};
final static int YYTABLESIZE=1097;
static short yytable[];
static { yytable();}
static void yytable(){
yytable = new short[]{                         47,
  120,   31,  121,  248,  176,   74,   29,   66,   72,   72,
  217,   68,   32,   34,  133,   64,  309,   70,   31,  280,
   31,  214,   47,  120,   66,  121,   86,  184,  111,   61,
   96,  109,   93,   47,   31,    2,  139,   94,   47,  105,
  117,  120,   83,  121,  106,   96,  212,  105,  103,   84,
  104,   85,  106,   47,   47,  105,  103,  251,  104,   66,
  106,  256,   62,   72,   86,   10,   72,  125,  123,   47,
   77,   10,  126,  109,  117,   80,  171,   44,   42,  144,
   43,   82,   45,   91,   80,   19,   44,   42,  124,   43,
  156,   45,  216,  134,   73,   47,   47,   47,   47,  154,
   19,  196,   47,   47,  279,   47,  229,  117,  142,  146,
  109,   47,   47,   47,   47,  143,  195,   47,   47,  136,
  221,  223,  225,   80,   47,   44,   42,   86,   43,   40,
   45,   19,   40,  227,  105,  103,  120,  104,  121,  106,
   86,  102,  102,  102,  102,  102,   19,  102,   19,   66,
   39,  109,  141,   39,   37,  109,  192,   37,  269,  102,
  102,  102,  102,   93,  109,   93,   93,   93,    1,   74,
   13,   38,  115,  114,   38,  115,  114,   96,  120,   10,
  121,   93,   93,   93,   93,  145,   75,   39,   40,  149,
  250,  164,  203,   86,  198,   86,   86,   86,   19,   20,
  219,  136,   47,  147,   80,  232,  146,   21,   67,  158,
  177,   86,   86,   86,   86,   19,   20,   73,  187,  175,
  243,  245,  246,  102,   21,  132,  247,   66,  201,   33,
  135,  308,  209,   69,  252,    5,  213,  188,   66,    6,
   66,   66,   30,  261,  132,   93,  262,   66,  265,  182,
  183,  208,  174,  270,  271,  272,   66,   66,  199,    7,
   66,  174,    8,    9,   10,   66,   66,   66,  134,   47,
   47,   47,   47,   47,   47,   86,  202,   39,   40,   47,
   47,  193,   10,   47,  146,  117,  120,  155,  121,   21,
   10,   38,   39,   40,  109,  162,  163,   19,   10,   41,
   38,   39,   40,  108,   21,  107,   21,   90,   41,   90,
   90,   90,  135,  194,  205,  185,  186,  220,  222,  224,
   10,  228,   76,   39,   40,   90,   90,   90,   90,   10,
  226,  206,  215,   89,  136,   89,   89,   89,  136,   38,
   39,   40,  211,   19,   40,  210,  218,   41,  174,  140,
  134,   89,   89,   89,   89,  268,  102,  230,  136,  239,
  102,  136,  136,  136,  240,   39,  254,   13,   10,   37,
  242,  102,  102,  102,  102,  102,   76,   10,   93,  135,
  102,   73,   93,  102,  102,  102,   38,  115,  114,   90,
  249,  197,  255,   93,   93,   93,   93,   93,  105,  103,
  258,  104,   93,  106,  259,   93,   93,   93,   86,  260,
   19,   20,   86,  159,  160,   89,  108,  274,  107,   21,
   38,   39,   40,   86,   86,   86,   86,   86,   41,  277,
  179,  180,   86,  278,  281,   86,   86,   86,   87,  282,
   87,   87,   87,   39,   40,  135,  287,  288,  235,  135,
   39,   40,  298,  299,  150,  302,   87,   87,   87,   87,
   88,  303,   88,   88,   88,  304,  173,  305,  120,  135,
  121,  306,  135,  135,  135,  307,   11,    7,   88,   88,
   88,   88,    6,  134,   71,  105,  103,  134,  104,  113,
  106,   44,   42,  189,   43,  120,   45,  121,   95,  119,
  190,   21,  120,  108,  121,  107,  118,  134,  112,  122,
  134,  134,  134,  200,   99,  100,  101,  102,    0,    0,
   87,    0,   90,    0,    0,    0,   90,   80,  128,   44,
   42,    0,   43,    0,   45,    0,    0,   90,   90,   90,
   90,   90,   88,    0,    0,    0,   90,    0,   89,   90,
   90,   90,   89,   46,    0,   44,   42,    0,   43,    0,
   45,    0,    0,   89,   89,   89,   89,   89,    0,    0,
    0,  115,   89,    0,    0,   89,   89,   89,   80,    0,
   44,   42,    0,   43,    0,   45,    0,  291,    0,   44,
   42,   80,   43,   44,   45,    0,  158,    0,   45,    0,
    0,    0,    0,  137,  244,    0,    0,    0,    0,    5,
    0,    0,  174,    6,    0,    0,    5,    0,    0,  148,
    6,  151,  152,   62,    0,    0,    0,   99,  100,  101,
  102,    5,    0,    7,    0,    6,    8,    9,   10,    0,
    7,   10,    0,    8,    9,   10,    0,    0,    0,    0,
    0,    0,    0,   87,    0,    7,   68,   87,    8,    9,
   10,    0,    0,    0,   69,    0,    0,    0,   87,   87,
   87,   87,   87,    0,    0,   88,    0,   87,  204,   88,
   87,   87,   87,    0,    0,    0,  115,    0,  286,    0,
   88,   88,   88,   88,   88,    0,   63,    0,    0,   88,
    0,    0,   88,   88,   88,   38,   39,   40,    0,   65,
    0,    0,    0,   41,   99,  100,  101,  102,   78,    0,
    0,    0,    0,    0,  231,    0,  131,    0,   10,    0,
  233,  234,  236,  237,  238,  153,    0,    5,    0,    0,
    0,    6,    0,   38,   39,   40,  127,    0,  207,    0,
    0,   41,    0,    0,    0,    0,   62,  253,    0,    0,
   62,    7,    0,  257,    8,    9,   10,  263,    0,   38,
   39,   40,    0,    0,  264,    0,    0,   41,    0,    0,
   62,    0,    0,   62,   62,   62,    0,    0,  266,   68,
    0,    0,    0,   68,   38,   39,   40,   69,    0,    0,
  267,   69,   41,   38,   39,   40,  273,   38,   39,   40,
    0,   41,    0,   68,  275,   41,   68,   68,   68,    5,
    0,   69,  276,    6,   69,   69,   69,    5,    0,    0,
    0,    6,  283,    0,    0,    0,    0,    0,    0,    0,
    5,    0,    0,    7,    6,    0,    8,    9,   10,    5,
    0,    7,    0,    6,    8,    9,   10,    5,  284,    0,
    0,    6,    0,    0,    7,    0,    5,    8,    9,   10,
    6,    0,    0,    7,    0,    0,    8,    9,   10,    5,
    0,    7,    0,    6,    8,    9,   10,    0,    5,    0,
    7,    0,    6,    8,    9,   10,    0,    0,    5,    0,
    0,    0,    6,    7,    0,    5,    8,    9,   10,    6,
    0,    0,    7,    0,    0,    8,    9,   10,    0,    5,
    0,    0,    7,    6,    0,    8,    9,   10,    0,    7,
  241,    5,    8,    9,   10,    6,    0,    5,    0,    0,
    0,    6,    0,    7,    0,    5,    8,    9,   10,    6,
    0,    0,    0,    5,    0,    7,    0,    6,    8,    9,
   10,    7,    0,    5,    8,    9,   10,    6,    0,    7,
    0,   48,    8,    9,   10,    0,    0,    7,    0,    0,
    8,    9,   10,    0,    0,    0,    0,    7,    0,    5,
    8,    9,   10,    6,   81,    0,    0,  289,  290,  292,
  293,  294,  295,    0,    0,  114,    0,  296,  297,    0,
   48,  301,    0,    7,    0,    0,    8,    9,   10,    0,
    0,    0,    0,    0,    0,  129,  130,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,  138,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,  165,    0,    0,  172,    0,    0,
    0,    0,    0,  178,    0,    0,  181,    0,    0,    0,
    0,    0,    0,    0,    0,    0,  191,
};
}
static short yycheck[];
static { yycheck(); }
static void yycheck() {
yycheck = new short[] {                          7,
   43,   46,   45,   59,   41,   44,    2,   12,   16,   17,
   41,   59,   40,   40,   40,   11,   41,   40,   46,   40,
   46,   41,   30,   43,   29,   45,   32,   59,   40,   40,
   35,   37,  256,   41,   46,  123,  256,  261,   46,   42,
   46,   43,  256,   45,   47,   50,   41,   42,   43,  263,
   45,  265,   47,   61,   62,   42,   43,  123,   45,   64,
   47,   41,   40,   71,   70,  285,   74,   42,   50,   77,
  270,  285,   47,   79,   80,   40,   41,   42,   43,   85,
   45,  256,   47,  261,   40,   44,   42,   43,   41,   45,
   59,   47,  123,   70,  256,  103,  104,  105,  106,   95,
   59,   44,  110,  111,  125,  113,   41,  113,   40,   44,
  116,  119,  120,  121,  122,  256,   59,  125,  126,   41,
   59,   59,   59,   40,  132,   42,   43,  133,   45,   41,
   47,   44,   44,   59,   42,   43,   43,   45,   45,   47,
  146,   41,   42,   43,   44,   45,   59,   47,   61,  154,
   41,  157,   59,   44,   41,  161,  133,   44,   59,   59,
   60,   61,   62,   41,  170,   43,   44,   45,  256,   44,
   59,   41,   41,   41,   44,   44,   44,  182,   43,  285,
   45,   59,   60,   61,   62,  256,   61,  257,  258,   41,
  256,  256,  262,   41,   59,   43,   44,   45,   44,   44,
  182,  123,  210,   41,   40,  201,   44,   44,  256,   45,
   41,   59,   60,   61,   62,   61,   61,  256,   41,  256,
  216,  217,  218,  123,   61,  270,  282,  232,  123,  256,
   41,  256,  275,  256,  230,  256,  256,   59,  243,  260,
  245,  246,  270,  239,  270,  123,  242,  252,  244,  281,
  282,   41,  256,  249,  250,  251,  261,  262,  256,  280,
  265,  256,  283,  284,  285,  270,  271,  272,   41,  277,
  278,  279,  280,  281,  282,  123,  262,  257,  258,  287,
  288,   41,  285,  291,   44,  291,   43,  256,   45,   44,
  285,  256,  257,  258,  300,  105,  106,  256,  285,  264,
  256,  257,  258,   60,   59,   62,   61,   41,  264,   43,
   44,   45,  123,  256,  262,  125,  126,  256,  256,  256,
  285,  256,   17,  257,  258,   59,   60,   61,   62,  285,
  256,  262,   41,   41,  256,   43,   44,   45,  260,  256,
  257,  258,   41,  256,  256,   44,  123,  264,  256,  256,
  123,   59,   60,   61,   62,  256,  256,  123,  280,  123,
  260,  283,  284,  285,  256,  256,   41,  256,  285,  256,
  123,  271,  272,  273,  274,  275,   71,  285,  256,   74,
  280,  256,  260,  283,  284,  285,  256,  256,  256,  123,
  123,  256,   41,  271,  272,  273,  274,  275,   42,   43,
   41,   45,  280,   47,   41,  283,  284,  285,  256,   41,
  256,  256,  260,  103,  104,  123,   60,   41,   62,  256,
  256,  257,  258,  271,  272,  273,  274,  275,  264,   40,
  120,  121,  280,   40,   40,  283,  284,  285,   41,   40,
   43,   44,   45,  257,  258,  256,   40,   40,  262,  260,
  257,  258,   41,   41,  261,   41,   59,   60,   61,   62,
   41,   41,   43,   44,   45,   41,   41,   41,   43,  280,
   45,   41,  283,  284,  285,   41,  123,    0,   59,   60,
   61,   62,    0,  256,   16,   42,   43,  260,   45,   40,
   47,   42,   43,   41,   45,   43,   47,   45,  123,  256,
   41,  256,   43,   60,   45,   62,   46,  280,   59,   48,
  283,  284,  285,  146,  271,  272,  273,  274,   -1,   -1,
  123,   -1,  256,   -1,   -1,   -1,  260,   40,   41,   42,
   43,   -1,   45,   -1,   47,   -1,   -1,  271,  272,  273,
  274,  275,  123,   -1,   -1,   -1,  280,   -1,  256,  283,
  284,  285,  260,   40,   -1,   42,   43,   -1,   45,   -1,
   47,   -1,   -1,  271,  272,  273,  274,  275,   -1,   -1,
   -1,   43,  280,   -1,   -1,  283,  284,  285,   40,   -1,
   42,   43,   -1,   45,   -1,   47,   -1,   40,   -1,   42,
   43,   40,   45,   42,   47,   -1,   45,   -1,   47,   -1,
   -1,   -1,   -1,   75,  123,   -1,   -1,   -1,   -1,  256,
   -1,   -1,  256,  260,   -1,   -1,  256,   -1,   -1,   91,
  260,   93,   94,  123,   -1,   -1,   -1,  271,  272,  273,
  274,  256,   -1,  280,   -1,  260,  283,  284,  285,   -1,
  280,  285,   -1,  283,  284,  285,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,  256,   -1,  280,  123,  260,  283,  284,
  285,   -1,   -1,   -1,  123,   -1,   -1,   -1,  271,  272,
  273,  274,  275,   -1,   -1,  256,   -1,  280,  150,  260,
  283,  284,  285,   -1,   -1,   -1,  158,   -1,  125,   -1,
  271,  272,  273,  274,  275,   -1,  125,   -1,   -1,  280,
   -1,   -1,  283,  284,  285,  256,  257,  258,   -1,  125,
   -1,   -1,   -1,  264,  271,  272,  273,  274,  125,   -1,
   -1,   -1,   -1,   -1,  196,   -1,  125,   -1,  285,   -1,
  202,  203,  204,  205,  206,  125,   -1,  256,   -1,   -1,
   -1,  260,   -1,  256,  257,  258,  259,   -1,  125,   -1,
   -1,  264,   -1,   -1,   -1,   -1,  256,  125,   -1,   -1,
  260,  280,   -1,  235,  283,  284,  285,  125,   -1,  256,
  257,  258,   -1,   -1,  125,   -1,   -1,  264,   -1,   -1,
  280,   -1,   -1,  283,  284,  285,   -1,   -1,  125,  256,
   -1,   -1,   -1,  260,  256,  257,  258,  256,   -1,   -1,
  125,  260,  264,  256,  257,  258,  125,  256,  257,  258,
   -1,  264,   -1,  280,  125,  264,  283,  284,  285,  256,
   -1,  280,  125,  260,  283,  284,  285,  256,   -1,   -1,
   -1,  260,  125,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
  256,   -1,   -1,  280,  260,   -1,  283,  284,  285,  256,
   -1,  280,   -1,  260,  283,  284,  285,  256,  125,   -1,
   -1,  260,   -1,   -1,  280,   -1,  256,  283,  284,  285,
  260,   -1,   -1,  280,   -1,   -1,  283,  284,  285,  256,
   -1,  280,   -1,  260,  283,  284,  285,   -1,  256,   -1,
  280,   -1,  260,  283,  284,  285,   -1,   -1,  256,   -1,
   -1,   -1,  260,  280,   -1,  256,  283,  284,  285,  260,
   -1,   -1,  280,   -1,   -1,  283,  284,  285,   -1,  256,
   -1,   -1,  280,  260,   -1,  283,  284,  285,   -1,  280,
  210,  256,  283,  284,  285,  260,   -1,  256,   -1,   -1,
   -1,  260,   -1,  280,   -1,  256,  283,  284,  285,  260,
   -1,   -1,   -1,  256,   -1,  280,   -1,  260,  283,  284,
  285,  280,   -1,  256,  283,  284,  285,  260,   -1,  280,
   -1,    7,  283,  284,  285,   -1,   -1,  280,   -1,   -1,
  283,  284,  285,   -1,   -1,   -1,   -1,  280,   -1,  256,
  283,  284,  285,  260,   30,   -1,   -1,  277,  278,  279,
  280,  281,  282,   -1,   -1,   41,   -1,  287,  288,   -1,
   46,  291,   -1,  280,   -1,   -1,  283,  284,  285,   -1,
   -1,   -1,   -1,   -1,   -1,   61,   62,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   77,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,  110,   -1,   -1,  113,   -1,   -1,
   -1,   -1,   -1,  119,   -1,   -1,  122,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,  132,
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
"var : IDENTIFICADOR ASIGN_DOBLE expresion",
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
"expresion : termino",
"expresion : expresion '+' termino",
"expresion : expresion '-' termino",
"expresion : error '-' termino",
"expresion : error '+' termino",
"expresion : error_expresion",
"error_expresion : '+'",
"error_expresion : '-'",
"termino : factor",
"termino : termino '*' factor",
"termino : termino '/' factor",
"termino : error '*' factor",
"termino : error '/' factor",
"termino : termino_error",
"termino_error : '*'",
"termino_error : '/'",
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
"lambda_expr : lambda_error",
"lambda_error : '(' tipo IDENTIFICADOR ')' '{' lista_sentencias '}' '(' argumento error",
"lambda_error : '(' tipo IDENTIFICADOR ')' '{' lista_sentencias '}' argumento ')'",
"lambda_error : '(' tipo IDENTIFICADOR ')' '{' lista_sentencias '(' argumento ')'",
"lambda_error : '(' tipo IDENTIFICADOR ')' lista_sentencias '}' '(' argumento ')'",
"lambda_error : '(' tipo IDENTIFICADOR ')' '{' '}' '(' argumento ')'",
"lambda_error : '(' tipo IDENTIFICADOR '{' lista_sentencias '}' '(' argumento ')'",
"lambda_error : error tipo IDENTIFICADOR ')' '{' lista_sentencias '}' '(' argumento ')'",
"lambda_error : '(' tipo ')' '{' lista_sentencias '}' '(' argumento ')'",
"lambda_error : '(' error IDENTIFICADOR ')' '{' lista_sentencias '}' '(' argumento ')'",
"condicion : expresion operador expresion",
"condicion : expresion error expresion",
"condicion : error operador expresion",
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

//#line 385 "Gramitica.y"

//#line 680 "Parser.java"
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
case 21:
//#line 96 "Gramitica.y"
{
        System.out.println("asignacion con identificador");
    }
break;
case 23:
//#line 109 "Gramitica.y"
{ System.out.println("Linea "+ AnalizadorLexico.getcontador_lineas().get() + ": Funcion detectada");}
break;
case 24:
//#line 111 "Gramitica.y"
{ System.err.println("Error sintáctico: falta ')' en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 25:
//#line 113 "Gramitica.y"
{ System.err.println("Error sintáctico: falta '{' en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 26:
//#line 115 "Gramitica.y"
{ System.err.println("Error sintáctico: falta '}' en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 28:
//#line 121 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 29:
//#line 122 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el tipo en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 37:
//#line 139 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre del parámetro (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 38:
//#line 140 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre del parámetro con CR (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 39:
//#line 141 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre del parámetro lambda (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 40:
//#line 144 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el tipo del parámetro (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");  }
break;
case 41:
//#line 145 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el tipo del parámetro lambda (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 47:
//#line 159 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación detectada: ");
        yyval.obj.setValor(val_peek(1).obj.getValor());
      }
break;
case 48:
//#line 163 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ';' en la asignacion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 49:
//#line 165 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación prefijada detectada: ");
      }
break;
case 50:
//#line 168 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ';' en la asignacion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 51:
//#line 170 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación múltiple detectada");
      }
break;
case 52:
//#line 173 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ';' en la asignacion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 55:
//#line 183 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF-ELSE detectada");
      }
break;
case 56:
//#line 187 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF detectada");
      }
break;
case 57:
//#line 191 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ';' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 58:
//#line 192 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ';' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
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
case 66:
//#line 207 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ';' en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 68:
//#line 211 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan los ( ) en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 69:
//#line 212 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan  ) en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 70:
//#line 213 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan  ( en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 72:
//#line 218 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el IDENTIFICADOR en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 73:
//#line 219 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el FROM en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 74:
//#line 220 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la primer constante en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 75:
//#line 221 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el TO en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 76:
//#line 222 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la segunda constante en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 77:
//#line 223 "Gramitica.y"
{ System.err.println("Error sintactico : Falta algun elemento del FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 78:
//#line 228 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de cadena detectada");
      }
break;
case 79:
//#line 232 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de expresión detectada");
      }
break;
case 80:
//#line 235 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ';' en la impresion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 81:
//#line 236 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ';' en la impresion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 83:
//#line 240 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el argumento en la impresion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 84:
//#line 245 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia RETURN detectada");
      }
break;
case 85:
//#line 248 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ';' en el return( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 86:
//#line 255 "Gramitica.y"
{
        yyval.obj.setValor(val_peek(0).obj.getValor());
    }
break;
case 87:
//#line 259 "Gramitica.y"
{
        yyval = new ParserVal(new EntradaTablaSimbolos("Entero",null,"constante",0));
        yyval.obj.setValor((int)val_peek(2).obj.getValor()+(int)val_peek(0).obj.getValor());
        System.out.println("Se sumaron los valores "+val_peek(2).obj.getValor()+" y "+val_peek(0).obj.getValor());
    }
break;
case 88:
//#line 265 "Gramitica.y"
{
        yyval.obj.setValor((int)val_peek(2).obj.getValor()-(int)val_peek(0).obj.getValor());
        System.out.println("Se restaron los valores "+val_peek(2).obj.getValor()+ " y "+val_peek(0).obj.getValor());
    }
break;
case 89:
//#line 269 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion en el - ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 90:
//#line 270 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion en el + ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 92:
//#line 274 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion en el + ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 93:
//#line 275 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion en el -( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 94:
//#line 279 "Gramitica.y"
{
        yyval.obj.setValor(val_peek(0).obj.getValor());
    }
break;
case 97:
//#line 284 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el termino en el * ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 98:
//#line 285 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el termino en el / ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 100:
//#line 289 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el termino en el * ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 101:
//#line 290 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el termino en el / ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 103:
//#line 296 "Gramitica.y"
{
        yyval.obj.setValor(val_peek(0).obj.getValor());
    }
break;
case 114:
//#line 320 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el parametro real( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 115:
//#line 321 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la flecha que indica a que parametro real pertenece( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 116:
//#line 324 "Gramitica.y"
{ System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia TRUNC detectada correctamente"); }
break;
case 117:
//#line 325 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ')' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 118:
//#line 326 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion dentro de trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 119:
//#line 327 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el '(' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 120:
//#line 328 "Gramitica.y"
{ System.err.println("Error sintactico : Expresion invalida dentro de trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 122:
//#line 333 "Gramitica.y"
{ System.err.println("Error sintactico : Falta '(' y ')' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 125:
//#line 341 "Gramitica.y"
{ System.err.println("Error sintactico : Falta ')' en la funcion lambda( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 126:
//#line 342 "Gramitica.y"
{ System.err.println("Error sintactico : Falta '(' en la funcion lambda( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 127:
//#line 343 "Gramitica.y"
{ System.err.println("Error sintactico : Falta '}' en el cuerpo lambda( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 128:
//#line 344 "Gramitica.y"
{ System.err.println("Error sintactico : Falta '{' en el cuerpo lambda( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 129:
//#line 345 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el cuerpo lambda( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 130:
//#line 346 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ')' en el parametro lambda( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 131:
//#line 347 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el '(' en el parametro lambda( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 132:
//#line 348 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el IDENTIFICADOR en el parametro lambda( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 133:
//#line 349 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el tipo en el parametro lambda( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 135:
//#line 355 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el comparador en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 136:
//#line 356 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la primera expresion en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 146:
//#line 376 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el contenido del bloque( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
//#line 1206 "Parser.java"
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
