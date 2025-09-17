package main;


import main.utilidades.CargadorMatrices;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        CargadorMatrices cargador = new CargadorMatrices();
        cargador.cargarMatriz("Main/CSVs/matriz_estados.csv");


/*
        // Cargar matriz de estados
        MatrizEstados matrizEstados = new MatrizEstados();
        matrizEstados.cargarDesdeCSV("ruta/a/tu/archivo.csv");

        // Cargar tabla de símbolos
        TablaSimbolos tablaSimbolos = new TablaSimbolos();
        tablaSimbolos.cargarDesdeCSV("ruta/a/tu/archivo.csv");

        // Crear analizador léxico
        AnalizadorLexico analizador = new AnalizadorLexico(matrizEstados, tablaSimbolos);

 */
    }
}