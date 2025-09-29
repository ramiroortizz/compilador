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

public class CargadorMatrices {

    public CargadorMatrices() {
    }

    public Map<Par, Integer> cargarMatrizEstados(String rutaCSV) {
        Map<Par, Integer> tabla = new HashMap<>();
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
            System.out.println("No se encontro el archivo de matriz de estados");
        }

        String[] columnas = filas.get(1);

        for (int i = 2; i < filas.size(); i++) {
            String[] fila = filas.get(i);
            String estado = fila[0];
            for (int j = 1; j < columnas.length; j++) {
                char simbolo = 'n';
                //System.out.println(columnas[j]);
                if (columnas[j].equals("salto")){
                    simbolo = '\n';
                }

                if (columnas[j].equals("tabulacion")){
                    simbolo = '\t';
                }
                if (!columnas[j].equals("salto") && !columnas[j].equals("tabulacion")){
                simbolo = columnas[j].charAt(0);}

                String valor = j < fila.length ? fila[j] : ""; // Si no hay valor, usa ""

                Par nuevoPar = new Par();

                nuevoPar.setEstado(estado);
                nuevoPar.setValor_entrada(simbolo);
                tabla.put(nuevoPar, Integer.parseInt(valor));
                //System.out.println("se cargo el par ("+nuevoPar.toString()+") -> "+valor);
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
                    valores.add(m.group(1)); // limpia espacios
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
                char simbolo = 'n';
                //System.out.println(columnas[j]);
                if (columnas[j].equals("salto")){
                    simbolo = '\n';
                }

                if (columnas[j].equals("tabulacion")){
                    simbolo = '\t';
                }
                if (!columnas[j].equals("salto") && !columnas[j].equals("tabulacion")){
                    simbolo = columnas[j].charAt(0);}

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

    private AccionSemantica crearAccionSemantica(String valor) {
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
            default -> null;
        };
    }

}
