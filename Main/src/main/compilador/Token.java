package main.compilador;

public class Token {
    private int token;
    private double valor;
    private String lexema;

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
}
