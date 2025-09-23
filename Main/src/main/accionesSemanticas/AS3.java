package main.accionesSemanticas;

import java.util.concurrent.atomic.AtomicInteger;
import main.compilador.Token;

public class AS3 extends AccionSemantica {
    public AS3() {
    }
    @Override
    public Token run(char entrada, AtomicInteger contadorLineas, StringBuffer buffer){
        buffer.append(entrada);
        return null;
    }
}
