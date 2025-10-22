package main.utilidades;

public class UtilidadesConstantes {
    private static final double FLOAT_MAX = 3.40282347E+38;
    private static final double FLOAT_MIN_NORMAL = 1.17549435E-38;
    private static final int INT_MIN = -32768;
    private static final int INT_MAX = 32767;
    public static boolean validarPositivo (String lexema) {
        if (!(lexema.contains("."))) {
            try {
                int valorPositivo = Integer.parseInt(lexema);
                return valorPositivo <= INT_MAX;
            } catch (NumberFormatException e) {
                return false;
            }
        }
        return true;
    }

    public static boolean validarNegativo (String lexema){
        if (lexema.contains(".") || lexema.toUpperCase().contains("F")) {
            try {
                double valorPositivo = parsearFloat(lexema);
                double valorNegativo = -valorPositivo;
                double abs = Math.abs(valorNegativo);

                // 0.0 es válido
                if (valorNegativo == 0.0)
                    return true;

                // Verifica rango de negativos válidos
                return abs >= FLOAT_MIN_NORMAL && abs <= FLOAT_MAX;
            } catch (NumberFormatException e) {
                return false;
            }
        } else {
            try {
                int valorPositivo = Integer.parseInt(lexema);
                int valorNegativo = -valorPositivo;
                return valorNegativo >= INT_MIN;
            } catch (NumberFormatException e) {
                return false;
            }
        }
    }

    private static double parsearFloat(String lexema) {
        String normalizado = lexema.replace('F', 'E').replace('f', 'E');
        return Double.parseDouble(normalizado);
    }
}



