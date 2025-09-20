package main.accionesSemanticas;

import main.compilador.Token;

import java.util.concurrent.atomic.AtomicInteger;

public class AS8 extends AccionSemantica{
    public AS8(){};
    @Override
    public Token run(char entrada, AtomicInteger contadorLineas, StringBuffer buffer){
        contadorLineas.addAndGet(1);
        return null;
    }
}
