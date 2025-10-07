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
private AnalizadorLexico a_lexico;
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
   20,   21,   21,   21,   21,   22,   22,   12,   12,   12,
   27,   27,   27,   28,   28,   28,   28,   28,   28,   28,
   29,   31,   31,   32,   30,   25,   33,   33,   33,   33,
   33,   33,   26,   26,   24,   24,
};
final static short yylen[] = {                            2,
    4,    3,    1,    3,    3,    3,    2,    2,    1,    1,
    1,    3,    1,    3,    1,    1,    3,    1,    2,    1,
    1,    3,    3,    9,    9,    9,    9,    9,    1,    8,
    1,    3,    2,    3,    2,    1,    1,    1,    2,    1,
    1,    2,    1,    1,    1,    1,    1,    4,    4,    4,
    4,    4,    4,    1,    3,    9,    7,    9,    7,   10,
   10,    5,    5,    5,    5,    5,    5,    1,    3,    3,
    1,    3,    3,    1,    1,    2,    1,    1,    4,    1,
    4,    1,    3,    3,   10,    3,    1,    1,    1,    1,
    1,    1,    1,    3,    1,    1,
};
final static short yydefred[] = {                         0,
    0,    0,    0,    3,    0,    0,    0,    0,    0,   15,
    0,    0,    9,   10,   11,    0,    0,   13,   16,   18,
    0,   29,   43,   44,   45,   46,   47,    0,    0,    0,
    0,    0,    0,    0,    2,    0,    5,    8,    0,    0,
    0,   21,    0,    0,    0,   19,    0,    4,    0,   95,
   96,    0,    0,    0,   78,    0,   75,    0,   71,   77,
   80,   23,    0,    0,    0,    0,    0,    0,    1,    0,
    0,    0,    0,    0,    0,    0,   31,   36,   37,   14,
   12,   17,    0,   54,    0,    0,    0,   76,    0,   49,
    0,    0,   48,    0,    0,    0,   89,   90,   91,   92,
   87,   88,    0,    0,    0,    0,    0,    0,    0,   42,
   35,    0,   33,    0,    0,   53,   52,    0,   51,   50,
    0,    0,   82,    0,    0,    0,    0,   72,   73,    0,
    0,    0,   93,    0,   64,   62,   65,   63,   67,   66,
    0,    0,   34,   32,    0,   55,    0,    0,   81,   79,
    0,    0,    0,    0,    0,    0,    0,    0,    0,   84,
   83,    0,    0,   94,    0,   59,   57,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,   30,    0,
    0,   58,   56,   26,   27,   28,   25,   24,    0,   61,
   60,    0,   85,
};
final static short yydgoto[] = {                          3,
   12,    4,   13,   14,   15,   16,   17,   18,   19,   20,
   21,  121,   76,   22,   77,   78,   79,   23,   24,   25,
   26,   27,   83,   57,   65,  134,   58,   59,   60,   61,
  122,  123,  103,
};
final static short yysindex[] = {                       -83,
  -77, -152,    0,    0,    8,   58,   90,  106,  108,    0,
   68,   85,    0,    0,    0,  -29,   34,    0,    0,    0,
 -151,    0,    0,    0,    0,    0,    0,   94,    3, -101,
  -98,    3,   -7,    3,    0,  101,    0,    0,  -24, -160,
   32,    0,    9,  -95, -122,    0,    3,    0,   66,    0,
    0,  123, -122, -115,    0,   29,    0,   76,    0,    0,
    0,    0,  -87,   -1,  134,  136,   79,  104,    0,    3,
 -160,  149,  -68, -115,  -66,   96,    0,    0,    0,    0,
    0,    0,   38,    0,   30,    3,    3,    0,  -65,    0,
    3,    3,    0,    3,    3, -122,    0,    0,    0,    0,
    0,    0,    3,   42,  -44,  -42,  -32,    4,   19,    0,
    0,  -62,    0, -160,   72,    0,    0, -122,    0,    0,
   -6,  112,    0,  121,  157,   76,   76,    0,    0,  -63,
    4, -152,    0, -114,    0,    0,    0,    0,    0,    0,
   86,  -78,    0,    0, -152,    0,  -45,    3,    0,    0,
   95, -122,  120,   42,   -2, -152, -152, -152,  131,    0,
    0, -152,  176,    0,  -61,    0,    0,  167,  175,   59,
  163,  182,   42,   28,  169,  170,  189,   31,    0,  183,
   35,    0,    0,    0,    0,    0,    0,    0,    3,    0,
    0,  214,    0,
};
final static short yyrindex[] = {                         0,
    0,    0,    0,    0,   39,    0,    0,    0,    0,    0,
    0,  274,    0,    0,    0,    0,    0,    0,    0,    0,
   40,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,  301,    0,    0,   33,    0,
    0,    0,   -3,    0,    0,    0,    0,    0,  -41,    0,
    0,    0,    0,    0,    0,   41,    0,  -36,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,   21,   25,    0,   26,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,   20,    0,    0,
    0,   27,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,  -31,   -9,    0,    0,    0,
  262,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,
};
final static short yygindex[] = {                         0,
  148,    0,  164,    0,    0,   67,  292,    0,   69,    0,
  110,   82,  238,    0,  197,    0,    0,    0,    0,    0,
    0,    0,    0,   64,    0,  -74,   80,   92,    0,    0,
    0,  -55,    0,
};
final static int YYTABLESIZE=467;
static short yytable[];
static { yytable();}
static void yytable(){
yytable = new short[]{                         74,
   74,   74,   74,   74,   68,   74,   68,   68,   68,   69,
   40,   69,   69,   69,  136,   71,  138,   74,   74,   74,
   74,   30,   68,   68,   68,   68,  140,   69,   69,   69,
   69,   70,   54,   70,   70,   70,   91,   53,   92,    2,
   20,   91,   54,   92,  158,   11,   91,   53,   92,   70,
   70,   70,   70,   30,   30,   20,  167,   20,  102,  142,
  101,   41,  114,   22,   41,   40,   38,   39,   40,   38,
   39,   91,   91,   92,   92,   44,   20,   44,   22,  165,
   22,  118,   20,   21,   22,   46,  183,   93,  120,  188,
   81,   20,  161,  191,   45,   72,  117,   31,  181,   20,
   21,   22,   73,    5,   74,   86,   75,    6,   84,   46,
   56,   30,   82,   64,   67,   68,   88,   94,   47,  106,
   89,   91,   95,   92,   10,   42,   42,    7,   85,   32,
    8,    9,   10,  192,   50,   51,  115,   75,   55,  114,
  112,   55,   55,   55,  107,   33,   91,   34,   92,   28,
   42,  108,  149,   42,   62,  148,   55,   63,   36,  130,
   43,  150,   87,   91,  132,   92,  154,  155,  124,   10,
  126,  127,    1,   96,  104,   38,  105,  157,    5,   55,
   75,  146,    6,  178,  131,  128,  129,  111,  110,  113,
  125,   38,   35,  143,  145,   55,   55,  151,  152,   38,
   55,   55,    7,   55,   55,    8,    9,   10,  156,   37,
  160,  135,   55,  137,   74,  163,  173,  162,   48,   68,
  174,  179,  189,  139,   69,   69,   39,  184,  185,   74,
   74,   74,   74,   74,   68,   68,   68,   68,   68,   69,
   69,   69,   69,   69,  164,   70,   70,  186,   49,   50,
   51,   66,   20,  166,  193,  171,   52,   55,   49,   50,
   51,   70,   70,   70,   70,   70,   52,  133,  147,   97,
   98,   99,  100,    7,  141,   22,   41,   29,   70,  153,
   40,   38,   39,  182,   90,  119,  187,   43,   20,   43,
  190,  175,  159,  116,   20,   21,   22,    5,   55,  176,
    6,    6,   86,  168,  169,  170,  180,   41,  109,  172,
  144,    0,    0,    0,    5,    0,   38,  133,    6,    0,
    0,    7,   38,    5,    8,    9,   10,    6,    0,    0,
    0,   38,   38,   38,    0,   38,  133,    0,    7,    0,
    5,    8,    9,   10,    6,    0,    0,    7,    0,    5,
    8,    9,   10,    6,    0,    0,    5,    0,    0,    0,
    6,    0,    0,    0,    7,    0,    0,    8,    9,   10,
    0,    0,    0,    7,    0,    5,    8,    9,   10,    6,
    7,    0,    0,    8,    9,   10,    5,    0,    0,    0,
    6,    0,    0,    0,    0,    0,    0,    0,    0,    7,
    0,    0,    8,    9,   10,    0,    0,    0,    0,    0,
    7,    0,    0,    8,    9,   10,    0,    0,    0,    0,
    0,    0,    5,    0,    0,    0,    6,    0,    0,    0,
    5,    0,    0,    0,    6,    0,    0,    5,    0,    0,
    0,    6,    0,    0,    0,    0,    7,    0,    0,    8,
    9,   10,    0,    0,    7,    0,    0,    8,    9,   10,
    0,    7,    0,    0,    8,    9,   10,
};
}
static short yycheck[];
static { yycheck(); }
static void yycheck() {
yycheck = new short[] {                         41,
   42,   43,   44,   45,   41,   47,   43,   44,   45,   41,
   40,   43,   44,   45,   59,   40,   59,   59,   60,   61,
   62,   46,   59,   60,   61,   62,   59,   59,   60,   61,
   62,   41,   40,   43,   44,   45,   43,   45,   45,  123,
   44,   43,   40,   45,  123,  123,   43,   45,   45,   59,
   60,   61,   62,   46,   46,   59,   59,   61,   60,   41,
   62,   41,   44,   44,   44,   41,   41,   41,   44,   44,
   44,   43,   43,   45,   45,   44,   44,   44,   59,  154,
   61,   44,   44,   44,   44,   17,   59,   59,   59,   59,
   59,   59,  148,   59,   61,  256,   59,   40,  173,   61,
   61,   61,  263,  256,  265,   40,   40,  260,   45,   41,
   29,   46,   44,   32,   33,   34,   53,   42,  270,   41,
   54,   43,   47,   45,  285,   16,   17,  280,   47,   40,
  283,  284,  285,  189,  257,  258,   41,   71,   29,   44,
   74,   32,   33,   34,   41,   40,   43,   40,   45,    2,
   41,   70,   41,   44,  256,   44,   47,  256,   11,   96,
  256,   41,   40,   43,  123,   45,  281,  282,   87,  285,
   91,   92,  256,  261,   41,   12,   41,  256,  256,   70,
  114,  118,  260,  125,  103,   94,   95,  256,   40,  256,
  256,   28,  125,  256,  123,   86,   87,   41,  262,   36,
   91,   92,  280,   94,   95,  283,  284,  285,  123,  125,
  256,  256,  103,  256,  256,  152,   41,  123,  125,  256,
  282,   59,   40,  256,  256,  125,  256,   59,   59,  271,
  272,  273,  274,  275,  271,  272,  273,  274,  275,  271,
  272,  273,  274,  275,  125,  270,  256,   59,  256,  257,
  258,  259,  256,  256,   41,  125,  264,  148,  256,  257,
  258,  271,  272,  273,  274,  275,  264,  104,  275,  271,
  272,  273,  274,    0,  256,  256,  256,  270,  270,  132,
  256,  256,  256,  256,  256,  256,  256,  256,  256,  256,
  256,  125,  145,  256,  256,  256,  256,  256,  189,  125,
    0,  260,   41,  156,  157,  158,  125,   16,   71,  162,
  114,   -1,   -1,   -1,  256,   -1,  153,  154,  260,   -1,
   -1,  280,  159,  256,  283,  284,  285,  260,   -1,   -1,
   -1,  168,  169,  170,   -1,  172,  173,   -1,  280,   -1,
  256,  283,  284,  285,  260,   -1,   -1,  280,   -1,  256,
  283,  284,  285,  260,   -1,   -1,  256,   -1,   -1,   -1,
  260,   -1,   -1,   -1,  280,   -1,   -1,  283,  284,  285,
   -1,   -1,   -1,  280,   -1,  256,  283,  284,  285,  260,
  280,   -1,   -1,  283,  284,  285,  256,   -1,   -1,   -1,
  260,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,  280,
   -1,   -1,  283,  284,  285,   -1,   -1,   -1,   -1,   -1,
  280,   -1,   -1,  283,  284,  285,   -1,   -1,   -1,   -1,
   -1,   -1,  256,   -1,   -1,   -1,  260,   -1,   -1,   -1,
  256,   -1,   -1,   -1,  260,   -1,   -1,  256,   -1,   -1,
   -1,  260,   -1,   -1,   -1,   -1,  280,   -1,   -1,  283,
  284,  285,   -1,   -1,  280,   -1,   -1,  283,  284,  285,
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
"iteracion : FOR '(' IDENTIFICADOR FROM constante TO constante ')' bloque ';'",
"iteracion : FOR '(' IDENTIFICADOR FROM constante TO constante ')' bloque error",
"impresion : PRINT '(' CADENA ')' ';'",
"impresion : PRINT '(' expresion ')' ';'",
"impresion : PRINT '(' CADENA ')' error",
"impresion : PRINT '(' expresion ')' error",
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
"constante : ENTERO_I",
"constante : FLOAT_F",
};

//#line 407 "Gramitica.y"

//#line 457 "Parser.java"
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
//#line 122 "Gramitica.y"
{
        System.err.println("Error sintáctico: falta ';' al final de la declaración de función (línea " +
            AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 26:
//#line 129 "Gramitica.y"
{
        System.err.println("Error sintáctico: falta ')' en la declaración de función (línea " +
            AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 27:
//#line 136 "Gramitica.y"
{
        System.err.println("Error sintáctico: falta '{' en la declaración de función (línea " +
            AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 28:
//#line 143 "Gramitica.y"
{
        System.err.println("Error sintáctico: falta '}' en la declaración de función (línea " +
            AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 30:
//#line 154 "Gramitica.y"
{
        System.err.println("Error sintáctico: falta el nombre en la declaración de función (línea " +
            AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 38:
//#line 176 "Gramitica.y"
{
          System.err.println("Error sintáctico: falta el nombre del parámetro (línea " +
                             AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 39:
//#line 182 "Gramitica.y"
{
          System.err.println("Error sintáctico: falta el nombre del parámetro con CR (línea " +
                             AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 40:
//#line 188 "Gramitica.y"
{
          System.err.println("Error sintáctico: falta el nombre del parámetro lambda (línea " +
                             AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 41:
//#line 196 "Gramitica.y"
{
          System.err.println("Error sintáctico: falta el tipo del parámetro (línea " +
                             AnalizadorLexico.getcontador_lineas().get() + ")");
      }
break;
case 42:
//#line 201 "Gramitica.y"
{
          System.err.println("Error sintáctico: falta el tipo del parámetro lambda (línea " +
                             AnalizadorLexico.getcontador_lineas().get() + ")");
      }
break;
case 48:
//#line 218 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación detectada: ");
        yyval.obj.setValor(val_peek(1).obj.getValor());
      }
break;
case 49:
//#line 223 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ';' en la asignacion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 50:
//#line 228 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación prefijada detectada: ");
      }
break;
case 51:
//#line 232 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ';' en la asignacion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 52:
//#line 237 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación múltiple detectada");
      }
break;
case 53:
//#line 241 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ';' en la asignacion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 56:
//#line 254 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF-ELSE detectada");
      }
break;
case 57:
//#line 258 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF detectada");
      }
break;
case 58:
//#line 263 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ';' en la seleccion IF( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 59:
//#line 268 "Gramitica.y"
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
case 62:
//#line 290 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de cadena detectada");
      }
break;
case 63:
//#line 294 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de expresión detectada");
      }
break;
case 64:
//#line 298 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ';' en la impresion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 65:
//#line 303 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ';' en la impresion( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 66:
//#line 311 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia RETURN detectada");
      }
break;
case 67:
//#line 315 "Gramitica.y"
{
        System.err.println("Error sintactico : Falta el ';' en el return( linea " + AnalizadorLexico.getcontador_lineas().get() + ")");

      }
break;
case 68:
//#line 324 "Gramitica.y"
{
        yyval.obj.setValor(val_peek(0).obj.getValor());
    }
break;
case 69:
//#line 328 "Gramitica.y"
{
        yyval = new ParserVal(new EntradaTablaSimbolos("Entero",null,"constante",0));
        yyval.obj.setValor((int)val_peek(2).obj.getValor()+(int)val_peek(0).obj.getValor());
        System.out.println("Se sumaron los valores "+val_peek(2).obj.getValor()+" y "+val_peek(0).obj.getValor());
    }
break;
case 70:
//#line 334 "Gramitica.y"
{
        yyval.obj.setValor((int)val_peek(2).obj.getValor()-(int)val_peek(0).obj.getValor());
        System.out.println("Se restaron los valores "+val_peek(2).obj.getValor()+ " y "+val_peek(0).obj.getValor());
    }
break;
case 71:
//#line 342 "Gramitica.y"
{
        yyval.obj.setValor(val_peek(0).obj.getValor());
    }
break;
case 75:
//#line 352 "Gramitica.y"
{
        yyval.obj.setValor(val_peek(0).obj.getValor());
    }
break;
//#line 882 "Parser.java"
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
public Parser(AnalizadorLexico a_lexico)
{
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
