package main;

import main.compilador.AnalizadorLexico;
import main.compilador.Parser;

public class Main {
    public static void main(String[] args) {
        AnalizadorLexico lexer = new AnalizadorLexico();
        Parser parser = new Parser(false);
        parser.yyparse();


    }
}