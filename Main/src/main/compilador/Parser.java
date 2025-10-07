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
    3,    4,    4,    4,    6,    7,    7,    7,   10,    9,
    9,    9,   11,    8,    8,    8,    8,    8,    8,   14,
   13,   13,   15,   15,   15,   15,   15,   16,   16,   16,
   17,   17,    5,    5,    5,    5,    5,   18,   18,   18,
   18,   18,   18,   23,   23,   19,   19,   19,   19,   19,
   25,   25,   25,   27,   27,   20,   20,   29,   29,   30,
   30,   30,   30,   30,   30,   21,   21,   21,   21,   21,
   31,   22,   22,   12,   12,   12,   32,   32,   32,   33,
   33,   33,   33,   33,   33,   33,   34,   36,   36,   37,
   37,   38,   38,   35,   28,   39,   39,   39,   39,   39,
   39,   26,   26,   26,   40,   24,   24,
};
final static short yylen[] = {                            2,
    4,    3,    1,    3,    3,    3,    2,    2,    1,    1,
    1,    3,    1,    3,    1,    1,    3,    1,    2,    1,
    1,    3,    3,    9,    9,    9,    9,    9,    1,    8,
    1,    3,    2,    3,    2,    1,    1,    1,    2,    1,
    1,    2,    1,    1,    1,    1,    1,    4,    4,    4,
    4,    4,    4,    1,    3,    7,    5,    7,    5,    1,
    3,    2,    2,    6,    4,    4,    4,    7,    1,    6,
    6,    6,    6,    6,    3,    5,    5,    5,    5,    1,
    4,    5,    5,    1,    3,    3,    1,    3,    3,    1,
    1,    2,    1,    1,    4,    1,    4,    1,    3,    3,
    1,    2,    1,   10,    3,    1,    1,    1,    1,    1,
    1,    1,    3,    1,    2,    1,    1,
};
final static short yydefred[] = {                         0,
    0,    0,    0,    3,    0,    0,    0,    0,    0,   15,
    0,    0,    9,   10,   11,    0,    0,   13,   16,   18,
    0,   29,   43,   44,   45,   46,   47,   60,   80,    0,
    0,    0,    0,    0,   69,    0,  116,  117,    0,    0,
    0,   94,    0,   91,    0,    0,    0,   87,   93,   96,
    0,    0,    2,    0,    5,    8,    0,    0,    0,   21,
    0,    0,    0,   19,    0,    4,    0,    0,   23,    0,
    0,    0,    0,  112,    0,  114,    0,    0,   92,    0,
    0,  108,  109,  110,  111,    0,    0,  106,  107,    0,
    0,   62,    0,    0,    0,    0,    0,    0,    1,    0,
    0,    0,    0,    0,    0,    0,   31,   36,   37,   14,
   12,   17,    0,   54,    0,   49,   48,   75,    0,    0,
    0,  115,    0,   67,   66,    0,    0,   98,  101,    0,
    0,   61,    0,    0,    0,    0,    0,   65,   88,   89,
    0,   81,    0,    0,    0,    0,   42,   35,    0,   33,
    0,    0,   53,   52,    0,   51,   50,    0,    0,    0,
    0,  113,    0,    0,   97,   95,    0,    0,   59,   57,
   78,   76,   79,   77,   83,   82,    0,    0,   34,   32,
    0,   55,    0,    0,    0,    0,    0,  100,   99,    0,
    0,   64,    0,    0,    0,    0,   72,   74,    0,   73,
   71,   70,    0,   58,   56,    0,    0,    0,    0,   68,
    0,    0,    0,    0,    0,   30,    0,   26,   27,   28,
   25,   24,    0,  104,
};
final static short yydgoto[] = {                          3,
   12,    4,   13,   14,   15,   16,   17,   18,   19,   20,
   21,  126,  106,   22,  107,  108,  109,   23,   24,   25,
   26,   27,  113,   44,   45,   75,   28,   46,   34,   35,
   29,   47,   48,   49,   50,  127,  128,  129,   90,   76,
};
final static short yysindex[] = {                       -87,
 -107, -100,    0,    0,  -45,   -6,   22,    4,   16,    0,
   96,  142,    0,    0,    0,  -21,   -9,    0,    0,    0,
 -205,    0,    0,    0,    0,    0,    0,    0,    0,  149,
   72, -170, -182,  -93,    0,   68,    0,    0,   55,  -50,
  -40,    0,   37,    0,  -93,   83,   36,    0,    0,    0,
   62,   72,    0,  164,    0,    0,  -28, -197,   46,    0,
  -43, -147,  -50,    0,   72,    0, -156,   -2,    0,   95,
  -99,  -50,  212,    0,  -53,    0,   72,   72,    0, -125,
  103,    0,    0,    0,    0,   72,   72,    0,    0,   72,
  -17,    0,   72,   72,  105,   98,  109,  123,    0,   72,
 -197,  121,  -91, -156,  -86,   82,    0,    0,    0,    0,
    0,    0,   76,    0,   42,    0,    0,    0, -117,  -88,
  -81,    0,  218,    0,    0,  -41,  138,    0,    0,  161,
  147,    0,   36,   36,   73,  -93,  -42,    0,    0,    0,
  -37,    0,  -36,   -1,   73,  -20,    0,    0,  -62,    0,
 -197,   74,    0,    0,  -50,    0,    0,  -50, -115,  -50,
  -50,    0,  -55,   72,    0,    0,   86,  -39,    0,    0,
    0,    0,    0,    0,    0,    0,  100,  -84,    0,    0,
 -100,    0,  187,  -26,  189,  228,  236,    0,    0, -100,
   41,    0, -100, -100, -100,  229,    0,    0,  246,    0,
    0,    0,  261,    0,    0,  267,  278,   90,  146,    0,
  259,  254,  280,  281,   45,    0,   72,    0,    0,    0,
    0,    0,  300,    0,
};
final static short yyrindex[] = {                         0,
    0,    0,    0,    0,   71,    0,    0,    0,    0,    0,
    0,  342,    0,    0,    0,    0,    0,    0,    0,    0,
   77,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,  -34,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,  -12,    0,    0,    0,
    0,    0,    0,  344,    0,    0,   75,    0,    0,    0,
   66,    0,    0,    0,    0,    0,    0,   78,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
  -85,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,   -4,   19,    0,   20,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,  145,    0,    0,    0,    0,
    0,    0,   10,   32,  -27,    0,    0,    0,    0,    0,
    0,    0,    0,    0,   69,    0,    0,    0,   40,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,  152,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,
};
final static short yygindex[] = {                         0,
  289,    0,  323,    0,    0,  337,  329,    0,   89,    0,
  307,  508,  248,    0,  196,    0,    0,    0,    0,    0,
    0,    0,    0,  436,    0,    1,    0,  310,    0,    0,
    0,  124,  119,    0,    0,    0, -119,    0,    0,    0,
};
final static int YYTABLESIZE=620;
static short yytable[];
static { yytable();}
static void yytable(){
yytable = new short[]{                         67,
   32,   86,   32,   87,   40,  125,   90,   90,   90,   90,
   90,  101,   90,  105,  198,   11,  170,   32,   58,  192,
  178,  172,  174,  151,   90,   90,   90,   90,   84,   73,
   84,   84,   84,   33,   62,    2,   41,   63,  195,   41,
   86,  138,   87,   51,  189,   91,   84,   84,   84,   84,
   85,   63,   85,   85,   85,   52,  117,  176,  102,   40,
   38,   41,   40,   38,   65,  103,   40,  104,   85,   85,
   85,   85,   86,   71,   86,   86,   86,   93,   72,   86,
   39,   87,   94,   39,   86,   69,   87,   10,   90,   62,
   86,   86,   86,   86,   78,  105,   89,  223,   88,  205,
  157,   67,   96,  222,  111,   64,   40,   77,   61,   20,
   84,   67,   22,   32,   20,   86,   40,   87,   20,  155,
   21,   22,  152,   92,   20,  151,   20,   22,   10,   22,
  131,   20,   85,   20,  154,  118,  168,   21,   22,   37,
   38,   37,   38,  132,  158,  141,  184,   64,    5,  143,
  112,   86,    6,   87,   86,    5,  142,   37,   38,    6,
  147,  119,    5,  144,  148,   86,    6,   87,    1,  150,
   63,  194,    7,  160,   63,    8,    9,   10,  165,    7,
  161,  164,    8,    9,   10,  103,    7,  167,  103,    8,
    9,   10,  102,  179,   63,  102,  181,   63,   63,   63,
  188,  166,  124,   86,  216,   87,   37,   38,  190,  133,
  134,  139,  140,  169,  215,   36,   37,   38,  171,  173,
   53,   90,  193,   39,   31,   90,  100,  197,  105,  200,
   37,   38,  105,  163,   57,  177,   90,   90,   90,   90,
   90,  100,  191,   84,   10,   90,   61,   84,   90,   90,
   90,   41,  105,  116,  175,  105,  105,  105,   84,   84,
   84,   84,   84,  136,  137,   85,   55,   84,  201,   85,
   84,   84,   84,   66,   40,   38,  202,   36,   37,   38,
   85,   85,   85,   85,   85,   39,  210,   86,   99,   85,
   30,   86,   85,   85,   85,   39,  204,  156,  217,   54,
  221,   61,   86,   86,   86,   86,   86,   82,   83,   84,
   85,   86,  218,   42,   86,   86,   86,   36,   37,   38,
   95,   20,   60,   60,   22,   39,   20,   36,   37,   38,
   20,  153,   21,   22,   56,   39,  122,   42,  219,  220,
  224,    7,  162,    6,   59,    5,  180,   42,  146,    6,
   81,    5,   56,  209,    0,    6,   74,   42,   42,    0,
    0,  123,    0,    0,    0,   60,    0,   74,   60,    7,
    0,   42,    8,    9,   10,    7,   56,   80,    8,    9,
   10,    0,    0,   42,   42,  211,    0,    0,    0,    0,
    0,  212,   42,   42,  105,    0,   42,    5,    0,   42,
   42,    6,  213,   80,    5,    0,   42,    0,    6,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    5,
    0,    7,    0,    6,    8,    9,   10,    0,    7,    0,
    0,    8,    9,   10,    0,    0,    0,  105,    0,    0,
  149,    0,    0,    7,    0,   56,    8,    9,   10,    0,
    0,    0,    0,    0,    0,    0,    0,    0,   74,    0,
    0,    0,    0,    0,    0,    0,    0,    5,    0,  196,
   42,    6,    0,    5,    0,   79,    0,    6,  203,    0,
    0,  206,  207,  208,    5,    0,    0,  105,    6,    0,
    0,    7,    0,    0,    8,    9,   10,    7,  114,    0,
    8,    9,   10,    0,    0,    0,  120,  121,    7,    0,
    0,    8,    9,   10,   43,    0,    5,    0,   56,    0,
    6,    0,    5,   42,    0,   56,    6,    0,   56,   56,
   56,    0,    0,    5,    0,    0,    0,    6,   68,    0,
    7,    0,    0,    8,    9,   10,    7,    0,   43,    8,
    9,   10,    0,    0,  159,    0,    0,    7,   97,   98,
    8,    9,   10,    0,    0,    0,    0,    0,    0,    0,
    0,    0,  115,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,  130,    0,    0,    0,    0,
  182,    0,    0,  183,  185,  186,  187,  135,    0,    0,
    0,    0,    0,    0,    0,    0,    0,  145,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,  199,
};
}
static short yycheck[];
static { yycheck(); }
static void yycheck() {
yycheck = new short[] {                         40,
   46,   43,   46,   45,   45,   59,   41,   42,   43,   44,
   45,   40,   47,   41,   41,  123,   59,   46,   40,   59,
   41,   59,   59,   44,   59,   60,   61,   62,   41,  123,
   43,   44,   45,   40,   44,  123,   41,  123,  123,   44,
   43,   59,   45,   40,  164,   45,   59,   60,   61,   62,
   41,   61,   43,   44,   45,   40,   59,   59,  256,   41,
   41,   40,   44,   44,  270,  263,   45,  265,   59,   60,
   61,   62,   41,  256,   43,   44,   45,   42,  261,   43,
   41,   45,   47,   44,   43,  256,   45,  285,  123,   44,
   59,   60,   61,   62,   40,  123,   60,  217,   62,   59,
   59,   40,   41,   59,   59,   17,   45,   40,  256,   44,
  123,   40,   44,   46,   44,   43,   45,   45,   44,   44,
   44,   44,   41,   41,   59,   44,   61,   59,  285,   61,
  256,   61,  123,   59,   59,   41,  136,   61,   61,  257,
  258,  257,  258,   41,  262,   41,  262,   59,  256,   41,
   62,   43,  260,   45,  123,  256,   59,  257,  258,  260,
   40,  261,  256,   41,  256,   43,  260,   45,  256,  256,
  256,  256,  280,  262,  260,  283,  284,  285,   41,  280,
  262,   44,  283,  284,  285,   41,  280,   41,   44,  283,
  284,  285,   41,  256,  280,   44,  123,  283,  284,  285,
  256,   41,  256,   43,   59,   45,  257,  258,  123,   86,
   87,   93,   94,  256,  125,  256,  257,  258,  256,  256,
  125,  256,  123,  264,  270,  260,  270,   41,  256,   41,
  257,  258,  260,  275,  256,  256,  271,  272,  273,  274,
  275,  270,  282,  256,  285,  280,  256,  260,  283,  284,
  285,  256,  280,  256,  256,  283,  284,  285,  271,  272,
  273,  274,  275,  281,  282,  256,  125,  280,   41,  260,
  283,  284,  285,  125,  256,  256,   41,  256,  257,  258,
  271,  272,  273,  274,  275,  264,   41,  256,  125,  280,
    2,  260,  283,  284,  285,  256,  256,  256,   40,   11,
  256,  256,  271,  272,  273,  274,  275,  271,  272,  273,
  274,  280,   59,    7,  283,  284,  285,  256,  257,  258,
  259,  256,   16,   17,  256,  264,  256,  256,  257,  258,
  256,  256,  256,  256,   12,  264,  125,   31,   59,   59,
   41,    0,  125,    0,   16,  256,  151,   41,  101,  260,
   41,  256,   30,  125,   -1,  260,   34,   51,   52,   -1,
   -1,   73,   -1,   -1,   -1,   59,   -1,   45,   62,  280,
   -1,   65,  283,  284,  285,  280,   54,   41,  283,  284,
  285,   -1,   -1,   77,   78,  125,   -1,   -1,   -1,   -1,
   -1,  125,   86,   87,   58,   -1,   90,  256,   -1,   93,
   94,  260,  125,   67,  256,   -1,  100,   -1,  260,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,  256,
   -1,  280,   -1,  260,  283,  284,  285,   -1,  280,   -1,
   -1,  283,  284,  285,   -1,   -1,   -1,  101,   -1,   -1,
  104,   -1,   -1,  280,   -1,  123,  283,  284,  285,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,  136,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,  256,   -1,  181,
  164,  260,   -1,  256,   -1,   40,   -1,  260,  190,   -1,
   -1,  193,  194,  195,  256,   -1,   -1,  151,  260,   -1,
   -1,  280,   -1,   -1,  283,  284,  285,  280,   63,   -1,
  283,  284,  285,   -1,   -1,   -1,   71,   72,  280,   -1,
   -1,  283,  284,  285,    7,   -1,  256,   -1,  196,   -1,
  260,   -1,  256,  217,   -1,  203,  260,   -1,  206,  207,
  208,   -1,   -1,  256,   -1,   -1,   -1,  260,   31,   -1,
  280,   -1,   -1,  283,  284,  285,  280,   -1,   41,  283,
  284,  285,   -1,   -1,  119,   -1,   -1,  280,   51,   52,
  283,  284,  285,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   65,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   78,   -1,   -1,   -1,   -1,
  155,   -1,   -1,  158,  159,  160,  161,   90,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,  100,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,  184,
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
"declarativa : funcion",
"declarativa : tipo lista_variables error",
"tipo : INT",
"lista_variables : var",
"lista_variables : lista_variables ',' var",
"lista_variables : errorlista_variables",
"errorlista_variables : lista_variables var",
"var : IDENTIFICADOR",
"var : prefijado",
"var : IDENTIFICADOR ASIGN_DOBLE expresion",
"prefijado : IDENTIFICADOR '.' IDENTIFICADOR",
"funcion : tipo IDENTIFICADOR '(' lista_parametros ')' '{' lista_sentencias '}' ';'",
"funcion : tipo IDENTIFICADOR '(' lista_parametros ')' '{' lista_sentencias '}' error",
"funcion : tipo IDENTIFICADOR '(' lista_parametros error '{' lista_sentencias '}' ';'",
"funcion : tipo IDENTIFICADOR '(' lista_parametros ')' error lista_sentencias '}' ';'",
"funcion : tipo IDENTIFICADOR '(' lista_parametros ')' '{' lista_sentencias error ';'",
"funcion : error_funcion",
"error_funcion : tipo '(' lista_parametros ')' '{' lista_sentencias '}' ';'",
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
"termino : factor",
"termino : termino '*' factor",
"termino : termino '/' factor",
"factor : IDENTIFICADOR",
"factor : constante",
"factor : '-' constante",
"factor : llamada_funcion",
"factor : prefijado",
"factor : TRUNC '(' expresion ')'",
"factor : lambda_expr",
"llamada_funcion : IDENTIFICADOR '(' lista_argumentos ')'",
"lista_argumentos : argumento",
"lista_argumentos : lista_argumentos ',' argumento",
"argumento : expresion FLECHA IDENTIFICADOR",
"argumento : error_argumento",
"error_argumento : expresion FLECHA",
"error_argumento : expresion",
"lambda_expr : '(' tipo IDENTIFICADOR ')' '{' lista_sentencias '}' '(' argumento ')'",
"condicion : expresion operador expresion",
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

//#line 485 "Gramitica.y"

//#line 521 "Parser.java"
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
//#line 56 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la primer '{' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 6:
//#line 58 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la ultima '}' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 7:
//#line 60 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan las '{' '}' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 14:
//#line 77 "Gramitica.y"
{
            System.err.println("Error sintáctico: falta ';' en declarativa (línea " + AnalizadorLexico.getcontador_lineas().get() + ")");

    }
break;
case 19:
//#line 92 "Gramitica.y"
{System.err.println("Error sintáctico: falta ',' entre las variables (línea " +
                                                      AnalizadorLexico.getcontador_lineas().get() + ")");}
break;
case 20:
//#line 98 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Declaracion detectada");
        yyval = val_peek(0);
    }
break;
case 21:
//#line 103 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Declaracion Prefija detectada");
    }
