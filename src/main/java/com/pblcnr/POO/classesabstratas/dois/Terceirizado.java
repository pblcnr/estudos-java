package com.pblcnr.POO.classesabstratas.dois;

public class Terceirizado extends Funcionario{
    private int horasTrabalhadas;
    private double valorPorHora;

    public Terceirizado(String nome, String cpf, double salarioBase, TipoContrato tipo, int horasTrabalhadas, double valorPorHora) {
        super(nome, cpf, salarioBase, TipoContrato.TERCEIRIZADO);
        this.horasTrabalhadas = horasTrabalhadas;
        this.valorPorHora = valorPorHora;
    }

    @Override
    public double calcularSalarioFinal() {
        return horasTrabalhadas * valorPorHora;
    }

    @Override
    public double calcularBeneficios() {
        return 0.0;
    }

    public void registrarHoras(int horas) {
        horasTrabalhadas += horas;
    }

    public int getHorasTrabalhadas() {
        return horasTrabalhadas;
    }

    public void setHorasTrabalhadas(int horasTrabalhadas) {
        if (horasTrabalhadas >= 0) {
            this.horasTrabalhadas = horasTrabalhadas;
        }
    }

    public double getValorPorHora() {
        return valorPorHora;
    }

    public void setValorPorHora(double valorPorHora) {
        if (valorPorHora > 0) {
            this.valorPorHora = valorPorHora;
        }
    }
}
