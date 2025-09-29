package main.accionesSemanticas;

import java.util.concurrent.atomic.AtomicInteger;
import main.compilador.Token;

public class AS7 extends AccionSemantica {
    public AS7() {
    }
    @Override
    public Token run(char entrada, AtomicInteger contadorLineas, StringBuffer buffer){
        contadorLineas.addAndGet(1);
        buffer.setLength(0);
        return null;

    }
}