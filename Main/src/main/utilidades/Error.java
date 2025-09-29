package main.utilidades;

public class Error {
    private final static String[] mensaje_error = {
            "El identificador no se termino de leer",       //e1
            "No se termino de leer el numero",              //e2
            "No se termino de leer el numero flotante",     //e3
            "No llego nunca el signo del expontente",       //e4
            "No llego el numero del exponente",             //e5
            "No se termino de leer el exponente del float", //e6 CORREGIR
            "Falta el & para cerrar la cadena multilinea",  //e7
            "No se termino de leer el comentario",          //e8
            "No se termino de leer la palabra reservada",   //e9 CORREGIR
            "No se termino de leer el simbolo -",           //e10
            "Quede en el e11 no llegue al final",           //e11
            "Quede en e12 no llegue al final",              //e12
            "Quede en e13 no llegue al final",              //e13
            "Falta el = ",                                  //e14
            "Falta el digito despues del .",                //e15
            "Falta cerrar la cadena multilinea",            //e16
            "Numero entero fuera de rango",                 //-17
            "Numero float fuera de rango",                  //-18
            "No se encuentra la palabra reservada",                //-19
    };
    public static void getError(int nro_error){
        System.out.println(mensaje_error[-(nro_error+1)]);
    }
}