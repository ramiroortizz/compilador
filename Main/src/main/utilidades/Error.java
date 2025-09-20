package main.utilidades;

public class Error {
    private static String[] mensaje_error = {
            "Numero entero fuera de rango", //-1
            "Numero float fuera de rango" //-2
    };
    public static void getError(int nro_error){
        System.out.println(mensaje_error[-(nro_error+1)]);
    }
}