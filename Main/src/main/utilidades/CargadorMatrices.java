package main.utilidades;
import javax.lang.model.type.NullType;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CargadorMatrices {

    public CargadorMatrices() {
    }

    public Map<Par, String> cargarMatriz(String rutaCSV) {
        Map<Par, String> tabla = new HashMap<>();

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
}}

