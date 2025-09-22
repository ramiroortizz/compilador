package main.accionesSemanticas;

import main.compilador.Token;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class AS13 extends AccionSemantica {
    public AS13() {
    }
    @Override
    public Token run(char entrada, AtomicInteger contadorLineas, StringBuffer buffer){
        buffer.setLength(0);
        buffer.append(entrada);
        return new Token('=', 0 , null);
    }
}