package main;

import main.compilador.AnalizadorLexico;

public class Main {
    public static void main(String[] args) {
        
        AnalizadorLexico analizador = new AnalizadorLexico();
        int salida;
        while ((salida = analizador.yylex()) != 0) {
            System.out.println("Token: " + salida);
        }
    }
}