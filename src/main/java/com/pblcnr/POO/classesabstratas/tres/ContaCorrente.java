package com.pblcnr.POO.classesabstratas.tres;

public class ContaCorrente extends ContaBancaria{
    private double limite;
    private final double TAXA_FIXA = 12.0;

    public ContaCorrente(String numero, String titular, double limite) {
        super(numero, titular);
        this.limite = limite;
    }

    @Override
    public boolean sacar(double valor) {
        if (status != StatusConta.ATIVA || valor <= 0 || valor > (saldo + limite)) {
            return false;
        }

        saldo -= valor;
        quantidadeOperacoes++;
        return true;
    }

    @Override
    public double calcularTaxa() {
        return TAXA_FIXA;
    }

    public double consultarLimiteDisponivel() {
        double limiteDisponivel = limite;

        if (saldo < 0) {
            limiteDisponivel = limite - saldo;
        }

        return limiteDisponivel;
    }

    public double getLimite() {
        return limite;
    }

    public double getTAXA_FIXA() {
        return TAXA_FIXA;
    }

    public void setLimite(double limite) {
        if (limite >= 0) {
            this.limite = limite;
        }
    }
}
