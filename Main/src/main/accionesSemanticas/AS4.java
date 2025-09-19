package main.accionesSemanticas;

import main.compilador.Token;

public class AS4 extends AccionSemantica{
    public AS4() {
    }
    @Override
    public Token run(String entrada, int contadorLineas){
        if (entrada.endsWith("I")) {
            String numeroStr = entrada.substring(0, entrada.length() - 1); // saca la I

            try {
                int valor = Integer.parseInt(numeroStr); // convierte a int
                if (valor >= -32768 && valor <= 32767) {
                    System.out.println("Constante entera válida: " + valor);
                } else {
                    System.out.println("Error: fuera de rango de 16 bits.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: no es un número válido.");
            }
        } else {
            System.out.println("Error: la constante entera debe terminar con 'I'.");
        }
        return null;
    }
}
