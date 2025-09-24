package main;

import main.compilador.AnalizadorLexico;

public class Main {
    public static void main(String[] args) {
        
        AnalizadorLexico analizador = new AnalizadorLexico();
        int salida;
        int contador = 0;
        while ((salida = analizador.yylex()) != 0) {
            System.out.println("Token: " + salida);
            contador++;
        }
        /* int salida = analizador.yylex();
        System.out.println("Token: " + salida); */
        /*
        CargadorMatrices cargador = new CargadorMatrices();
        Map<Par, String> matriz = cargador.cargarMatrizEstados("Main/CSVs/transicion.csv"); // ANDA
        Map<Par, AccionSemantica> matrizAcciones = cargador.cargarMatrizAcciones("Main/CSVs/accionesSemanticas.csv"); // ANDA
        
        AnalizadorLexico analizador = new AnalizadorLexico(); // ANDA
        CharBuffer entrada = CharBuffer.wrap("if then+ else- while1234 var_name = 1000 ; ( ) { } // comentario\n nuevaLinea");
       /*  Token token;
        do {
            token = analizador.yylex(entrada);
            System.out.println("Token: " + token);
        } while (token.getToken() != Token.EOF);
        analizador.yylex(entrada); */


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