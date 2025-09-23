package main.compilador;

import java.util.HashMap;
import java.util.Map;

public class TablaSimbolo {
    private static Map<String,Token> tablaSimbolos = new HashMap<>();

    public TablaSimbolo(){}

    public static void agregarSimbolo(String nose, Token token){
        tablaSimbolos.put(nose,token);

    }
    public static Token get(String lexema) {
    return tablaSimbolos.get(lexema);
}

    public static boolean contiene(String lexema) {
        return tablaSimbolos.containsKey(lexema);
    }

    public static void mostrarTabla() {
        for (Map.Entry<String, Token> entry : tablaSimbolos.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue().getToken());
        }
    }
}
