package main.compilador;

import main.accionesSemanticas.AccionSemantica;
import main.utilidades.CargadorMatrices;
import main.utilidades.Par;

import java.nio.Buffer;
import java.nio.CharBuffer;
import java.util.Map;

public class AnalizadorLexico {
    private Map<Par, Integer> matriz_transicion_estados;
    private Map<Par, AccionSemantica> matriz_accion_semantica;
    private final String ruta_CSV_matriz_estados = "./CSVs/matriz_estados.csv";
    private final String ruta_CSV_matriz_accion_semantica = "./CSVs/matriz_accion_semantica.csv";
    private int contador_lineas;
    private StringBuffer bufferCadena;


    public AnalizadorLexico() {
        CargadorMatrices cargadorMatrices = new CargadorMatrices();
        matriz_transicion_estados = cargadorMatrices.cargarMatriz(ruta_CSV_matriz_estados);
        this.contador_lineas = 1;
        matriz_accion_semantica = cargadorMatrices.cargarMatriz(ruta_CSV_matriz_accion_semantica);
        this.bufferCadena = new StringBuffer();
    }

    public int getContador_lineas() {
        return contador_lineas;
    }
}
