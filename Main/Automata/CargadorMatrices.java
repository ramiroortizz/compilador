import javax.lang.model.type.NullType;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CargadorMatrices {
    private String separador = ",";

    public CargadorMatrices (){

    }
    public String[][] cargarMatriz(String rutaCSV){
        String linea;
        try (BufferedReader br = new BufferedReader(new FileReader(rutaCSV))){
            int filas = 0;
            int columnas = -1;
            while ((linea = br.readLine()) != null){
                String[] valores = linea.split(separador);
                if (columnas == -1){
                    columnas = valores.length;
                }
                filas++;
            }
            String[][] matriz = new String[filas][columnas];

            br.close();
            BufferedReader br2 = new BufferedReader(new FileReader(rutaCSV));
            int i = 0;
            while ((linea = br2.readLine()) != null){
                String[] valores = linea.split(separador);
                for (int j=0;j< valores.length;j++){
                    matriz[i][j] = valores[j].trim();
                }



                i++;
            }

            br2.close();
            return matriz;
        }
        catch (IOException e) {
            e.printStackTrace();
            return null;
        }

    }

    public String[][] cargarMatriz(String rutaCSV, String separador){
        this.separador = separador;
        return cargarMatriz(rutaCSV);
    }
    public void imprimirMatriz(String[][] matriz){
        for (int i = 0; i< matriz.length ; i++){
            for (int j = 0; j<matriz[i].length; j++){
                System.out.println(matriz[i][j]);
            }

        }
    }


}
