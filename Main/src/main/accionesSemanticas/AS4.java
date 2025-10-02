package main.accionesSemanticas;

import java.util.concurrent.atomic.AtomicInteger;
import main.compilador.Token;

public class AS4 extends AccionSemantica{
    public AS4() {
    }
    @Override
    public Token run(char entrada, AtomicInteger contadorLineas, StringBuffer buffer){
        String numeroStr = buffer.toString();
        buffer.setLength(0);


        try {
            int valor = Integer.parseInt(numeroStr); // convierte a int
            if (valor >= -32768 && valor <= 32767) {
                return new Token(257,valor,numeroStr, contadorLineas.get());
            }
            return new Token(257, -17, numeroStr, contadorLineas.get()); //Tuvo un error de fuera de rango
        }
        catch (NumberFormatException e) {
            return new Token(257, -17, numeroStr, contadorLineas.get()); //Tuvo un error de fuera de rango
        }
    }
}
