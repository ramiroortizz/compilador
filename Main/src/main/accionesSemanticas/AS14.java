package main.accionesSemanticas;

import main.compilador.Token;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class AS14 extends AccionSemantica {
    public AS14() {
    }
    @Override
    public Token run(char entrada, AtomicInteger contadorLineas, StringBuffer buffer){
        Token t =  new Token (buffer.charAt(0),0,null);
        buffer.setLength(0);
        buffer.append(entrada);
        return t;
    }
}