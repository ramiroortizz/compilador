package main.compilador;

import main.utilidades.*;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Stack;

public class GeneradorAssembler {
    private ManejadorTerceto manejadorTerceto = ManejadorTerceto.getInstance();
    private TablaSimbolo tablaSimbolo = TablaSimbolo.getInstance();
    private static GeneradorAssembler instance = null;

    // Pila para controlar etiquetas de salto al definir funciones dentro del flujo
    private Stack<String> pilaEtiquetasFinFuncion = new Stack<>();
    private String funcionActual = "";

    private GeneradorAssembler() {}

    public static GeneradorAssembler getInstance() {
        if (instance == null) {
            instance = new GeneradorAssembler();
        }
        return instance;
    }

    public void generarCodigo() {
        System.out.println(">>> INICIANDO GENERACIÓN DE CÓDIGO ASSEMBLER <<<");
        try (FileWriter writer = new FileWriter("salida.asm")) {
            escribirEncabezado(writer);
            escribirSeccionData(writer);
            escribirSeccionCodigo(writer);
            System.out.println(">>> ÉXITO: Archivo 'salida.asm' generado correctamente. <<<");
            System.out.println("Para ejecutarlo con MessageBox (GUI), usa MASM32:");
            System.out.println("1. \\masm32\\bin\\ml /c /Zd /coff salida.asm");
            System.out.println("2. \\masm32\\bin\\Link /SUBSYSTEM:WINDOWS salida.obj"); // Nota: SUBSYSTEM:WINDOWS es mejor para MessageBox, pero CONSOLE funciona igual
            System.out.println("3. salida.exe");
        } catch (IOException e) {
            e.printStackTrace();
            System.err.println(">>> ERROR CRÍTICO al escribir el archivo assembler.");
        }
    }

    private void escribirEncabezado(FileWriter writer) throws IOException {
        System.out.println("Generando encabezado y directivas...");
        writer.write(".386\n");
        writer.write(".model flat, stdcall\n");
        writer.write("option casemap :none\n");
        writer.write("include \\masm32\\include\\windows.inc\n");
        writer.write("include \\masm32\\include\\kernel32.inc\n");
        writer.write("include \\masm32\\include\\user32.inc\n");
        writer.write("includelib \\masm32\\lib\\kernel32.lib\n");
        writer.write("includelib \\masm32\\lib\\user32.lib\n");
        writer.write("include \\masm32\\include\\msvcrt.inc\n");
        writer.write("includelib \\masm32\\lib\\msvcrt.lib\n\n");
    }