break;
case 22:
//#line 107 "Gramitica.y"
{
        System.out.println("asignacion con identificador");
    }
break;
case 25:
//#line 123 "Gramitica.y"
{
        System.err.println("Error sintáctico: falta ';' al final de la declaración de función (línea " +
            AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 26:
//#line 130 "Gramitica.y"
{
        System.err.println("Error sintáctico: falta ')' en la declaración de función (línea " +
            AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 27:
//#line 137 "Gramitica.y"
{
        System.err.println("Error sintáctico: falta '{' en la declaración de función (línea " +
            AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 28:
//#line 144 "Gramitica.y"
{
        System.err.println("Error sintáctico: falta '}' en la declaración de función (línea " +
            AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 30:
//#line 155 "Gramitica.y"
{
        System.err.println("Error sintáctico: falta el nombre en la declaración de función (línea " +
            AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 38:
//#line 177 "Gramitica.y"
{
          System.err.println("Error sintáctico: falta el nombre del parámetro (línea " +
                             AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 39:
//#line 183 "Gramitica.y"
{
          System.err.println("Error sintáctico: falta el nombre del parámetro con CR (línea " +
                             AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 40:
//#line 189 "Gramitica.y"
{
          System.err.println("Error sintáctico: falta el nombre del parámetro lambda (línea " +
                             AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 41:
//#line 197 "Gramitica.y"
{
          System.err.println("Error sintáctico: falta el tipo del parámetro (línea " +
                             AnalizadorLexico.getcontador_lineas().get() + ")");
      }
break;
case 42:
//#line 202 "Gramitica.y"
{
          System.err.println("Error sintáctico: falta el tipo del parámetro lambda (línea " +
                             AnalizadorLexico.getcontador_lineas().get() + ")");
      }
break;
case 48:
//#line 219 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación detectada: ");
        yyval.obj.setValor(val_peek(1).obj.getValor());
      }
break;
case 49:
//#line 224 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ';' en la asignacion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 50:
//#line 229 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación prefijada detectada: ");
      }
break;
case 51:
//#line 233 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ';' en la asignacion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 52:
//#line 238 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación múltiple detectada");
      }
break;
case 53:
//#line 242 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ';' en la asignacion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 56:
//#line 255 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF-ELSE detectada");
      }
break;
case 57:
//#line 259 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF detectada");
      }
break;
case 58:
//#line 264 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ';' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 59:
//#line 269 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ';' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
      }
break;
case 62:
//#line 277 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el '(' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
    }
break;
case 63:
//#line 281 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ')' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
     }
break;
case 64:
//#line 287 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ENDIF en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
    }
break;
case 65:
//#line 291 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ENDIF en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
     }
break;
case 66:
//#line 298 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia FOR detectada");
      }
break;
case 67:
//#line 302 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ';' en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
      }
break;
case 70:
//#line 312 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el IDENTIFICADOR en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
     }
break;
case 71:
//#line 316 "Gramitica.y"
{
         System.err.println("Error sintactico : Falta el FROM en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
      }
break;
case 72:
//#line 320 "Gramitica.y"
{
          System.err.println("Error sintactico : Falta la primer constante en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
       }
break;
case 73:
//#line 324 "Gramitica.y"
{
          System.err.println("Error sintactico : Falta el TO en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
       }
break;
case 74:
//#line 328 "Gramitica.y"
{
            System.err.println("Error sintactico : Falta la segunda constante en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
         }
break;
case 75:
//#line 332 "Gramitica.y"
{
            System.err.println("Error sintactico : Falta algun elemento del FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
       }
break;
case 76:
//#line 340 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de cadena detectada");
      }
break;
case 77:
//#line 344 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de expresión detectada");
      }
break;
case 78:
//#line 348 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ';' en la impresion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 79:
//#line 353 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ';' en la impresion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 81:
//#line 361 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el argumento en la impresion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");

    }
break;
case 82:
//#line 369 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia RETURN detectada");
      }
break;
case 83:
//#line 373 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ';' en el return( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 84:
//#line 382 "Gramitica.y"
{
        yyval.obj.setValor(val_peek(0).obj.getValor());
    }
break;
case 85:
//#line 386 "Gramitica.y"
{
        yyval = new ParserVal(new EntradaTablaSimbolos("Entero",null,"constante",0));
        yyval.obj.setValor((int)val_peek(2).obj.getValor()+(int)val_peek(0).obj.getValor());
        System.out.println("Se sumaron los valores "+val_peek(2).obj.getValor()+" y "+val_peek(0).obj.getValor());
    }
break;
case 86:
//#line 392 "Gramitica.y"
{
        yyval.obj.setValor((int)val_peek(2).obj.getValor()-(int)val_peek(0).obj.getValor());
        System.out.println("Se restaron los valores "+val_peek(2).obj.getValor()+ " y "+val_peek(0).obj.getValor());
    }
break;
case 87:
//#line 400 "Gramitica.y"
{
        yyval.obj.setValor(val_peek(0).obj.getValor());
    }
break;
case 91:
//#line 410 "Gramitica.y"
{
        yyval.obj.setValor(val_peek(0).obj.getValor());
    }
break;
case 102:
//#line 435 "Gramitica.y"
{
      System.err.println("Error sintactico : Falta el parametro real( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
    }
break;
case 103:
//#line 439 "Gramitica.y"
{
      System.err.println("Error sintactico : Falta la flecha que indica a que parametro real pertenece( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
    }
break;
case 115:
//#line 473 "Gramitica.y"
{
            System.err.println("Error sintactico : Falta el contenido del bloque( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");

    }
break;
//#line 1030 "Parser.java"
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
