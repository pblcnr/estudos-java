package com.pblcnr.POO.construtores.tres;

public class Pessoa {
    private String nome;
    private int idade;
    private double altura;
    private double peso;

    public Pessoa(String nome) {
        this.nome = nome;
        idade = 0;
        altura = 0.0;
        peso = 0.0;
    }

    public Pessoa(String nome, int idade) {
        this(nome);
        this.idade = idade;
        altura = 0.0;
        peso = 0.0;
    }

    public Pessoa(String nome, int idade, double altura, double peso) {
        this(nome, idade);
        this.altura = altura;
        this.peso = peso;
    }

    public double calcularIMC() {
        return peso / (altura * altura);
    }

    public void calcularIMC(boolean mostrarCategoria) {
        if (mostrarCategoria) {
            double imc = calcularIMC();
            if (imc < 18.5) {
                System.out.println("Abaixo do peso.");
            } else if (imc >= 18.5 && imc < 24.9) {
                System.out.println("Normal.");
            } else if (imc >= 25 && imc < 29.9) {
                System.out.println("Sobrepeso.");
            } else {
                System.out.println("Obesidade");
            }
        }
    }

    public void apresentar() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Altura: " + altura);
        System.out.println("Peso: " + peso);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        if (idade >= 0) {
            this.idade = idade;
        }
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        if (altura > 0) {
            this.altura = altura;
        }
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        if (peso > 0) {
            this.peso = peso;
        }
    }
}
