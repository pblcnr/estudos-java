package com.pblcnr.POO.classesabstratas.dois;

public class FuncionarioCLT extends Funcionario{
    private int horasExtras;
    private double valorHoraExtra;

    public FuncionarioCLT(String nome, String cpf, double salarioBase, TipoContrato tipo, int horasExtras, double valorHoraExtra) {
        super(nome, cpf, salarioBase, TipoContrato.CLT);
        this.horasExtras = horasExtras;
        this.valorHoraExtra = valorHoraExtra;
    }

    @Override
    public double calcularSalarioFinal() {
        return salarioBase + (horasExtras * valorHoraExtra);
    }

    @Override
    public double calcularBeneficios() {
        return salarioBase * 0.15;
    }

    public void adicionarHorasExtras(int horas) {
        horasExtras += horas;
    }

    public int getHorasExtras() {
        return horasExtras;
    }

    public void setHorasExtras(int horasExtras) {
        if (horasExtras >= 0) {
            this.horasExtras = horasExtras;
        }
    }

    public double getValorHoraExtra() {
        return valorHoraExtra;
    }

    public void setValorHoraExtra(double valorHoraExtra) {
        if (valorHoraExtra > 0) {
            this.valorHoraExtra = valorHoraExtra;
        }
    }
}
