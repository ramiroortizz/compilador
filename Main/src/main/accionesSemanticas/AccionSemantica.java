package main.accionesSemanticas;

import main.compilador.Token;

import java.util.ArrayList;

public abstract class AccionSemantica {

    public abstract Token run(String entrada, int contadorLineas);
}
