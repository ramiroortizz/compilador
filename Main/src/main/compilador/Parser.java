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
	import main.utilidades.EntradaTablaSimbolos;
	import main.utilidades.UtilidadesConstantes;
	import main.utilidades.Operando;
	import main.utilidades.OperandoPuntero;
	import main.utilidades.OperandoTerceto;
	import main.utilidades.OperandoString;
	import main.compilador.ManejadorAmbitos;

//#line 29 "Parser.java"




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
    9,    9,   10,    8,   11,   11,   11,   11,   11,   12,
   12,   13,   13,   14,   14,   14,   14,   14,   15,   15,
   15,   16,   16,    5,    5,    5,    5,    5,   17,   17,
   17,   17,   17,   17,   23,   23,   23,   18,   18,   18,
   27,   27,   25,   25,   25,   25,   28,   28,   19,   30,
   30,   30,   30,   30,   31,   31,   31,   31,   31,   31,
   20,   20,   20,   32,   21,   21,   22,   22,   22,   22,
   22,   22,   34,   34,   34,   33,   33,   33,   33,   33,
   33,   33,   33,   33,   35,   35,   35,   35,   35,   35,
   35,   35,   36,   39,   39,   40,   40,   41,   41,   38,
   38,   38,   38,   38,   38,   42,   37,   29,   29,   44,
   44,   44,   43,   43,   43,   43,   43,   43,   26,   26,
   26,   45,   45,   45,   46,   46,   24,   24,
};
final static short yylen[] = {                            2,
    4,    3,    1,    3,    3,    3,    2,    2,    1,    1,
    2,    2,    3,    3,    2,    2,    1,    1,    3,    3,
    1,    1,    3,    2,    6,    6,    6,    5,    5,    2,
    2,    1,    3,    2,    3,    2,    1,    1,    1,    2,
    1,    1,    2,    1,    1,    1,    1,    1,    3,    3,
    3,    3,    2,    4,    1,    3,    2,    6,    4,    1,
    1,    1,    3,    2,    2,    1,    6,    4,    3,    7,
    5,    6,    6,    1,    6,    6,    6,    6,    6,    3,
    4,    4,    1,    3,    4,    3,    3,    3,    1,    3,
    3,    2,    1,    1,    1,    3,    3,    1,    3,    3,
    3,    3,    1,    1,    1,    1,    2,    1,    1,    1,
    1,    2,    4,    1,    3,    3,    1,    2,    1,    4,
    4,    3,    3,    4,    1,    2,   10,    3,    1,    2,
    3,    3,    1,    1,    1,    1,    1,    1,    2,    3,
    1,    3,    2,    3,    2,    3,    1,    1,
};
final static short yydefred[] = {                         0,
    0,    0,    0,    3,    0,    0,    0,    0,    0,    0,
   17,    0,    0,    9,   10,    0,    0,    0,    0,   18,
    0,    0,   44,   45,   46,   47,   48,   60,   83,    0,
    0,    0,    0,    0,    0,    0,   74,    0,    0,  147,
  148,    0,    0,    0,  103,  104,    0,  109,    0,    0,
    0,   98,  108,  110,  111,  125,    0,  135,  136,  137,
  138,  133,  134,    0,    0,    0,    0,    0,  129,    0,
    0,    2,    0,    5,    8,   12,   11,    0,    0,    0,
   22,    0,    0,    0,    0,   16,   15,    0,    0,   24,
    4,   52,    0,   23,    0,    0,    0,    0,    0,   32,
   37,   38,    0,    0,    0,    0,    0,    0,    0,    0,
   69,  141,    0,    0,    0,  126,    0,    0,    0,  107,
    0,    0,    0,  112,    0,    0,    0,    0,    0,    0,
    0,   64,    0,    0,   84,    0,   86,    0,    1,    0,
    0,    0,   14,   13,   19,    0,   55,   20,    0,   31,
   30,   43,   36,    0,   34,    0,    0,    0,   80,    0,
    0,    0,  145,    0,    0,    0,  139,    0,  101,  102,
    0,    0,  114,  117,    0,  122,    0,  123,    0,   93,
   95,   94,    0,   90,    0,   91,   99,   96,  100,   97,
  132,   63,    0,    0,   68,   61,   62,    0,   81,   82,
   85,    0,    0,    0,    0,   57,   35,   33,   29,    0,
    0,    0,    0,    0,  146,  143,  140,    0,    0,    0,
  113,  124,  121,  120,    0,    0,    0,    0,   28,   56,
    0,    0,    0,    0,    0,    0,  144,  142,  116,  115,
    0,   67,   58,   26,   27,   25,   73,   77,   79,    0,
   78,   76,   75,    0,   70,    0,    0,    0,  127,
};
final static short yydgoto[] = {                          3,
   13,    4,   14,   15,   16,   17,   18,   19,   20,   48,
   22,   90,   99,  100,  101,  102,   23,   24,   25,   26,
   27,  171,  146,   50,   66,  111,  198,   28,   67,   36,
   37,   29,   51,  184,   52,   53,   54,   55,  172,  173,
  174,   56,   68,   69,  166,  112,
};
final static short yysindex[] = {                       -67,
  284, -103,    0,    0,  -26,  -25,  440,  220,   72,   79,
    0,  484,  495,    0,    0,  -41,   10,   66,  -40,    0,
 -233, -103,    0,    0,    0,    0,    0,    0,    0,  503,
  255, -205,  -92, -145, -128,  321,    0,  141,  152,    0,
    0,  410,  425, -188,    0,    0, -134,    0,  194, -188,
  170,    0,    0,    0,    0,    0,  148,    0,    0,    0,
    0,    0,    0,  -38,  234,  321,  111,  440,    0,  386,
  421,    0,  514,    0,    0,    0,    0,   -6,  -92,   64,
    0,  116,  -93, -188,  -84,    0,    0,  440,  473,    0,
    0,    0,  194,    0,  139,  -62, -134,  -57,   97,    0,
    0,    0, -188,  162, -156, -188,  -43,  521,  166,  -35,
    0,    0,  279,  279,  440,    0,  -15,  323,  170,    0,
  -11,  401,  401,    0,  455,  455,  -10,  209,  440,  440,
 -106,    0,  194,  217,    0,  335,    0,  361,    0,  440,
  -92,  188,    0,    0,    0,  -34,    0,    0,  194,    0,
    0,    0,    0,   13,    0,  -92,  168,   30,    0,  -53,
   50,   59,    0,  211,  275,  547,    0,   73,    0,    0,
  -37,  312,    0,    0,  113,    0,   12,    0,  303,    0,
    0,    0,  170,    0,  170,    0,    0,    0,    0,    0,
    0,    0,  194,  194,    0,    0,    0,  321,    0,    0,
    0,  194,   -5,  222, -188,    0,    0,    0,    0, -188,
 -188,  -51, -188, -188,    0,    0,    0,  -28,   98,  440,
    0,    0,    0,    0,  242, -197,  252,  -65,    0,    0,
  345,  353,   -3,  360,  371,  373,    0,    0,    0,    0,
 -103,    0,    0,    0,    0,    0,    0,    0,    0,  382,
    0,    0,    0,  559,    0,  384,  440,  391,    0,
};
final static short yyrindex[] = {                         0,
    0,    0,    0,    0,   85,    0,    0,    0,    0,    0,
    0,    0,  449,    0,    0,    0,    0,    0,    0,    0,
   86,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    1,    0,
    0,    0,    0,    0,    0,    0,    0,    0,   31,   33,
   55,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,  333,    0,    0,    0,
    0,    0,  451,    0,    0,    0,    0,   67,    0,    0,
    0,    3,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,   32,    0,   27,   43,    0,   45,    0,    0,
    0,    0,    0,    0,    0,    0,   85,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,   77,    0,
    0,    0,    0,    0,    0,    0,    0,  351,    0,    0,
    0,    0,  107,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,   54,    0,    0,   75,    0,
    0,    0,    0,   53,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
  445,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,   99,    0,  125,    0,    0,    0,    0,    0,
    0,    0,  133,  155,    0,    0,    0,   76,    0,    0,
    0,   90,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,  457,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
  447,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,  465,
    0,    0,    0,    0,    0,    0,    0,    0,    0,
};
final static short yygindex[] = {                         0,
   11,    0,   36,  339,  322,  482,  437,    0,   23,   -1,
    0,    0,    4,  302,    0,    0,    0,    0,    0,    0,
    0,  782,    0,  481,    0,  -12,    0,    0,  395,    0,
    0,    0,    9,  311,   88,    0,    0,    0,    0, -153,
    0,    0,   16,    0,    0,    0,
};
final static int YYTABLESIZE=922;
static short yytable[];
static { yytable();}
static void yytable(){
yytable = new short[]{                         21,
   21,   47,   32,   45,   43,  122,   44,  123,   46,  205,
   21,   21,   30,   33,   35,   81,   81,   77,   87,   32,
   21,   63,   73,   62,   47,  176,   45,   43,   21,   44,
  238,   46,   89,  141,   21,  228,   88,  249,  156,   32,
   85,  105,  105,  105,  105,  105,   21,  105,   75,   79,
   94,  119,  224,  131,  122,    2,  123,  246,  242,  105,
  105,   21,  105,   21,   21,   75,  240,   42,   40,   41,
   42,   21,  127,  106,  106,  106,  106,  106,   81,  106,
  130,   81,  142,   41,  243,   39,   41,   21,   39,   53,
   49,  106,  106,   40,  106,   89,   40,   89,   89,   89,
   40,   41,   85,  258,  160,  145,   21,   83,   75,   83,
   21,   70,   51,   89,   89,  103,   89,   92,   71,   92,
   92,   92,  144,  105,   75,   21,   84,  105,   21,   22,
  183,  185,  106,   50,   59,   92,   92,  157,   92,   87,
  156,   87,   87,   87,  203,   21,   22,  130,   54,  195,
   11,  132,    5,  222,  113,  106,    6,   87,   87,  114,
   87,   32,   82,   95,   21,   88,    7,   88,   88,   88,
   96,  148,   97,  131,  196,  197,    8,   89,  152,    9,
   10,   11,  113,   88,   88,  226,   88,  114,    1,  113,
  245,  115,   11,  153,  114,  128,   21,   32,  155,   92,
  169,  170,  159,   40,   41,   40,   41,   63,  211,   62,
  233,  125,  188,  190,   76,   86,  126,   39,   40,   41,
  168,   87,   40,   41,  167,   42,   31,  237,  204,  130,
   34,  156,   58,   59,   60,   61,  122,  219,  123,   21,
   39,   40,   41,   31,  179,  191,   11,   88,   42,  192,
  227,  254,   21,   40,   41,  131,  105,  199,   21,   64,
  105,   45,   43,  140,   44,   78,   46,  223,  207,   11,
  105,  105,  105,  105,  105,  105,  122,  128,  123,   63,
  105,   62,   42,  105,  105,  105,   53,   49,  106,   75,
  209,  210,  106,   63,   47,   62,   45,   43,   41,   44,
   39,   46,  106,  106,  106,  106,  106,  106,   40,   51,
   89,  213,  106,   92,   89,  106,  106,  106,   47,   82,
  214,   82,   21,   44,   89,   89,   89,   89,   89,   89,
   50,   59,   92,  216,   89,  215,   92,   89,   89,   89,
   21,   22,  140,  225,  229,   54,   92,   92,   92,   92,
   92,   92,  221,  239,   87,  220,   92,  109,   87,   92,
   92,   92,  130,  178,  241,  122,  130,  123,   87,   87,
   87,   87,   87,   87,  244,  200,  130,  122,   87,  123,
   88,   87,   87,   87,   88,  247,  130,  109,  131,  130,
  130,  130,  131,  248,   88,   88,   88,   88,   88,   88,
  251,  201,  131,  122,   88,  123,   12,   88,   88,   88,
  128,  252,  131,  253,  128,  131,  131,  131,   58,   59,
   60,   61,  255,  257,  128,   47,  135,   45,   43,  165,
   44,  259,   46,  186,  128,  187,  189,  128,  128,  128,
   47,  182,   45,  108,  181,   44,  164,   46,    7,  117,
    6,   45,   43,   80,   44,   66,   46,  208,  128,  180,
   47,  137,   45,   43,   47,   44,   45,   46,  116,   44,
    0,   46,    0,   65,    0,   39,   40,   41,    0,   47,
    0,   45,   43,   42,   44,  119,   46,  218,  119,  129,
   58,   59,   60,   61,   47,  182,    0,  118,  181,   44,
  118,    0,    0,    0,   58,   59,   60,   61,    0,    0,
   39,   40,   41,  180,   98,    0,    0,  110,   42,  109,
    0,    0,    0,    0,  120,    0,    0,    0,  121,    0,
  124,    0,    0,    0,   39,   40,   41,    0,    0,    5,
    0,    0,   42,    6,    0,  121,    0,  110,    0,    0,
    0,    0,    0,    7,    0,    0,    0,    0,    0,    0,
   98,    0,    0,    8,  147,    0,    9,   10,   11,   71,
    0,    0,    0,    0,    0,    0,  107,    0,  154,    0,
    6,    0,    0,  158,    0,  161,  162,   72,   66,    0,
    7,    0,   66,    0,    0,    0,    0,  151,  121,    0,
    8,    0,   66,    9,   10,   11,   65,    0,   72,    0,
   65,    0,   66,    0,    0,   66,   66,   66,    0,   74,
   65,    0,   98,    0,    0,    0,  206,   91,    0,    0,
   65,    0,    0,   65,   65,   65,    0,   98,  139,    0,
  212,   39,   40,   41,  134,  163,    0,  110,    0,   42,
    0,    0,    0,    0,    0,    0,   39,   40,   41,    0,
    0,    0,    0,    0,   42,   39,   40,   41,    0,    0,
    0,  217,    0,   42,    0,    0,   39,   40,   41,  110,
   39,   40,   41,  256,   42,  230,    0,    0,   42,    0,
  231,  232,  234,  235,  236,   39,   40,   41,    0,    0,
    0,    0,   71,   42,    0,    0,   71,    0,    0,    0,
   39,   40,   41,  250,    0,    0,   71,    0,   42,    0,
   72,    0,    0,    0,   72,    0,   71,    0,    5,   71,
   71,   71,    6,    0,   72,    0,    0,    0,    0,    5,
    0,    0,    7,    6,   72,    0,    0,   72,   72,   72,
    5,    0,    8,    7,    6,    9,   10,   11,    5,    0,
    0,    0,    6,    8,    7,    0,    9,   10,   11,    5,
    0,    0,    7,    6,    8,    0,    5,    9,   10,   11,
    6,    0,    8,    7,    0,    9,   10,   11,   49,   65,
    7,    0,    0,    8,    0,    0,    9,   10,   11,    0,
    8,    0,  107,    9,   10,   11,    6,    0,    0,    0,
    0,    0,   93,    0,    5,    0,    7,    0,    6,    0,
    0,    0,    0,  118,    0,    0,    8,    0,    7,    9,
   10,   11,    0,    0,    0,    0,    0,    0,    8,    0,
    0,    9,   10,   11,    0,   65,    0,    0,    0,  133,
    0,  136,  138,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,  149,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,  177,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
  193,  194,    0,    0,    0,    0,    0,    0,    0,    0,
    0,  202,
};
}
static short yycheck[];
static { yycheck(); }
static void yycheck() {
yycheck = new short[] {                          1,
    2,   40,   46,   42,   43,   43,   45,   45,   47,   44,
   12,   13,    2,   40,   40,   17,   18,   59,   59,   46,
   22,   60,   12,   62,   40,   41,   42,   43,   30,   45,
   59,   47,   22,   40,   36,   41,  270,   41,   44,   46,
   18,   41,   42,   43,   44,   45,   44,   47,   13,   40,
  256,   43,   41,   66,   43,  123,   45,  123,  256,   59,
   60,   59,   62,   61,   66,   30,  220,   41,  257,  258,
   44,   73,   57,   41,   42,   43,   44,   45,   80,   47,
   65,   83,   79,   41,  282,   41,   44,   89,   44,   59,
   59,   59,   60,   41,   62,   41,   44,   43,   44,   45,
  257,  258,   80,  257,  261,   83,  108,   44,   73,   44,
   44,   40,   59,   59,   60,  261,   62,   41,   40,   43,
   44,   45,   59,  123,   89,   59,   61,  256,   44,   44,
  122,  123,  261,   59,   59,   59,   60,   41,   62,   41,
   44,   43,   44,   45,  141,   61,   61,   41,   59,  256,
  285,   41,  256,   41,   42,  123,  260,   59,   60,   47,
   62,   46,  256,  256,  166,   41,  270,   43,   44,   45,
  263,  256,  265,   41,  281,  282,  280,  123,   40,  283,
  284,  285,   42,   59,   60,  198,   62,   47,  256,   42,
  256,   40,  285,  256,   47,   41,  198,   46,  256,  123,
  113,  114,   41,  257,  258,  257,  258,   60,  262,   62,
  262,   42,  125,  126,  256,  256,   47,  256,  257,  258,
  256,  123,  257,  258,   59,  264,  270,  256,   41,  123,
  256,   44,  271,  272,  273,  274,   43,  275,   45,  241,
  256,  257,  258,  270,  256,  256,  285,  123,  264,   41,
  256,  241,  254,  257,  258,  123,  256,   41,  256,   40,
  260,   42,   43,  270,   45,  256,   47,  256,  256,  285,
  270,  271,  272,  273,  274,  275,   43,  123,   45,   60,
  280,   62,  256,  283,  284,  285,  256,  256,  256,  254,
  123,  262,  260,   60,   40,   62,   42,   43,  256,   45,
  256,   47,  270,  271,  272,  273,  274,  275,  256,  256,
  256,  262,  280,   59,  260,  283,  284,  285,   40,  256,
  262,  256,  256,   45,  270,  271,  272,  273,  274,  275,
  256,  256,  256,   59,  280,  125,  260,  283,  284,  285,
  256,  256,  270,   41,  123,  256,  270,  271,  272,  273,
  274,  275,   41,  256,  256,   44,  280,   36,  260,  283,
  284,  285,  256,   41,  123,   43,  260,   45,  270,  271,
  272,  273,  274,  275,  123,   41,  270,   43,  280,   45,
  256,  283,  284,  285,  260,   41,  280,   66,  256,  283,
  284,  285,  260,   41,  270,  271,  272,  273,  274,  275,
   41,   41,  270,   43,  280,   45,  123,  283,  284,  285,
  256,   41,  280,   41,  260,  283,  284,  285,  271,  272,
  273,  274,   41,   40,  270,   40,   41,   42,   43,  108,
   45,   41,   47,  123,  280,  125,  126,  283,  284,  285,
   40,   41,   42,  123,   44,   45,  108,   47,    0,   40,
    0,   42,   43,   17,   45,  123,   47,  156,   64,   59,
   40,   41,   42,   43,   40,   45,   42,   47,   59,   45,
   -1,   47,   -1,  123,   -1,  256,  257,  258,   -1,   40,
   -1,   42,   43,  264,   45,   41,   47,  166,   44,  256,
  271,  272,  273,  274,   40,   41,   -1,   41,   44,   45,
   44,   -1,   -1,   -1,  271,  272,  273,  274,   -1,   -1,
  256,  257,  258,   59,   33,   -1,   -1,   36,  264,  198,
   -1,   -1,   -1,   -1,   44,   -1,   -1,   -1,   47,   -1,
   50,   -1,   -1,   -1,  256,  257,  258,   -1,   -1,  256,
   -1,   -1,  264,  260,   -1,   64,   -1,   66,   -1,   -1,
   -1,   -1,   -1,  270,   -1,   -1,   -1,   -1,   -1,   -1,
   79,   -1,   -1,  280,   84,   -1,  283,  284,  285,  123,
   -1,   -1,   -1,   -1,   -1,   -1,  256,   -1,   97,   -1,
  260,   -1,   -1,  103,   -1,  105,  106,  123,  256,   -1,
  270,   -1,  260,   -1,   -1,   -1,   -1,  125,  117,   -1,
  280,   -1,  270,  283,  284,  285,  256,   -1,  125,   -1,
  260,   -1,  280,   -1,   -1,  283,  284,  285,   -1,  125,
  270,   -1,  141,   -1,   -1,   -1,  146,  125,   -1,   -1,
  280,   -1,   -1,  283,  284,  285,   -1,  156,  125,   -1,
  160,  256,  257,  258,  259,  125,   -1,  166,   -1,  264,
   -1,   -1,   -1,   -1,   -1,   -1,  256,  257,  258,   -1,
   -1,   -1,   -1,   -1,  264,  256,  257,  258,   -1,   -1,
   -1,  125,   -1,  264,   -1,   -1,  256,  257,  258,  198,
  256,  257,  258,  125,  264,  205,   -1,   -1,  264,   -1,
  210,  211,  212,  213,  214,  256,  257,  258,   -1,   -1,
   -1,   -1,  256,  264,   -1,   -1,  260,   -1,   -1,   -1,
  256,  257,  258,  233,   -1,   -1,  270,   -1,  264,   -1,
  256,   -1,   -1,   -1,  260,   -1,  280,   -1,  256,  283,
  284,  285,  260,   -1,  270,   -1,   -1,   -1,   -1,  256,
   -1,   -1,  270,  260,  280,   -1,   -1,  283,  284,  285,
  256,   -1,  280,  270,  260,  283,  284,  285,  256,   -1,
   -1,   -1,  260,  280,  270,   -1,  283,  284,  285,  256,
   -1,   -1,  270,  260,  280,   -1,  256,  283,  284,  285,
  260,   -1,  280,  270,   -1,  283,  284,  285,    7,    8,
  270,   -1,   -1,  280,   -1,   -1,  283,  284,  285,   -1,
  280,   -1,  256,  283,  284,  285,  260,   -1,   -1,   -1,
   -1,   -1,   31,   -1,  256,   -1,  270,   -1,  260,   -1,
   -1,   -1,   -1,   42,   -1,   -1,  280,   -1,  270,  283,
  284,  285,   -1,   -1,   -1,   -1,   -1,   -1,  280,   -1,
   -1,  283,  284,  285,   -1,   64,   -1,   -1,   -1,   68,
   -1,   70,   71,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   88,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,  117,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
  129,  130,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,  140,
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
"inicio_funcion : tipo IDENTIFICADOR '(' lista_parametros ')' '{'",
"inicio_funcion : tipo IDENTIFICADOR '(' lista_parametros error '{'",
"inicio_funcion : tipo IDENTIFICADOR '(' lista_parametros ')' error",
"inicio_funcion : tipo '(' lista_parametros ')' '{'",
"inicio_funcion : IDENTIFICADOR '(' lista_parametros ')' '{'",
"fin_funcion : lista_sentencias '}'",
"fin_funcion : lista_sentencias error",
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

//#line 559 ".\Gramitica.y"
	private AnalizadorLexico a_lexico;
	public Parser(AnalizadorLexico a_lexico){
        this.a_lexico = a_lexico;
    }


//#line 645 "Parser.java"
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
//#line 63 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el nombre del programa( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 5:
//#line 64 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta la primer '{' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 6:
//#line 65 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta la ultima '}' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 7:
//#line 66 ".\Gramitica.y"
{ System.err.println("Error sintactico : Faltan las '{' '}' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 12:
//#line 75 ".\Gramitica.y"
{ System.err.println("Error sintactico : Faltan el ; en la sentencia ejecutable( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 14:
//#line 81 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta ';' en la declaracion (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 16:
//#line 83 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta ';' en la declaracion de funcion (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 18:
//#line 91 ".\Gramitica.y"
{
                                                             EntradaTablaSimbolos entrada = (EntradaTablaSimbolos) val_peek(0).obj;
                                                             entrada.setAmbito(ManejadorAmbitos.getInstance().getAmbitoActual());
                                                             OperandoPuntero op_puntero= new OperandoPuntero(entrada);
                                                             Operando[] resultado = {op_puntero};
                                                             yyval.obj = resultado;
                                                            }
break;
case 19:
//#line 98 ".\Gramitica.y"
{
                                                             Operando[] acumulada = (Operando[]) val_peek(2).obj;
                                                             EntradaTablaSimbolos entrada = (EntradaTablaSimbolos) val_peek(0).obj;
                                                             entrada.setAmbito(ManejadorAmbitos.getInstance().getAmbitoActual());
                                                             OperandoPuntero op1 = new OperandoPuntero(entrada);
                                                             Operando[] resultado = new Operando[acumulada.length+1];
                                                             System.arraycopy(acumulada, 0, resultado, 0, acumulada.length);
                                                             resultado[acumulada.length] = op1;
                                                             yyval.obj = resultado;
    }
break;
case 20:
//#line 108 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta la ',' y/o ';' en la declaración de variables (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 21:
//#line 113 ".\Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Declaracion detectada");
    }
break;
case 22:
//#line 117 ".\Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Declaracion Prefija detectada");
        /*no se que se hacen con los prefijados*/
    }
break;
case 25:
//#line 136 ".\Gramitica.y"
{
        EntradaTablaSimbolos identificador = (EntradaTablaSimbolos) val_peek(4).obj;
        identificador.setAmbito(ManejadorAmbitos.getInstance().getAmbitoActual());
        ManejadorAmbitos.getInstance().nuevoAmbito((String) identificador.getLexema());
    }
break;
case 26:
//#line 141 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta ')' en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 27:
//#line 142 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta '{' en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 28:
//#line 143 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 29:
//#line 144 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta el tipo en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 30:
//#line 148 ".\Gramitica.y"
{
        System.out.println("Linea "+ AnalizadorLexico.getcontador_lineas().get() + ": Funcion detectada");
        ManejadorAmbitos.getInstance().cerrarAmbito();
    }
break;
case 31:
//#line 152 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta '}' en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 34:
//#line 162 ".\Gramitica.y"
{
    }
break;
case 35:
//#line 165 ".\Gramitica.y"
{
    }
break;
case 36:
//#line 168 ".\Gramitica.y"
{
    }
break;
case 39:
//#line 175 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre del parámetro (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 40:
//#line 176 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre del parámetro con CR (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 41:
//#line 177 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre del parámetro lambda (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 42:
//#line 180 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta el tipo del parámetro (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 43:
//#line 181 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta el tipo del parámetro lambda (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 49:
//#line 195 ".\Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación detectada: ");
        /*Con esto pongo en identificador la entrada que metio la accion semantica cuando creo el token identificador*/
        EntradaTablaSimbolos identificador = (EntradaTablaSimbolos) val_peek(2).obj;
        /*Y aca la meto en el operador 1 del terceto*/
        Operando op1 = new OperandoPuntero(identificador);

        /*Para la expresion hay que tomar lo que nos de "expresion" que como viene de abajo lo puedo obligar a que traiga un objeto de tipo Operando*/
        Operando op2 = (Operando) val_peek(0).obj;
        /*Por ultimo creo el terceto nuevo*/
        ManejadorTerceto.getInstance().nuevo(":=",op1,op2);
      }
break;
case 50:
//#line 208 ".\Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación prefijada detectada: ");
        
        /*En este no se que hacer, si es prefijado habria que hacer una nueva entrada en la tabla de simbolos? y borrar la que tenga los dos identificadores separados?*/
      }
break;
case 51:
//#line 214 ".\Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación múltiple detectada");
        /*Esto a chequear completamente.*/
        Operando[] arr_identificadores = (Operando[]) val_peek(2).obj;
        Operando[] arr_constantes = (Operando[]) val_peek(0).obj;
        ManejadorTerceto manejador = ManejadorTerceto.getInstance();
        for (int i = 0; i<arr_identificadores.length; i++){
            if (arr_constantes[i] == null){
                manejador.nuevo("=",arr_identificadores[i], null);
            }
            else{
                manejador.nuevo("=",arr_identificadores[i],arr_constantes[i]);
            }
        }
      }
break;
case 52:
//#line 229 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta la expresión en la asignación (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 53:
//#line 230 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta el IDENTIFICADOR en la asignación (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 54:
//#line 231 ".\Gramitica.y"
{ System.err.println("Error sintáctico: No se puede asignar en una declaracion (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 55:
//#line 235 ".\Gramitica.y"
{
                                                                          EntradaTablaSimbolos entrada = (EntradaTablaSimbolos) val_peek(0).obj;
                                                                          OperandoPuntero op_puntero= new OperandoPuntero(entrada);
                                                                          Operando[] resultado = {op_puntero};
                                                                          yyval.obj = resultado;
      }
break;
case 56:
//#line 241 ".\Gramitica.y"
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
//#line 250 ".\Gramitica.y"
{ System.err.println("Error sintactico : Faltan , entre las constantes( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 58:
//#line 255 ".\Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF-ELSE detectada");
        ManejadorTerceto.getInstance().completarSalto(true,val_peek(4).ival,val_peek(2).ival + 1);
        ManejadorTerceto.getInstance().completarSalto(false,val_peek(2).ival,ManejadorTerceto.getInstance().getProx());
      }
break;
case 59:
//#line 261 ".\Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF detectada");
        ManejadorTerceto.getInstance().completarSalto(true,val_peek(2).ival,ManejadorTerceto.getInstance().getProx());
      }
break;
case 61:
//#line 268 ".\Gramitica.y"
{
        yyval.ival = ManejadorTerceto.getInstance().nuevo("BI",null,null);
        }
break;
case 63:
//#line 275 ".\Gramitica.y"
{
                                                                    /*Si se llamo esta regla es porque hay un if*/
                                                                    Operando op1 = (Operando) val_peek(1).obj;
                                                                    yyval.ival = ManejadorTerceto.getInstance().nuevo("BF", op1, null);
                                                                    }
break;
case 64:
//#line 280 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el '(' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 65:
//#line 281 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el ')' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 66:
//#line 282 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta los parentesis en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 67:
//#line 285 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el ENDIF en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 68:
//#line 286 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el ENDIF en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 69:
//#line 290 ".\Gramitica.y"
{
                                                                    Operando op1 = (Operando) val_peek(1).obj;
                                                                    ManejadorTerceto.getInstance().nuevo("BI", op1, null);
                                                                    ManejadorTerceto.getInstance().completarSalto(true, val_peek(1).ival, ManejadorTerceto.getInstance().getProx());
                                                                    }
break;
case 70:
//#line 297 ".\Gramitica.y"
{ EntradaTablaSimbolos entrada1 = (EntradaTablaSimbolos) val_peek(3).obj;
                                                                      EntradaTablaSimbolos entrada2 = (EntradaTablaSimbolos) val_peek(1).obj;
                                                                      OperandoPuntero op1 = new OperandoPuntero(entrada1);
                                                                      OperandoPuntero op2 = new OperandoPuntero(entrada2);
                                                                      yyval.obj = new OperandoTerceto(ManejadorTerceto.getInstance().nuevo("<=",op1,op2)); /*A este valor es donde se tiene que volver cada vez que termine el ciclo*/

                                                                      Operando ope1 = (Operando) yyval.obj;
                                                                      yyval.ival = ManejadorTerceto.getInstance().nuevo("BF", ope1, null);
                                                                      }
break;
case 71:
//#line 306 ".\Gramitica.y"
{ System.err.println("Error sintactico : Faltan los ( ) en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 72:
//#line 307 ".\Gramitica.y"
{ System.err.println("Error sintactico : Faltan  ) en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;  }
break;
case 73:
//#line 308 ".\Gramitica.y"
{ System.err.println("Error sintactico : Faltan  ( en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 75:
//#line 313 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el IDENTIFICADOR en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;  }
break;
case 76:
//#line 314 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el FROM en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 77:
//#line 315 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta la primer constante en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;  }
break;
case 78:
//#line 316 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el TO en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;  }
break;
case 79:
//#line 317 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta la segunda constante en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 80:
//#line 318 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta algun elemento del FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 81:
//#line 323 ".\Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de cadena detectada");
        OperandoString cadena = new OperandoString(val_peek(1).sval);
        ManejadorTerceto.getInstance().nuevo("print",cadena,null);
      }
break;
case 82:
//#line 329 ".\Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de expresión detectada");
        Operando op1 = (Operando) val_peek(1).obj;
        ManejadorTerceto.getInstance().nuevo("print",op1,null);
      }
break;
case 84:
//#line 337 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el argumento en la impresion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 85:
//#line 342 ".\Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia RETURN detectada");
        Operando op1 = (Operando) val_peek(1).obj;
        ManejadorTerceto.getInstance().nuevo("print",op1,null);
      }
break;
case 86:
//#line 347 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el argumento en el retorno( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 87:
//#line 353 ".\Gramitica.y"
{System.out.println( "+" + val_peek(2) + val_peek(0).obj.toString());
                                                            Operando op1 = (Operando) val_peek(2).obj;
                                                            Operando op2 = (Operando) val_peek(0).obj;
                                                            Operando resultado= new OperandoTerceto(ManejadorTerceto.getInstance().nuevo("+",op1,op2));
                                                            /*Esto devuelve el objeto resultado para arriba que tiene el id del terceto que se creo en la suma*/
                                                            yyval = new ParserVal(resultado);
    }
break;
case 88:
//#line 360 ".\Gramitica.y"
{
                                                            Operando op1 = (Operando) val_peek(2).obj;
                                                            Operando op2 = (Operando) val_peek(0).obj;
                                                            Operando resultado= new OperandoTerceto(ManejadorTerceto.getInstance().nuevo("-",op1,op2));
                                                            /*Lo mismo que el anterior*/
                                                            yyval = new ParserVal(resultado);
    }
break;
case 89:
//#line 367 ".\Gramitica.y"
{ yyval = val_peek(0);}
break;
case 90:
//#line 368 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion de la derecha en el + ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 91:
//#line 369 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion de la derecha en el - ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 92:
//#line 370 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta la expresión a la izquierda del '+' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 96:
//#line 379 ".\Gramitica.y"
{ 
                                                            Operando op1 = (Operando) val_peek(2).obj;
                                                            Operando op2 = (Operando) val_peek(0).obj;
                                                            Operando resultado= new OperandoTerceto(ManejadorTerceto.getInstance().nuevo("*",op1,op2));
                                                            /*Lo mismo que los anteriores*/
                                                            yyval = new ParserVal(resultado);
    }
break;
case 97:
//#line 386 ".\Gramitica.y"
{ 
                                                            Operando op1 = (Operando) val_peek(2).obj;
                                                            Operando op2 = (Operando) val_peek(0).obj;
                                                            Operando resultado= new OperandoTerceto(ManejadorTerceto.getInstance().nuevo("/",op1,op2));
                                                            /*Lo mismo que los anteriores*/
                                                            yyval = new ParserVal(resultado);
    }
break;
case 98:
//#line 393 ".\Gramitica.y"
{ yyval = val_peek(0);}
break;
case 99:
//#line 394 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el termino en el * ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 100:
//#line 395 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el termino en el / ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 101:
//#line 396 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta el término a la izquierda del '*' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 102:
//#line 397 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta el término a la izquierda del '/' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 103:
//#line 398 ".\Gramitica.y"
{ System.err.println("Error sintactico : Faltan los terminos en el * ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 104:
//#line 399 ".\Gramitica.y"
{ System.err.println("Error sintactico : Faltan los terminos en el / ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 105:
//#line 403 ".\Gramitica.y"
{
                                                            /*Aca agarras lo que te da la accion semantica en el yylval al detectar un identificador (osea una entrada a la tabla de simbolos) y la pones en */
                                                            /*un nuevo objeto para construir con ese un operador para pasarlo arriba con $$*/
                                                            EntradaTablaSimbolos entrada = (EntradaTablaSimbolos) val_peek(0).obj;
                                                            OperandoPuntero resultado = new OperandoPuntero(entrada);
                                                            yyval = new ParserVal(resultado);
    }
break;
case 106:
//#line 410 ".\Gramitica.y"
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
                    }
                    else{
                        Operando resultado = new OperandoPuntero(entradaPos);
                        yyval = new ParserVal(resultado);
                    }
     }
break;
case 107:
//#line 429 ".\Gramitica.y"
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
                          } else {
                              String lexemaNeg = "-" + lexemaPos;

                              /* Evitamos duplicados en la tabla*/
                              if (!ts.contiene(lexemaNeg)) {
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
case 112:
//#line 465 ".\Gramitica.y"
{ System.err.println("Error sintactico : Faltan operador entre las constantes ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 118:
//#line 481 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el parametro formal( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 119:
//#line 482 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta la flecha que indica a que parametro real pertenece( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 120:
//#line 485 ".\Gramitica.y"
{ System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia TRUNC detectada correctamente"); }
break;
case 121:
//#line 486 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el ')' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 122:
//#line 487 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion dentro de trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 123:
//#line 488 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el '(' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 124:
//#line 489 ".\Gramitica.y"
{ System.err.println("Error sintactico : Expresion invalida dentro de trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 126:
//#line 494 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta '(' y ')' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 127:
//#line 499 ".\Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Expresion Lambda detectada");
    }
break;
case 128:
//#line 508 ".\Gramitica.y"
{
              Operando op1 = (Operando) val_peek(2).obj;
              Operando op2 = (Operando) val_peek(0).obj;
              yyval.obj = new OperandoTerceto(ManejadorTerceto.getInstance().nuevo(val_peek(1).sval, op1, op2));

     }
break;
case 130:
//#line 517 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta una expresion en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 131:
//#line 518 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el comparador en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 132:
//#line 519 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el comparador en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 144:
//#line 542 ".\Gramitica.y"
{ System.err.println("Error sintáctico: falta ';' en la sentencia ejecutable (línea "
                             + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 145:
//#line 546 ".\Gramitica.y"
{ System.err.println("Error sintactico : Falta el contenido del bloque( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                yynerrs++;}
break;
case 146:
//#line 548 ".\Gramitica.y"
{ System.err.println("Error sintactico : Hay una declaracion en el contenido del bloque( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                                                             yynerrs++;}
break;
//#line 1376 "Parser.java"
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
  if (yynerrs == 0){
    return 0;}//yyaccept!!}
  return 1;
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
