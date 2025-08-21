package com.pblcnr.topico.switchcase;

import java.util.Scanner;

public class SwitchCase02 {
    /* Calculadora Simples
        Solicite dois números e uma operação (+, -, *, /). Use switch para realizar a operação escolhida e mostrar o resultado. */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o primeiro número:");
        double num1 = scanner.nextDouble();
        System.out.println("Digite o segundo número:");
        double num2 = scanner.nextDouble();
        System.out.println("Digite uma operação (+, -, *, /):");
        String operacao = scanner.next();

        double resultado;

        switch (operacao) {
            case "+":
                resultado = num1 + num2;
                System.out.println("Resultado: " + resultado);
                break;
            case "-":
                resultado = num1 - num2;
                System.out.println("Resultado: " + resultado);
                break;
            case "*":
                resultado = num1 * num2;
                System.out.println("Resultado: " + resultado);
                break;
            case "/":
                if (num2 == 0) {
                    System.out.println("Divisão por 0 inválida.");
                } else {
                    resultado = num1 / num2;
                    System.out.println("Resultado: " + resultado);
                }
                break;
            default:
                System.out.println("Operação inválida. Digite +, -, * ou /");
                break;
        }

        scanner.close();
    }
}
