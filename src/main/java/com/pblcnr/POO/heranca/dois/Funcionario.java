package com.pblcnr.POO.heranca.dois;

public class Funcionario {
    protected String nome;
    protected double salarioBase;
    protected String departamento;

    public Funcionario(String nome, double salarioBase, String departamento) {
        this.nome = nome;
        this.salarioBase = salarioBase;
        this.departamento = departamento;
    }

    public double calcularSalario() {
        return salarioBase;
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Salário: " + calcularSalario());
        System.out.println("Departamento: " + departamento);
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        if (salarioBase > 0) {
            this.salarioBase = salarioBase;
        }
    }
}
