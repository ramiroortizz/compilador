Probar el MOD1.X:= 10I;
FUNCIONA
codigo:

    PROGRAMA1 {
    int CRISTIAN;
    P.CRISTIAN = 10I;
    }

Probar el A := A + B;
NO FUNCIONA, en este hay que tener la tabla de simbolos con los identificadores y sus valores para que se realice la suma
TAMPOCO FUNCIONABA porque en la gramatica estaba puesta la regla de 'expresion '+' termino' el tema es que nosotros al + lo reconocemos como token entonces habia que poner 'expresion MAS termino' 


Ver porque no anda el: problema en el int X,int Y)
FUNCION1(int X,intY){
    print(&hola chicos&)
}
NO andaba porque esta mal declarada

PROGRAMA1 {
int FUNCION1 (int X,intY){
print(&hola chicos&);
};

}
Esa si parsea god


DE GINO: 
error_stmt
    : error ';' { Main.errores.add("Linea: " + AnalizadorLexico.getcontador_lineas() + " | sentencia inválida."); }
    ;
System.err.println("Error sintáctico en línea " +
            AnalizadorLexico.getcontador_lineas().get());