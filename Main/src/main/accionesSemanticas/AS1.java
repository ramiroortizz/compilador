package main.accionesSemanticas;

import main.compilador.Token;

import java.util.concurrent.atomic.AtomicInteger;

public class AS1 extends AccionSemantica {
    public AS1() {
    }
    @Override
    public Token run(char entrada, AtomicInteger contadorLineas, StringBuffer buffer) {
        return new Token(entrada, 0, null); //el caracter de entrada va a ser un operador, entonces le paso el operador como numero de token, lo que no se es si tambien pasarlo como lexema
    }
}
