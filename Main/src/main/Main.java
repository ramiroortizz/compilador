package main;

import main.compilador.AnalizadorLexico;
import main.compilador.Parser;
import main.compilador.TablaSimbolo;

public class Main {
    public static void main(String[] args) {
        AnalizadorLexico lexer = new AnalizadorLexico();
        Parser parser = new Parser(false);
        int resultado = parser.yyparse();

        if (resultado == 0) {
            System.out.println("\nParseo exitoso!");
        } else {
            System.out.println("\nError de sintaxis detectado.");
        }
        System.out.println("\nTABLA DE SIMBOLOS");
        TablaSimbolo.getInstance().mostrarTabla();
    }
}