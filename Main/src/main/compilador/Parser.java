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






//#line 2 "Gramitix2.y"
	import main.compilador.AnalizadorLexico;
	import java.io.*;

    import static main.compilador.AnalizadorLexico.yylex;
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
  private void yyerror(String s) {
    System.err.println("Error sintáctico en línea " +
            AnalizadorLexico.getcontador_lineas().get() + ": " + s);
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
public final static short ASIGN=276;
public final static short MAYOR=277;
public final static short MENOR=278;
public final static short YYERRCODE=256;
final static short yylhs[] = {                           -1,
    0,    1,    1,    2,    2,    3,    3,    5,    6,    6,
    8,    8,    9,    7,   10,   10,   11,   11,   11,    4,
    4,    4,    4,    4,   12,   12,   18,   18,   13,   13,
   14,   15,   15,   16,   17,   17,   17,   22,   22,   22,
   23,   23,   23,   23,   23,   23,   24,   26,   26,   27,
   25,   20,   28,   28,   28,   28,   28,   28,   21,   21,
   19,   19,   19,
};
final static short yylen[] = {                            2,
    4,    2,    1,    2,    2,    2,    1,    1,    1,    3,
    1,    1,    3,    8,    1,    3,    2,    3,    2,    1,
    1,    1,    1,    1,    3,    3,    1,    3,    8,    6,
    9,    4,    4,    4,    1,    3,    3,    1,    3,    3,
    1,    1,    1,    1,    4,    1,    4,    1,    3,    3,
   10,    3,    1,    1,    1,    1,    1,    1,    1,    3,
    1,    1,    1,
};
final static short yydefred[] = {                         0,
    0,    0,    0,    0,    0,    0,    0,    0,    8,    0,
    3,    0,    0,    0,    0,    7,    9,   12,   20,   21,
   22,   23,   24,    0,    0,    0,    0,    0,    0,    1,
    2,    4,    5,    0,    0,    0,    0,    0,   61,   62,
   63,    0,    0,   44,    0,   42,    0,   38,   43,   46,
   13,    0,    0,    0,    0,    0,    0,    0,    0,   27,
    0,   10,    0,    0,    0,    0,    0,    0,    0,    0,
   53,   54,   57,   58,   55,   56,    0,    0,   32,   33,
   34,    0,    0,    0,    0,   15,    0,    0,    0,   48,
    0,    0,    0,    0,   39,   40,    0,    0,    0,   59,
    0,   19,    0,   17,    0,    0,   28,    0,    0,   47,
   45,    0,    0,    0,    0,   30,   18,   16,    0,   50,
   49,    0,    0,   60,    0,    0,    0,    0,   29,   14,
    0,   31,    0,    0,   51,
};
final static short yydgoto[] = {                          2,
   10,   11,   12,   13,   14,   15,   16,   17,   18,   85,
   86,   19,   20,   21,   22,   23,   88,   59,   46,   54,
  101,   47,   48,   49,   50,   89,   90,   77,
};
final static short yysindex[] = {                      -250,
  -75,    0, -187,  -22,   -7,   31,   39,   59,    0, -116,
    0,   42,   55, -139,   -3,    0,    0,    0,    0,    0,
    0,    0,    0,  -35, -133, -132,  -35,   21,  -35,    0,
    0,    0,    0,   28,   81, -154, -130,   54,    0,    0,
    0,   87, -157,    0, -203,    0, -193,    0,    0,    0,
    0, -131, -189,   88,   90,  -26,  -13, -240,   89,    0,
   86,    0,  -35,  -35, -121,  -35,  -35,  -35,  -35, -154,
    0,    0,    0,    0,    0,    0,  -35, -122,    0,    0,
    0, -120, -157, -119,  -14,    0, -154, -180,   12,    0,
    1,   98, -193, -193,    0,    0, -117, -203, -187,    0,
 -191,    0, -115,    0, -240,   19,    0, -113,  -35,    0,
    0,   23, -154, -109, -122,    0,    0,    0, -187,    0,
    0, -187,  107,    0, -128, -103,  -90, -122,    0,    0,
  109,    0,  -35,  111,    0,
};
final static short yyrindex[] = {                         0,
    0,    0,    0,   11,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,  -30,   91,    0,    0,  -41,    0,    0,
    0,    0,    0,    0,   96,    0,  -28,    0,    0,    0,
    0,    0,    0,    0, -158,    0,    0,    0,   97,    0,
  -23,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,  -15,   -2,    0,    0,    0,  118,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,
};
final static short yygindex[] = {                         0,
  -79,   -8,    0,    0,  -24,  146,    0,  128,  -17,    0,
   67,    0,    0,    0,    0,    0,   38,    0,  -33,    0,
 -111,   46,   53,    0,    0,    0, -101,    0,
};
final static int YYTABLESIZE=285;
static short yytable[];
static { yytable();}
static void yytable(){
yytable = new short[]{                         41,
   99,   31,   60,  125,   43,    1,   44,  121,   30,   44,
   44,   44,   35,   11,   80,  124,  132,   41,   65,  114,
   11,  130,   82,   25,   83,   36,  106,   81,   11,  105,
   35,  134,   26,   84,  131,   11,   97,   11,   37,  126,
   37,  111,  127,   36,    9,   44,   44,    3,   44,   44,
   44,   44,  110,  107,   11,  109,   37,   36,  103,   44,
   43,   45,   66,   67,   53,   56,   57,   58,    4,  100,
   27,   11,    5,   25,   68,   69,   66,   67,   28,  123,
   84,   71,   72,   73,   74,   66,   67,   75,   76,  115,
  116,   44,    6,   63,  108,    7,    8,    9,   29,   25,
   32,   91,   39,   40,   41,   31,  100,   63,   63,   63,
   63,   93,   94,   33,   98,   44,   34,   31,   31,  100,
   95,   96,   51,   52,   37,   61,   64,    9,   78,   70,
   79,   25,   87,    4,   92,  102,  104,    5,  112,    4,
  117,  119,  120,    5,  113,  122,    4,  128,  133,    6,
    5,  135,    4,  129,   25,   26,    5,    6,   52,   35,
    7,    8,    9,    6,   62,    4,    7,    8,    9,    5,
    6,  118,    0,    7,    8,    9,    6,    0,    0,    7,
    8,    9,    0,    0,    0,    0,    0,    0,    0,    6,
    0,    0,    7,    8,    9,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
   38,   39,   40,   41,   41,   41,   41,   41,   42,   41,
   41,   41,   41,   41,    0,   41,   41,   35,   35,   66,
   67,    0,   35,   35,   35,   35,   35,   24,   35,   35,
   36,   36,   66,   67,    0,   36,   36,   36,   36,   36,
    0,   36,   36,   37,   37,    0,   66,   67,   37,   37,
   37,   37,   37,    0,   37,   37,   38,   39,   40,   55,
    0,    0,    0,    0,   42,
};
}
static short yycheck[];
static { yycheck(); }
static void yycheck() {
yycheck = new short[] {                         41,
  123,   10,   36,  115,   40,  256,   24,  109,  125,   27,
   28,   29,   41,   44,   41,  125,  128,   59,   43,   99,
   44,  125,  263,   46,  265,   41,   41,   41,   59,   44,
   59,  133,   40,   58,  125,   59,   70,   61,   41,  119,
   44,   41,  122,   59,  285,   63,   64,  123,   66,   67,
   68,   69,   41,   87,   44,   44,   59,   61,   83,   77,
   40,   24,  266,  267,   27,   28,   29,   40,  256,   78,
   40,   61,  260,   46,  268,  269,  266,  267,   40,  113,
  105,  271,  272,  273,  274,  266,  267,  277,  278,  281,
  282,  109,  280,   40,  275,  283,  284,  285,   40,   46,
   59,   64,  257,  258,  259,  114,  115,  266,  267,  268,
  269,   66,   67,   59,   77,  133,  256,  126,  127,  128,
   68,   69,  256,  256,   44,  256,   40,  285,   41,  261,
   41,   46,   44,  256,  256,  256,  256,  260,   41,  256,
  256,  123,  256,  260,  262,  123,  256,   41,   40,   59,
  260,   41,  256,  282,   59,   59,  260,  280,   41,   14,
  283,  284,  285,  280,   37,  256,  283,  284,  285,  260,
  280,  105,   -1,  283,  284,  285,  280,   -1,   -1,  283,
  284,  285,   -1,   -1,   -1,   -1,   -1,   -1,   -1,  280,
   -1,   -1,  283,  284,  285,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,   -1,
  256,  257,  258,  259,  266,  267,  268,  269,  264,  271,
  272,  273,  274,  275,   -1,  277,  278,  266,  267,  266,
  267,   -1,  271,  272,  273,  274,  275,  270,  277,  278,
  266,  267,  266,  267,   -1,  271,  272,  273,  274,  275,
   -1,  277,  278,  266,  267,   -1,  266,  267,  271,  272,
  273,  274,  275,   -1,  277,  278,  256,  257,  258,  259,
   -1,   -1,   -1,   -1,  264,
};
}
final static short YYFINAL=2;
final static short YYMAXTOKEN=287;
final static String yyname[] = {
"end-of-file",null,null,null,null,null,null,null,null,null,null,null,null,null,
null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,
null,null,null,null,null,null,null,null,null,null,"'('","')'","'*'","'+'","','",
"'-'","'.'","'/'",null,null,null,null,null,null,null,null,null,null,null,"';'",
"'<'","'='","'>'",null,null,null,null,null,null,null,null,null,null,null,null,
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
"IGUAL","DISTINTO","MAYOR_IGUAL","MENOR_IGUAL","FLECHA","ASIGN","MAYOR","MENOR",
null,"IF","ELSE","ENDIF","PRINT","RETURN","INT","FLOAT","VAR",
};
final static String yyrule[] = {
"$accept : programa",
"programa : IDENTIFICADOR '{' lista_sentencias '}'",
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
"operador : IGUAL",
"operador : DISTINTO",
"operador : MAYOR",
"operador : MENOR",
"operador : MAYOR_IGUAL",
"operador : MENOR_IGUAL",
"bloque : sentencia",
"bloque : '{' lista_sentencias '}'",
"constante : ENTERO_I",
"constante : FLOAT_F",
"constante : CADENA",
};

//#line 194 "Gramitix2.y"

//#line 361 "Parser.java"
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
        yychar = yylex();  //get next token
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
        yychar = yylex();        //get next character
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
