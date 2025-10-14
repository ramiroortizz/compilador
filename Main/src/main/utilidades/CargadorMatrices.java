package main.utilidades;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import main.accionesSemanticas.*;

public class CargadorMatrices {

    public static Map<Par, Integer> cargarMatrizEstados(String recursoCSV) {
        Map<Par, Integer> tabla = new HashMap<>();
        List<String[]> filas = new ArrayList<>();
        Pattern regex = Pattern.compile("\"([^\"]*)\"");

        try (InputStream is = CargadorMatrices.class.getResourceAsStream(recursoCSV);
             BufferedReader br = new BufferedReader(new InputStreamReader(is))) {

            if (is == null) throw new RuntimeException("No se encontró el archivo de matriz de estados: " + recursoCSV);

            String linea;
            while ((linea = br.readLine()) != null) {
                List<String> valores = new ArrayList<>();
                Matcher m = regex.matcher(linea);
                while (m.find()) valores.add(m.group(1));
                filas.add(valores.toArray(new String[0]));
            }

        } catch (Exception e) {
            throw new RuntimeException("Error leyendo CSV: " + recursoCSV, e);
        }

        if(filas.size() <= 1) throw new RuntimeException("CSV de matriz de estados vacío: " + recursoCSV);

        String[] columnas = filas.get(1);

        for (int i = 2; i < filas.size(); i++) {
            String[] fila = filas.get(i);
            String estado = fila[0];
            for (int j = 1; j < columnas.length; j++) {
                char simbolo;
                if ("salto".equals(columnas[j])) simbolo = '\n';
                else if ("tabulacion".equals(columnas[j])) simbolo = '\t';
                else simbolo = columnas[j].charAt(0);

                String valor = j < fila.length ? fila[j] : "0";

                Par nuevoPar = new Par();
                nuevoPar.setEstado(estado);
                nuevoPar.setValor_entrada(simbolo);
                tabla.put(nuevoPar, Integer.parseInt(valor));
            }
        }

        return tabla;
    }

    public static Map<Par, AccionSemantica> cargarMatrizAcciones(String recursoCSV) {
        Map<Par, AccionSemantica> tabla = new HashMap<>();
        List<String[]> filas = new ArrayList<>();
        Pattern regex = Pattern.compile("\"([^\"]*)\"");

        try (InputStream is = CargadorMatrices.class.getResourceAsStream(recursoCSV);
             BufferedReader br = new BufferedReader(new InputStreamReader(is))) {

            if (is == null) throw new RuntimeException("No se encontró el archivo de acciones semánticas: " + recursoCSV);

            String linea;
            while ((linea = br.readLine()) != null) {
                List<String> valores = new ArrayList<>();
                Matcher m = regex.matcher(linea);
                while (m.find()) valores.add(m.group(1));
                filas.add(valores.toArray(new String[0]));
            }

        } catch (Exception e) {
            throw new RuntimeException("Error leyendo CSV: " + recursoCSV, e);
        }

        if(filas.size() <= 1) throw new RuntimeException("CSV de acciones semánticas vacío: " + recursoCSV);

        String[] columnas = filas.get(1);

        for (int i = 2; i < filas.size(); i++) {
            String[] fila = filas.get(i);
            String estado = fila[0];

            for (int j = 1; j < columnas.length; j++) {
                char simbolo;
                if ("salto".equals(columnas[j])) simbolo = '\n';
                else if ("tabulacion".equals(columnas[j])) simbolo = '\t';
                else simbolo = columnas[j].charAt(0);

                String valor = j < fila.length ? fila[j] : "";

                Par nuevoPar = new Par();
                nuevoPar.setEstado(estado);
                nuevoPar.setValor_entrada(simbolo);
                AccionSemantica accion = crearAccionSemantica(valor);
                tabla.put(nuevoPar, accion);
            }
        }

        return tabla;
    }

    private static AccionSemantica crearAccionSemantica(String valor) {
        return switch (valor) {
            case "1" -> new AS1();
            case "2" -> new AS2();
            case "3" -> new AS3();
            case "4" -> new AS4();
            case "5" -> new AS5();
            case "6" -> new AS6();
            case "7" -> new AS7();
            case "8" -> new AS8();
            case "9" -> new AS9();
            case "10" -> new AS10();
            case "11" -> new AS11();
            case "12" -> new AS12();
            case "13" -> new AS13();
            case "14" -> new AS14();
            case "15" -> new AS15();
            case "16" -> new AS16();
            default -> null;
        };
    }

}
