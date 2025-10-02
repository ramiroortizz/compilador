package main.accionesSemanticas;

import java.util.concurrent.atomic.AtomicInteger;
import main.compilador.Token;

public class AS11 extends AccionSemantica {
    public AS11() {
    }
    @Override
    public Token run(char entrada, AtomicInteger contadorLineas, StringBuffer buffer){
        String lexema = buffer.toString();
        buffer.setLength(0);
        buffer.append(entrada);
        return new Token('-', 0 , lexema, contadorLineas.get());
    }
}