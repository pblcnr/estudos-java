package com.pblcnr.POO.classemetodos.tres;

public class Aluno {
    public String nome;
    public double nota1;
    public double nota2;
    public double nota3;

    public double calcularMedia() {
        double soma = nota1 + nota2 + nota3;
        return soma / 3;
    }

    public void verificarSituacao() {
        if (calcularMedia() >= 7) {
            System.out.println("Aprovado.");
        } else {
            System.out.println("Reprovado.");
        }
    }

    public void mostrarDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Notas: " + nota1 + ", " + nota2 + ", " + nota3);
    }
}
