package main.compilador;

import main.accionesSemanticas.AccionSemantica;
import main.utilidades.CargadorMatrices;
import main.utilidades.Par;

import java.util.Map;

public class Compilador {
    private Map<Par,Integer> matriz_transicion;
    private Map<Par, AccionSemantica> matriz_acciones;
    private AnalizadorLexico a_lexico;
    private Parser a_sintactico;
    //Constantes
    private static final String ruta_CSV_matriz_estados = "./Main/CSVs/transicion.csv";
    private static final String ruta_CSV_matriz_accion_semantica = "./Main/CSVs/accionesSemanticas.csv";
    private static final String ruta_codigo_fuente = "./Main/CodigoFuente/CodigoFuente.txt";


    public Compilador(String path_csv_transicion, String path_csv_as){
        //Carga de matrices
        this.matriz_transicion = CargadorMatrices.cargarMatrizEstados(ruta_CSV_matriz_estados);
        this.matriz_acciones = CargadorMatrices.cargarMatrizAcciones(ruta_CSV_matriz_accion_semantica);

        //Instancias de A.Lexico y A.Sintactico
        this.a_lexico = new AnalizadorLexico();
        this.a_sintactico = new Parser();
    }
}
