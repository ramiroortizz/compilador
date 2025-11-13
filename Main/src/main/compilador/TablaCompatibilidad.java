package main.compilador;

import main.utilidades.TipoPair;

import java.util.HashMap;
import java.util.Map;

public class TablaCompatibilidad {

    // Estructura: Map<TipoPair (Clave), TipoResultado (Valor)>
    private Map<TipoPair, String> tablaSuma;
    private Map<TipoPair, String> tablamul;

    private static TablaCompatibilidad tabla;

    // Constantes
    private static final String TIPO_INT = "int";
    private static final String TIPO_FLOAT = "float";

    private TablaCompatibilidad() {
        tablaSuma = new HashMap<>();
        tablamul = new HashMap<>();

        cargarSuma();
        cargarMultiplicacion();
    }

    public static TablaCompatibilidad getInstance() {
        if (tabla == null){
            tabla = new TablaCompatibilidad();
        }
        return tabla;
    }

    // --- Métodos de Carga ---

    private void cargarSuma(){
        // Reglas de promoción para '+' y '-'

        // int + int -> int
        tablaSuma.put(new TipoPair(TIPO_INT, TIPO_INT), TIPO_INT);

        // int + float -> float
        tablaSuma.put(new TipoPair(TIPO_INT, TIPO_FLOAT), TIPO_FLOAT);

        // float + int -> float
        tablaSuma.put(new TipoPair(TIPO_FLOAT, TIPO_INT), TIPO_FLOAT);

        // float + float -> float
        tablaSuma.put(new TipoPair(TIPO_FLOAT, TIPO_FLOAT), TIPO_FLOAT);
    }

    private void cargarMultiplicacion(){
        // Reglas de promoción para '*' y '/' (son idénticas a la suma para int/float)

        // int * int -> int
        tablamul.put(new TipoPair(TIPO_INT, TIPO_INT), TIPO_INT);

        // int * float -> float
        tablamul.put(new TipoPair(TIPO_INT, TIPO_FLOAT), TIPO_FLOAT);

        // float * int -> float
        tablamul.put(new TipoPair(TIPO_FLOAT, TIPO_INT), TIPO_FLOAT);

        // float * float -> float
        tablamul.put(new TipoPair(TIPO_FLOAT, TIPO_FLOAT), TIPO_FLOAT);
    }
    public String obtenerTipoResultado(String tipo1, String tipo2, String operacion) {
        Map<TipoPair, String> tablaUsar;

        // 1. Determina qué tabla usar según la operación
        if (operacion.equals("+") || operacion.equals("-")) {
            tablaUsar = tablaSuma;
        } else if (operacion.equals("*") || operacion.equals("/")) {
            tablaUsar = tablamul;
        } else {
            // Operación no soportada
            return null;
        }

        // 2. Crea la clave de búsqueda
        TipoPair keyBuscar = new TipoPair(tipo1, tipo2);

        // 3. Busca la clave. Devuelve el tipo resultante o null si no hay compatibilidad.
        return tablaUsar.get(keyBuscar);
    }
}