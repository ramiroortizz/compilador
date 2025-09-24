package main.accionesSemanticas;

import java.util.concurrent.atomic.AtomicInteger;
import main.compilador.Token;

public class AS6 extends AccionSemantica {
    public AS6() {
    }
    @Override
    public Token run(char entrada, AtomicInteger contadorLineas, StringBuffer buffer){
        if (entrada == '\n'){
            contadorLineas.addAndGet(1);
        }
        buffer.setLength(0);

        return null;
    }
}