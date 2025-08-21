package com.pblcnr.POO.classemetodos.dois;

public class Retangulo {
    public int largura;
    public int altura;

    public int calcularArea() {
        return largura + altura;
    }

    public int calcularPerimetro() {
        return 2 * (largura + altura);
    }

    public void exibirDimensoes() {
        System.out.println("Altura: " + altura);
        System.out.println("Largura: " + largura);
    }
}
