package main.accionesSemanticas;

import main.compilador.Token;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class AS3 extends AccionSemantica {
    public AS3() {
    }
    @Override
    public Token run(char entrada, AtomicInteger contadorLineas, StringBuffer buffer){
        buffer.append(entrada);
        return null;
    }
}
