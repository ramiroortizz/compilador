package main.compilador;

import main.utilidades.EntradaTablaSimbolos;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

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
    public int getCantidadParametros (String ambitoFuncion){
        //Nos da la cantidad de variables de uso "parametros" que tiene ese ambito
        int cantParametros = 0;
        for (Map.Entry<String, EntradaTablaSimbolos> entry : tablaSimbolos.entrySet()) {
            String clave = entry.getKey();
            EntradaTablaSimbolos valor = entry.getValue();
            if (Objects.equals(valor.getUso(), "parametro") && Objects.equals(valor.getAmbito(),ambitoFuncion)) {
                cantParametros++;
            }
            //System.out.println("Clave: " + clave + ", Valor: " + valor);
        }
        return cantParametros;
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
    public Map<String, EntradaTablaSimbolos> getMapaSimbolos() {
        Map<String, EntradaTablaSimbolos> copia = new HashMap<>();
        copia.putAll(tablaSimbolos);
        return copia;
    }
}
