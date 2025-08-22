package com.pblcnr.topico.whiledowhile;

import java.util.Scanner;

public class WhileDoWhile01 {
    /* Contador com while:
    Peça ao usuário um número e use um laço while para contar de 1 até esse número, mostrando cada valor na tela. */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um número:");
        int numero = scanner.nextInt();

        if (numero < 1) {
            System.out.println("Digite um número maior ou igual a 1.");
        } else {
            int contador = 1;
            while (contador <= numero) {
                System.out.print(contador + " ");
                contador++;
            }
        }

        System.out.println("\nContagem finalizada!");

        scanner.close();
    }
}
