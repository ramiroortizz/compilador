AGREGAR EL SOUT DE: Funcion detectada

A := A + B; --> Tira error de sintaxis en el signo +
Probar poniendo '+' y '-' en vez de MAS y MENOS en la gramatica!!!

A,B,C = 2.1F+12; ANDA PERFECTO!!!

int F8(lambda X, int Y) { 
    int Y:= F0(X->X,4I->Y);   --> Esta bien que solo la invocacion se pueda asignar? tiene sentido porque siempre devuelve un int
};

DE GINO: 
error_stmt
    : error ';' { Main.errores.add("Linea: " + AnalizadorLexico.getcontador_lineas() + " | sentencia inválida."); }
    ;
System.err.println("Error sintáctico en línea " +
            AnalizadorLexico.getcontador_lineas().get());