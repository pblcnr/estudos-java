package com.pblcnr.POO.classesabstratas.um;

public class Main {
    public static void main(String[] args) {
        // Criando array de Forma com 3 retângulos e 2 círculos
        Forma[] formas = {
                new Retangulo("Azul", "Retângulo", 5.0, 3.0),
                new Retangulo("Verde", "Retângulo", 4.0, 4.0), // quadrado
                new Retangulo("Vermelho", "Retângulo", 6.0, 2.0),
                new Circulo("Amarelo", "Círculo", 3.0),
                new Circulo("Rosa", "Círculo", 2.5)
        };

        // Exibindo informações de cada forma
        System.out.println("=== INFORMAÇÕES DAS FORMAS ===");
        for (Forma forma : formas) {
            forma.exibirInfo();
            System.out.println();
        }

        // Calculando área total
        double areaTotal = 0;
        for (Forma forma : formas) {
            areaTotal += forma.calcularArea();
        }
        System.out.println("Área total de todas as formas: " + areaTotal);
        System.out.println();

        // Encontrando forma com maior perímetro
        Forma formaMaiorPerimetro = formas[0];
        for (Forma forma : formas) {
            if (forma.calcularPerimetro() > formaMaiorPerimetro.calcularPerimetro()) {
                formaMaiorPerimetro = forma;
            }
        }
        System.out.println("Forma com maior perímetro:");
        System.out.println(formaMaiorPerimetro.getNome() + " - Cor: " +
                formaMaiorPerimetro.getCor() + " - Perímetro: " +
                formaMaiorPerimetro.calcularPerimetro());
        System.out.println();

        // Contando quantos quadrados existem
        int quantidadeQuadrados = 0;
        for (Forma forma : formas) {
            if (forma instanceof Retangulo) {
                Retangulo retangulo = (Retangulo) forma;
                if (retangulo.ehQuadrado()) {
                    quantidadeQuadrados++;
                }
            }
        }
        System.out.println("Quantidade de quadrados: " + quantidadeQuadrados);
    }
}
