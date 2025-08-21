package com.pblcnr.POO.construtores.dois;

public class Conta {
    private int numero;
    private String titular;
    private double saldo;

    public Conta(int numero, String titular) {
        this.numero = numero;
        this.titular = titular;
        saldo = 0.0;
    }

    public Conta(int numero, String titular, double saldo) {
        this(numero, titular);
        this.saldo = saldo;
    }

    public void depositar(double valor) {
        saldo += valor;
    }

    public void depositar(double valor, String descricao) {
        saldo += valor;
        System.out.println("Depósito: " + descricao + " - Valor: " + valor);
    }

    public void sacar(double valor) {
        if (valor <= saldo) {
            saldo -= valor;
        }
    }

    public void sacar(double valor, boolean taxaAdmin) {
        if (valor <= saldo && taxaAdmin) {
            saldo -= valor + 2;
        }
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        if (saldo < 0) {
            System.out.println("O valor do saldo não pode ser negativo.");
        } else {
            this.saldo = saldo;
        }
    }
}
