package main;

import main.compilador.Compilador;
import main.compilador.ManejadorTerceto;
import main.compilador.TablaCompatibilidad;
import main.compilador.TablaSimbolo;

public class Main {
    public static void main(String[] args) {
        Compilador compi;
        if (args.length == 0) {
            compi = new Compilador();
        }
        else {
            compi = new Compilador(args[0]);
        }
        if (compi.iniciar() == 0) {
            System.out.println("\n" +
                    "  ╔══════════════════════════════╗\n" +
                    "  ║   ✅  Parseo exitoso!!! 🎉   ║\n" +
                    "  ╚══════════════════════════════╝\n" +
                    "         (•_•)\n" +
                    "         <)   )╯  Todo salió bien!\n" +
                    "         /   \\\n");
            TablaSimbolo.getInstance().mostrar();
            ManejadorTerceto.getInstance().imprimir();
        } else {
            System.out.println("Fallo la compilacion");
        }
    }
}