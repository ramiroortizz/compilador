package main.utilidades;

import java.io.FileReader;
import java.io.IOException;

public class LectorCodigoFuente {
    private FileReader reader;
    private int currentChar;

    public LectorCodigoFuente(String filename) {
        try{reader = new FileReader(filename);}
        catch(java.io.IOException e){
            e.printStackTrace();
        }
        advance(); // leemos el primer caracter
    }

    // Avanza al siguiente caracter
    private void advance() {
        try{
            currentChar = reader.read();
            if (currentChar == '\r') { // Windows usa \r\n
                int next = reader.read();
                if (next != '\n' && next != -1) {
                    // Si había un \r suelto, retrocedemos el lector "a mano"
                    // Para no perder el siguiente caracter
                    currentChar = '\n'; // lo tratamos como salto de línea
                    throw new IOException("Formato de salto de línea inesperado");
                }
                currentChar = '\n'; // normalizamos siempre a \n
            }
        }// -1 si llega al EOF
        catch(java.io.IOException e){
            e.printStackTrace();
        }
    }

    // Devuelve el caracter actual y avanza al siguiente
    public char nextChar() {
        char ch = (char) currentChar;
        advance();
        return ch;
    }

    // Verifica si ya no hay más caracteres
    public boolean hasNext() {
        return currentChar != -1;
    }

    // Cierra el archivo
    public void close() {
        try{reader.close();}
        catch(java.io.IOException e){
            e.printStackTrace();
        }
    }
}
