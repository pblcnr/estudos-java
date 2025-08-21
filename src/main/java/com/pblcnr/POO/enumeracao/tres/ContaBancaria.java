package com.pblcnr.POO.enumeracao.tres;

public abstract class ContaBancaria {
    protected final String numero;
    protected String titular;
    protected double saldo;
    protected TipoConta tipo;
    protected StatusConta status;

    public ContaBancaria(String numero, String titular, TipoConta tipo) {
        this.numero = numero;
        this.titular = titular;
        this.tipo = tipo;
        saldo = 0.0;
        status = StatusConta.ATIVA;
    }

    public final void depositar(double valor) {
        if (status != StatusConta.ATIVA) {
            System.out.println("Conta não está ativa.");
        } else if (valor <= 0) {
            System.out.println("Valor deve ser positivo.");
        } else {
            saldo += valor;
        }
    }

    public abstract void sacar(double valor);

    public final void bloquearConta() {
        setStatus(StatusConta.BLOQUEADA);
    }

    public final void desbloquearConta() {
        setStatus(StatusConta.ATIVA);
    }

    public String getNumero() {
        return numero;
    }

    public double getSaldo() {
        return saldo;
    }

    public StatusConta getStatus() {
        return status;
    }

    public TipoConta getTipo() {
        return tipo;
    }

    public String getTitular() {
        return titular;
    }

    public void setSaldo(double saldo) {
        if (saldo > 0) {
            this.saldo = saldo;
        }
    }

    public void setStatus(StatusConta status) {
        this.status = status;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }
}
