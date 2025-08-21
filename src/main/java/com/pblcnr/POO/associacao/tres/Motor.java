package com.pblcnr.POO.associacao.tres;

public class Motor {
    private String tipo;
    private int potencia;
    private String combustivel;

    public Motor(String tipo, int potencia, String combustivel) {
        this.tipo = tipo;
        this.potencia = potencia;
        this.combustivel = combustivel;
    }

    public void acelerar() {
        System.out.println("Motor: " + tipo + " acelerando!");
    }

    public void acelerar(int intensidade) {
        System.out.println("Motor " + tipo + " acelerando a " + intensidade + "%!");
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getPotencia() {
        return potencia;
    }

    public void setPotencia(int potencia) {
        if (potencia > 0) {
            this.potencia = potencia;
        }
    }

    public String getCombustivel() {
        return combustivel;
    }

    public void setCombustivel(String combustivel) {
        this.combustivel = combustivel;
    }
}
