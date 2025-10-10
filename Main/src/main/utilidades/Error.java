package main.utilidades;

public class Error {
    private final static String[] mensaje_error = {
            "Error lexico : El identificador no se termino de leer",       //e1
            "Error lexico : No se termino de leer el numero",              //e2
            "Error lexico : No se termino de leer el numero flotante",     //e3
            "Error lexico : No llego nunca el signo del expontente",       //e4
            "Error lexico : No llego el numero del exponente",             //e5
            "Error lexico : No se termino de leer el exponente del float", //e6
            "Error lexico : Falta el & para cerrar la cadena multilinea",  //e7
            "Error lexico : No se termino de leer el comentario",          //e8
            "Error lexico : No se termino de leer la palabra reservada",   //e9
            "Error lexico : No se termino de leer el simbolo -",           //e10
            "Error lexico : Quede en el e11 no llegue al final",           //e11
            "Error lexico : Quede en e12 no llegue al final",              //e12
            "Error lexico : Quede en e13 no llegue al final",              //e13
            "Error lexico : Falta el = ",                                  //e14
            "Error lexico : Falta el digito despues del .",                //e15
            "Error lexico : Falta cerrar la cadena multilinea",            //e16
            "Error lexico : Numero entero fuera de rango",                 //-17
            "Error lexico : Numero float fuera de rango",                  //-18
            "Error lexico : No se encuentra la palabra reservada",         //-19
    };
    public static void getError(int nro_error){
        System.out.println(mensaje_error[-(nro_error+1)]);
    }
}