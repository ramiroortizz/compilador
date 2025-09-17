package main.compilador;
import main.utilidades.CargadorMatrices;
import main.utilidades.Par;

import java.util.HashMap;
import java.util.Map;

public class MatrizEstados {
    private final Map<Par, Integer> matrizEstados = new HashMap<>();

    public MatrizEstados() {
        matrizEstados.clear();
    }

    public Integer getEstadoSiguiente(Par estadoActual) {
        return matrizEstados.get(estadoActual);
    }


    public void addElemento(Par estadoActual, int numEstadoSig) {
        this.matrizEstados.put(estadoActual, numEstadoSig);
    }

    // Insertar método para cargar desde CSV si es necesario
    public void cargarDesdeCSV(String ruta) {
        CargadorMatrices cargadorMatrices = new CargadorMatrices();



    }
}
