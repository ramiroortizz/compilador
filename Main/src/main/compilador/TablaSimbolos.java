package compilador;
public class TablaSimbolos {
    private final Map<Pair, AccionSemantica> tablaSimbolos = new HashMap<>();

    public TablaSimbolos() {
        // Inicializar la tabla de símbolos si es necesario
    }

    public AccionSemantica getAccionSemantica(Pair estadoActual) {
        return tablaSimbolos.get(estadoActual);
    }

    public void addAccionSemantica(Pair estado, AccionSemantica accion) {
        this.tablaSimbolos.put(estado, accion);
    }
}
