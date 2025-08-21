package com.pblcnr.topico.arrays;

import java.util.Scanner;

public class Array03 {
    /* Exercício 3: Contar Números Pares
    Escreva um programa que crie um array de 10 números inteiros, permita que o usuário insira os valores, e depois conte quantos números pares existem no array, exibindo essa quantidade. */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] numeros = new int[10];
//        int contador = 0;
//
//        for (int i = 0; i < numeros.length; i++) {
//            System.out.print("Digite o " + (i + 1) + "º número: ");
//            numeros[i] = scanner.nextInt();
//
//            if (numeros[i] % 2 == 0) {
//                contador++;
//            }
//        }

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Digite o " + (i + 1) + "º número: ");
            numeros[i] = scanner.nextInt();
        }

        int contador = 0;
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] % 2 == 0) {
                contador++;
            }
        }

        System.out.println("A quantidade de números pares no array é de: " + contador);
        scanner.close();
    }
}
