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
    3,    4,    4,    4,    4,    6,    7,    7,    7,    9,
    9,    9,   10,    8,    8,    8,    8,    8,   13,   13,
   12,   12,   14,   14,   14,   14,   14,   15,   15,   15,
   16,   16,    5,    5,    5,    5,    5,   17,   17,   17,
   17,   17,   17,   22,   22,   18,   18,   18,   18,   18,
   24,   24,   24,   26,   26,   19,   19,   28,   28,   28,
   28,   28,   29,   29,   29,   29,   29,   29,   20,   20,
   20,   20,   20,   30,   21,   21,   11,   11,   11,   11,
   11,   11,   32,   32,   31,   31,   31,   31,   31,   31,
   34,   34,   33,   33,   33,   33,   33,   33,   33,   35,
   38,   38,   39,   39,   40,   40,   37,   37,   37,   37,
   37,   37,   41,   36,   36,   42,   42,   42,   42,   42,
   42,   42,   42,   42,   27,   27,   27,   43,   43,   43,
   43,   43,   43,   25,   25,   25,   44,   23,   23,
};
final static short yylen[] = {                            2,
    4,    3,    1,    3,    3,    3,    2,    2,    1,    1,
    1,    3,    2,    3,    2,    1,    1,    3,    2,    1,
    1,    3,    3,    8,    8,    8,    8,    1,    7,    7,
    1,    3,    2,    3,    2,    1,    1,    1,    2,    1,
    1,    2,    1,    1,    1,    1,    1,    4,    4,    4,
    4,    4,    4,    1,    3,    7,    5,    7,    5,    1,
    3,    2,    2,    6,    4,    4,    4,    7,    5,    6,
    6,    1,    6,    6,    6,    6,    6,    3,    5,    5,
    5,    5,    1,    4,    5,    5,    1,    3,    3,    3,
    3,    1,    1,    1,    1,    3,    3,    3,    3,    1,
    1,    1,    1,    1,    2,    1,    1,    1,    1,    4,
    1,    3,    3,    1,    2,    1,    4,    4,    3,    3,
    4,    1,    2,   10,    1,   10,    9,    9,    9,    9,
    9,   10,    9,   10,    3,    3,    3,    1,    1,    1,
    1,    1,    1,    1,    3,    1,    2,    1,    1,
};
final static short yydefred[] = {                         0,
    0,    0,    0,    3,    0,    0,    0,    0,    0,   16,
    0,    0,    9,   10,   11,    0,    0,    0,   17,    0,
   28,   43,   44,   45,   46,   47,   60,   83,    0,    0,
    0,    0,    0,    0,    0,   72,    0,    0,  148,  149,
    0,   93,    0,  101,  102,    0,  107,    0,  104,    0,
    0,    0,   92,   95,  100,  106,  108,  109,  122,  125,
    0,    0,    2,    0,    5,    8,    0,    0,    0,   21,
    0,    0,    0,   19,   15,   13,    0,    4,    0,    0,
    0,   23,    0,    0,    0,    0,    0,   31,   36,   37,
    0,    0,    0,    0,    0,  144,    0,  146,  140,  141,
  142,  143,    0,    0,    0,    0,  138,  139,    0,    0,
    0,  123,    0,    0,  105,    0,    0,    0,    0,    0,
    0,    0,    0,   62,    0,    0,    0,    0,    0,    0,
    1,    0,    0,    0,   14,   12,   18,    0,   54,    0,
    0,   49,   48,   42,   35,    0,   33,    0,    0,    0,
   78,    0,    0,    0,  147,    0,   67,   66,    0,    0,
    0,    0,    0,   98,   99,    0,    0,    0,    0,  111,
  114,    0,  119,    0,  120,    0,    0,    0,   61,    0,
    0,    0,    0,    0,    0,   65,   96,   97,    0,   84,
    0,    0,    0,    0,    0,   53,   52,    0,   51,   50,
   34,   32,    0,    0,    0,    0,    0,    0,  145,    0,
    0,    0,  110,  121,  118,  117,    0,    0,    0,    0,
    0,   59,   57,   81,   79,   82,   80,   86,   85,    0,
    0,    0,   55,    0,    0,    0,    0,    0,    0,    0,
    0,  113,  112,    0,    0,    0,    0,    0,    0,   64,
    0,    0,    0,    0,   30,   71,   75,   77,    0,   76,
   74,   73,    0,    0,    0,    0,    0,    0,    0,   58,
   56,    0,    0,    0,   29,   68,    0,    0,    0,    0,
    0,    0,    0,    0,   25,   26,   27,   24,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,  131,
  130,    0,    0,  127,  128,  129,  133,  132,  134,  126,
  124,
};
final static short yydgoto[] = {                          3,
   12,    4,   13,   14,   15,   16,   17,   18,   19,   20,
  168,   87,   21,   88,   89,   90,   22,   23,   24,   25,
   26,  138,   49,   50,   97,   27,   51,   35,   36,   28,
   52,   53,   54,   55,   56,   57,   58,  169,  170,  171,
   59,   60,  110,   98,
};
final static short yysindex[] = {                       -83,
  354,  710,    0,    0,  -35,  -22,  557,   11,   21,    0,
  454,  586,    0,    0,    0,  -20,  -25,  -45,    0, -199,
    0,    0,    0,    0,    0,    0,    0,    0,  604,  566,
 -183, -218, -179, -203,  380,    0,  445,    3,    0,    0,
  548,    0,  107,    0,    0,   45,    0,  453,    0,  380,
   69,   44,    0,    0,    0,    0,    0,    0,    0,    0,
  514,  566,    0,  616,    0,    0,  -16, -218,  117,    0,
  -17, -140,  107,    0,    0,    0,  566,    0,  -30, -228,
  136,    0,  134, -105, -107,  -73,  169,    0,    0,    0,
  107,  162,  195,  107,  622,    0,   34,    0,    0,    0,
    0,    0,  579,  579,   49,   49,    0,    0,  -68,  566,
  566,    0,   36,  279,    0,  147,   43,  171,  566,  579,
  579,  566,  -53,    0,   49,   49,  198,  181,  348,  414,
    0,  566, -218,  254,    0,    0,    0,  237,    0,  161,
   24,    0,    0,    0,    0,   29,    0, -218,  129,   -1,
    0,  104,   25,   42,    0,  630,    0,    0,  -21,  107,
   44,   44, -107,    0,    0,  250,  148,  -42,  316,    0,
    0,   94,    0,   23,    0,  274,   54,  200,    0,  148,
   44,   44,  148,  380,   62,    0,    0,    0,   63,    0,
   75,   83,  148,   15,  202,    0,    0,  107,    0,    0,
    0,    0,  710,  107,  107,  192,  107,  107,    0,  210,
  102,  566,    0,    0,    0,    0,  247,  710,  386,  710,
  -55,    0,    0,    0,    0,    0,    0,    0,    0,  257,
  -81,  710,    0,  637,  343,  360,  -39,  361,  363,  371,
  710,    0,    0,  710,  652,  663,  669,  678,  100,    0,
  710,  710,  710,  684,    0,    0,    0,    0,  372,    0,
    0,    0,  695,  716,  355,  374,  -18,  382,  391,    0,
    0,  725,  731,  345,    0,    0,  393,  396,  566,  566,
  575,  566,  566,  566,    0,    0,    0,    0,  566,  566,
  400,  402,   84,  407,  417,  424,  428,  431,  432,    0,
    0,  304,   60,    0,    0,    0,    0,    0,    0,    0,
    0,
};
final static short yyrindex[] = {                         0,
    0,    0,    0,    0,   -9,    0,    0,    0,    0,    0,
    0,  478,    0,    0,    0,    0,    0,    0,    0,   88,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,  103,    0,    0,
    0,    0,  125,    0,    0,    0,    0,    0,    0,    0,
    0,  155,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,  479,    0,    0,  138,    0,    0,    0,
  -11,    0,    0,    0,    0,    0,    0,    0,    0,    0,
  111,    0,   28,   61,    0,   76,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,  500,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,   89,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
  267,  293,    0,    0,    0,    0,  191,  112,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,  248,
  401,  423,  302,    0,    0,    0,    0,    0,    0,    0,
    0,    0,   79,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
  116,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,  569,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,  578,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,
};
final static short yygindex[] = {                         0,
    5,    0,   -4,    0,    0,   -5,  464,    0,  365,   -7,
  976,  -24,    0,  333,    0,    0,    0,    0,    0,    0,
    0,    0,  560,    0,  -13,    0,  440,    0,    0,    0,
  303,    0,   96,    0,    0,    0,    0,    0,  761,    0,
    0,    0,  441,    0,
};
final static int YYTABLESIZE=1108;
static short yytable[];
static { yytable();}
static void yytable(){
yytable = new short[]{                         47,
  120,  258,  121,  250,   32,  186,   29,   66,   70,   70,
   31,  105,  103,   76,  104,   64,  106,   34,   72,   68,
  105,  282,   47,  133,   66,  106,   86,  141,   31,   31,
   96,  109,   20,   47,   20,   73,  123,   83,   47,    2,
  117,  253,  111,  134,   84,   96,   85,   20,   31,   20,
   61,   20,   93,   47,   47,  231,   10,   94,  148,   66,
   62,   70,   86,  216,   70,  120,   10,  121,   41,   47,
   77,   41,   82,  109,  117,   80,  173,   44,   42,  146,
   43,   91,   45,  178,   80,  125,   44,   42,   80,   43,
  126,   45,  158,  160,  219,   47,   47,   47,   47,  156,
  311,   40,   47,   47,   40,   47,  281,  117,  194,  124,
  109,   47,   47,   47,   47,   71,   38,   47,   47,   38,
  223,  225,   22,   80,   47,   44,   42,   86,   43,   39,
   45,   21,   39,  227,  214,  105,  103,   22,  104,   22,
  106,  229,   86,  103,  103,  103,  103,  103,   21,  103,
  145,   66,  116,  109,   22,  116,  115,  109,  271,  115,
   72,  103,  103,  103,  103,   94,  109,   94,   94,   94,
  221,   22,    1,  144,  252,  136,  218,   10,  120,   96,
  121,   20,  147,   94,   94,   94,   94,  166,  105,  103,
  120,  104,  121,  106,  143,   87,   20,   87,   87,   87,
  164,  165,  151,  120,   47,  121,  108,  234,  107,  149,
   75,  179,  148,   87,   87,   87,   87,   39,   40,  200,
  187,  188,  245,  247,  248,  103,  249,  184,  185,   66,
   71,  137,  211,   33,   30,   67,  254,    5,  189,  190,
   66,    6,   66,   66,   20,  263,   20,   94,  264,   66,
  267,  203,  132,  132,   10,  272,  273,  274,   66,   66,
  204,    7,   66,   10,    8,    9,   10,   66,   66,   66,
  230,   47,   47,   47,   47,   47,   47,   87,  215,  176,
  198,   47,   47,   41,  201,   47,  207,  117,  136,  157,
  210,   38,   39,   40,  195,  197,  109,  148,  177,   41,
   38,   39,   40,  208,   38,   39,   40,   91,   41,   91,
   91,   91,   41,  137,  217,  310,   40,  222,  224,  175,
   10,  120,  220,  121,  232,   91,   91,   91,   91,   10,
  226,   38,  241,   90,   22,   90,   90,   90,  228,   38,
   39,   40,  135,   21,   39,  105,  103,   41,  104,  176,
  106,   90,   90,   90,   90,  270,  213,  242,  103,  212,
   39,   40,  103,   39,   40,  205,   22,  116,   10,  244,
  136,  115,   71,  103,  103,  103,  103,  103,   10,  251,
   94,   74,  103,  256,   94,  103,  103,  103,  191,   91,
  120,  142,  121,   20,  279,   94,   94,   94,   94,   94,
  257,  260,  176,  261,   94,  161,  162,   94,   94,   94,
   87,  262,  276,  280,   87,   90,  199,   99,  100,  101,
  102,  283,  181,  182,  135,   87,   87,   87,   87,   87,
  284,   10,  289,   74,   87,  290,  137,   87,   87,   87,
  300,   88,  301,   88,   88,   88,  137,  304,   39,   40,
  137,   39,   40,  237,  192,  152,  120,  305,  121,   88,
   88,   88,   88,   89,  306,   89,   89,   89,  307,  288,
  137,  308,  309,  137,  137,  137,   11,    7,    6,   69,
  202,   89,   89,   89,   89,  118,  105,  103,  122,  104,
    0,  106,  196,    0,    0,  120,    0,  121,    0,    0,
    0,    0,   95,  136,  108,    0,  107,  136,  246,    0,
    0,    0,  108,    0,  107,    0,    0,    0,    0,    0,
    0,    0,   91,   88,    0,    0,   91,  136,    0,    0,
  136,  136,  136,    0,    0,    0,    0,   91,   91,   91,
   91,   91,    0,    0,    0,   89,   91,    0,   90,   91,
   91,   91,   90,   80,  128,   44,   42,  135,   43,  176,
   45,  135,    0,   90,   90,   90,   90,   90,    0,    0,
    0,    0,   90,    0,    0,   90,   90,   90,   63,    0,
    0,  135,    0,    0,  135,  135,  135,  113,   10,   44,
   42,    0,   43,    0,   45,    0,   46,    0,   44,   42,
    5,   43,  115,   45,    6,   80,  112,   44,   42,    5,
   43,    0,   45,    6,  293,    0,   44,   42,   80,   43,
   44,   45,   63,  160,    7,   45,    0,    8,    9,   10,
    0,    0,  139,    7,    0,    5,    8,    9,   10,    6,
    0,    5,    0,    0,    0,    6,    0,    0,    0,    0,
  150,    0,  153,  154,    0,    0,   88,    0,    0,    7,
   88,    0,    8,    9,   10,    7,    0,    0,    8,    9,
   10,   88,   88,   88,   88,   88,    0,    0,   89,    0,
   88,    0,   89,   88,   88,   88,    0,    0,    0,    0,
    0,   69,    0,   89,   89,   89,   89,   89,    0,    0,
   70,    0,   89,    0,    0,   89,   89,   89,  119,    5,
   65,  206,    0,    6,    0,   99,  100,  101,  102,  115,
    0,    0,    0,   99,  100,  101,  102,    0,   78,   10,
    0,    0,    0,    7,    0,    0,    8,    9,   10,    0,
  131,    0,    0,    0,    0,    0,  155,    0,    0,    0,
    0,    0,    0,    0,  209,   63,    0,  233,    0,   63,
    0,  255,    0,  235,  236,  238,  239,  240,    0,   38,
   39,   40,  127,    0,    0,    0,  265,   41,    0,   63,
    0,    0,   63,   63,   63,    0,    0,  266,    0,    0,
    0,    0,    0,  268,    0,    0,  259,    0,    0,    0,
    0,    0,  269,   38,   39,   40,    0,    0,  275,    0,
    0,   41,   38,   39,   40,    0,    0,    0,    0,  277,
   41,   38,   39,   40,   69,    0,    0,    0,   69,   41,
   38,   39,   40,   70,   38,   39,   40,   70,   41,    0,
  278,    5,   41,    0,    0,    6,    0,    0,   69,  285,
    0,   69,   69,   69,    0,  286,    0,   70,    0,    5,
   70,   70,   70,    6,    0,    7,    0,    0,    8,    9,
   10,    5,    0,    0,    0,    6,    0,    5,    0,    0,
    0,    6,    0,    7,    0,    5,    8,    9,   10,    6,
    0,    0,    5,    0,    0,    7,    6,    0,    8,    9,
   10,    7,    0,    0,    8,    9,   10,    5,    0,    7,
    0,    6,    8,    9,   10,    0,    7,    0,    5,    8,
    9,   10,    6,    0,    5,    0,    0,    0,    6,    0,
    0,    7,    0,    5,    8,    9,   10,    6,    0,    5,
    0,    0,    7,    6,    0,    8,    9,   10,    7,    0,
    5,    8,    9,   10,    6,    0,    0,    7,    0,    0,
    8,    9,   10,    7,    0,    5,    8,    9,   10,    6,
    0,    5,  243,    0,    7,    6,    0,    8,    9,   10,
    5,    0,   48,    0,    6,    0,    5,    0,    0,    7,
    6,    0,    8,    9,   10,    7,    0,    0,    8,    9,
   10,    0,    0,    0,    7,   81,    0,    8,    9,   10,
    7,    0,    0,    8,    9,   10,  114,    0,    0,    0,
    0,   48,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,  129,  130,    0,  291,
  292,  294,  295,  296,  297,    0,    0,    0,    0,  298,
  299,    0,  140,  303,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,  167,    0,    0,  174,    0,
    0,    0,    0,    0,  180,    0,    0,  183,    0,    0,
    0,    0,    0,    0,    0,    0,    0,  193,
};
}
static short yycheck[];
static { yycheck(); }
static void yycheck() {
yycheck = new short[] {                          7,
   43,   41,   45,   59,   40,   59,    2,   12,   16,   17,
   46,   42,   43,   59,   45,   11,   47,   40,   44,   40,
   42,   40,   30,   40,   29,   47,   32,  256,   46,   46,
   35,   37,   44,   41,   44,   61,   50,  256,   46,  123,
   46,  123,   40,   68,  263,   50,  265,   59,   46,   61,
   40,   61,  256,   61,   62,   41,  285,  261,   44,   64,
   40,   69,   68,   41,   72,   43,  285,   45,   41,   77,
  270,   44,  256,   79,   80,   40,   41,   42,   43,   85,
   45,  261,   47,   41,   40,   42,   42,   43,   40,   45,
   47,   47,   59,   45,   41,  103,  104,  105,  106,   95,
   41,   41,  110,  111,   44,  113,  125,  113,  133,   41,
  116,  119,  120,  121,  122,  256,   41,  125,  126,   44,
   59,   59,   44,   40,  132,   42,   43,  133,   45,   41,
   47,   44,   44,   59,   41,   42,   43,   59,   45,   61,
   47,   59,  148,   41,   42,   43,   44,   45,   61,   47,
  256,  156,   41,  159,   44,   44,   41,  163,   59,   44,
   44,   59,   60,   61,   62,   41,  172,   43,   44,   45,
  184,   61,  256,   40,  256,   59,  123,  285,   43,  184,
   45,   44,  256,   59,   60,   61,   62,  256,   42,   43,
   43,   45,   45,   47,   59,   41,   59,   43,   44,   45,
  105,  106,   41,   43,  212,   45,   60,  203,   62,   41,
  256,   41,   44,   59,   60,   61,   62,  257,  258,   59,
  125,  126,  218,  219,  220,  123,  282,  281,  282,  234,
  256,   41,  275,  256,  270,  256,  232,  256,   41,   59,
  245,  260,  247,  248,  256,  241,  256,  123,  244,  254,
  246,  123,  270,  270,  285,  251,  252,  253,  263,  264,
  262,  280,  267,  285,  283,  284,  285,  272,  273,  274,
  256,  279,  280,  281,  282,  283,  284,  123,  256,  256,
   44,  289,  290,  256,  256,  293,  262,  293,   41,  256,
   41,  256,  257,  258,   41,   59,  302,   44,  256,  264,
  256,  257,  258,  262,  256,  257,  258,   41,  264,   43,
   44,   45,  264,  123,   41,  256,  256,  256,  256,   41,
  285,   43,  123,   45,  123,   59,   60,   61,   62,  285,
  256,  256,  123,   41,  256,   43,   44,   45,  256,  256,
  257,  258,   41,  256,  256,   42,   43,  264,   45,  256,
   47,   59,   60,   61,   62,  256,   41,  256,  256,   44,
  257,  258,  260,  257,  258,  262,  256,  256,  285,  123,
  123,  256,  256,  271,  272,  273,  274,  275,  285,  123,
  256,   17,  280,   41,  260,  283,  284,  285,   41,  123,
   43,  256,   45,  256,   40,  271,  272,  273,  274,  275,
   41,   41,  256,   41,  280,  103,  104,  283,  284,  285,
  256,   41,   41,   40,  260,  123,  256,  271,  272,  273,
  274,   40,  120,  121,  123,  271,  272,  273,  274,  275,
   40,  285,   40,   69,  280,   40,   72,  283,  284,  285,
   41,   41,   41,   43,   44,   45,  256,   41,  257,  258,
  260,  257,  258,  262,   41,  261,   43,   41,   45,   59,
   60,   61,   62,   41,   41,   43,   44,   45,   41,  125,
  280,   41,   41,  283,  284,  285,  123,    0,    0,   16,
  148,   59,   60,   61,   62,   46,   42,   43,   48,   45,
   -1,   47,  256,   -1,   -1,   43,   -1,   45,   -1,   -1,
   -1,   -1,  123,  256,   60,   -1,   62,  260,  123,   -1,
   -1,   -1,   60,   -1,   62,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,  256,  123,   -1,   -1,  260,  280,   -1,   -1,
  283,  284,  285,   -1,   -1,   -1,   -1,  271,  272,  273,
  274,  275,   -1,   -1,   -1,  123,  280,   -1,  256,  283,
  284,  285,  260,   40,   41,   42,   43,  256,   45,  256,
   47,  260,   -1,  271,  272,  273,  274,  275,   -1,   -1,
   -1,   -1,  280,   -1,   -1,  283,  284,  285,  125,   -1,
   -1,  280,   -1,   -1,  283,  284,  285,   40,  285,   42,
   43,   -1,   45,   -1,   47,   -1,   40,   -1,   42,   43,
  256,   45,   43,   47,  260,   40,   59,   42,   43,  256,
   45,   -1,   47,  260,   40,   -1,   42,   43,   40,   45,
   42,   47,  123,   45,  280,   47,   -1,  283,  284,  285,
   -1,   -1,   73,  280,   -1,  256,  283,  284,  285,  260,
   -1,  256,   -1,   -1,   -1,  260,   -1,   -1,   -1,   -1,
   91,   -1,   93,   94,   -1,   -1,  256,   -1,   -1,  280,
  260,   -1,  283,  284,  285,  280,   -1,   -1,  283,  284,
  285,  271,  272,  273,  274,  275,   -1,   -1,  256,   -1,
  280,   -1,  260,  283,  284,  285,   -1,   -1,   -1,   -1,
   -1,  123,   -1,  271,  272,  273,  274,  275,   -1,   -1,
  123,   -1,  280,   -1,   -1,  283,  284,  285,  256,  256,
  125,  152,   -1,  260,   -1,  271,  272,  273,  274,  160,
   -1,   -1,   -1,  271,  272,  273,  274,   -1,  125,  285,
   -1,   -1,   -1,  280,   -1,   -1,  283,  284,  285,   -1,
  125,   -1,   -1,   -1,   -1,   -1,  125,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,  125,  256,   -1,  198,   -1,  260,
   -1,  125,   -1,  204,  205,  206,  207,  208,   -1,  256,
  257,  258,  259,   -1,   -1,   -1,  125,  264,   -1,  280,
   -1,   -1,  283,  284,  285,   -1,   -1,  125,   -1,   -1,
   -1,   -1,   -1,  125,   -1,   -1,  237,   -1,   -1,   -1,
   -1,   -1,  125,  256,  257,  258,   -1,   -1,  125,   -1,
   -1,  264,  256,  257,  258,   -1,   -1,   -1,   -1,  125,
  264,  256,  257,  258,  256,   -1,   -1,   -1,  260,  264,
  256,  257,  258,  256,  256,  257,  258,  260,  264,   -1,
  125,  256,  264,   -1,   -1,  260,   -1,   -1,  280,  125,
   -1,  283,  284,  285,   -1,  125,   -1,  280,   -1,  256,
  283,  284,  285,  260,   -1,  280,   -1,   -1,  283,  284,
  285,  256,   -1,   -1,   -1,  260,   -1,  256,   -1,   -1,
   -1,  260,   -1,  280,   -1,  256,  283,  284,  285,  260,
   -1,   -1,  256,   -1,   -1,  280,  260,   -1,  283,  284,
  285,  280,   -1,   -1,  283,  284,  285,  256,   -1,  280,
   -1,  260,  283,  284,  285,   -1,  280,   -1,  256,  283,
  284,  285,  260,   -1,  256,   -1,   -1,   -1,  260,   -1,
   -1,  280,   -1,  256,  283,  284,  285,  260,   -1,  256,
   -1,   -1,  280,  260,   -1,  283,  284,  285,  280,   -1,
  256,  283,  284,  285,  260,   -1,   -1,  280,   -1,   -1,
  283,  284,  285,  280,   -1,  256,  283,  284,  285,  260,
   -1,  256,  212,   -1,  280,  260,   -1,  283,  284,  285,
  256,   -1,    7,   -1,  260,   -1,  256,   -1,   -1,  280,
  260,   -1,  283,  284,  285,  280,   -1,   -1,  283,  284,
  285,   -1,   -1,   -1,  280,   30,   -1,  283,  284,  285,
  280,   -1,   -1,  283,  284,  285,   41,   -1,   -1,   -1,
   -1,   46,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   61,   62,   -1,  279,
  280,  281,  282,  283,  284,   -1,   -1,   -1,   -1,  289,
  290,   -1,   77,  293,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,  110,   -1,   -1,  113,   -1,
   -1,   -1,   -1,   -1,  119,   -1,   -1,  122,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,  132,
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
"declarativa : funcion ';'",
"declarativa : tipo lista_variables error",
"declarativa : funcion error",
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

//#line 386 "Gramitica.y"

//#line 686 "Parser.java"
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
case 14:
//#line 72 "Gramitica.y"
{ System.err.println("Error sintáctico: falta ';' en la declaracion (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 15:
//#line 73 "Gramitica.y"
{ System.err.println("Error sintáctico: falta ';' en la declaracion de funcion (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 19:
//#line 83 "Gramitica.y"
{ System.err.println("Error sintáctico: falta la ',' en la declaración de variables (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 20:
//#line 88 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Declaracion detectada");
        yyval = val_peek(0);
    }
break;
case 21:
//#line 93 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Declaracion Prefija detectada");
    }
break;
case 22:
//#line 97 "Gramitica.y"
{
        System.out.println("asignacion con identificador");
    }
break;
case 25:
//#line 112 "Gramitica.y"
{ System.err.println("Error sintáctico: falta ')' en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 26:
//#line 114 "Gramitica.y"
{ System.err.println("Error sintáctico: falta '{' en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 27:
//#line 116 "Gramitica.y"
{ System.err.println("Error sintáctico: falta '}' en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 29:
//#line 122 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 30:
//#line 123 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el tipo en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 38:
//#line 140 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre del parámetro (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 39:
//#line 141 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre del parámetro con CR (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 40:
//#line 142 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre del parámetro lambda (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 41:
//#line 145 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el tipo del parámetro (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");  }
break;
case 42:
//#line 146 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el tipo del parámetro lambda (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 48:
//#line 160 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación detectada: ");
        yyval.obj.setValor(val_peek(1).obj.getValor());
      }
break;
case 49:
//#line 164 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ';' en la asignacion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 50:
//#line 166 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación prefijada detectada: ");
      }
break;
case 51:
//#line 169 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ';' en la asignacion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 52:
//#line 171 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación múltiple detectada");
      }
break;
case 53:
//#line 174 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ';' en la asignacion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 56:
//#line 184 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF-ELSE detectada");
      }
break;
case 57:
//#line 188 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF detectada");
      }
break;
case 58:
//#line 192 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ';' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 59:
//#line 193 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ';' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 62:
//#line 198 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el '(' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 63:
//#line 199 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ')' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 64:
//#line 202 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ENDIF en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 65:
//#line 203 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ENDIF en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 66:
//#line 207 "Gramitica.y"
{ System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia FOR detectada"); }
break;
case 67:
//#line 208 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ';' en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 69:
//#line 212 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan los ( ) en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 70:
//#line 213 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan  ) en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 71:
//#line 214 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan  ( en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 73:
//#line 219 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el IDENTIFICADOR en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 74:
//#line 220 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el FROM en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 75:
//#line 221 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la primer constante en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 76:
//#line 222 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el TO en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 77:
//#line 223 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la segunda constante en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 78:
//#line 224 "Gramitica.y"
{ System.err.println("Error sintactico : Falta algun elemento del FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 79:
//#line 229 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de cadena detectada");
      }
break;
case 80:
//#line 233 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de expresión detectada");
      }
break;
case 81:
//#line 236 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ';' en la impresion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 82:
//#line 237 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ';' en la impresion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 84:
//#line 241 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el argumento en la impresion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 85:
//#line 246 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia RETURN detectada");
      }
break;
case 86:
//#line 249 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ';' en el return( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 87:
//#line 256 "Gramitica.y"
{
        yyval.obj.setValor(val_peek(0).obj.getValor());
    }
break;
case 88:
//#line 260 "Gramitica.y"
{
        yyval = new ParserVal(new EntradaTablaSimbolos("Entero",null,"constante",0));
        yyval.obj.setValor((int)val_peek(2).obj.getValor()+(int)val_peek(0).obj.getValor());
        System.out.println("Se sumaron los valores "+val_peek(2).obj.getValor()+" y "+val_peek(0).obj.getValor());
    }
break;
case 89:
//#line 266 "Gramitica.y"
{
        yyval.obj.setValor((int)val_peek(2).obj.getValor()-(int)val_peek(0).obj.getValor());
        System.out.println("Se restaron los valores "+val_peek(2).obj.getValor()+ " y "+val_peek(0).obj.getValor());
    }
break;
case 90:
//#line 270 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion en el - ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 91:
//#line 271 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion en el + ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 93:
//#line 275 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion en el + ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 94:
//#line 276 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion en el -( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 95:
//#line 280 "Gramitica.y"
{
        yyval.obj.setValor(val_peek(0).obj.getValor());
    }
break;
case 98:
//#line 285 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el termino en el * ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 99:
//#line 286 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el termino en el / ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 101:
//#line 290 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el termino en el * ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 102:
//#line 291 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el termino en el / ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 104:
//#line 297 "Gramitica.y"
{
        yyval.obj.setValor(val_peek(0).obj.getValor());
    }
break;
case 115:
//#line 321 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el parametro real( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 116:
//#line 322 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la flecha que indica a que parametro real pertenece( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 117:
//#line 325 "Gramitica.y"
{ System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia TRUNC detectada correctamente"); }
break;
case 118:
//#line 326 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ')' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 119:
//#line 327 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion dentro de trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 120:
//#line 328 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el '(' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 121:
//#line 329 "Gramitica.y"
{ System.err.println("Error sintactico : Expresion invalida dentro de trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 123:
//#line 334 "Gramitica.y"
{ System.err.println("Error sintactico : Falta '(' y ')' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 126:
//#line 342 "Gramitica.y"
{ System.err.println("Error sintactico : Falta ')' en la funcion lambda( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 127:
//#line 343 "Gramitica.y"
{ System.err.println("Error sintactico : Falta '(' en la funcion lambda( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 128:
//#line 344 "Gramitica.y"
{ System.err.println("Error sintactico : Falta '}' en el cuerpo lambda( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 129:
//#line 345 "Gramitica.y"
{ System.err.println("Error sintactico : Falta '{' en el cuerpo lambda( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 130:
//#line 346 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el cuerpo lambda( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 131:
//#line 347 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ')' en el parametro lambda( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 132:
//#line 348 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el '(' en el parametro lambda( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 133:
//#line 349 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el IDENTIFICADOR en el parametro lambda( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 134:
//#line 350 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el tipo en el parametro lambda( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 136:
//#line 356 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el comparador en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 137:
//#line 357 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la primera expresion en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 147:
//#line 377 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el contenido del bloque( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
//#line 1212 "Parser.java"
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
