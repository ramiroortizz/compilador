package main.compilador;

public class Token {
    private int token;
    private double valor;
    private String lexema;
    private final int linea;
    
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

    public Token(int token, double valor, String lexema, int linea){
        this.token = token;
        this.valor = valor;
        this.lexema = lexema;
        this.linea = linea;
    }
    public Token getCopia(){
        return new Token(token,valor,lexema, linea);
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
    public int getLinea() {
        return linea;
    }
    public String getNombreToken() {
        return switch (token) {
            case IDENTIFICADOR -> "IDENTIFICADOR";
            case ENTERO_I -> "ENTERO_I";
            case FLOAT_F -> "FLOAT_F";
            case CADENA -> "CADENA";
            case FOR -> "FOR";
            case FROM -> "FROM";
            case TO -> "TO";
            case LAMBDA -> "LAMBDA";
            case TRUNC -> "TRUNC";
            case CR -> "CR";
            case MAS -> "MAS";
            case MENOS -> "MENOS";
            case POR -> "POR";
            case DIV -> "DIV";
            case ASIGN -> "ASIGN";
            case ASIGN_DOBLE -> "ASIGN_DOBLE";
            case IGUAL -> "IGUAL";
            case DISTINTO -> "DISTINTO";
            case MAYOR -> "MAYOR";
            case MENOR -> "MENOR";
            case MAYOR_IGUAL -> "MAYOR_IGUAL";
            case MENOR_IGUAL -> "MENOR_IGUAL";
            case FLECHA -> "FLECHA";
            case IF -> "IF";
            case ELSE -> "ELSE";
            case ENDIF -> "ENDIF";
            case PRINT -> "PRINT";
            case RETURN -> "RETURN";
            case INT -> "INT";
            case FLOAT -> "FLOAT";
            case VAR -> "VAR";
            case EOF -> "EOF";
            default -> "TOKEN_" + token;
        };
    }
}