    private void escribirSeccionData(FileWriter writer) throws IOException {
        System.out.println("Generando sección .DATA...");
        writer.write(".DATA\n");

        // Mensajes de error y constantes del sistema
        writer.write("_titulo_error DB \"Error de Ejecucion (Grupo 4)\", 0\n");
        writer.write("_err_div_cero DB \"Error: Division por cero\", 0\n");
        writer.write("_err_recursion DB \"Error: Recursion detectada en funcion\", 0\n");
        writer.write("_err_conv_loss DB \"Error: Perdida de informacion (Overflow) en conversion Float->Int\", 0\n");
        writer.write("_max_int_float REAL4 32767.0\n");
        writer.write("_min_int_float REAL4 -32768.0\n");

        // --- NUEVO: Constantes para MessageBox ---
        writer.write("_titulo_ventana DB \"Salida del Programa\", 0\n");
        writer.write("_buffer_conversion DB 64 DUP(0)\n"); // Buffer temporal para convertir numeros a string

        // Formatos para conversión (sprintf)
        writer.write("_formato_print_int DB \"%d\", 0\n");
        writer.write("_formato_print_float DB \"%f\", 0\n");
        writer.write("_formato_print_str DB \"%s\", 0\n");

        // --- Literales String del código fuente ---
        List<Terceto> tercetos = manejadorTerceto.getTercetos();
        for (Terceto t : tercetos) {
            String op = t.getOperador();
            if (("PRINT".equalsIgnoreCase(op))) {
                if (t.getOperando1() instanceof OperandoString) {
                    String contenido = t.getOperando1().toString();
                    contenido = contenido.replace("\"", ""); // Limpiar comillas
                    // Definimos una variable única para este string
                    String labelMsg = "_print_msg_" + t.getNumero();
                    writer.write(labelMsg + " DB \"" + contenido + "\", 0\n");
                    System.out.println("   -> String detectado para impresión: " + labelMsg + " = \"" + contenido + "\"");
                }
            }
        }

        writer.write("\n; --- Variables de Usuario ---\n");
        Map<String, EntradaTablaSimbolos> mapa = tablaSimbolo.getMapaSimbolos();
        for (Map.Entry<String, EntradaTablaSimbolos> entry : mapa.entrySet()) {
            EntradaTablaSimbolos entrada = entry.getValue();
            String lexema = entry.getKey();

            // Solo generamos variables, parametros y constantes
            if ("variable".equals(entrada.getUso()) || "parametro".equals(entrada.getUso()) || "constante".equals(entrada.getUso())) {
                String nombreVar = getNombreVariableASM(lexema);

                if ("constante".equals(entrada.getUso())) {
                    if ("float".equals(entrada.getTipo())) {
                        writer.write(nombreVar + " REAL4 " + entrada.getLexema().toString() + "\n");
                        System.out.println("   -> Constante Float: " + nombreVar + " = " + entrada.getLexema());
                    } else {
                        writer.write(nombreVar + " DD " + entrada.getLexema().toString() + "\n");
                        System.out.println("   -> Constante Int: " + nombreVar + " = " + entrada.getLexema());
                    }
                } else {
                    // Variables no inicializadas
                    writer.write(nombreVar + " DD ?\n");
                    System.out.println("   -> Variable declarada: " + nombreVar + " (" + entrada.getTipo() + ")");
                }
            }
        }

        // --- Flags de Recursión ---
        writer.write("\n; --- Flags de Recursion ---\n");
        for (Terceto t : tercetos) {
            String op = t.getOperador();
            // Evitamos generar flags para palabras reservadas o return
            if (!esOperadorReservado(op) && !op.endsWith("_END") && !op.equalsIgnoreCase("return")) {
                String nombreReal = buscarNombreRealEnTabla(op);
                String nombreFlag = "_flag_rec_" + getNombreVariableASM(nombreReal);
                writer.write(nombreFlag + " DD 0\n");
            }
        }

        writer.write("\n; --- Variables Auxiliares ---\n");
        for (Terceto t : tercetos) {
            writer.write("@aux" + t.getNumero() + " DD ?\n");
        }
        writer.write("\n");
    }

