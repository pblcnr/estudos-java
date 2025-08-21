package com.pblcnr.POO.associacao.tres;

public class Carro {
    private String marca;
    private String modelo;
    private int ano;
    private Motor motor;

    public Carro(String marca, String modelo, int ano) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        motor = null;
    }

    public Carro(String marca, String modelo, int ano, Motor motor) {
        this(marca, modelo, ano);
        this.motor = motor;
    }

    public void instalarMotor(Motor motor) {
        this.motor = motor;
    }

    public void instalarMotor(String tipo, int potencia, String combustivel) {
        motor.setTipo(tipo);
        motor.setPotencia(potencia);
        motor.setCombustivel(combustivel);
    }

    public void acelerar() {
        if (motor != null) {
            motor.acelerar();
        }
    }

    public void acelerar(int intensidade) {
        if (motor != null) {
            motor.acelerar(intensidade);
        }
    }

    public void exibeDados() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Ano: " + ano);
        System.out.println("Motor: " + motor.getTipo() + " - Potência: " + motor.getPotencia());
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        if (ano > 1900) {
            this.ano = ano;
        }
    }

    public Motor getMotor() {
        return motor;
    }

    public void setMotor(Motor motor) {
        this.motor = motor;
    }
}
