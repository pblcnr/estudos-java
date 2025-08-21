package com.pblcnr.topico.arrays;

import java.util.Scanner;

public class ArraysMultidimensionais02 {
    /* Exercício 2: Soma das Diagonais
    Desenvolva um programa que crie uma matriz quadrada 4x4 de números inteiros. Permita que o usuário insira os valores e depois calcule:

    A soma da diagonal principal (elementos onde linha == coluna)
    A soma da diagonal secundária (elementos onde linha + coluna == tamanho-1)
    Exiba ambas as somas */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[][] numeros = new int[4][4];

        for (int i = 0; i < numeros.length; i++) {
            for (int j = 0; j < numeros[i].length; j++) {
                System.out.println("Digite o número da linha " + (i + 1) + ", coluna " + (j + 1) + ":");
                numeros[i][j] = scanner.nextInt();
            }
        }

        int somaDiagonalPrincipal = 0;
        int somaDiagonalSecundaria = 0;
        for (int i = 0; i < numeros.length; i++) {
            for (int j = 0; j < numeros[i].length; j++) {
                if (i == j) {
                    somaDiagonalPrincipal += numeros[i][j];
                }

                if (i + j == 3) {
                    somaDiagonalSecundaria += numeros[i][j];
                }
            }
        }

        System.out.println("Soma da diagonal principal é: " + somaDiagonalPrincipal);
        System.out.println("Soma da diagonal secundária é: " + somaDiagonalSecundaria);
    }
}
