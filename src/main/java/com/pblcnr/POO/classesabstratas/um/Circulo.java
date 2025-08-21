package com.pblcnr.POO.classesabstratas.um;

public class Circulo extends Forma {
    private double raio;

    public Circulo(String cor, String nome, double raio) {
        super("Círculo", cor);
        this.raio = raio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * raio * raio;
    }

    @Override
    public double calcularPerimetro() {
        return 2 * Math.PI * raio;
    }

    public double calcularDiametro() {
        return raio * 2;
    }

    public double getRaio() {
        return raio;
    }

    public void setRaio(double raio) {
        if (raio > 0) {
            this.raio = raio;
        }
    }
}
