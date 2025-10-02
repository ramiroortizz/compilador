package main;

import main.compilador.AnalizadorLexico;
import main.compilador.Parser;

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
    }
}