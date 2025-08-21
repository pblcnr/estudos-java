package com.pblcnr.POO.classemetodos.dois;

public class RetanguloMain {
    public static void main(String[] args) {
        Retangulo retangulo = new Retangulo();

        retangulo.largura = 5;
        retangulo.altura = 7;

        int area = retangulo.calcularArea();
        int perimetro = retangulo.calcularPerimetro();
        retangulo.exibirDimensoes();
        System.out.println(area);
        System.out.println(perimetro);
    }
}
