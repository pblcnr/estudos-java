package com.pblcnr.topico.arrays;

import java.util.Scanner;

public class ArraysMultidimensionais01 {
    /* Exercício 1: Matriz de Notas
    Crie um programa que declare uma matriz 3x4 (3 alunos, 4 notas cada). Peça para o usuário inserir as notas de cada aluno e depois calcule e exiba a média de cada aluno. Exiba também qual aluno teve a maior média. */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[][] notasAlunos = new int[3][4];

        for (int i = 0; i < notasAlunos.length; i++) {
            System.out.println("Digite as notas do " + (i + 1) + "º aluno");
            for (int j = 0; j < notasAlunos[i].length; j++) {
                System.out.println((j + 1) + "º nota:");
                notasAlunos[i][j] = scanner.nextInt();
            }
        }

        int maiorMedia = 0;
        int aluno = 0;
        for (int i = 0; i < notasAlunos.length; i++) {
            int soma = 0;
            for (int j = 0; j < notasAlunos[i].length; j++) {
                soma += notasAlunos[i][j];
            }
            int media = soma / 4;
            System.out.println("Média do " + (i + 1) + "º aluno é: " + media);

            if (media > maiorMedia) {
                maiorMedia = media;
                aluno = i;
            }
        }

        System.out.println("O aluno com maior média é o " + (aluno + 1) + "º aluno com média " + maiorMedia);
    }
}
