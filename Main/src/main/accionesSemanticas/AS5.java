package main.accionesSemanticas;

import main.compilador.Token;

public class AS5 extends AccionSemantica{
    public AS5() {
    }
    private Float verificarFloat(String entrada) {
        if (!entrada.contains(".")) {
            return null;
        }
        String convertido = entrada.replace("F", "E"); //cambia los f por e
        try {
            float valor = Float.parseFloat(convertido);
            //chequear rango
            if (valor == 0.0f) {
                return valor;
            }
            if (Math.abs(valor) >= 1.17549435E-38f && Math.abs(valor) <= 3.40282347E38f) {
                return valor;

            }
        } catch (NumberFormatException e) {
            return null; //no anduvo la conversion
        }
        catch (NullPointerException e){
            System.out.println("Error de puntero nulo");
            return null;
        }
        return null;
    }
    public Token run(String entrada, int contadorLineas){
        //Transformar a float, verificar longitud, si la longitud es correcta:
        //entregar proximo simbolo al estado inicial
        //devolver token (float)
        if (!entrada.contains(".")){
            //Si la entrada no tiene un . no es un float
            System.out.println("Float invalido, no tiene .");
        }
        else {
            Float valor = verificarFloat(entrada);
            if (valor != null) {
                System.out.println("Válido: " + entrada + " -> " + valor);
            } else {
                System.out.println("Inválido: " + entrada);
            }
        }


        return null;
    }
}
