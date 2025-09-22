package main.accionesSemanticas;

import main.compilador.Token;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class AS7 extends AccionSemantica {
    public AS7() {
    }
    @Override
    public Token run(char entrada, AtomicInteger contadorLineas, StringBuffer buffer){
        contadorLineas.addAndGet(1);

        return null;
    }
}