package main.utilidades;

public class EntradaTablaSimbolos {
    private String tipo;            //Indica el tipo de entrada "String, int, float..."
    private Object lexema;           //Valor que contiene esa entrada
    private String uso;             //Constante, variable, funcion
    private String ambito;          //Representa el ambito al que pertenece esa entrada de
    private int lineaDeclarado;     //Indica la linea en la que se declaro por si tiene un error3

    public EntradaTablaSimbolos(String tipo, Object lexema, String uso, int lineaDeclarado, String ambito){
        this.tipo = tipo;
        this.lexema = lexema;
        this.uso = uso;
        this.lineaDeclarado = lineaDeclarado;
        this.ambito = ambito;
    }

    //getters y setters
    public void setAmbito(String nuevoAmbito){
        this.ambito = nuevoAmbito;
    }
    public String getAmbito(){
        return ambito;
    }

    public String getTipo() {
        return this.tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Object getLexema() {
        return lexema;
    }

    public String getStringValor() {return lexema.toString();}

    public void setLexema(Object valor) {
        this.lexema = valor;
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
                ", lexema=" + lexema +
                ", uso='" + uso + '\'' +
                ", linea=" + lineaDeclarado +
                ", ambito="+ ambito +
                '}';
    }
}
