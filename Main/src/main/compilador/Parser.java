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
   18,   18,   18,   23,   23,   19,   19,   19,   19,   20,
   20,   27,   27,   28,   28,   28,   28,   28,   28,   21,
   21,   21,   21,   21,   29,   22,   22,   12,   12,   12,
   30,   30,   30,   31,   31,   31,   31,   31,   31,   31,
   32,   34,   34,   35,   35,   36,   36,   33,   25,   37,
   37,   37,   37,   37,   37,   26,   26,   26,   38,   24,
   24,
};
final static short yylen[] = {                            2,
    4,    3,    1,    3,    3,    3,    2,    2,    1,    1,
    1,    3,    1,    3,    1,    1,    3,    1,    2,    1,
    1,    3,    3,    9,    9,    9,    9,    9,    1,    8,
    1,    3,    2,    3,    2,    1,    1,    1,    2,    1,
    1,    2,    1,    1,    1,    1,    1,    4,    4,    4,
    4,    4,    4,    1,    3,    9,    7,    9,    7,    4,
    4,    7,    1,    6,    6,    6,    6,    6,    3,    5,
    5,    5,    5,    1,    4,    5,    5,    1,    3,    3,
    1,    3,    3,    1,    1,    2,    1,    1,    4,    1,
    4,    1,    3,    3,    1,    2,    1,   10,    3,    1,
    1,    1,    1,    1,    1,    1,    3,    1,    2,    1,
    1,
};
final static short yydefred[] = {                         0,
    0,    0,    0,    3,    0,    0,    0,    0,    0,   15,
    0,    0,    9,   10,   11,    0,    0,   13,   16,   18,
    0,   29,   43,   44,   45,   46,   47,   74,    0,    0,
    0,    0,    0,   63,    0,    0,    0,    2,    0,    5,
    8,    0,    0,    0,   21,    0,    0,    0,   19,    0,
    4,    0,  110,  111,    0,    0,    0,   88,    0,   85,
    0,   81,   87,   90,   23,    0,    0,    0,    0,  106,
    0,  108,    0,    0,    0,    0,    0,    0,    1,    0,
    0,    0,    0,    0,    0,    0,   31,   36,   37,   14,
   12,   17,    0,   54,    0,    0,    0,   86,    0,   49,
    0,    0,   48,    0,    0,   69,    0,    0,    0,  109,
    0,   61,   60,  102,  103,  104,  105,  100,  101,    0,
    0,    0,   75,    0,    0,    0,    0,   42,   35,    0,
   33,    0,    0,   53,   52,    0,   51,   50,    0,    0,
   92,   95,    0,    0,    0,    0,   82,   83,    0,    0,
    0,    0,  107,    0,    0,   72,   70,   73,   71,   77,
   76,    0,    0,   34,   32,    0,   55,    0,    0,   91,
   89,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,   94,   93,    0,   66,   68,    0,   67,
   65,   64,    0,   59,   57,    0,    0,    0,    0,    0,
   62,    0,    0,    0,    0,    0,   30,    0,   58,   56,
   26,   27,   28,   25,   24,    0,    0,   98,
};
final static short yydgoto[] = {                          3,
   12,    4,   13,   14,   15,   16,   17,   18,   19,   20,
   21,  139,   86,   22,   87,   88,   89,   23,   24,   25,
   26,   27,   93,   60,   74,   71,   33,   34,   28,   61,
   62,   63,   64,  140,  141,  142,  120,   72,
};
final static short yysindex[] = {                       -77,
  -82, -133,    0,    0,   -3,    7,   16,   69,   82,    0,
   83,   91,    0,    0,    0,    5,    4,    0,    0,    0,
 -145,    0,    0,    0,    0,    0,    0,    0,   97,   -7,
 -121, -148,   53,    0,   -7,   22,   -7,    0,  104,    0,
    0,  -24, -124,   38,    0,   12, -111,  -52,    0,   -7,
    0,   72,    0,    0,  116,  -52, -110,    0,   21,    0,
   95,    0,    0,    0,    0,  130, -169,  -52,  123,    0,
  -44,    0,   -1,  142,  151,  137,  114,  125,    0,   -7,
 -124,  159,  -46, -110,  -37,   85,    0,    0,    0,    0,
    0,    0,   40,    0,   36,   -7,   -7,    0,  -35,    0,
   -7,   -7,    0,   -7,   -7,    0, -114,  -39,   -8,    0,
  149,    0,    0,    0,    0,    0,    0,    0,    0,   -7,
   53,  -42,    0,  -32,   31,  166,   27,    0,    0,   45,
    0, -124,  103,    0,    0,  -52,    0,    0,   -6,  128,
    0,    0,  150,  215,   95,   95,    0,    0,  -52, -104,
  -52,  -52,    0,  166,  -64,    0,    0,    0,    0,    0,
    0,  145,  -74,    0,    0, -133,    0,   47,   -7,    0,
    0,  183,  266,  -30,  267,  269,  273,   53,   35, -133,
 -133, -133,  180,    0,    0, -133,    0,    0,  274,    0,
    0,    0,   44,    0,    0,  186,  197,   65,  257,  216,
    0,   37,  264,  268,  270,   46,    0,  288,    0,    0,
    0,    0,    0,    0,    0,   -7,  294,    0,
};
final static short yyrindex[] = {                         0,
    0,    0,    0,    0,   41,    0,    0,    0,    0,    0,
    0,  340,    0,    0,    0,    0,    0,    0,    0,    0,
   42,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,  342,    0,
    0,   39,    0,    0,    0,   -4,    0,    0,    0,    0,
    0,  -41,    0,    0,    0,    0,    0,    0,   43,    0,
  -36,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,   28,   29,    0,   33,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,   32,    0,    0,    0,   34,
    0,    0,    0,    0,    0,    0,    0,    0,  143,    0,
    0,    0,    0,    0,  -31,   -9,    0,    0,    0,    0,
    0,    0,    0,  303,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,  153,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,
};
final static short yygindex[] = {                         0,
  138,    0,  134,    0,    0,   81,  330,    0,   89,    0,
   84,   80,  271,    0,  222,    0,    0,    0,    0,    0,
    0,    0,    0,  343,    0,  -67,    0,    0,    0,  157,
  171,    0,    0,    0, -109,    0,    0,    0,
};
final static int YYTABLESIZE=517;
static short yytable[];
static { yytable();}
static void yytable(){
yytable = new short[]{                         84,
   84,   84,   84,   84,   78,   84,   78,   78,   78,   79,
  188,   79,   79,   79,  113,   81,  157,   84,   84,   84,
   84,   31,   78,   78,   78,   78,  159,   79,   79,   79,
   79,   80,   57,   80,   80,   80,  101,   56,  102,   20,
   11,  101,   31,  102,   43,    2,   32,   47,  182,   80,
   80,   80,   80,  155,   20,   35,   20,   31,  119,  185,
  118,   57,   76,  101,   48,  102,   56,  163,   41,   40,
  132,   41,   40,   38,   39,   22,   38,   39,  101,  103,
  102,   47,   20,  136,   20,   21,   22,   53,   54,  161,
   22,  107,   22,  195,  138,  210,   91,   20,  135,   45,
   45,   20,   21,   22,  215,   49,  217,   67,   36,   59,
  193,   96,   68,   58,   73,   77,   78,   31,   58,   58,
   58,   37,    5,   85,   50,  133,    6,   45,  132,   95,
   45,   82,   49,   58,   65,   92,  104,   99,   83,   29,
   84,  105,   53,   54,   46,   41,    7,  149,   39,    8,
    9,   10,   53,   54,  124,   97,  101,  174,  102,  126,
   10,   85,   41,   58,  130,  125,   70,  101,  170,  102,
  106,  169,   41,    5,   10,   69,  143,    6,    1,   58,
   58,  181,  121,   97,   58,   58,   97,   58,   58,  206,
  171,  122,  101,   96,  102,  123,   96,    7,  128,  154,
    8,    9,   10,   58,   53,   54,  111,   38,  101,  129,
  102,  112,   85,  156,   84,   40,  178,  179,  131,   78,
  144,   51,  151,  158,   79,  166,   53,   54,   79,   84,
   84,   84,   84,   84,   78,   78,   78,   78,   78,   79,
   79,   79,   79,   79,   41,   80,   80,  110,   52,   53,
   54,   20,   58,  152,   70,  172,   55,  145,  146,   46,
   42,   80,   80,   80,   80,   80,   30,  180,  168,  114,
  115,  116,  117,  153,  147,  148,  100,   52,   53,   54,
   75,   80,  162,   41,   40,   55,  160,   22,   38,   39,
  194,  137,  209,   46,   20,  134,   20,   21,   22,   58,
  164,  214,  184,  183,  199,  186,  187,  190,    5,  191,
  203,   70,    6,  192,  201,  207,   41,  196,  197,  198,
    5,  204,  211,  200,    6,  202,  212,  216,  213,   41,
   41,   41,    7,   41,  218,    8,    9,   10,    5,    7,
  208,    6,    6,   99,    7,   44,    5,    8,    9,   10,
    6,  127,    5,  165,    0,    0,    6,    0,    0,    5,
    0,    0,    7,    6,    0,    8,    9,   10,    0,    0,
    7,    0,    0,    8,    9,   10,    7,    0,    5,    8,
    9,   10,    6,    7,    0,    0,    8,    9,   10,    0,
   94,    0,    0,    0,    0,    0,    0,    0,   98,    0,
    0,    0,    7,    0,    5,    8,    9,   10,    6,  108,
  109,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    7,    0,
    0,    8,    9,   10,    0,    5,    0,    0,    0,    6,
    0,    5,    0,    0,    0,    6,    0,    0,    0,  150,
    0,    0,    5,    0,    0,    0,    6,    0,    0,    7,
    0,    0,    8,    9,   10,    7,    0,    0,    8,    9,
   10,    5,    0,    0,    0,    6,    7,    0,  167,    8,
    9,   10,    0,    0,    0,    0,    0,    0,    0,    0,
    0,  173,  175,  176,  177,    7,    0,    0,    8,    9,
   10,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,  189,
};
}
static short yycheck[];
static { yycheck(); }
static void yycheck() {
yycheck = new short[] {                         41,
   42,   43,   44,   45,   41,   47,   43,   44,   45,   41,
   41,   43,   44,   45,   59,   40,   59,   59,   60,   61,
   62,   46,   59,   60,   61,   62,   59,   59,   60,   61,
   62,   41,   40,   43,   44,   45,   43,   45,   45,   44,
  123,   43,   46,   45,   40,  123,   40,   44,  123,   59,
   60,   61,   62,  121,   59,   40,   61,   46,   60,  169,
   62,   40,   41,   43,   61,   45,   45,   41,   41,   41,
   44,   44,   44,   41,   41,   44,   44,   44,   43,   59,
   45,   44,   44,   44,   44,   44,   44,  257,  258,   59,
   59,  261,   61,   59,   59,   59,   59,   59,   59,   16,
   17,   61,   61,   61,   59,   17,  216,  256,   40,   30,
  178,   40,  261,   30,   35,   36,   37,   46,   35,   36,
   37,   40,  256,   43,  270,   41,  260,   44,   44,   50,
   47,  256,   44,   50,  256,   47,   42,   57,  263,    2,
  265,   47,  257,  258,  256,   12,  280,  262,   11,  283,
  284,  285,  257,  258,   41,   40,   43,  262,   45,   80,
  285,   81,   29,   80,   84,   41,   33,   43,   41,   45,
   41,   44,   39,  256,  285,  123,   97,  260,  256,   96,
   97,  256,   41,   41,  101,  102,   44,  104,  105,  125,
   41,   41,   43,   41,   45,   59,   44,  280,   40,  120,
  283,  284,  285,  120,  257,  258,   69,  125,   43,  256,
   45,  256,  132,  256,  256,  125,  281,  282,  256,  256,
  256,  125,  262,  256,  256,  123,  257,  258,  125,  271,
  272,  273,  274,  275,  271,  272,  273,  274,  275,  271,
  272,  273,  274,  275,  111,  270,  256,  125,  256,  257,
  258,  256,  169,  262,  121,   41,  264,  101,  102,  256,
  256,  271,  272,  273,  274,  275,  270,  123,  275,  271,
  272,  273,  274,  125,  104,  105,  256,  256,  257,  258,
  259,  270,  256,  256,  256,  264,  256,  256,  256,  256,
  256,  256,  256,  256,  256,  256,  256,  256,  256,  216,
  256,  256,  256,  166,  125,  123,   41,   41,  256,   41,
  125,  178,  260,   41,   41,   59,  183,  180,  181,  182,
  256,  125,   59,  186,  260,  282,   59,   40,   59,  196,
  197,  198,  280,  200,   41,  283,  284,  285,  256,    0,
  125,    0,  260,   41,  280,   16,  256,  283,  284,  285,
  260,   81,  256,  132,   -1,   -1,  260,   -1,   -1,  256,
   -1,   -1,  280,  260,   -1,  283,  284,  285,   -1,   -1,
  280,   -1,   -1,  283,  284,  285,  280,   -1,  256,  283,
  284,  285,  260,  280,   -1,   -1,  283,  284,  285,   -1,
   48,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   56,   -1,
   -1,   -1,  280,   -1,  256,  283,  284,  285,  260,   67,
   68,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,  280,   -1,
   -1,  283,  284,  285,   -1,  256,   -1,   -1,   -1,  260,
   -1,  256,   -1,   -1,   -1,  260,   -1,   -1,   -1,  107,
   -1,   -1,  256,   -1,   -1,   -1,  260,   -1,   -1,  280,
   -1,   -1,  283,  284,  285,  280,   -1,   -1,  283,  284,
  285,  256,   -1,   -1,   -1,  260,  280,   -1,  136,  283,
  284,  285,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,  149,  150,  151,  152,  280,   -1,   -1,  283,  284,
  285,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,  174,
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
"seleccion : IF '(' condicion ')' bloque ELSE bloque ENDIF ';'",
"seleccion : IF '(' condicion ')' bloque ENDIF ';'",
"seleccion : IF '(' condicion ')' bloque ELSE bloque ENDIF error",
"seleccion : IF '(' condicion ')' bloque ENDIF error",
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

//#line 464 "Gramitica.y"

//#line 492 "Parser.java"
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
case 60:
//#line 277 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia FOR detectada");
      }
break;
case 61:
//#line 281 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ';' en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
      }
