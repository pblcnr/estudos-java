package com.pblcnr.POO.gettersetter.dois;

public class Funcionario {
    private String nome;
    private double salario;
    private String departamento;

    public double calcularSalarioAnual() {
        return salario * 12;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome.trim().isEmpty()) {
            System.out.println("Nome não pode ser vazio.");
        } else {
            this.nome = nome;
        }
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        if (salario <= 0) {
            System.out.println("Sálario não pode ser 0 ou menor.");
        } else {
            this.salario = salario;
        }
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }
}
