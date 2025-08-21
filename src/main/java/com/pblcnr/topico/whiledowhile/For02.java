package com.pblcnr.topico.whiledowhile;

public class For02 {
    /* Somar números pares de 1 a 50
    Crie um programa que utilize um for para somar todos os números pares de 1 a 50 e exiba o resultado. */
    public static void main(String[] args) {
        int soma = 0;
        System.out.println("Soma dos números de 1 a 50:");
        for (int i = 1; i <= 50; i++) {
            if (i % 2 == 0) {
                soma += i;
            }
        }

        System.out.println(soma);
    }
}
