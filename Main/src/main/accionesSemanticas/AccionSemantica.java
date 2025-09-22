package main.accionesSemanticas;

import main.compilador.Token;

import java.util.concurrent.atomic.AtomicInteger;

public abstract class AccionSemantica {
    public AccionSemantica() {
    }

    public abstract Token run(char entrada, AtomicInteger contadorLineas, StringBuffer buffer);
}
