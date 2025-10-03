package main.compilador;

import java.util.HashMap;
import java.util.Map;

public class TablaSimbolo {
    private static TablaSimbolo instancia = null;
    private final Map<String, Token> tablaSimbolos;

    private TablaSimbolo() {
        tablaSimbolos = new HashMap<>();
    }

    public static TablaSimbolo getInstance() {
        if (instancia == null) {
            instancia = new TablaSimbolo();
        }
        return instancia;
    }

    public void agregarSimbolo(String nombre, Token token) {
        if (!tablaSimbolos.containsKey(nombre)) {
            tablaSimbolos.put(nombre, token);
        }
    }

    public Token get(String lexema) {
        return tablaSimbolos.get(lexema);
    }

    public boolean contiene(String lexema) {
        return tablaSimbolos.containsKey(lexema);
    }

    public void mostrarTabla() {
        for (Map.Entry<String, Token> entry : tablaSimbolos.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue().getToken() +" Valor: "+ entry.getValue().getValor());
        }
    }
}
