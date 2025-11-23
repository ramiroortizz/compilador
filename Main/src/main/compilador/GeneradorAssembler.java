package main.compilador;

import main.utilidades.*;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.HashSet;
import java.util.Set;

public class GeneradorAssembler {
    private ManejadorTerceto manejadorTerceto = ManejadorTerceto.getInstance();
    private TablaSimbolo tablaSimbolo = TablaSimbolo.getInstance();
    private static GeneradorAssembler instance = null;

    // Variable para controlar en qué función estamos escribiendo (para el chequeo de recursión)
    private String funcionActual = "";

    private GeneradorAssembler() {}

    public static GeneradorAssembler getInstance() {
        if (instance == null) {
            instance = new GeneradorAssembler();
        }
        return instance;
    }

    public void generarCodigo() {
        try (FileWriter writer = new FileWriter("salida.asm")) {
            escribirEncabezado(writer);
            escribirSeccionData(writer);
            escribirSeccionCodigo(writer);
            System.out.println("Código assembler generado exitosamente en 'salida.asm'");
        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Error al escribir el archivo assembler.");
        }
    }

    private void escribirEncabezado(FileWriter writer) throws IOException {
        writer.write(".386\n");
        writer.write(".model flat, stdcall\n");
        writer.write("option casemap :none\n");

        // Includes básicos de Windows
        writer.write("include \\masm32\\include\\windows.inc\n");
        writer.write("include \\masm32\\include\\kernel32.inc\n");
        writer.write("include \\masm32\\include\\user32.inc\n");
        writer.write("includelib \\masm32\\lib\\kernel32.lib\n");
        writer.write("includelib \\masm32\\lib\\user32.lib\n");

        // Librería C para printf
        writer.write("include \\masm32\\include\\msvcrt.inc\n");
        writer.write("includelib \\masm32\\lib\\msvcrt.lib\n\n");
    }

    private void escribirSeccionData(FileWriter writer) throws IOException {
        writer.write(".DATA\n");

        // --- MENSAJES DE ERROR (Grupo 4) ---
        writer.write("_titulo_error DB \"Error de Ejecucion (Grupo 4)\", 0\n");
        writer.write("_err_div_cero DB \"Error: Division por cero\", 0\n");
        writer.write("_err_recursion DB \"Error: Recursion detectada en funcion\", 0\n");
        writer.write("_err_conv_loss DB \"Error: Perdida de informacion (Overflow) en conversion Float->Int\", 0\n");

        // --- CONSTANTES ---
        writer.write("_max_int_float REAL4 2147483647.0\n");
        writer.write("_min_int_float REAL4 -2147483648.0\n");

        // --- FORMATOS PRINTF ---
        writer.write("_formato_print_int DB \"%d\", 13, 10, 0\n");
        writer.write("_formato_print_str DB \"%s\", 13, 10, 0\n");

        // --- LITERALES STRING (PRINT) ---
        List<Terceto> tercetos = manejadorTerceto.getTercetos();
        for (Terceto t : tercetos) {
            String op = t.getOperador();
            if (("PRINT".equals(op) || "print".equals(op))) {
                if (t.getOperando1() instanceof OperandoString) {
                    String contenido = t.getOperando1().toString();
                    writer.write("_print_msg_" + t.getNumero() + " DB \"" + contenido + "\", 0\n");
                }
            }
        }

        writer.write("\n; --- Variables de Usuario ---\n");
        Map<String, EntradaTablaSimbolos> mapa = tablaSimbolo.getMapaSimbolos();

        for (Map.Entry<String, EntradaTablaSimbolos> entry : mapa.entrySet()) {
            EntradaTablaSimbolos entrada = entry.getValue();
            String lexema = entry.getKey();

            if ("variable".equals(entrada.getUso()) || "parametro".equals(entrada.getUso())) {
                String nombreVar = getNombreVariableASM(lexema);
                writer.write(nombreVar + " DD ?\n");
            }
            else if ("funcion".equals(entrada.getUso())) {
                String nombreFunc = entrada.getLexema().toString();
                writer.write("_flag_rec_" + nombreFunc + " DD 0\n");
            }
        }

        writer.write("\n; --- Variables Auxiliares ---\n");
        for (Terceto t : tercetos) {
            // Usamos DD (Double Word) que sirve tanto para enteros como para floats de 32 bits (REAL4)
            writer.write("@aux" + t.getNumero() + " DD ?\n");
        }
        writer.write("\n");
    }

