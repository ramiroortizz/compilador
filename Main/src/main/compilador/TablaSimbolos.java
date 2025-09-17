package main.compilador;
import main.accionesSemanticas.AccionSemantica;
import main.utilidades.CargadorMatrices;
import main.utilidades.Par;

import java.util.HashMap;
import java.util.Map;

public class TablaSimbolos {
    private final Map<Par, AccionSemantica> tablaSimbolos = new HashMap<>();

    public TablaSimbolos() {
        // Inicializar la tabla de símbolos si es necesario
    }

    public AccionSemantica getAccionSemantica(Par estadoActual) {
        return tablaSimbolos.get(estadoActual);
    }

    public void addAccionSemantica(Par estado, AccionSemantica accion) {
        this.tablaSimbolos.put(estado, accion);
    }
    public void cargarDesdeCSV(String ruta){
        CargadorMatrices cargadorMatrices = new CargadorMatrices();

    }
}