break;
case 64:
//#line 291 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el IDENTIFICADOR en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
     }
break;
case 65:
//#line 295 "Gramitica.y"
{
         System.err.println("Error sintactico : Falta el FROM en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
      }
break;
case 66:
//#line 299 "Gramitica.y"
{
          System.err.println("Error sintactico : Falta la primer constante en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
       }
break;
case 67:
//#line 303 "Gramitica.y"
{
          System.err.println("Error sintactico : Falta el TO en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
       }
break;
case 68:
//#line 307 "Gramitica.y"
{
            System.err.println("Error sintactico : Falta la segunda constante en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
         }
break;
case 69:
//#line 311 "Gramitica.y"
{
            System.err.println("Error sintactico : Falta algun elemento del FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
       }
break;
case 70:
//#line 319 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de cadena detectada");
      }
break;
case 71:
//#line 323 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de expresión detectada");
      }
break;
case 72:
//#line 327 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ';' en la impresion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 73:
//#line 332 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ';' en la impresion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 75:
//#line 340 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el argumento en la impresion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");

    }
break;
case 76:
//#line 348 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia RETURN detectada");
      }
break;
case 77:
//#line 352 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ';' en el return( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 78:
//#line 361 "Gramitica.y"
{
        yyval.obj.setValor(val_peek(0).obj.getValor());
    }
break;
case 79:
//#line 365 "Gramitica.y"
{
        yyval = new ParserVal(new EntradaTablaSimbolos("Entero",null,"constante",0));
        yyval.obj.setValor((int)val_peek(2).obj.getValor()+(int)val_peek(0).obj.getValor());
        System.out.println("Se sumaron los valores "+val_peek(2).obj.getValor()+" y "+val_peek(0).obj.getValor());
    }
break;
case 80:
//#line 371 "Gramitica.y"
{
        yyval.obj.setValor((int)val_peek(2).obj.getValor()-(int)val_peek(0).obj.getValor());
        System.out.println("Se restaron los valores "+val_peek(2).obj.getValor()+ " y "+val_peek(0).obj.getValor());
    }
break;
case 81:
//#line 379 "Gramitica.y"
{
        yyval.obj.setValor(val_peek(0).obj.getValor());
    }
break;
case 85:
//#line 389 "Gramitica.y"
{
        yyval.obj.setValor(val_peek(0).obj.getValor());
    }
break;
case 96:
//#line 414 "Gramitica.y"
{
      System.err.println("Error sintactico : Falta el parametro real( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
    }
break;
case 97:
//#line 418 "Gramitica.y"
{
      System.err.println("Error sintactico : Falta la flecha que indica a que parametro real pertenece( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
    }
break;
case 109:
//#line 452 "Gramitica.y"
{
            System.err.println("Error sintactico : Falta el contenido del bloque( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");

    }
break;
//#line 978 "Parser.java"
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
