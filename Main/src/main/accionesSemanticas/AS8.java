package main.accionesSemanticas;

import main.compilador.Token;

public class AS8 extends AccionSemantica{
    public AS8(){};
    @Override
    public Token run(String entrada, int contadorLineas){
        contadorLineas++;
        return null;
    }
}
