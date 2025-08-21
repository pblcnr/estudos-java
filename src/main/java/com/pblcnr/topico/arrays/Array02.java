package com.pblcnr.topico.arrays;

import java.util.Scanner;

public class Array02 {
    /* Exercício 2: Maior e Menor Valor
    Desenvolva um programa que tenha um array de 7 números inteiros. O programa deve encontrar e exibir qual é o maior e o menor valor presente no array, junto com suas respectivas posições (índices). */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] numeros = new int[7];

        System.out.print("Digite o primeiro número: ");
        numeros[0] = scanner.nextInt();

        int maior = numeros[0];
        int menor = numeros[0];
        int indiceMaior = 0;
        int indiceMenor = 0;

        for (int i = 1; i < numeros.length; i++) {
            System.out.print("Digite o " + (i + 1) + "º número: ");
            numeros[i] = scanner.nextInt();

            if (numeros[i] > maior) {
                maior = numeros[i];
                indiceMaior = i;
            }

            if (numeros[i] < menor) {
                menor = numeros[i];
                indiceMenor = i;
            }
        }

        System.out.println("O maior número digitado é " + maior + " no índice " + indiceMaior);
        System.out.println("O menor número digitado é " + menor + " no índice " + indiceMenor);
        scanner.close();
    }
}
