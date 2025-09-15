package compilador;
import main.utilidades.Pair;
import java.util.HashMap;
import java.util.Map;

public class MatrizEstados {
    private final Map<Pair, Integer> matrizEstados = new HashMap<>();

    public MatrizEstados() {
        matrizEstados.clear();
    }

    public Integer getEstadoSiguiente(Pair estadoActual) {
        return matrizEstados.get(estadoActual);
    }

    public void addElemento(Pair estadoActual, int numEstadoSig) {
        this.matrizEstados.put(estadoActual, numEstadoSig);
    }

    // Insertar método para cargar desde CSV si es necesario
    public void cargarDesdeCSV() {
        // Implementar lógica para leer CSV y llenar matrizEstados

    }
}
