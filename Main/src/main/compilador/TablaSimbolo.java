package main.compilador;

import main.utilidades.EntradaTablaSimbolos;

import java.util.HashMap;
import java.util.Map;

public class TablaSimbolo {
    private static TablaSimbolo instancia = null;
    private Map<String, EntradaTablaSimbolos> tablaSimbolos = null;

    public TablaSimbolo() {
        if (instancia == null) {
            tablaSimbolos = new HashMap<>();
            instancia = this; //Cuando creas una instancia ya no podes crear mas para que sea "Singleton" como dijo el ruso
        }

    }

    public static TablaSimbolo getInstance() {
        return instancia;
    }

    public void agregarSimbolo(String nombre, EntradaTablaSimbolos entradaTablaSimbolos) {
        if (!tablaSimbolos.containsKey(nombre)) {
            tablaSimbolos.put(nombre, entradaTablaSimbolos);
        }
    }

    public EntradaTablaSimbolos get(String nombre) {
        return tablaSimbolos.get(nombre);
    }

    public boolean contiene(String lexema) {
        return tablaSimbolos.containsKey(lexema);
    }

    public void mostrar() {
        System.out.println("\n==============================");
        System.out.println("      TABLA DE SÍMBOLOS");
        System.out.println("==============================");
        for (Map.Entry<String, EntradaTablaSimbolos> e : tablaSimbolos.entrySet()) {
            System.out.println(e.getKey() + " -> " + e.getValue());
        }
        System.out.println("==============================\n");
    }
}
