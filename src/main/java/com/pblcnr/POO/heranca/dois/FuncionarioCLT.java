package com.pblcnr.POO.heranca.dois;

public class FuncionarioCLT extends Funcionario{
    private double horasExtras;

    public FuncionarioCLT(String nome, double salarioBase, String departamento, double horasExtras) {
        super(nome, salarioBase, departamento);
        this.horasExtras = horasExtras;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + (horasExtras * 25);
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Horas extras: " + horasExtras);
    }

    public double getHorasExtras() {
        return horasExtras;
    }

    public void setHorasExtras(double horasExtras) {
        if (horasExtras > 0) {
            this.horasExtras = horasExtras;
        }
    }
}
