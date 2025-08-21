package com.pblcnr.topico.arrays;

import java.util.Scanner;

public class ArraysMultidimensionais03 {
    /* Exercício 3: Transposta de uma Matriz
    Escreva um programa que crie uma matriz 3x2 (3 linhas, 2 colunas), peça para o usuário preencher com números inteiros, e depois crie e exiba a matriz transposta (2x3).
    A transposta inverte linhas por colunas: o elemento [i][j] da matriz original vira [j][i] na transposta. */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[][] matriz = new int[3][2];

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.println("Digite o número da linha " + (i + 1) + ", coluna " + (j + 1) + ":");
                matriz[i][j] = scanner.nextInt();
            }
        }

        int[][] matrizTransposta = new int[2][3];
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matrizTransposta[j][i] = matriz[i][j];
            }
        }

        for (int i = 0; i < matriz.length; i++) {           // Para cada linha
            for (int j = 0; j < matriz[i].length; j++) {    // Para cada coluna da linha
                System.out.print(matriz[i][j] + " ");       // Imprime o elemento + espaço
            }
            System.out.println();                           // Quebra linha ao final da linha
        }

        for (int[] arrBase : matrizTransposta) {
            for (int num : arrBase) {
                System.out.print(num);
            }
            System.out.println();
        }

    }
}
