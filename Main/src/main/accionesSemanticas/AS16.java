package main.accionesSemanticas;

import main.compilador.Token;

import java.util.concurrent.atomic.AtomicInteger;

public class AS16 extends AccionSemantica {
    public AS16() {
    }
    @Override
    public Token run(char entrada, AtomicInteger contadorLineas, StringBuffer buffer) {
        String lexema = buffer.toString();
        buffer.setLength(0);
        buffer.append(entrada);
        return new Token('.', 0, lexema, contadorLineas.get()); //el caracter de entrada va a ser un operador, entonces le paso el operador como numero de token, lo que no se es si tambien pasarlo como lexema
    }
}
