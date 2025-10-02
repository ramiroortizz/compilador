package main.accionesSemanticas;

import java.util.concurrent.atomic.AtomicInteger;
import main.compilador.Token;

public class AS9 extends AccionSemantica {
    public AS9() {}
    @Override
    public Token run(char entrada, AtomicInteger contadorLineas, StringBuffer buffer){
        buffer.append(entrada);
        String cadena = buffer.toString();
        buffer.setLength(0);
        return new Token(259, 0,cadena, contadorLineas.get());
    }
}