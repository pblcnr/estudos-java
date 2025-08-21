package com.pblcnr.POO.classesabstratas.dois;

public abstract class Funcionario {
    protected String nome;
    protected final String cpf;
    protected double salarioBase;
    protected TipoContrato tipo;

    public Funcionario(String nome, String cpf, double salarioBase, TipoContrato tipo) {
        this.nome = nome;
        this.cpf = cpf;
        this.salarioBase = salarioBase;
        this.tipo = tipo;
    }

    public abstract double calcularSalarioFinal();

    public abstract double calcularBeneficios();

    public void exibirResumo() {
        System.out.println("Nome: " + nome);
        System.out.println("Tipo: " + tipo);
        System.out.println("Sálario final: " + calcularSalarioFinal());
        System.out.println("Benefícios: " + calcularBeneficios());
    }

    public String getCpf() {
        return cpf;
    }

    public String getNome() {
        return nome;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public TipoContrato getTipo() {
        return tipo;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setSalarioBase(double salarioBase) {
        if (salarioBase > 0) {
            this.salarioBase = salarioBase;
        }
    }

    public void setTipo(TipoContrato tipo) {
        this.tipo = tipo;
    }
}
