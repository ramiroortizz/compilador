package main.accionesSemanticas;

import main.compilador.Token;

import java.util.concurrent.atomic.AtomicInteger;

public class AS12 extends AccionSemantica {
    public AS12() {
    }
    @Override
    public Token run(char entrada, AtomicInteger contadorLineas, StringBuffer buffer){
        Token t =  new Token (buffer.charAt(0),0,null);
        buffer.setLength(0);
        buffer.append(entrada);
        return t;
    }
}