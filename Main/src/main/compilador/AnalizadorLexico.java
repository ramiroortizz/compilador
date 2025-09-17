package main.compilador;
public class AnalizadorLexico {
    private MatrizEstados matrizEstados;
    private TablaSimbolos tablaSimbolos;

    public AnalizadorLexico(MatrizEstados matrizEstados, TablaSimbolos tablaSimbolos) {
        this.matrizEstados = matrizEstados;
        this.tablaSimbolos = tablaSimbolos;
    }
}
