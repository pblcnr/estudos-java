package com.pblcnr.POO.classesabstratas.um;

public abstract class Forma {
    protected String cor;
    protected final String nome;

    public Forma(String nome, String cor) {
        this.nome = nome;
        this.cor = cor;
    }

    public abstract double calcularArea();

    public abstract double calcularPerimetro();

    public void exibirInfo() {
        System.out.println("Forma: " + nome);
        System.out.println("Cor: " + cor);
        System.out.println("Área: " + calcularArea());
        System.out.println("Perímetro: " + calcularPerimetro());
    }

    public String getCor() {
        return cor;
    }

    public String getNome() {
        return nome;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }
}
