package main.accionesSemanticas;

import main.compilador.Token;

import java.util.concurrent.atomic.AtomicInteger;

public class AS9 extends AccionSemantica {
    public AS9() {}
    @Override
    public Token run(char entrada, AtomicInteger contadorLineas, StringBuffer buffer){
        buffer.setLength(0);
        return new Token(259, 0,null);
    }
}