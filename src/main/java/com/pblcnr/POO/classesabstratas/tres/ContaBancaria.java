package com.pblcnr.POO.classesabstratas.tres;

public abstract class ContaBancaria {
    protected final String NUMERO;
    protected String titular;
    protected double saldo;
    protected StatusConta status;
    protected int quantidadeOperacoes;

    public ContaBancaria(String numero, String titular) {
        this.NUMERO = numero;
        this.titular = titular;
        saldo = 0;
        status = StatusConta.ATIVA;
        quantidadeOperacoes = 0;
    }

    public void depositar(double valor) {
        if (status != StatusConta.ATIVA) {
            System.out.println("Conta bloqueada/encerrada");
            return;
        }

        if (valor <= 0) {
            System.out.println("Valor inválido");
            return;
        }

        saldo += valor;
        quantidadeOperacoes++;
    }

    public abstract boolean sacar(double valor);

    public abstract double calcularTaxa();

    public void aplicarTaxa() {
        saldo -= calcularTaxa();
    }

    public void exibirExtrato() {
        System.out.println("Número da conta: " + getNUMERO());
        System.out.println("Titular: " + getTitular());
        System.out.println("Saldo: " + getSaldo());
        System.out.println("Status da conta: " + getStatus());
        System.out.println("Número de operações: " + getQuantidadeOperacoes());
    }

    public String getNUMERO() {
        return NUMERO;
    }

    public int getQuantidadeOperacoes() {
        return quantidadeOperacoes;
    }

    public double getSaldo() {
        return saldo;
    }

    public StatusConta getStatus() {
        return status;
    }

    public String getTitular() {
        return titular;
    }

    public void setQuantidadeOperacoes(int quantidadeOperacoes) {
        this.quantidadeOperacoes = quantidadeOperacoes;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void setStatus(StatusConta status) {
        this.status = status;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }
}
