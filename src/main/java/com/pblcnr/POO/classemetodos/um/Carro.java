package com.pblcnr.POO.classemetodos.um;

public class Carro {
    public String marca;
    public String modelo;
    public int ano;

    public void acelerar() {
        System.out.println("O carro está acelerando!");
    }

    public void frear() {
        System.out.println("O carro está freando!");
    }

    public void mostrarInfo() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Ano: " + ano);
    }
}
