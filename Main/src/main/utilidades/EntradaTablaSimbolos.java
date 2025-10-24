package main.utilidades;

public class EntradaTablaSimbolos {
    private String tipo;            //Indica el tipo de entrada "String, int, float..."
    private Object valor;           //Valor que contiene esa entrada
    private String uso;             //Constante, variable, funcion
    private int lineaDeclarado;     //Indica la linea en la que se declaro por si tiene un error3

    public EntradaTablaSimbolos(String tipo, Object valor, String uso, int lineaDeclarado){
        this.tipo = tipo;
        this.valor = valor;
        this.uso = uso;
        this.lineaDeclarado = lineaDeclarado;
    }

    //getters y setters

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Object getValor() {
        return valor;
    }

    public String getStringValor() {return valor.toString();}

    public void setValor(Object valor) {
        this.valor = valor;
    }

    public String getUso() {
        return uso;
    }

    public void setUso(String uso) {
        this.uso = uso;
    }

    public int getLineaDeclarado() {
        return lineaDeclarado;
    }

    public void setLineaDeclarado(int lineaDeclarado) {
        this.lineaDeclarado = lineaDeclarado;
    }

    @Override
    public String toString() {
        return "{" +
                "tipo='" + tipo + '\'' +
                ", valor=" + valor +
                ", uso='" + uso + '\'' +
                ", linea=" + lineaDeclarado +
                '}';
    }
}
