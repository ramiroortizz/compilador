package main;
import main.compilador.MatrizEstados;
import main.compilador.TablaSimbolos;
import main.compilador.AnalizadorLexico;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");

        // Cargar matriz de estados
        MatrizEstados matrizEstados = new MatrizEstados();
        matrizEstados.cargarDesdeCSV("ruta/a/tu/archivo.csv");

        // Cargar tabla de símbolos
        TablaSimbolos tablaSimbolos = new TablaSimbolos();
        tablaSimbolos.cargarDesdeCSV("ruta/a/tu/archivo.csv");

        // Crear analizador léxico
        AnalizadorLexico analizador = new AnalizadorLexico(matrizEstados, tablaSimbolos);
    }
}