    private void escribirSeccionCodigo(FileWriter writer) throws IOException {
        writer.write(".CODE\n");

        // Subrutinas de error
        generarRutinasError(writer);

        writer.write("start:\n");

        List<Terceto> listaTercetos = manejadorTerceto.getTercetos();

        for (Terceto t : listaTercetos) {
            int num = t.getNumero();
            String op = t.getOperador();
            Operando op1 = t.getOperando1();
            Operando op2 = t.getOperando2();

            writer.write("Label" + num + ":\n");

            String asmOp1 = getNombreOperando(op1);
            String asmOp2 = getNombreOperando(op2);
            String auxDestino = "@aux" + num;

            writer.write("; Terceto " + num + ": " + op + " (" + (esFloat(t) ? "Float" : "Int") + ")\n");

            switch (op) {
                // ------------------------------------------------
                // ARITMÉTICA (HÍBRIDA INT/FLOAT)
                // ------------------------------------------------
                case "+":
                    if (esFloat(t)) {
                        generarAritmeticaFloat(writer, "FADD", asmOp1, asmOp2, auxDestino);
                    } else {
                        writer.write("MOV EAX, " + asmOp1 + "\n");
                        writer.write("ADD EAX, " + asmOp2 + "\n");
                        writer.write("MOV " + auxDestino + ", EAX\n");
                    }
                    break;
                case "-":
                    if (esFloat(t)) {
                        generarAritmeticaFloat(writer, "FSUB", asmOp1, asmOp2, auxDestino);
                    } else {
                        writer.write("MOV EAX, " + asmOp1 + "\n");
                        writer.write("SUB EAX, " + asmOp2 + "\n");
                        writer.write("MOV " + auxDestino + ", EAX\n");
                    }
                    break;
                case "*":
                    if (esFloat(t)) {
                        generarAritmeticaFloat(writer, "FMUL", asmOp1, asmOp2, auxDestino);
                    } else {
                        writer.write("MOV EAX, " + asmOp1 + "\n");
                        writer.write("IMUL EAX, " + asmOp2 + "\n");
                        writer.write("MOV " + auxDestino + ", EAX\n");
                    }
                    break;

                // --- División con Chequeo de Cero [cite: 16] ---
                case "/":
                    if (esFloat(t)) {
                        // División Float
                        writer.write("FLD " + asmOp1 + "\n"); // Carga dividendo
                        // Verificar Cero Float es complejo (FTST), para simplificar en TP:
                        // Si op2 es literal "0.0", salta el compilador. En runtime:
                        writer.write("FLD " + asmOp2 + "\n"); // Carga divisor
                        writer.write("FTST\n");               // Compara divisor con 0.0
                        writer.write("FNSTSW AX\n");          // Guarda flags
                        writer.write("SAHF\n");
                        writer.write("JE ErrorDivCero\n");    // Si es 0.0, error
                        // Si no es cero, operamos.
                        // Ojo: Pila tiene: ST(0)=Divisor, ST(1)=Dividendo
                        writer.write("FSTP ST(0)\n");         // Sacamos el divisor de prueba de la pila

                        writer.write("FDIV " + asmOp2 + "\n"); // Dividimos ST(0) (que es asmOp1) por op2
                        writer.write("FSTP " + auxDestino + "\n");
                    } else {
                        // División Entera
                        writer.write("MOV EAX, " + asmOp1 + "\n");
                        writer.write("CMP " + asmOp2 + ", 0\n"); // Chequeo divisor
                        writer.write("JE ErrorDivCero\n");

                        writer.write("CDQ\n");
                        writer.write("MOV EBX, " + asmOp2 + "\n");
                        writer.write("IDIV EBX\n");
                        writer.write("MOV " + auxDestino + ", EAX\n");
                    }
                    break;

                // ------------------------------------------------
                // ASIGNACIÓN
                // ------------------------------------------------
                case ":=":
                case "=":
                    // Asignación simple mueve 32 bits (sirve para int y float)
                    writer.write("MOV EAX, " + asmOp2 + "\n");
                    writer.write("MOV " + asmOp1 + ", EAX\n");
                    writer.write("MOV " + auxDestino + ", EAX\n");
                    break;

                // ------------------------------------------------
                // CONVERSIÓN (TRUNC) - Chequeo G [cite: 36]
                // ------------------------------------------------
                case "TRUNC":
                case "trunc":
                    // op1 es float. Usamos FPU.
                    writer.write("FLD " + asmOp1 + "\n");

                    // Chequeo overflow positivo
                    writer.write("FCOM _max_int_float\n");
                    writer.write("FSTSW AX\n");
                    writer.write("SAHF\n");
                    writer.write("JA ErrorConvLoss\n");

                    // Chequeo overflow negativo
                    writer.write("FCOM _min_int_float\n");
                    writer.write("FSTSW AX\n");
                    writer.write("SAHF\n");
                    writer.write("JB ErrorConvLoss\n");

                    // Convertir y guardar
                    writer.write("FISTP " + auxDestino + "\n");
                    break;

                // ------------------------------------------------
                // IMPRESIÓN (PRINT)
                // ------------------------------------------------
                case "PRINT":
                case "print":
                    if (op1 instanceof OperandoString) {
                        writer.write("invoke crt_printf, addr _formato_print_str, addr _print_msg_" + num + "\n");
                    } else {
                        // Imprimir entero (o resultado de trunc)
                        writer.write("invoke crt_printf, addr _formato_print_int, " + asmOp1 + "\n");
                    }
                    break;

                // ------------------------------------------------
                // CONTROL DE FLUJO
                // ------------------------------------------------
                case "BI":
                    writer.write("JMP " + obtenerEtiquetaSalto(op1) + "\n");
                    break;
                case "BF":
                    writer.write("MOV EAX, " + asmOp1 + "\n");
                    writer.write("CMP EAX, 0\n");
                    writer.write("JE " + obtenerEtiquetaSalto(op2) + "\n");
                    break;

                case ">": case "<": case ">=": case "<=": case "==": case "!=":
                    escribirComparacion(writer, op, asmOp1, asmOp2, auxDestino, num);
                    break;

                // ------------------------------------------------
                // FUNCIONES Y RETORNO
                // ------------------------------------------------
                case "CALL":
                case "CALL_lambda":
                    writer.write("CALL " + asmOp1 + "\n");
                    writer.write("MOV " + auxDestino + ", EAX\n");
                    break;

                case "RETURN":
                    // Limpiar flag de recursión (Chequeo H [cite: 40])
                    if (!funcionActual.isEmpty()) {
                        writer.write("MOV _flag_rec_" + funcionActual + ", 0\n");
                    }
                    if (op1 != null) {
                        writer.write("MOV EAX, " + asmOp1 + "\n");
                    }
                    writer.write("RET\n");
                    break;

                default:
                    // INICIO DE FUNCIÓN (Chequeo H [cite: 40])
                    if (!esOperadorReservado(op) && !op.endsWith("_END")) {
                        funcionActual = op;
                        writer.write(op + " PROC\n");

                        writer.write("CMP _flag_rec_" + op + ", 1\n");
                        writer.write("JE ErrorRecursion\n");
                        writer.write("MOV _flag_rec_" + op + ", 1\n");
                    }
                    else if (op.endsWith("_END")) {
                        writer.write("; --- Fin Bloque " + op + " ---\n");
                    }
                    break;
            }
            writer.write("\n");
        }

        writer.write("invoke ExitProcess, 0\n");
        writer.write("end start\n");
    }

