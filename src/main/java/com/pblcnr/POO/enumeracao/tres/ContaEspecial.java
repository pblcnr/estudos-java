package com.pblcnr.POO.enumeracao.tres;

public final class ContaEspecial extends ContaBancaria{

    public ContaEspecial(String numero, String titular) {
        super(numero, titular, TipoConta.PREMIUM);
    }

    @Override
    public void sacar(double valor) {
        if (status != StatusConta.ATIVA) {
            System.out.println("A conta precisa estar ativa.");
        } else if (valor <= 0) {
            System.out.println("Valor precisa ser positivo.");
        } else {
            double limiteDisponivel = calcularLimiteDisponivel();
            if (valor <= limiteDisponivel) {
                saldo -= valor;
            } else {
                System.out.println("Saldo insuficiente.");
            }
        }
    }

    public final double calcularLimiteDisponivel() {
        return saldo + tipo.getLimiteCredito();
    }
}
