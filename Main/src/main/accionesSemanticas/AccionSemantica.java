package main.accionesSemanticas;

import main.compilador.Token;

import java.util.concurrent.atomic.AtomicInteger;

public abstract class AccionSemantica {
    public AccionSemantica() {
    }

    public abstract Token run(String entrada, int contadorLineas);
}