    // --- MÉTODOS AUXILIARES ---

    // Detecta si hay que usar aritmética flotante
    private boolean esFloat(Terceto t) {
        if ("float".equalsIgnoreCase(t.getTipo())) return true;
        // Si el tipo es null, miramos si los operandos parecen float (tienen punto)
        String s1 = t.getOperando1() != null ? t.getOperando1().toString() : "";
        String s2 = t.getOperando2() != null ? t.getOperando2().toString() : "";
        return s1.contains(".") || s2.contains(".");
    }

    private void generarAritmeticaFloat(FileWriter writer, String instruccion, String op1, String op2, String destino) throws IOException {
        writer.write("FLD " + op1 + "\n");      // Carga op1 al tope de la pila
        writer.write(instruccion + " " + op2 + "\n"); // Opera (FADD, FSUB, etc) con op2
        writer.write("FSTP " + destino + "\n"); // Guarda resultado y limpia pila
    }

    private void generarRutinasError(FileWriter writer) throws IOException {
        writer.write("ErrorDivCero:\n");
        writer.write("invoke MessageBox, NULL, addr _err_div_cero, addr _titulo_error, MB_OK\n");
        writer.write("invoke ExitProcess, 1\n\n");

        writer.write("ErrorRecursion:\n");
        writer.write("invoke MessageBox, NULL, addr _err_recursion, addr _titulo_error, MB_OK\n");
        writer.write("invoke ExitProcess, 1\n\n");

        writer.write("ErrorConvLoss:\n");
        writer.write("invoke MessageBox, NULL, addr _err_conv_loss, addr _titulo_error, MB_OK\n");
        writer.write("invoke ExitProcess, 1\n\n");
    }

