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
	import main.utilidades.UtilidadesConstantes;
	import main.utilidades.Operando;
	import main.utilidades.OperandoPuntero;
	import main.utilidades.OperandoTerceto;
	import main.utilidades.OperandoString;

//#line 28 "Parser.java"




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
   16,   16,   16,   22,   22,   22,   17,   17,   17,   26,
   26,   24,   24,   24,   24,   27,   27,   18,   29,   29,
   29,   29,   29,   30,   30,   30,   30,   30,   30,   19,
   19,   19,   31,   20,   20,   21,   21,   21,   21,   21,
   21,   33,   33,   33,   32,   32,   32,   32,   32,   32,
   32,   32,   32,   34,   34,   34,   34,   34,   34,   34,
   34,   35,   38,   38,   39,   39,   40,   40,   37,   37,
   37,   37,   37,   37,   41,   36,   28,   28,   43,   43,
   43,   42,   42,   42,   42,   42,   42,   25,   25,   25,
   44,   23,   23,
};
final static short yylen[] = {                            2,
    4,    3,    1,    3,    3,    3,    2,    2,    1,    1,
    2,    2,    3,    3,    2,    2,    1,    1,    3,    3,
    1,    1,    3,    8,    8,    8,    8,    1,    7,    7,
    1,    3,    2,    3,    2,    1,    1,    1,    2,    1,
    1,    2,    1,    1,    1,    1,    1,    3,    3,    3,
    3,    2,    4,    1,    3,    2,    6,    4,    1,    1,
    1,    3,    2,    2,    1,    6,    4,    3,    7,    5,
    6,    6,    1,    6,    6,    6,    6,    6,    3,    4,
    4,    1,    3,    4,    3,    3,    3,    1,    3,    3,
    2,    1,    1,    1,    3,    3,    1,    3,    3,    3,
    3,    1,    1,    1,    1,    2,    1,    1,    1,    1,
    2,    4,    1,    3,    3,    1,    2,    1,    4,    4,
    3,    3,    4,    1,    2,   10,    3,    1,    2,    3,
    3,    1,    1,    1,    1,    1,    1,    1,    3,    1,
    2,    1,    1,
};
final static short yydefred[] = {                         0,
    0,    0,    0,    3,    0,    0,    0,    0,    0,    0,
   17,    0,    0,    9,   10,    0,    0,    0,    0,   18,
    0,   28,   43,   44,   45,   46,   47,   59,   82,    0,
    0,    0,    0,    0,    0,    0,   73,    0,    0,  142,
  143,    0,    0,    0,  102,  103,    0,  108,    0,    0,
    0,   97,  107,  109,  110,  124,    0,  134,  135,  136,
  137,  132,  133,    0,    0,    0,    0,    0,  128,    0,
    0,    2,    0,    5,    8,   12,   11,    0,    0,    0,
   22,    0,    0,    0,    0,   16,   15,    0,    4,   51,
    0,   23,    0,    0,    0,    0,    0,   31,   36,   37,
    0,    0,    0,    0,    0,  138,   68,  140,    0,    0,
    0,  125,    0,    0,    0,  106,    0,    0,    0,  111,
    0,    0,    0,    0,    0,    0,    0,   63,    0,    0,
   83,    0,   85,    0,    1,    0,    0,    0,   14,   13,
   19,    0,   54,   20,    0,   42,   35,    0,   33,    0,
    0,    0,   79,    0,    0,    0,  141,    0,  100,  101,
    0,    0,  113,  116,    0,  121,    0,  122,    0,   92,
   94,   93,    0,   89,    0,   90,   98,   95,   99,   96,
  131,   62,    0,    0,   67,   60,   61,    0,   80,   81,
   84,    0,    0,    0,    0,   56,   34,   32,    0,    0,
    0,    0,    0,    0,  139,    0,    0,  112,  123,  120,
  119,    0,    0,    0,    0,    0,   55,    0,    0,    0,
    0,    0,    0,    0,  115,  114,    0,   66,   57,    0,
    0,    0,    0,   30,   72,   76,   78,    0,   77,   75,
   74,    0,    0,    0,    0,   29,   69,    0,   25,   26,
   27,   24,    0,    0,  126,
};
final static short yydgoto[] = {                          3,
   13,    4,   14,   15,   16,   17,   18,   19,   20,   21,
   97,   22,   98,   99,  100,   23,   24,   25,   26,   27,
  161,  142,   50,   66,  107,  188,   28,   67,   36,   37,
   29,   51,  174,   52,   53,   54,   55,  162,  163,  164,
   56,   68,   69,  108,
};
final static short yysindex[] = {                      -101,
  297,  250,    0,    0,   -9,  -26,  442,  243,   -1,   10,
    0,  491,  508,    0,    0,  -46,  -25,   -3,  -42,    0,
 -208,    0,    0,    0,    0,    0,    0,    0,    0,  517,
  286, -177,  -78, -160, -113,  308,    0,  117,   53,    0,
    0,  424,  446, -121,    0,    0, -164,    0,  156, -121,
  135,    0,    0,    0,    0,    0,   47,    0,    0,    0,
    0,    0,    0,  -22,  126,  308,   89,  442,    0,  399,
  433,    0,  529,    0,    0,    0,    0,    2,  -78,   66,
    0,  105,  -98, -121,  -88,    0,    0,  442,    0,    0,
  156,    0,  133,  -72, -164,  -61,  121,    0,    0,    0,
 -121,  170,  -52, -121,  547,    0,    0,    0,  298,  298,
  442,    0,  -38,  138,  135,    0,  -39,  409,  409,    0,
  464,  464,  -31,  180,  442,  442, -129,    0,  156,  196,
    0,  289,    0,  376,    0,  442,  -78,  148,    0,    0,
    0,   16,    0,    0,  156,    0,    0,  -17,    0,  -78,
  125,  -18,    0,  -54,    4,   20,    0,  559,    0,    0,
  -37,  237,    0,    0,   93,    0,    8,    0,  221,    0,
    0,    0,  135,    0,  135,    0,    0,    0,    0,    0,
    0,    0,  156,  156,    0,    0,    0,  308,    0,    0,
    0,  156,   11,  154, -121,    0,    0,    0,  250, -121,
 -121,  -35, -121, -121,    0,   50,  442,    0,    0,    0,
    0,  187, -125,  201,  -90,  250,    0,  568,  305,  306,
  -29,  307,  317,  319,    0,    0,  250,    0,    0,  250,
  250,  250,  589,    0,    0,    0,    0,  325,    0,    0,
    0,  598,  605,  624,  482,    0,    0,  330,    0,    0,
    0,    0,  442,  337,    0,
};
final static short yyrindex[] = {                         0,
    0,    0,    0,    0,   56,    0,    0,    0,    0,    0,
    0,    0,  383,    0,    0,    0,    0,    0,    0,    0,
   88,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,  -15,    0,
    0,    0,    0,    0,    0,    0,    0,    0,  -40,   24,
   79,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,  329,    0,    0,    0,
    0,    0,  388,    0,    0,    0,    0,   69,    0,    0,
    0,   36,    0,    0,    0,    0,    0,    0,    0,    0,
  -16,    0,   15,   33,    0,   44,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,  101,    0,    0,    0,    0,    0,
    0,    0,    0,  449,    0,    0,    0,    0,   31,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,   19,    0,    0,   23,    0,    0,   46,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
  336,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,  131,    0,  153,    0,    0,    0,    0,    0,
    0,    0,   57,  109,    0,    0,    0,   37,    0,    0,
    0,   67,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,  366,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,  456,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,  475,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,
};
final static short yygindex[] = {                         0,
  231,    0,  382,    0,    0,  800,  373,    0,   87,   -7,
   -4,    0,  258,    0,    0,    0,    0,    0,    0,    0,
  495,    0,  448,    0,  -32,    0,    0,  332,    0,    0,
    0,  -27,  313,  246,    0,    0,    0,    0, -137,    0,
    0,  -11,    0,    0,
};
final static int YYTABLESIZE=950;
static short yytable[];
static { yytable();}
static void yytable(){
yytable = new short[]{                         48,
   48,   47,  166,   45,   43,  118,   44,  119,   46,   81,
   81,  237,   77,   35,   79,  115,   87,   47,   52,   45,
   43,    2,   44,   48,   46,  104,  104,  104,  104,  104,
   33,  104,  232,  127,   48,   48,   32,   63,   70,   62,
   83,  137,   48,  104,  104,  123,  104,   32,  211,   71,
  118,  215,  119,  126,  150,   41,   48,   84,   41,  195,
   48,   88,   48,   48,  105,  105,  105,  105,  105,  226,
  105,  129,   81,   40,  138,   81,   40,   50,   92,   21,
   48,   49,  105,  105,   38,  105,   39,   38,  109,   39,
  173,  175,  111,  110,   21,   58,   21,  130,   32,   21,
  101,   48,   48,   48,   85,   48,   63,  104,   62,   83,
   48,   48,   21,   48,   48,  254,   21,   48,   48,   88,
   11,   88,   88,   88,  140,   53,  185,   21,   48,  128,
  228,   22,  193,  209,  109,   40,   41,   88,   88,  110,
   88,   91,  103,   91,   91,   91,  105,  104,   22,  127,
   32,  186,  187,  129,    1,  213,  229,   82,  109,   91,
   91,  151,   91,  110,  150,  231,   85,  144,  118,  141,
  119,   86,  146,   86,   86,   86,  121,   93,  168,  130,
  118,  122,  119,  147,   94,   63,   95,   62,  194,   86,
   86,  150,   86,   87,  149,   87,   87,   87,  118,   48,
  119,   88,   40,   41,   40,   41,   11,  201,  154,   76,
  153,   87,   87,   86,   87,   52,  169,   39,   40,   41,
  182,   40,   41,   91,  181,   42,  221,   40,   41,   34,
   78,  127,   30,   39,   40,   41,  189,  206,  197,   48,
  104,   42,   73,  200,  104,   48,   11,  199,   58,   59,
   60,   61,   82,   86,  104,  104,  104,  104,  104,  104,
   31,  212,   11,  210,  104,  203,  214,  104,  104,  104,
   41,  136,   40,   41,   50,   87,  216,  208,   49,  105,
  207,  204,   64,  105,   45,   43,  129,   44,   40,   46,
  129,   21,   58,  105,  105,  105,  105,  105,  105,   38,
  129,   39,   63,  105,   62,  225,  105,  105,  105,  227,
  129,   21,  130,  129,  129,  129,  130,   58,   59,   60,
   61,   82,   53,  230,   21,   47,  130,   45,   43,  190,
   44,  118,   46,  119,   88,  158,  130,   47,   88,  130,
  130,  130,   44,   22,   90,  235,  236,  239,   88,   88,
   88,   88,   88,   88,  159,  160,   91,  240,   88,  241,
   91,   88,   88,   88,  127,  247,  178,  180,  127,  253,
   91,   91,   91,   91,   91,   91,  118,  255,  127,  118,
   91,  125,    7,   91,   91,   91,   86,    6,  127,   80,
   86,  127,  127,  127,   75,  124,   58,   59,   60,   61,
   86,   86,   86,   86,   86,   86,  117,  198,   87,  117,
   86,   75,   87,   86,   86,   86,  191,  106,  118,   12,
  119,    0,   87,   87,   87,   87,   87,   87,    0,  218,
  105,  176,   87,  177,  179,   87,   87,   87,   47,  131,
   45,   43,    0,   44,    0,   46,  233,  106,   47,  172,
   45,   65,  171,   44,   75,   46,    0,  242,    0,    0,
  243,  244,  245,  113,    0,   45,   43,  170,   44,    0,
   46,    0,   47,  133,   45,   43,    0,   44,    0,   46,
    0,   47,  112,   45,   43,   47,   44,   45,   46,    0,
   44,  116,   46,    0,    0,    0,    0,  120,   39,   40,
   41,   49,   65,   47,  172,    5,   42,  171,   44,    6,
    0,    0,    0,   58,   59,   60,   61,    0,    0,    7,
    0,    0,  170,    0,    0,   91,    0,    0,    0,    8,
    0,  143,    9,   10,   11,    0,  114,    0,    0,   75,
    0,   39,   40,   41,    0,    0,    0,    0,  152,   42,
  155,  156,    5,   39,   40,   41,    6,    0,   65,    0,
    0,   42,  129,    5,  132,  134,    7,    6,    0,  106,
    0,   64,    0,    0,    0,    0,    8,    7,   70,    9,
   10,   11,  145,    0,   65,    0,    0,    8,   65,  196,
    9,   10,   11,    0,    0,    0,    0,   71,   65,   75,
    0,  202,    0,    0,    0,    0,  252,  167,   65,    0,
    0,   65,   65,   65,   75,   72,    0,    0,    0,  183,
  184,    0,    0,   75,   75,   75,   75,    0,    0,    0,
  192,    0,   74,    0,    0,    0,    0,    0,    0,    0,
    0,   89,  217,    0,    0,    0,    0,  219,  220,  222,
  223,  224,    0,  135,   39,   40,   41,  130,    0,    0,
    0,    0,   42,    0,   39,   40,   41,    0,  238,    0,
    0,  157,   42,    0,    0,    0,    0,    0,    0,   39,
   40,   41,    0,  205,    0,    0,    0,   42,   39,   40,
   41,    0,  234,    0,    0,    0,   42,   39,   40,   41,
    0,   39,   40,   41,   64,   42,    0,    0,   64,   42,
    0,   70,    0,  246,    0,   70,    0,    0,   64,   39,
   40,   41,  248,    0,    0,   70,    0,   42,   64,  249,
   71,   64,   64,   64,   71,   70,    0,    5,   70,   70,
   70,    6,    0,    0,   71,    0,    5,    0,  250,    0,
    6,    7,    0,    0,   71,    0,    0,   71,   71,   71,
    7,    8,    0,    5,    9,   10,   11,    6,    0,    0,
    8,    0,    5,    9,   10,   11,    6,    7,    0,    0,
    0,    0,    0,    0,    5,    0,    7,    8,    6,    0,
    9,   10,   11,    0,    0,    0,    8,    0,    7,    9,
   10,   11,    5,    0,    0,    0,    6,    0,    8,    0,
    0,    9,   10,   11,    5,    0,    7,    0,    6,    0,
    0,    0,    0,    5,    0,    0,    8,    6,    7,    9,
   10,   11,   96,    0,    0,    0,    0,    7,    8,    0,
    0,    9,   10,   11,    5,    0,  117,    8,    6,    0,
    9,   10,   11,    5,    0,    0,    0,    6,    7,    0,
    5,    0,    0,  117,    6,    0,    0,    7,    8,    0,
    0,    9,   10,   11,    7,    0,    0,    8,   96,    5,
    9,   10,   11,    6,    8,    0,    0,    9,   10,   11,
    0,    0,    0,    7,  148,    0,    0,    0,    0,    0,
    0,    0,    0,    8,    0,    0,    9,   10,   11,    0,
    0,    0,  117,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,   96,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,   96,
};
}
static short yycheck[];
static { yycheck(); }
static void yycheck() {
yycheck = new short[] {                          7,
    8,   40,   41,   42,   43,   43,   45,   45,   47,   17,
   18,   41,   59,   40,   40,   43,   59,   40,   59,   42,
   43,  123,   45,   31,   47,   41,   42,   43,   44,   45,
   40,   47,  123,   66,   42,   43,   46,   60,   40,   62,
   44,   40,   59,   59,   60,   57,   62,   46,   41,   40,
   43,   41,   45,   65,   44,   41,   64,   61,   44,   44,
   68,  270,   70,   71,   41,   42,   43,   44,   45,  207,
   47,   41,   80,   41,   79,   83,   44,   59,  256,   44,
   88,   59,   59,   60,   41,   62,   41,   44,   42,   44,
  118,  119,   40,   47,   59,   59,   61,   41,   46,   44,
  261,  109,  110,  111,   18,  113,   60,  123,   62,   44,
  118,  119,   44,  121,  122,  253,   61,  125,  126,   41,
  285,   43,   44,   45,   59,   59,  256,   59,  136,   41,
  256,   44,  137,   41,   42,  257,  258,   59,   60,   47,
   62,   41,  256,   43,   44,   45,  123,  261,   61,   41,
   46,  281,  282,  123,  256,  188,  282,  256,   42,   59,
   60,   41,   62,   47,   44,  256,   80,  256,   43,   83,
   45,   41,   40,   43,   44,   45,   42,  256,   41,  123,
   43,   47,   45,  256,  263,   60,  265,   62,   41,   59,
   60,   44,   62,   41,  256,   43,   44,   45,   43,  207,
   45,  123,  257,  258,  257,  258,  285,  262,  261,  256,
   41,   59,   60,  256,   62,  256,  256,  256,  257,  258,
   41,  257,  258,  123,  256,  264,  262,  257,  258,  256,
  256,  123,    2,  256,  257,  258,   41,  275,  256,  256,
  256,  264,   12,  262,  260,  253,  285,  123,  271,  272,
  273,  274,  256,  123,  270,  271,  272,  273,  274,  275,
  270,   41,  285,  256,  280,  262,  256,  283,  284,  285,
  256,  270,  257,  258,  256,  123,  123,   41,  256,  256,
   44,  262,   40,  260,   42,   43,  256,   45,  256,   47,
  260,  256,  256,  270,  271,  272,  273,  274,  275,  256,
  270,  256,   60,  280,   62,  256,  283,  284,  285,  123,
  280,  256,  256,  283,  284,  285,  260,  271,  272,  273,
  274,  256,  256,  123,  256,   40,  270,   42,   43,   41,
   45,   43,   47,   45,  256,  105,  280,   40,  260,  283,
  284,  285,   45,  256,   59,   41,   41,   41,  270,  271,
  272,  273,  274,  275,  109,  110,  256,   41,  280,   41,
  260,  283,  284,  285,  256,   41,  121,  122,  260,   40,
  270,  271,  272,  273,  274,  275,   41,   41,  270,   44,
  280,  256,    0,  283,  284,  285,  256,    0,  280,   17,
  260,  283,  284,  285,   13,   64,  271,  272,  273,  274,
  270,  271,  272,  273,  274,  275,   41,  150,  256,   44,
  280,   30,  260,  283,  284,  285,   41,   36,   43,  123,
   45,   -1,  270,  271,  272,  273,  274,  275,   -1,  199,
  123,  119,  280,  121,  122,  283,  284,  285,   40,   41,
   42,   43,   -1,   45,   -1,   47,  216,   66,   40,   41,
   42,  123,   44,   45,   73,   47,   -1,  227,   -1,   -1,
  230,  231,  232,   40,   -1,   42,   43,   59,   45,   -1,
   47,   -1,   40,   41,   42,   43,   -1,   45,   -1,   47,
   -1,   40,   59,   42,   43,   40,   45,   42,   47,   -1,
   45,   44,   47,   -1,   -1,   -1,   -1,   50,  256,  257,
  258,    7,    8,   40,   41,  256,  264,   44,   45,  260,
   -1,   -1,   -1,  271,  272,  273,  274,   -1,   -1,  270,
   -1,   -1,   59,   -1,   -1,   31,   -1,   -1,   -1,  280,
   -1,   84,  283,  284,  285,   -1,   42,   -1,   -1,  158,
   -1,  256,  257,  258,   -1,   -1,   -1,   -1,  101,  264,
  103,  104,  256,  256,  257,  258,  260,   -1,   64,   -1,
   -1,  264,   68,  256,   70,   71,  270,  260,   -1,  188,
   -1,  123,   -1,   -1,   -1,   -1,  280,  270,  123,  283,
  284,  285,   88,   -1,  256,   -1,   -1,  280,  260,  142,
  283,  284,  285,   -1,   -1,   -1,   -1,  123,  270,  218,
   -1,  154,   -1,   -1,   -1,   -1,  125,  113,  280,   -1,
   -1,  283,  284,  285,  233,  125,   -1,   -1,   -1,  125,
  126,   -1,   -1,  242,  243,  244,  245,   -1,   -1,   -1,
  136,   -1,  125,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,  125,  195,   -1,   -1,   -1,   -1,  200,  201,  202,
  203,  204,   -1,  125,  256,  257,  258,  259,   -1,   -1,
   -1,   -1,  264,   -1,  256,  257,  258,   -1,  221,   -1,
   -1,  125,  264,   -1,   -1,   -1,   -1,   -1,   -1,  256,
  257,  258,   -1,  125,   -1,   -1,   -1,  264,  256,  257,
  258,   -1,  125,   -1,   -1,   -1,  264,  256,  257,  258,
   -1,  256,  257,  258,  256,  264,   -1,   -1,  260,  264,
   -1,  256,   -1,  125,   -1,  260,   -1,   -1,  270,  256,
  257,  258,  125,   -1,   -1,  270,   -1,  264,  280,  125,
  256,  283,  284,  285,  260,  280,   -1,  256,  283,  284,
  285,  260,   -1,   -1,  270,   -1,  256,   -1,  125,   -1,
  260,  270,   -1,   -1,  280,   -1,   -1,  283,  284,  285,
  270,  280,   -1,  256,  283,  284,  285,  260,   -1,   -1,
  280,   -1,  256,  283,  284,  285,  260,  270,   -1,   -1,
   -1,   -1,   -1,   -1,  256,   -1,  270,  280,  260,   -1,
  283,  284,  285,   -1,   -1,   -1,  280,   -1,  270,  283,
  284,  285,  256,   -1,   -1,   -1,  260,   -1,  280,   -1,
   -1,  283,  284,  285,  256,   -1,  270,   -1,  260,   -1,
   -1,   -1,   -1,  256,   -1,   -1,  280,  260,  270,  283,
  284,  285,   33,   -1,   -1,   -1,   -1,  270,  280,   -1,
   -1,  283,  284,  285,  256,   -1,   47,  280,  260,   -1,
  283,  284,  285,  256,   -1,   -1,   -1,  260,  270,   -1,
  256,   -1,   -1,   64,  260,   -1,   -1,  270,  280,   -1,
   -1,  283,  284,  285,  270,   -1,   -1,  280,   79,  256,
  283,  284,  285,  260,  280,   -1,   -1,  283,  284,  285,
   -1,   -1,   -1,  270,   95,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,  280,   -1,   -1,  283,  284,  285,   -1,
   -1,   -1,  113,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,  137,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,  150,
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
"bloque : sentencia",
"bloque : '{' lista_sentencias '}'",
"bloque : error_bloque",
"error_bloque : '{' '}'",
"constante : ENTERO_I",
"constante : FLOAT_F",
};

//#line 539 "Gramitica.y"
	private AnalizadorLexico a_lexico;
	public Parser(AnalizadorLexico a_lexico){
        this.a_lexico = a_lexico;
    }


//#line 643 "Parser.java"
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
//#line 62 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el nombre del programa( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 5:
//#line 63 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la primer '{' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 6:
//#line 64 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la ultima '}' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 7:
//#line 65 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan las '{' '}' ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 12:
//#line 75 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan el ; en la sentencia ejecutable( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 14:
//#line 81 "Gramitica.y"
{ System.err.println("Error sintáctico: falta ';' en la declaracion (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 16:
//#line 83 "Gramitica.y"
{ System.err.println("Error sintáctico: falta ';' en la declaracion de funcion (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 18:
//#line 91 "Gramitica.y"
{
                                                             EntradaTablaSimbolos entrada = (EntradaTablaSimbolos) val_peek(0).obj;
                                                             OperandoPuntero op_puntero= new OperandoPuntero(entrada);
                                                             Operando[] resultado = {op_puntero};
                                                             yyval.obj = resultado;
                                                            }
break;
case 19:
//#line 97 "Gramitica.y"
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
case 20:
//#line 106 "Gramitica.y"
{ System.err.println("Error sintáctico: falta la ',' y/o ';' en la declaración de variables (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 21:
//#line 111 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Declaracion detectada");
    }
break;
case 22:
//#line 115 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Declaracion Prefija detectada");
        /*no se que se hacen con los prefijados*/
    }
break;
case 24:
//#line 129 "Gramitica.y"
{ System.out.println("Linea "+ AnalizadorLexico.getcontador_lineas().get() + ": Funcion detectada");}
break;
case 25:
//#line 131 "Gramitica.y"
{ System.err.println("Error sintáctico: falta ')' en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 26:
//#line 133 "Gramitica.y"
{ System.err.println("Error sintáctico: falta '{' en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 27:
//#line 135 "Gramitica.y"
{ System.err.println("Error sintáctico: falta '}' en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 29:
//#line 141 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 30:
//#line 142 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el tipo en la declaración de función (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 33:
//#line 151 "Gramitica.y"
{
    }
break;
case 34:
//#line 154 "Gramitica.y"
{
    }
break;
case 35:
//#line 157 "Gramitica.y"
{
    }
break;
case 38:
//#line 164 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre del parámetro (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 39:
//#line 165 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre del parámetro con CR (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 40:
//#line 166 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el nombre del parámetro lambda (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 41:
//#line 169 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el tipo del parámetro (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 42:
//#line 170 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el tipo del parámetro lambda (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 48:
//#line 184 "Gramitica.y"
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
case 49:
//#line 197 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación prefijada detectada: ");
        
        /*En este no se que hacer, si es prefijado habria que hacer una nueva entrada en la tabla de simbolos? y borrar la que tenga los dos identificadores separados?*/
      }
break;
case 50:
//#line 203 "Gramitica.y"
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
case 51:
//#line 218 "Gramitica.y"
{ System.err.println("Error sintáctico: falta la expresión en la asignación (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 52:
//#line 219 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el IDENTIFICADOR en la asignación (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 53:
//#line 220 "Gramitica.y"
{ System.err.println("Error sintáctico: No se puede asignar en una declaracion (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 54:
//#line 224 "Gramitica.y"
{
                                                                          EntradaTablaSimbolos entrada = (EntradaTablaSimbolos) val_peek(0).obj;
                                                                          OperandoPuntero op_puntero= new OperandoPuntero(entrada);
                                                                          Operando[] resultado = {op_puntero};
                                                                          yyval.obj = resultado;
      }
break;
case 55:
//#line 230 "Gramitica.y"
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
case 56:
//#line 239 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan , entre las constantes( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 57:
//#line 244 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF-ELSE detectada");
        ManejadorTerceto.getInstance().completarSalto(true,val_peek(4).ival,val_peek(2).ival + 1);
        ManejadorTerceto.getInstance().completarSalto(false,val_peek(2).ival,ManejadorTerceto.getInstance().getProx());
      }
break;
case 58:
//#line 250 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF detectada");
        ManejadorTerceto.getInstance().completarSalto(true,val_peek(2).ival,ManejadorTerceto.getInstance().getProx());
      }
break;
case 60:
//#line 257 "Gramitica.y"
{
        yyval.ival = ManejadorTerceto.getInstance().nuevo("BI",null,null);
        }
break;
case 62:
//#line 264 "Gramitica.y"
{
                                                                    /*Si se llamo esta regla es porque hay un if*/
                                                                    Operando op1 = (Operando) val_peek(1).obj;
                                                                    yyval.ival = ManejadorTerceto.getInstance().nuevo("BF", op1, null);
                                                                    }
break;
case 63:
//#line 269 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el '(' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 64:
//#line 270 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ')' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 65:
//#line 271 "Gramitica.y"
{ System.err.println("Error sintactico : Falta los parentesis en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 66:
//#line 274 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ENDIF en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 67:
//#line 275 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ENDIF en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 68:
//#line 279 "Gramitica.y"
{
                                                                    Operando op1 = (Operando) val_peek(1).obj;
                                                                    ManejadorTerceto.getInstance().nuevo("BI", op1, null);
                                                                    ManejadorTerceto.getInstance().completarSalto(true, val_peek(1).ival, ManejadorTerceto.getInstance().getProx());
                                                                    }
break;
case 69:
//#line 286 "Gramitica.y"
{ EntradaTablaSimbolos entrada1 = (EntradaTablaSimbolos) val_peek(3).obj;
                                                                      EntradaTablaSimbolos entrada2 = (EntradaTablaSimbolos) val_peek(1).obj;
                                                                      OperandoPuntero op1 = new OperandoPuntero(entrada1);
                                                                      OperandoPuntero op2 = new OperandoPuntero(entrada2);
                                                                      yyval.obj = new OperandoTerceto(ManejadorTerceto.getInstance().nuevo("<=",op1,op2)); /*A este valor es donde se tiene que volver cada vez que termine el ciclo*/

                                                                      Operando ope1 = (Operando) yyval.obj;
                                                                      yyval.ival = ManejadorTerceto.getInstance().nuevo("BF", ope1, null);
                                                                      }
break;
case 70:
//#line 295 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan los ( ) en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 71:
//#line 296 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan  ) en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;  }
break;
case 72:
//#line 297 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan  ( en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 74:
//#line 302 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el IDENTIFICADOR en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;  }
break;
case 75:
//#line 303 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el FROM en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 76:
//#line 304 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la primer constante en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;  }
break;
case 77:
//#line 305 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el TO en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;  }
break;
case 78:
//#line 306 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la segunda constante en la iteracion FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 79:
//#line 307 "Gramitica.y"
{ System.err.println("Error sintactico : Falta algun elemento del FOR( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 80:
//#line 312 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de cadena detectada");
        OperandoString cadena = new OperandoString(val_peek(1).sval);
        ManejadorTerceto.getInstance().nuevo("print",cadena,null);
      }
break;
case 81:
//#line 318 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de expresión detectada");
        Operando op1 = (Operando) val_peek(1).obj;
        ManejadorTerceto.getInstance().nuevo("print",op1,null);
      }
break;
case 83:
//#line 326 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el argumento en la impresion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 84:
//#line 331 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia RETURN detectada");
        Operando op1 = (Operando) val_peek(1).obj;
        ManejadorTerceto.getInstance().nuevo("print",op1,null);
      }
break;
case 85:
//#line 336 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el argumento en el retorno( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 86:
//#line 342 "Gramitica.y"
{System.out.println( "+" + val_peek(2) + val_peek(0).obj.toString());
                                                            Operando op1 = (Operando) val_peek(2).obj;
                                                            Operando op2 = (Operando) val_peek(0).obj;
                                                            Operando resultado= new OperandoTerceto(ManejadorTerceto.getInstance().nuevo("+",op1,op2));
                                                            /*Esto devuelve el objeto resultado para arriba que tiene el id del terceto que se creo en la suma*/
                                                            yyval = new ParserVal(resultado);
    }
break;
case 87:
//#line 349 "Gramitica.y"
{
                                                            Operando op1 = (Operando) val_peek(2).obj;
                                                            Operando op2 = (Operando) val_peek(0).obj;
                                                            Operando resultado= new OperandoTerceto(ManejadorTerceto.getInstance().nuevo("-",op1,op2));
                                                            /*Lo mismo que el anterior*/
                                                            yyval = new ParserVal(resultado);
    }
break;
case 88:
//#line 356 "Gramitica.y"
{ yyval = val_peek(0);}
break;
case 89:
//#line 357 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion de la derecha en el + ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 90:
//#line 358 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion de la derecha en el - ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 91:
//#line 359 "Gramitica.y"
{ System.err.println("Error sintáctico: falta la expresión a la izquierda del '+' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); }
break;
case 95:
//#line 368 "Gramitica.y"
{ 
                                                            Operando op1 = (Operando) val_peek(2).obj;
                                                            Operando op2 = (Operando) val_peek(0).obj;
                                                            Operando resultado= new OperandoTerceto(ManejadorTerceto.getInstance().nuevo("*",op1,op2));
                                                            /*Lo mismo que los anteriores*/
                                                            yyval = new ParserVal(resultado);
    }
break;
case 96:
//#line 375 "Gramitica.y"
{ 
                                                            Operando op1 = (Operando) val_peek(2).obj;
                                                            Operando op2 = (Operando) val_peek(0).obj;
                                                            Operando resultado= new OperandoTerceto(ManejadorTerceto.getInstance().nuevo("/",op1,op2));
                                                            /*Lo mismo que los anteriores*/
                                                            yyval = new ParserVal(resultado);
    }
break;
case 97:
//#line 382 "Gramitica.y"
{ yyval = val_peek(0);}
break;
case 98:
//#line 383 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el termino en el * ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 99:
//#line 384 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el termino en el / ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 100:
//#line 385 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el término a la izquierda del '*' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 101:
//#line 386 "Gramitica.y"
{ System.err.println("Error sintáctico: falta el término a la izquierda del '/' (línea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 102:
//#line 387 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan los terminos en el * ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 103:
//#line 388 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan los terminos en el / ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 104:
//#line 392 "Gramitica.y"
{
                                                            /*Aca agarras lo que te da la accion semantica en el yylval al detectar un identificador (osea una entrada a la tabla de simbolos) y la pones en */
                                                            /*un nuevo objeto para construir con ese un operador para pasarlo arriba con $$*/
                                                            EntradaTablaSimbolos entrada = (EntradaTablaSimbolos) val_peek(0).obj;
                                                            OperandoPuntero resultado = new OperandoPuntero(entrada);
                                                            yyval = new ParserVal(resultado);
    }
break;
case 105:
//#line 399 "Gramitica.y"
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
case 106:
//#line 418 "Gramitica.y"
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
case 111:
//#line 454 "Gramitica.y"
{ System.err.println("Error sintactico : Faltan operador entre las constantes ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 117:
//#line 470 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el parametro formal( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 118:
//#line 471 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la flecha que indica a que parametro real pertenece( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 119:
//#line 474 "Gramitica.y"
{ System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia TRUNC detectada correctamente"); }
break;
case 120:
//#line 475 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el ')' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 121:
//#line 476 "Gramitica.y"
{ System.err.println("Error sintactico : Falta la expresion dentro de trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 122:
//#line 477 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el '(' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++;}
break;
case 123:
//#line 478 "Gramitica.y"
{ System.err.println("Error sintactico : Expresion invalida dentro de trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 125:
//#line 483 "Gramitica.y"
{ System.err.println("Error sintactico : Falta '(' y ')' en la sentencia trunc( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 126:
//#line 488 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Expresion Lambda detectada");
    }
break;
case 127:
//#line 497 "Gramitica.y"
{
              Operando op1 = (Operando) val_peek(2).obj;
              Operando op2 = (Operando) val_peek(0).obj;
              yyval.obj = new OperandoTerceto(ManejadorTerceto.getInstance().nuevo(val_peek(1).sval, op1, op2));

     }
break;
case 129:
//#line 506 "Gramitica.y"
{ System.err.println("Error sintactico : Falta una expresion en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 130:
//#line 507 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el comparador en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 131:
//#line 508 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el comparador en la condicion ( linea " + AnalizadorLexico.getcontador_lineas().get() + ")"); yynerrs++; }
break;
case 141:
//#line 528 "Gramitica.y"
{ System.err.println("Error sintactico : Falta el contenido del bloque( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");
                                                yynerrs++;}
break;
//#line 1351 "Parser.java"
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
    if (yynerrs == 0)
        return 0;//yyaccept!!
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
