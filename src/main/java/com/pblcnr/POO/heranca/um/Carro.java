package com.pblcnr.POO.heranca.um;

public class Carro extends Veiculo{
    private int numeroPortas;

    public Carro(String marca, String modelo, int ano, int numeroPortas) {
        super(marca, modelo, ano);
        this.numeroPortas = numeroPortas;
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Número de portas: " + numeroPortas);
    }

    public void ligarArCondicionado() {
        System.out.println("Ar condicionado ligado!");
    }

    public int getNumeroPortas() {
        return numeroPortas;
    }

    public void setNumeroPortas(int numeroPortas) {
        if (numeroPortas > 0 && numeroPortas <= 5) {
            this.numeroPortas = numeroPortas;
        }
    }
}
