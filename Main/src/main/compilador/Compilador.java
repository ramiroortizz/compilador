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
    //Constantes
    private final String ruta_CSV_matriz_estados = "./Main/CSVs/transicion.csv";
    private final String ruta_CSV_matriz_accion_semantica = "./Main/CSVs/accionesSemanticas.csv";
    private final String ruta_codigo_fuente = "./Main/CodigoFuente/CodigoFuente.txt";


    public Compilador(String ruta_codigo_fuente){
        //Carga de matrices
        this.matriz_transicion = CargadorMatrices.cargarMatrizEstados(ruta_CSV_matriz_estados);
        this.matriz_acciones = CargadorMatrices.cargarMatrizAcciones(ruta_CSV_matriz_accion_semantica);

        //Instancias de A.Lexico y A.Sintactico
        this.a_lexico = new AnalizadorLexico(matriz_transicion,matriz_acciones,ruta_codigo_fuente);
        this.a_sintactico = new Parser(a_lexico);
    }
    public Compilador(){
        //Se crea la tabla de simbolos
        this.tablaSimbolo = new TablaSimbolo();
        //Carga de matrices
        this.matriz_transicion = CargadorMatrices.cargarMatrizEstados(ruta_CSV_matriz_estados);
        this.matriz_acciones = CargadorMatrices.cargarMatrizAcciones(ruta_CSV_matriz_accion_semantica);

        //Instancias de A.Lexico y A.Sintactico
        this.a_lexico = new AnalizadorLexico(matriz_transicion,matriz_acciones,this.ruta_codigo_fuente);
        this.a_sintactico = new Parser(a_lexico);

    }
    public int iniciar(){
        return a_sintactico.yyparse();
    }
}
