package main.accionesSemanticas;

import main.compilador.Token;

public abstract class AccionSemantica {
    public AccionSemantica() {
    }

    public abstract Token run(String entrada, int contadorLineas);
}
