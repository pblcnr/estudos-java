package com.pblcnr.POO.classesabstratas.tres;

public class ContaInvestimento extends ContaBancaria{
    private double saldoInvestido;
    private double rentabilidadeMensal;
    private final double SALDO_MINIMO = 1000.0;

    public ContaInvestimento(String numero, String titular, double rentabilidadeMensal) {
        super(numero, titular);
        this.rentabilidadeMensal = rentabilidadeMensal;
        saldoInvestido = 0.0;
    }

    @Override
    public boolean sacar(double valor) {
        if ((saldo - valor) < SALDO_MINIMO || status != StatusConta.ATIVA || valor <= 0) {
            return false;
        }

        saldo -= valor;
        quantidadeOperacoes++;
        return true;
    }

    @Override
    public double calcularTaxa() {
        return quantidadeOperacoes * 5.0;
    }

    public void investir(double valor) {
        if (valor <= saldo && (saldo - valor) >= SALDO_MINIMO) {
            saldo -= valor;
            saldoInvestido += valor;
        }
    }

    public void aplicarRentabilidade() {
        saldoInvestido += (saldoInvestido * rentabilidadeMensal);
    }

    public double getSaldoInvestido() {
        return saldoInvestido;
    }

    public double getRentabilidadeMensal() {
        return rentabilidadeMensal;
    }

    public void setRentabilidadeMensal(double rentabilidadeMensal) {
        if (rentabilidadeMensal > 0) {
            this.rentabilidadeMensal = rentabilidadeMensal;
        }
    }
}
