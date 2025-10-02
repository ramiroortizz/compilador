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
ParserVal yylval;//the 'lval' (result) I got from yylex()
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
    0,    0,    1,    1,    2,    2,    3,    3,    5,    6,
    6,    8,    8,    8,    9,    7,   11,   11,   12,   12,
   12,    4,    4,    4,    4,    4,   13,   13,   18,   18,
   14,   14,   15,   16,   16,   17,   10,   10,   10,   22,
   22,   22,   23,   23,   23,   23,   23,   23,   24,   26,
   26,   27,   25,   20,   28,   28,   28,   28,   28,   28,
   21,   21,   19,   19,   19,
};
final static short yylen[] = {                            2,
    4,    3,    2,    1,    2,    2,    2,    1,    1,    1,
    3,    1,    1,    3,    3,    8,    1,    3,    2,    3,
    2,    1,    1,    1,    1,    1,    3,    3,    1,    3,
    8,    6,    9,    4,    4,    4,    1,    3,    3,    1,
    3,    3,    1,    1,    1,    1,    4,    1,    4,    1,
    3,    3,   10,    3,    1,    1,    1,    1,    1,    1,
    1,    3,    1,    1,    1,
};
final static short yydefred[] = {                         0,
    0,    0,    0,    0,    0,    0,    0,    0,    9,    2,
    0,    4,    0,    0,    0,    0,    8,   10,   13,   22,
   23,   24,   25,   26,    0,    0,    0,    0,    0,    0,
    1,    3,    5,    6,    0,    0,    0,    0,    0,   63,
   64,   65,    0,    0,   46,    0,   44,    0,   40,   45,
   48,   15,    0,    0,    0,    0,    0,    0,    0,    0,
    0,   11,    0,   29,    0,    0,    0,    0,    0,    0,
    0,    0,   57,   58,   59,   60,   55,   56,    0,    0,
   34,   35,   36,    0,    0,    0,    0,    0,   17,    0,
    0,    0,   50,    0,    0,    0,    0,   41,   42,    0,
    0,    0,   61,    0,   21,    0,   19,    0,    0,   30,
    0,    0,   49,   47,    0,    0,    0,    0,   32,   20,
   18,    0,   52,   51,    0,    0,   62,    0,    0,    0,
    0,   31,   16,    0,   33,    0,    0,   53,
};
final static short yydgoto[] = {                          2,
   11,   12,   13,   14,   15,   16,   17,   18,   45,   91,
   88,   89,   20,   21,   22,   23,   24,   63,   47,   55,
  104,   48,   49,   50,   51,   92,   93,   79,
};
final static short yysindex[] = {                      -239,
  -96,    0, -116,    8,   -3,   18,   36,   55,    0,    0,
 -110,    0,  -11,   14, -134,  -28,    0,    0,    0,    0,
    0,    0,    0,    0,  -35, -133, -127,  -35,   15,  -35,
    0,    0,    0,    0,  -32,   53, -126, -140,   47,    0,
    0,    0,   91, -153,    0, -198,    0, -159,    0,    0,
    0,    0, -128,  -58,   94,   95,  -17,   -7,  -35, -193,
   10,    0,   93,    0,  -35,  -35, -117,  -35,  -35,  -35,
  -35, -140,    0,    0,    0,    0,    0,    0,  -35, -122,
    0,    0,    0, -198, -115, -153, -114,   58,    0, -140,
 -228,   67,    0,    3,  102, -159, -159,    0,    0, -113,
 -198, -199,    0, -167,    0, -111,    0, -193,   24,    0,
 -108,  -35,    0,    0,   29, -140,  -80, -122,    0,    0,
    0, -199,    0,    0, -199,  112,    0, -123,   26,   32,
 -122,    0,    0,  114,    0,  -35,  115,    0,
};
final static short yyrindex[] = {                         0,
    0,    0,    0,   33,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,  -33,   96,    0,    0,  -41,    0,
    0,    0,    0,    0,    0,   19,    0,  -31,    0,    0,
    0,    0,    0,    0,    0, -162,    0,    0,    0,    0,
   30,    0,  101,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,   39,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,  -19,   -9,    0,    0,    0,
  124,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,
};
final static short yygindex[] = {                         0,
  -43,   -5,    0,    0,  -37,  151,    0,  134,  282,   37,
    0,   64,    0,    0,    0,    0,    0,    0,  -26,    0,
  -30,   52,   57,    0,    0,    0,  -76,    0,
};
final static int YYTABLESIZE=413;
static short yytable[];
static { yytable();}
static void yytable(){
yytable = new short[]{                         43,
  102,   78,   43,   77,   44,   32,   67,   60,   10,   37,
   12,   64,   37,   26,   31,   37,    1,   43,   43,   43,
   43,   38,   87,   82,   38,   12,    3,   37,   37,   37,
   37,   39,   38,   83,   39,  124,   27,   68,   69,   38,
   38,   38,   38,  114,  127,  100,  111,   33,  106,   39,
   39,   39,   39,   26,   44,   26,    4,   28,  117,  137,
    5,   46,   14,  110,   54,   57,   58,   68,   69,   85,
   87,   86,   34,   12,  103,   29,   12,   27,  129,   14,
    6,  130,   14,    7,    8,    9,   65,  128,   12,  126,
   12,    9,   26,   12,   30,   84,   37,   14,  109,   14,
  135,  108,   94,   65,   65,   65,   65,  113,   70,   71,
  112,   32,  103,  118,  119,  101,   40,   41,   42,   96,
   97,   35,   52,   32,   32,  103,   98,   99,   53,   61,
   66,    9,   72,    4,   80,   81,   90,    5,   95,    4,
  105,  107,  115,    5,  120,    4,  122,  123,  116,    5,
  133,  125,  131,  136,    7,  138,  134,    6,  132,   28,
    7,    8,    9,    6,   54,   36,    7,    8,    9,    6,
   62,  121,    7,    8,    9,    4,    0,    0,    0,    5,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    6,
    0,    0,    7,    8,    9,    0,    0,   68,   69,    0,
    0,    0,   73,   74,   75,   76,    0,    0,    0,    0,
   39,   40,   41,   42,   43,   43,   43,   43,   43,   43,
   43,   43,   43,   43,   37,   37,    0,   59,    0,   37,
   37,   37,   37,   37,    0,    0,   38,   38,   68,   69,
    0,   38,   38,   38,   38,   38,   39,   39,   68,   69,
    0,   39,   39,   39,   39,   39,    0,    0,   68,   69,
   39,   40,   41,   56,    0,    0,    0,   25,   43,   59,
    0,    4,    0,    0,   19,    5,    0,    4,    0,    0,
    0,    5,   19,    0,    0,    0,   19,    0,    0,    0,
    0,    0,    0,    0,    0,    6,    0,    0,    7,    8,
    9,    6,    0,    0,    7,    8,    9,    0,   19,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,   19,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,   19,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,   19,   19,
    0,    0,    0,   19,    0,    0,   19,    0,    0,    0,
   19,   19,   19,
};
}
static short yycheck[];
static { yycheck(); }
static void yycheck() {
yycheck = new short[] {                         41,
  123,   60,   44,   62,   40,   11,   44,   40,  125,   41,
   44,   38,   44,   46,  125,   44,  256,   59,   60,   61,
   62,   41,   60,   41,   44,   59,  123,   59,   60,   61,
   62,   41,   61,   41,   44,  112,   40,  266,  267,   59,
   60,   61,   62,   41,  125,   72,  275,   59,   86,   59,
   60,   61,   62,   46,   40,   46,  256,   40,  102,  136,
  260,   25,   44,   90,   28,   29,   30,  266,  267,  263,
  108,  265,   59,   44,   80,   40,   44,   59,  122,   61,
  280,  125,   44,  283,  284,  285,   40,  118,   59,  116,
   61,  285,   46,   61,   40,   59,   44,   59,   41,   61,
  131,   44,   66,  266,  267,  268,  269,   41,  268,  269,
   44,  117,  118,  281,  282,   79,  257,  258,  259,   68,
   69,  256,  256,  129,  130,  131,   70,   71,  256,  256,
   40,  285,  261,  256,   41,   41,   44,  260,  256,  256,
  256,  256,   41,  260,  256,  256,  123,  256,  262,  260,
  125,  123,   41,   40,   59,   41,  125,  280,  282,   59,
  283,  284,  285,  280,   41,   15,  283,  284,  285,  280,
   37,  108,  283,  284,  285,  256,   -1,   -1,   -1,  260,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,  280,
   -1,   -1,  283,  284,  285,   -1,   -1,  266,  267,   -1,
   -1,   -1,  271,  272,  273,  274,   -1,   -1,   -1,   -1,
  256,  257,  258,  259,  266,  267,  268,  269,  264,  271,
  272,  273,  274,  275,  266,  267,   -1,  270,   -1,  271,
  272,  273,  274,  275,   -1,   -1,  266,  267,  266,  267,
   -1,  271,  272,  273,  274,  275,  266,  267,  266,  267,
   -1,  271,  272,  273,  274,  275,   -1,   -1,  266,  267,
  256,  257,  258,  259,   -1,   -1,   -1,  270,  264,  270,
   -1,  256,   -1,   -1,    3,  260,   -1,  256,   -1,   -1,
   -1,  260,   11,   -1,   -1,   -1,   15,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,  280,   -1,   -1,  283,  284,
  285,  280,   -1,   -1,  283,  284,  285,   -1,   37,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   80,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,  102,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,  117,  118,
   -1,   -1,   -1,  122,   -1,   -1,  125,   -1,   -1,   -1,
  129,  130,  131,
};
}
final static short YYFINAL=2;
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
"lista_sentencias : lista_sentencias sentencia",
"lista_sentencias : sentencia",
"sentencia : declarativa ';'",
"sentencia : ejecutable ';'",
"declarativa : tipo lista_variables",
"declarativa : funcion",
"tipo : INT",
"lista_variables : var",
"lista_variables : lista_variables ',' var",
"var : IDENTIFICADOR",
"var : prefijado",
"var : IDENTIFICADOR ASIGN_DOBLE expresion",
"prefijado : IDENTIFICADOR '.' IDENTIFICADOR",
"funcion : tipo IDENTIFICADOR '(' lista_parametros ')' '{' lista_sentencias '}'",
"lista_parametros : parametro",
"lista_parametros : lista_parametros ',' parametro",
"parametro : tipo IDENTIFICADOR",
"parametro : CR tipo IDENTIFICADOR",
"parametro : LAMBDA IDENTIFICADOR",
"ejecutable : asignacion",
"ejecutable : seleccion",
"ejecutable : iteracion",
"ejecutable : impresion",
"ejecutable : retorno",
"asignacion : IDENTIFICADOR ASIGN_DOBLE expresion",
"asignacion : lista_variables '=' lista_constantes",
"lista_constantes : constante",
"lista_constantes : lista_constantes ',' constante",
"seleccion : IF '(' condicion ')' bloque ELSE bloque ENDIF",
"seleccion : IF '(' condicion ')' bloque ENDIF",
"iteracion : FOR '(' IDENTIFICADOR FROM constante TO constante ')' bloque",
"impresion : PRINT '(' CADENA ')'",
"impresion : PRINT '(' expresion ')'",
"retorno : RETURN '(' expresion ')'",
"expresion : termino",
"expresion : expresion MAS termino",
"expresion : expresion MENOS termino",
"termino : factor",
"termino : termino POR factor",
"termino : termino DIV factor",
"factor : IDENTIFICADOR",
"factor : constante",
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
"constante : CADENA",
};

