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
    private ParserVal yylval;
    private TablaSimbolo tablaSimbolo;
    private ManejadorTerceto tercetoManager;

    // Rutas de recursos dentro del JAR
    private final String recurso_CSV_matriz_estados = "/CSVs/transicion.csv";
    private final String recurso_CSV_matriz_accion_semantica = "/CSVs/accionesSemanticas.csv";
    private String recurso_codigo_fuente = "compilador/Main/src/CodigoFuente/CodigoFuente.txt";

    public Compilador(String ruta_codigo_fuente){
        //Se crea la tabla de simbolos
        this.tablaSimbolo = new TablaSimbolo();

        //Carga de matrices desde recursos
        this.matriz_transicion = CargadorMatrices.cargarMatrizEstados(recurso_CSV_matriz_estados);
        this.matriz_acciones = CargadorMatrices.cargarMatrizAcciones(recurso_CSV_matriz_accion_semantica);
        this.tercetoManager = ManejadorTerceto.getInstance();
        //Instancias de A.Lexico y A.Sintactico
        this.a_lexico = new AnalizadorLexico(matriz_transicion, matriz_acciones, recurso_codigo_fuente);
        this.a_sintactico = new Parser(a_lexico);
        this.recurso_codigo_fuente = ruta_codigo_fuente;
    }

    public Compilador(){
        //Se crea la tabla de simbolos
        this.tablaSimbolo = new TablaSimbolo();
        //Carga de matrices desde recursos
        this.matriz_transicion = CargadorMatrices.cargarMatrizEstados(recurso_CSV_matriz_estados);
        this.matriz_acciones = CargadorMatrices.cargarMatrizAcciones(recurso_CSV_matriz_accion_semantica);

        //Instancias de A.Lexico y A.Sintactico
        this.a_lexico = new AnalizadorLexico(matriz_transicion, matriz_acciones, recurso_codigo_fuente);
        this.a_sintactico = new Parser(a_lexico);
    }

    public int iniciar(){
        return a_sintactico.yyparse();
    }
}
