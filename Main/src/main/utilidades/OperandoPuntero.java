package main.utilidades;

public class OperandoPuntero implements Operando{
    EntradaTablaSimbolos referencia;
    public OperandoPuntero (EntradaTablaSimbolos entradaTablaSimbolos){
        this.referencia = entradaTablaSimbolos;
    }
}
