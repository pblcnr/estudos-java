package com.pblcnr.POO.classemetodos.tres;

public class AlunoMain {
    public static void main(String[] args) {
        Aluno aluno = new Aluno();
        aluno.nome = "Paulo";
        aluno.nota1 = 8;
        aluno.nota2 = 7.6;
        aluno.nota3 = 6.7;

        aluno.verificarSituacao();
        aluno.mostrarDados();
    }
}
