package main.accionesSemanticas;

import java.util.concurrent.atomic.AtomicInteger;

import main.compilador.Parser;
import main.compilador.ParserVal;
import main.compilador.Token;

public class AS1 extends AccionSemantica {
    public AS1() {
    }
    @Override
    public Token run(char entrada, AtomicInteger contadorLineas, StringBuffer buffer) {
        Parser.yylval = new ParserVal(entrada);
        System.out.println(entrada);
        return new Token(entrada, 0, String.valueOf(entrada), contadorLineas.get()); //el caracter de entrada va a ser un operador, entonces le paso el operador como numero de token, lo que no se es si tambien pasarlo como lexema
    }
}
