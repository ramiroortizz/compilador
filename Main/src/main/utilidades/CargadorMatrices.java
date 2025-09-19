package main.utilidades;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import main.accionesSemanticas.AS1;
import main.accionesSemanticas.AS10;
import main.accionesSemanticas.AS11;
import main.accionesSemanticas.AS12;
import main.accionesSemanticas.AS13;
import main.accionesSemanticas.AS14;
import main.accionesSemanticas.AS15;
import main.accionesSemanticas.AS2;
import main.accionesSemanticas.AS3;
import main.accionesSemanticas.AS4;
import main.accionesSemanticas.AS5;
import main.accionesSemanticas.AS6;
import main.accionesSemanticas.AS7;
import main.accionesSemanticas.AS8;
import main.accionesSemanticas.AS9;
import main.accionesSemanticas.AccionSemantica;

public class CargadorMatrices<T> {

    public CargadorMatrices() {
    }

    /* public Map<Par, T> cargarMatriz(String rutaCSV) {
        Map<Par, T> tabla = new HashMap<>();

        List<String[]> filas = new ArrayList<>();
        Pattern regex = Pattern.compile("\"([^\"]*)\"");

        try (BufferedReader br = new BufferedReader(new FileReader(rutaCSV))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                List<String> valores = new ArrayList<>();
                Matcher m = regex.matcher(linea);
                while (m.find()) {
                    valores.add(m.group(1)); // lo de adentro de ""
                }
                filas.add(valores.toArray(new String[0]));
            }
        }
        catch (java.io.IOException e){
            System.out.println(e);
        }

        // La primera fila son los símbolos (columnas)
        String[] columnas = filas.get(1);

        // Recorremos desde la segunda fila
        for (int i = 2; i < filas.size(); i++) {
            String[] fila = filas.get(i);
            String estado = fila[0]; // primera columna = estado

            for (int j = 1; j < fila.length; j++) {
                String simbolo = columnas[j];   // encabezado
                String valor = fila[j];         // celda
                Par nuevoPar = new Par();
                nuevoPar.setEstado(estado);
                nuevoPar.setValor_entrada(simbolo);
                tabla.put(nuevoPar,valor);


            }
        }

        // 🔎 Ejemplo: imprimir el mapa
        tabla.forEach((k, v) -> System.out.println(k + " -> " + v));
        return tabla;
    } */

    public Map<Par, String> cargarMatrizEstados(String rutaCSV) {
        Map<Par, String> tabla = new HashMap<>();
        List<String[]> filas = new ArrayList<>();
        Pattern regex = Pattern.compile("\"([^\"]*)\"");

        try (BufferedReader br = new BufferedReader(new FileReader(rutaCSV))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                List<String> valores = new ArrayList<>();
                Matcher m = regex.matcher(linea);
                while (m.find()) {
                    valores.add(m.group(1));
                }
                filas.add(valores.toArray(new String[0]));
            }
        } catch (Exception e) {
            System.out.println(e);
        }

        String[] columnas = filas.get(1);

        for (int i = 2; i < filas.size(); i++) {
            String[] fila = filas.get(i);
            String estado = fila[0];
            for (int j = 1; j < columnas.length; j++) {
                String simbolo = columnas[j];
                String valor = j < fila.length ? fila[j] : ""; // Si no hay valor, usa ""
                Par nuevoPar = new Par();
                nuevoPar.setEstado(estado);
                nuevoPar.setValor_entrada(simbolo);
                tabla.put(nuevoPar, valor);
            }
        }
        return tabla;
    }

public Map<Par, AccionSemantica> cargarMatrizAcciones(String rutaCSV) {
    Map<Par, AccionSemantica> tabla = new HashMap<>();
    List<String[]> filas = new ArrayList<>();
    Pattern regex = Pattern.compile("\"([^\"]*)\""); // extrae contenido entre comillas

    try (BufferedReader br = new BufferedReader(new FileReader(rutaCSV))) {
        String linea;
        while ((linea = br.readLine()) != null) {
            List<String> valores = new ArrayList<>();
            Matcher m = regex.matcher(linea);
            while (m.find()) {
                valores.add(m.group(1).trim()); // limpia espacios
            }
            filas.add(valores.toArray(new String[0]));
        }
    } catch (Exception e) {
        System.out.println("Error leyendo CSV: " + e);
    }

    // Encabezados (símbolos)
    String[] columnas = filas.get(1);

    // Recorremos filas de estados
    for (int i = 2; i < filas.size(); i++) {
        String[] fila = filas.get(i);
        String estado = fila[0];

        for (int j = 1; j < columnas.length; j++) {
            String simbolo = columnas[j];
            String valor = j < fila.length ? fila[j] : "";

            Par nuevoPar = new Par();
            nuevoPar.setEstado(estado);
            nuevoPar.setValor_entrada(simbolo);

            // Si es '-' → null
            if ("'-'".equals(valor)) {
                tabla.put(nuevoPar, null);
                continue;
            }

            AccionSemantica accion = crearAccionSemantica(valor);
            tabla.put(nuevoPar, accion);
        }
    }

    return tabla;
}

private AccionSemantica crearAccionSemantica(String valor) {
    switch (valor) {
        case "1": return new AS1();
        case "2": return new AS2();
        case "3": return new AS3();
        case "4": return new AS4();
        case "5": return new AS5();
        case "6": return new AS6();
        case "7": return new AS7();
        case "8": return new AS8();
        case "9": return new AS9();
        case "10": return new AS10();
        case "11": return new AS11();
        case "12": return new AS12();
        case "13": return new AS13();
        case "14": return new AS14();
        case "15": return new AS15();
        default: return null;
    }
}

}
