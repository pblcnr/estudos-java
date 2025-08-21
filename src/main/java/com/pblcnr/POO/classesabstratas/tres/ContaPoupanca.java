package com.pblcnr.POO.classesabstratas.tres;

public class ContaPoupanca extends ContaBancaria {
    private double taxaRendimento;
    private final int OPERACOES_GRATIS = 3;

    public ContaPoupanca(String numero, String titular, double taxaRendimento) {
        super(numero, titular);
        this.taxaRendimento = taxaRendimento;
    }

    @Override
    public boolean sacar(double valor) {
        if (status != StatusConta.ATIVA || valor <= 0 || valor > saldo) {
            return false;
        }

        saldo -= valor;
        quantidadeOperacoes++;
        return true;
    }

    @Override
    public double calcularTaxa() {
        if (quantidadeOperacoes > OPERACOES_GRATIS) {
            return (quantidadeOperacoes - OPERACOES_GRATIS) * 2.0;
        }

        return 0.0;
    }

    public void aplicarRendimento() {
        saldo += (saldo * taxaRendimento);
    }

    public int getOPERACOES_GRATIS() {
        return OPERACOES_GRATIS;
    }

    public double getTaxaRendimento() {
        return taxaRendimento;
    }

    public void setTaxaRendimento(double taxaRendimento) {
        if (taxaRendimento >= 0.01 && taxaRendimento <= 0.10) {
            this.taxaRendimento = taxaRendimento;
        }
    }
}
