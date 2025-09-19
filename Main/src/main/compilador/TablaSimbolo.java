package main.compilador;

import java.util.HashMap;
import java.util.Map;

public class TablaSimbolo {
    private Map<String,Token> tablaSimbolos = new HashMap<>();

    public TablaSimbolo(){}

    public void agregarSimbolo(String nose, Token token){
        tablaSimbolos.put(nose,token);

    }
    public Token get(String lexema) {
    return tablaSimbolos.get(lexema);
}

    public boolean contiene(String lexema) {
        return tablaSimbolos.containsKey(lexema);
    }

    public void mostrarTabla() {
        for (Map.Entry<String, Token> entry : tablaSimbolos.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue().getToken());
        }
    }
}
