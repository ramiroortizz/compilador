package main.compilador;

import java.util.HashMap;
import java.util.Map;

public class TablaSimbolo {
    private Map<String,Token> tablaSimbolos = new HashMap<>();

    public TablaSimbolo(){}

    public void agregarSimbolo(String nose, Token token){
        tablaSimbolos.put(nose,token);

    }
}