    private void escribirComparacion(FileWriter writer, String op, String op1, String op2, String dest, int num) throws IOException {
        // Nota: Las comparaciones de floats son más complejas (FCOM).
        // Asumo comparaciones enteras según tu requerimiento de "variables enteras".
        writer.write("MOV EAX, " + op1 + "\n");
        writer.write("CMP EAX, " + op2 + "\n");
        String jump = "";
        switch(op) {
            case ">": jump = "JG"; break;
            case "<": jump = "JL"; break;
            case ">=": jump = "JGE"; break;
            case "<=": jump = "JLE"; break;
            case "==": jump = "JE"; break;
            case "!=": jump = "JNE"; break;
        }
        String trueLbl = "True" + num;
        String endLbl = "EndComp" + num;
        writer.write(jump + " " + trueLbl + "\n");
        writer.write("MOV EAX, 0\n");
        writer.write("JMP " + endLbl + "\n");
        writer.write(trueLbl + ":\n");
        writer.write("MOV EAX, 1\n");
        writer.write(endLbl + ":\n");
        writer.write("MOV " + dest + ", EAX\n");
    }

    private String getNombreOperando(Operando op) {
        if (op == null) return "0";
        if (op instanceof OperandoTerceto) return "@aux" + ((OperandoTerceto) op).getId();
        if (op instanceof OperandoPuntero) {
            EntradaTablaSimbolos e = ((OperandoPuntero) op).referencia;
            if ("constante".equals(e.getUso())) return e.getStringValor();
            return getNombreVariableASM(e.getStringValor());
        }
        return op.toString();
    }

    private String getNombreVariableASM(String nombre) {
        return "_" + nombre.replaceAll("[:.]", "_");
    }

    private String obtenerEtiquetaSalto(Operando op) {
        if (op instanceof OperandoTerceto) return "Label" + ((OperandoTerceto) op).getId();
        return "Label" + op.toString().replaceAll("[\\[\\]]", "");
    }

    private boolean esOperadorReservado(String op) {
        return op.matches("[+\\-*/<>=!:]+|BI|BF|CALL|RETURN|PRINT|print|TRUNC|trunc|CALL_lambda");
    }
}