package main;

import main.compilador.AnalizadorLexico;
import main.compilador.Compilador;
import main.compilador.Parser;
import main.compilador.TablaSimbolo;

public class Main {
    public static void main(String[] args) {
        Compilador compi = new Compilador();
        if (compi.iniciar() == 0){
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