//#line 238 "Gramitica.y"

//#line 390 "Parser.java"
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
public int yyparse()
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
        yychar = AnalizadorLexico.yylex();  //get next token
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
        yyerror("syntax error");
        yynerrs++;
        }
      if (yyerrflag < 3) //low error count?
        {
        yyerrflag = 3;
        while (true)   //do until break
          {
          if (stateptr<0)   //check for under & overflow here
            {
            yyerror("stack underflow. aborting...");  //note lower case 's'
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
              yyerror("Stack underflow. aborting...");  //capital 'S'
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
case 12:
//#line 79 "Gramitica.y"
{
            System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Declaracion detectada");
     }
break;
case 15:
//#line 88 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Declaracion Prefija detectada");
     }
break;
case 27:
//#line 120 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación simple detectada");
    }
break;
case 28:
//#line 124 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Asignación múltiple detectada");
    }
break;
case 31:
//#line 136 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF-ELSE detectada");
    }
break;
case 32:
//#line 140 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia IF detectada");
    }
break;
case 33:
//#line 147 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia FOR detectada");
    }
break;
case 34:
//#line 154 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de cadena detectada");
    }
break;
case 35:
//#line 158 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia PRINT de expresión detectada");
    }
break;
case 36:
//#line 165 "Gramitica.y"
{
        System.out.println("Línea " + AnalizadorLexico.getcontador_lineas().get() + ": Sentencia RETURN detectada");
    }
break;
//#line 599 "Parser.java"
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
        yychar = AnalizadorLexico.yylex();        //get next character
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

  private void yyerror(String syntaxError) {
    System.err.println("Error sintáctico en línea " +
            AnalizadorLexico.getcontador_lineas().get());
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
