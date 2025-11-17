package main.utilidades;

public class OperandoString implements Operando{
    String string;
    public OperandoString(String string){
        this.string = string;
    }
    @Override
    public String toString(){
        return string;
    }
    public String getTipo(){ return "String";}
    @Override
    public void setTipo(String tipo){}
}
