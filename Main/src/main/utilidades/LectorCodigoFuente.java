package main.utilidades;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class LectorCodigoFuente {
    private FileReader reader;
    private int currentChar;

    public LectorCodigoFuente(String filename) {
        try{reader = new FileReader(filename);
        advance();}
        catch(FileNotFoundException e){
            System.out.println("No se encontro el archivo, Error: "+e);
        }
    }

    // Avanza al siguiente caracter
    private void advance() {
        if (this.reader != null){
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
                System.out.println("se llego a una excepcion");
                e.printStackTrace();
            }
        }
        else {
            System.out.println("Error, el lector de archivo esta en null, probablemente no se encontro el archivo");
        }
    }

    // Devuelve el caracter actual y avanza al siguiente
    public char nextChar() {
        char ch = (char) currentChar;
        advance();
        /* System.out.println("Lei caracter: "+ch); */
        return ch;
    }

    // Verifica si ya no hay más caracteres
    public boolean hasNext() {
        if (this.reader == null){
            System.out.println("Error, el lector de archivo esta en null, probablemente no se encontro el archivo");
            return false;
        }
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
