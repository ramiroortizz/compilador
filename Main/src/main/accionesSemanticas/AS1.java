package main.accionesSemanticas;

import main.compilador.Token;

public class AS1 extends AccionSemantica {
    public AS1() {
    }
    @Override
    public Token run(String entrada, int contadorLineas) {
        char c = entrada.charAt(0);
        return new Token((int)c, 0, entrada);
    }
}
