package com.pblcnr.topico.tiposeoperadores;

public class TiposEOperadores {
    public static void main(String[] args) {
        /*int num1 = 10;
        int num2 = 20;

        int soma = num1 + num2;
        int subtracao = num2 - num1;
        int multiplicacao = num1 * num2;
        int divisao = num2 / num1;
        int restoDivisao = num2 % num1;

        System.out.println(soma);
        System.out.println(subtracao);
        System.out.println(multiplicacao);
        System.out.println(divisao);
        System.out.println(restoDivisao);*/

        /* Conversão de Tipos e Operadores Aritméticos
            Crie um programa que leia dois números do tipo double, calcule a média aritmética entre eles e exiba o resultado como um número inteiro (utilize casting). */

        double num1 = 8.5;
        double num2 = 5.0;
        int media = (int) ((num1 + num2) / 2);
        System.out.println(media);

        /* Operadores Lógicos e Relacionais
            Implemente um programa que receba dois valores inteiros e verifique se ambos são positivos e se a soma deles é maior que 100. Exiba mensagens apropriadas para cada caso. */

        int n1 = 25;
        int n2 = 70;
        int soma = n1 + n2;

        if (n1 > 0 && n2 > 0 && soma > 100) {
            System.out.println("Números positivos e soma maior que 100");
        } else {
            System.out.println("Números não são positivos ou a soma não é maior que 100");
        }


        /* Operador Ternário
            Escreva um programa que receba a idade de uma pessoa e utilize o operador ternário para exibir se ela é maior de idade (18 anos ou mais) ou menor de idade */

        int idade = 17;
        String mensagem = idade >= 18 ? "Maior de idade!" : "Menor de idade!";
        System.out.println(mensagem);
    }
}
