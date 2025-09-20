package main.accionesSemanticas;

import main.compilador.Token;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class AS6 extends AccionSemantica {
    public AS6() {
    }
    @Override
    public Token run(char entrada, AtomicInteger contadorLineas, StringBuffer buffer){
        if (entrada == '\n'){
            contadorLineas.addAndGet(1);
        }

        return new Token(300, 0, null);
    }
}