    private void escribirSeccionCodigo(FileWriter writer) throws IOException {
        System.out.println("Generando sección .CODE...");
        writer.write(".CODE\n");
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

            writer.write("; Terceto " + num + ": " + op + "\n");
            System.out.println("   [T" + num + "] Generando instrucción: " + op + " (" + asmOp1 + ", " + asmOp2 + ")");

            switch (op.toUpperCase()) {
                case "+":
                case "-":
                case "*":
                case "/":
                    if (esFloat(t)) {
                        System.out.println("      (Operación aritmética FLOTANTE)");
                        generarAritmeticaFloatMixta(writer, op, asmOp1, asmOp2, auxDestino, t);
                    } else {
                        if (op.equals("/")) {
                            writer.write("MOV EAX, " + asmOp1 + "\n");
                            writer.write("CMP " + asmOp2 + ", 0\n"); // Chequeo div por cero
                            writer.write("JE ErrorDivCero\n");
                            writer.write("CDQ\n"); // Extensión de signo para división
                            writer.write("MOV EBX, " + asmOp2 + "\n");
                            writer.write("IDIV EBX\n");
                            writer.write("MOV " + auxDestino + ", EAX\n");
                        } else {
                            writer.write("MOV EAX, " + asmOp1 + "\n");
                            String inst = "";
                            if (op.equals("+")) inst = "ADD";
                            if (op.equals("-")) inst = "SUB";
                            if (op.equals("*")) inst = "IMUL";
                            writer.write(inst + " EAX, " + asmOp2 + "\n");
                            writer.write("MOV " + auxDestino + ", EAX\n");
                        }
                    }
                    break;
            case "REQ_PARAM": writer.write("MOV " + asmOp1 + ", EAX\n");
                                    break;
                                    //agarra el valor que viene del registro y lo guarda en la variable
                case ":=":
                case "=":
                    if (t.getOperando2() instanceof OperandoTerceto) {
                        int idTercetoOrigen = ((OperandoTerceto) t.getOperando2()).getId();
                        Terceto tOrigen = manejadorTerceto.getTerceto(idTercetoOrigen);

                        // VERIFICAMOS SI EL TERCETO ORIGEN ES UNA DEFINICIÓN DE LAMBDA
                        String opOrigen = tOrigen.getOperador();
                        if (opOrigen.startsWith("lambda")){
                            System.out.println("      (Asignación de Dirección de Lambda -> OFFSET " + opOrigen + ")");

                            // Buscamos el nombre real para ASM (ej: _lambda_1)
                            String nombreAsm = getNombreVariableASM(opOrigen);

                            // IMPORTANTE: Usamos OFFSET para obtener la dirección de memoria de la etiqueta
                            writer.write("MOV EAX, OFFSET " + nombreAsm + "\n");
                        } else {
                            System.out.println("      (Asignación de Puntero a Función/Lambda -> OFFSET Label" + idTercetoOrigen + ")");
                            writer.write("MOV EAX, @aux" + ((OperandoTerceto) t.getOperando2()).getId() + "\n");
                        }
                    } else {
                        writer.write("MOV EAX, " + asmOp2 + "\n");
                    }
                    writer.write("MOV " + asmOp1 + ", EAX\n");
                    writer.write("MOV " + auxDestino + ", EAX\n");
                    break;

                case "TRUNC":
                    writer.write("FLD " + asmOp1 + "\n");
                    writer.write("FCOM _max_int_float\n");
                    writer.write("FSTSW AX\n");
                    writer.write("SAHF\n");
                    writer.write("JA ErrorConvLoss\n");
                    writer.write("FCOM _min_int_float\n");
                    writer.write("FSTSW AX\n");
                    writer.write("SAHF\n");
                    writer.write("JB ErrorConvLoss\n");
                    writer.write("FISTP " + auxDestino + "\n");
                    break;

                case "PRINT":
                    // --- MODIFICACION: Usar MessageBox en lugar de printf ---

                    // 1. Caso STRING: Imprime directo el mensaje guardado
                    if (op1 instanceof OperandoString) {
                        writer.write("invoke MessageBox, NULL, addr _print_msg_" + num + ", addr _titulo_ventana, MB_OK\n");
                    }

                    // 2. Caso FLOAT: Convierte a string usando sprintf y muestra MessageBox
                    else if (esOperandoFloat(op1)) {
                        System.out.println("      (Print Float -> MessageBox conversion)");

                        // Conversión de Float a String en _buffer_conversion
                        writer.write("FLD " + asmOp1 + "\n");             // Cargar float (32 bits)
                        writer.write("SUB ESP, 8\n");                     // Espacio para double
                        writer.write("FSTP QWORD PTR [ESP]\n");           // Guardar como Double
                        writer.write("PUSH OFFSET _formato_print_float\n");
                        writer.write("PUSH OFFSET _buffer_conversion\n"); // Buffer destino
                        writer.write("CALL crt_sprintf\n");               // Escribe en buffer
                        writer.write("ADD ESP, 16\n");                    // Limpiar pila (8+4+4)

                        // Mostrar Mensaje
                        writer.write("invoke MessageBox, NULL, addr _buffer_conversion, addr _titulo_ventana, MB_OK\n");
                    }

                    // 3. Caso ENTERO: Convierte a string y muestra MessageBox
                    else {
                        // Conversión de Int a String
                        writer.write("invoke crt_sprintf, addr _buffer_conversion, addr _formato_print_int, " + asmOp1 + "\n");
                        // Mostrar Mensaje
                        writer.write("invoke MessageBox, NULL, addr _buffer_conversion, addr _titulo_ventana, MB_OK\n");
                    }
                    break;

                case "BI":
                    writer.write("JMP " + obtenerEtiquetaSalto(op1) + "\n");
                    break;

                case "BF":
                    writer.write("MOV EAX, " + asmOp1 + "\n");
                    writer.write("CMP EAX, 0\n");
                    writer.write("JE " + obtenerEtiquetaSalto(op2) + "\n");
                    break;

                case ">": case "<": case ">=": case "<=": case "==": case "!=":
                    if (esFloat(t)) {
                        escribirComparacionFloat(writer, op, asmOp1, asmOp2, auxDestino, num);
                    } else {
                        escribirComparacionEntera(writer, op, asmOp1, asmOp2, auxDestino, num);
                    }
                    break;

                case "CALL":
                    writer.write("CALL " + asmOp1 + "\n");
                    writer.write("MOV " + auxDestino + ", EAX\n");
                    break;
                case "CALL_LAMBDA":
                    // op1: variable que tiene la dirección (puntero a función)
                    // op2: argumento real (valor a pasar)

                    // 1. Cargar el argumento en EAX antes de saltar
                    writer.write("MOV EAX, " + asmOp2 + "\n");

                    // 2. Realizar la llamada a la dirección guardada en la variable (op1)
                    writer.write("CALL " + asmOp1 + "\n");

                    // 3. Guardar el retorno (si lo hubiera)
                    writer.write("MOV " + auxDestino + ", EAX\n");
                    break;

                case "RETURN":
                    if (!funcionActual.isEmpty()) {
                        String nombreFuncASM = getNombreVariableASM(funcionActual);
                        writer.write("MOV _flag_rec_" + nombreFuncASM + ", 0\n");
                    }
                    if (op1 != null) {
                        writer.write("MOV EAX, " + asmOp1 + "\n");
                    }
                    writer.write("RET\n");
                    break;

                default:
                    if (op.endsWith("_END")) {
                        writer.write("RET\n");
                        String rawName = op.substring(0, op.length() - 4);
                        if (rawName.startsWith("lamda")) rawName = rawName.replace("lamda", "lambda");

                        String nombreReal = buscarNombreRealEnTabla(rawName);
                        String nombreASM = getNombreVariableASM(nombreReal);

                        writer.write(nombreASM + " ENDP\n");
                        if (!pilaEtiquetasFinFuncion.isEmpty()) {
                            writer.write(pilaEtiquetasFinFuncion.pop() + ":\n");
                        }
                        System.out.println("      (Fin de función/lambda: " + nombreReal + ")");
                        funcionActual = "";
                    }
                    else if (!esOperadorReservado(op)) {
                        String nombreBase = op.startsWith("lamda") ? op.replace("lamda", "lambda") : op;
                        String nombreReal = buscarNombreRealEnTabla(nombreBase);
                        String nombreASM = getNombreVariableASM(nombreReal);

                        funcionActual = nombreReal;

                        String etiquetaSalto = "SkipFunc" + num;
                        pilaEtiquetasFinFuncion.push(etiquetaSalto);
                        writer.write("JMP " + etiquetaSalto + "\n");

                        writer.write(nombreASM + " PROC\n");
                        writer.write("CMP _flag_rec_" + nombreASM + ", 1\n");
                        writer.write("JE ErrorRecursion\n");
                        writer.write("MOV _flag_rec_" + nombreASM + ", 1\n");

                        System.out.println("      (Inicio de función: " + nombreReal + " -> " + nombreASM + ")");
                    }
                    break;
            }
            writer.write("\n");
        }
        writer.write("Label" + manejadorTerceto.getProx() + ":\n");
        writer.write("invoke ExitProcess, 0\n");
        writer.write("end start\n");
    }

    // --- MÉTODOS AUXILIARES ---

    private boolean esFloat(Terceto t) {
        // 1. Si el tipo ya viene definido por el analizador semántico
        if ("float".equalsIgnoreCase(t.getTipo())) return true;

        // 2. EXCEPCIÓN: TRUNC siempre devuelve INTEGER, sin importar sus operandos.
        // Esto evita que la siguiente operación crea que sigue trabajando con floats.
        if ("TRUNC".equalsIgnoreCase(t.getOperador())) return false;

        // 3. Propagación: Si alguno de los operandos es float, el resultado es float
        // (Esto es válido para +, -, *, /, pero NO para conversiones como TRUNC)
        if (esOperandoFloat(t.getOperando1()) || esOperandoFloat(t.getOperando2())) return true;

        // 4. Verificación de literales string (tu lógica original)
        String s1 = t.getOperando1() != null ? t.getOperando1().toString() : "";
        String s2 = t.getOperando2() != null ? t.getOperando2().toString() : "";
        return s1.contains(".") || s2.contains(".");
    }

    private boolean esOperandoFloat(Operando op) {
        if (op instanceof OperandoPuntero) {
            EntradaTablaSimbolos e = ((OperandoPuntero) op).referencia;
            if (e != null && "float".equalsIgnoreCase(e.getTipo())) return true;
            String nombreReal = buscarNombreRealEnTabla(e.getLexema().toString());
            EntradaTablaSimbolos e2 = tablaSimbolo.getMapaSimbolos().get(nombreReal);
            return e2 != null && "float".equalsIgnoreCase(e2.getTipo());
        }
        if (op instanceof OperandoTerceto) {
            int idTerceto = ((OperandoTerceto) op).getId();
            Terceto t = manejadorTerceto.getTerceto(idTerceto);
            // Si el terceto anterior tiene tipo float explícito o recursivamente es float
            return "float".equalsIgnoreCase(t.getTipo()) || esFloat(t);
        }
        return op != null && op.toString().contains(".");
    }

    private boolean esVariableEntera(Operando op) {
        if (op instanceof OperandoPuntero) {
            EntradaTablaSimbolos e = ((OperandoPuntero) op).referencia;
            String nombre = buscarNombreRealEnTabla(e.getLexema().toString());
            EntradaTablaSimbolos real = tablaSimbolo.getMapaSimbolos().get(nombre);
            return real != null && "int".equalsIgnoreCase(real.getTipo());
        }

        // 2. NUEVO: Check Tercetos anteriores
        if (op instanceof OperandoTerceto) {
            int id = ((OperandoTerceto) op).getId();
            Terceto t = manejadorTerceto.getTerceto(id);
            // Es entero si NO es float
            return !esFloat(t);
        }

        // 3. Literales y Auxiliares por defecto (Lógica ajustada)
        // Si tiene punto, no es entero. Si es @aux (y no cayó en el if anterior), asumimos float por seguridad,
        // pero el caso OperandoTerceto arriba debería capturar todos los @aux reales.
        if (op != null && op.toString().contains(".")) return false;

        return true;
    }

    private void generarAritmeticaFloatMixta(FileWriter writer, String op, String op1, String op2, String destino, Terceto t) throws IOException {
        if (esVariableEntera(t.getOperando1())) {
            writer.write("FILD " + op1 + "\n");
        } else {
            writer.write("FLD " + op1 + "\n");
        }
        if (esVariableEntera(t.getOperando2())) {
            writer.write("FILD " + op2 + "\n");
        } else {
            writer.write("FLD " + op2 + "\n");
        }
        switch (op) {
            case "+": writer.write("FADD\n"); break;
            case "-": writer.write("FSUB\n"); break;
            case "*": writer.write("FMUL\n"); break;
            case "/":
                writer.write("FTST\n");
                writer.write("FNSTSW AX\n");
                writer.write("SAHF\n");
                writer.write("JE ErrorDivCero\n");
                writer.write("FDIV\n");
                break;
        }
        writer.write("FSTP " + destino + "\n");
    }

    private void escribirComparacionEntera(FileWriter writer, String op, String op1, String op2, String dest, int num) throws IOException {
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
        escribirBloqueComparacion(writer, jump, dest, num);
    }

    private void escribirComparacionFloat(FileWriter writer, String op, String op1, String op2, String dest, int num) throws IOException {
        writer.write("FLD " + op1 + "\n");
        writer.write("FCOMP " + op2 + "\n");
        writer.write("FSTSW AX\n");
        writer.write("SAHF\n");
        String jump = "";
        switch(op) {
            case ">": jump = "JA"; break;
            case "<": jump = "JB"; break;
            case ">=": jump = "JAE"; break;
            case "<=": jump = "JBE"; break;
            case "==": jump = "JE"; break;
            case "!=": jump = "JNE"; break;
        }
        escribirBloqueComparacion(writer, jump, dest, num);
    }

    private void escribirBloqueComparacion(FileWriter writer, String jump, String dest, int num) throws IOException {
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

    private String getNombreOperando(Operando op) {
        if (op == null) return "0";
        if (op instanceof OperandoTerceto) return "@aux" + ((OperandoTerceto) op).getId();
        if (op instanceof OperandoPuntero) {
            EntradaTablaSimbolos e = ((OperandoPuntero) op).referencia;
            for(Map.Entry<String, EntradaTablaSimbolos> entry : tablaSimbolo.getMapaSimbolos().entrySet()) {
                if(entry.getValue() == e) {
                    return getNombreVariableASM(entry.getKey());
                }
            }
            String nombreSimple = e.getLexema().toString();
            String nombreScopeado = buscarNombreRealEnTabla(nombreSimple);
            return getNombreVariableASM(nombreScopeado);
        }
        return op.toString();
    }

    private String buscarNombreRealEnTabla(String lexemaSimple) {
        if (tablaSimbolo.getMapaSimbolos().containsKey(lexemaSimple)) return lexemaSimple;
        for (String key : tablaSimbolo.getMapaSimbolos().keySet()) {
            if (key.startsWith(lexemaSimple + ":")) {
                return key;
            }
        }
        return lexemaSimple;
    }

    private String getNombreVariableASM(String nombre) {
        return "_" + nombre.replaceAll("[:.\\-]", "_");
    }

    private String obtenerEtiquetaSalto(Operando op) {
        if (op instanceof OperandoTerceto) return "Label" + ((OperandoTerceto) op).getId();
        return "Label" + op.toString().replaceAll("[\\[\\]]", "");
    }

    private boolean esOperadorReservado(String op) {
        return op.matches("[+\\-*/<>=!:]+|BI|BF|CALL|RETURN|return|PRINT|print|TRUNC|trunc|CALL_lambda|CALL_LAMBDA|REQ_PARAM");
    }
}