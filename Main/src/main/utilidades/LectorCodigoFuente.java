package main.utilidades;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;

public class LectorCodigoFuente {
    private final BufferedReader reader;
    private int currentChar;

    public LectorCodigoFuente(String recursoArchivo) {
        System.out.println("Directorio actual: " + System.getProperty("user.dir"));
        try {

            InputStream is = new java.io.FileInputStream(recursoArchivo);
            if (is == null) throw new RuntimeException("No se encontró el archivo de código fuente: " + recursoArchivo);

            reader = new BufferedReader(new InputStreamReader(is));
            advance();
        } catch (Exception e) {
            throw new RuntimeException("Error al abrir el archivo de código fuente: " + recursoArchivo, e);
        }
    }

    private void advance() {
        if (reader != null) {
            try {
                currentChar = reader.read();
                if (currentChar == '\r') { // normaliza saltos de línea Windows
                    int next = reader.read();
                    currentChar = '\n';
                }
            } catch (Exception e) {
                throw new RuntimeException("Error leyendo caracter del código fuente", e);
            }
        } else {
            throw new RuntimeException("Lector de archivo en null");
        }
    }

    public char nextChar() {
        char ch = (char) currentChar;
        advance();
        return ch;
    }

    public boolean hasNext() {
        return currentChar != -1;
    }

    public void close() {
        try { reader.close(); } catch (Exception e) { System.err.println ("no se pudo cerrar el archivo"); }
    }
}
