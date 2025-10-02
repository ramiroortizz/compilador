package main.compilador;

public class Token {
    private int token;
    private double valor;
    private String lexema;
    
    // Tokens especiales
    public static final int EOF = -1;
    public static final int IDENTIFICADOR = 256;
    public static final int ENTERO_I = 257;
    public static final int FLOAT_F = 258;
    public static final int CADENA = 259;
    public static final int FOR = 260;
    public static final int FROM = 261;
    public static final int TO = 262;
    public static final int LAMBDA = 263;
    public static final int TRUNC = 264;
    public static final int CR = 265;
    public static final int IGNORAR = 300; // \n, blanco o \t

    // Operadores
    public static final int MAS = '+';
    public static final int MENOS = '-';
    public static final int POR = '*';
    public static final int DIV = '/';
    public static final int ASIGN = '=';
    public static final int ASIGN_DOBLE = 270; // :=
    public static final int IGUAL = 271;       // ==
    public static final int DISTINTO = 272;    // =!
    public static final int MAYOR = '>';
    public static final int MENOR = '<';
    public static final int MAYOR_IGUAL = 273;  // >=
    public static final int MENOR_IGUAL = 274;  // <=
    public static final int FLECHA = 275;       // ->

    // Palabras reservadas mínimas
    public static final int IF = 280;
    public static final int ELSE = 281;
    public static final int ENDIF = 282;
    public static final int PRINT = 283;
    public static final int RETURN = 284;
    public static final int INT = 285;
    public static final int FLOAT = 286;
    public static final int VAR = 287;

    public Token(int token, double valor, String lexema){
        this.token = token;
        this.valor = valor;
        this.lexema = lexema;
    }
    public Token getCopia(){
        return new Token(token,valor,lexema);
    }
    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public int getToken() {
        return token;
    }

    public void setToken(int token) {
        this.token = token;
    }

    public String getLexema() {
        return lexema;
    }

    public void setLexema(String lexema) {
        this.lexema = lexema;
    }
    public String getNombreToken() {
        switch (token) {
            case IDENTIFICADOR: return "IDENTIFICADOR";
            case ENTERO_I: return "ENTERO_I";
            case FLOAT_F: return "FLOAT_F";
            case CADENA: return "CADENA";
            case FOR: return "FOR";
            case FROM: return "FROM";
            case TO: return "TO";
            case LAMBDA: return "LAMBDA";
            case TRUNC: return "TRUNC";
            case CR: return "CR";
            case MAS: return "MAS";
            case MENOS: return "MENOS";
            case POR: return "POR";
            case DIV: return "DIV";
            case ASIGN: return "ASIGN";
            case ASIGN_DOBLE: return "ASIGN_DOBLE";
            case IGUAL: return "IGUAL";
            case DISTINTO: return "DISTINTO";
            case MAYOR: return "MAYOR";
            case MENOR: return "MENOR";
            case MAYOR_IGUAL: return "MAYOR_IGUAL";
            case MENOR_IGUAL: return "MENOR_IGUAL";
            case FLECHA: return "FLECHA";
            case IF: return "IF";
            case ELSE: return "ELSE";
            case ENDIF: return "ENDIF";
            case PRINT: return "PRINT";
            case RETURN: return "RETURN";
            case INT: return "INT";
            case FLOAT: return "FLOAT";
            case VAR: return "VAR";
            case EOF: return "EOF";
            default: return "TOKEN_" + token;
        }
    }
}
