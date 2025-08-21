package com.pblcnr.topico.arrays;

import java.util.Scanner;

public class Array01 {
    /* Exercício 1: Soma dos Elementos
    Crie um programa que declare um array de inteiros com 5 elementos, peça para o usuário inserir os valores, e depois calcule e exiba a soma de todos os elementos do array. */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] numeros = new int[5];
        /* int soma = 0;

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Digite um número para ser somado: ");
            int numero = scanner.nextInt();
            numeros[i] = numero;
            soma += numero;
        }

        System.out.println("A soma dos números do Array é " + soma); */

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Digite um número para ser somado: ");
            int numero = scanner.nextInt();
            numeros[i] = numero;
        }

        int soma = 0;
        for (int i = 0; i < numeros.length; i++) {
            soma += numeros[i];
        }

        System.out.println("A soma dos números do Array é " + soma);

        scanner.close();
    }
}
