package main;

import main.compilador.Compilador;

public class Main {
    public static void main(String[] args) {
        Compilador compi = new Compilador();
        if (compi.iniciar() == 0) {
            System.out.println("\n" +
                    "  ╔══════════════════════════════╗\n" +
                    "  ║   ✅  Parseo exitoso!!! 🎉   ║\n" +
                    "  ╚══════════════════════════════╝\n" +
                    "         (•_•)\n" +
                    "         <)   )╯  Todo salió bien!\n" +
                    "         /   \\\n");
        }
    }
}