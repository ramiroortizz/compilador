package main.utilidades;

public class OperandoPuntero implements Operando{
    EntradaTablaSimbolos referencia;
    public OperandoPuntero (EntradaTablaSimbolos entradaTablaSimbolos){
        this.referencia = entradaTablaSimbolos;
    }
    @Override
    public String toString(){
        return this.referencia.getStringValor();
    }
    public String getTipo(){ return this.referencia.getTipo();}
    @Override
    public void setTipo(String tipo_nuevo){ this.referencia.setTipo(tipo_nuevo);}
}
