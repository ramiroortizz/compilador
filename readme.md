AGREGAR EL SOUT DE: Funcion detectada

A := A + B; --> Tira error de sintaxis en el signo +
Probar poniendo '+' y '-' en vez de MAS y MENOS en la gramatica!!!

A,B,C = 2.1F+12; ANDA PERFECTO!!!

int F8(lambda X, int Y) { 
    int Y:= F0(X->X,4I->Y);--> Esta bien que solo la invocacion se pueda asignar? tiene sentido porque siempre devuelve un int
};

DE GINO: 
error_stmt
    : error ';' { Main.errores.add("Linea: " + AnalizadorLexico.getcontador_lineas() + " | sentencia inválida."); }
    ;
System.err.println("Error sintáctico en línea " +
            AnalizadorLexico.getcontador_lineas().get());


Al la clase parser se le cambia:
- Se agrega al modulo
- Se le pone public static a la variable ParserVal yylval 
- Se crea un atributo privado AnalizadorLexico a_lexico
- cada vez que se llama a yylex() o yyerrlex() se usa a_lexico.yylex() o a_lexico.yyerrlex()
- en el constructor (que esta al final) se le pasa como parametro un AnalizadorLexico a_lexico
- En el constructor se hace this.a_lexico = a_lexico;

A la clase ParserVal se le cambia:
- El constructor ParserVal(Object obj) a ParserVal(EntradaTablaSimbolo obj)
- Tambien se cambia el atributo public Object obj a public EntradaTablaSimbolo obj



PROBAR EL FALTA ENDIF
VER LO DE SINTAX ERROR cuando hay FOR error