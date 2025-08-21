package com.pblcnr.POO.heranca.tres;

public class ContaCorrente extends ContaBancaria{
    private int limite;

    public ContaCorrente(int numero, String titular, int limite) {
        super(numero, titular);
        this.limite = limite;
    }

    @Override
    public void sacar(double valor) {
        double limiteConta = saldo + limite;
        if (valor <= limiteConta) {
            saldo -= valor;
        }
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Limite disponivel: " + limite);
    }

    public double consultarLimiteDisponivel() {
        return limite;
    }

    public int getLimite() {
        return limite;
    }

    public void setLimite(int limite) {
        if (limite >= 0) {
            this.limite = limite;
        }
    }
}
