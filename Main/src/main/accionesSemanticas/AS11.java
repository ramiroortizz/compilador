package main.accionesSemanticas;

import main.compilador.Token;

import java.util.concurrent.atomic.AtomicInteger;

public class AS11 extends AccionSemantica {
    public AS11() {
    }
    @Override
    public Token run(char entrada, AtomicInteger contadorLineas, StringBuffer buffer){
        buffer.setLength(0);
        buffer.append(entrada);
        return new Token('-', 0 , null);
    }
}