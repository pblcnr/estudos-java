package com.pblcnr.POO.construtores.um;

public class Livro {
    private String titulo;
    private String autor;
    private double preco;
    private int paginas;

    public Livro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
        this.preco = 0.0;
        this.paginas = 0;
    }

    public Livro(String titulo, String autor, double preco) {
        this(titulo, autor);
        this.preco = preco;
        this.paginas = 0;
    }

    public Livro(String titulo, String autor, double preco, int paginas) {
        this(titulo, autor, preco);
        this.paginas = paginas;
    }

    public void exibirInfo() {
        System.out.println("Titulo: " + titulo);
        System.out.println("Autor: " + autor);
    }

    public void exibirInfo(boolean completo) {
        if (completo) {
            System.out.println("Titulo: " + titulo);
            System.out.println("Autor: " + autor);
            System.out.println("Preço: " + preco);
            System.out.println("Páginas: " + paginas);
        }
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if (preco <= 0) {
            System.out.println("O valor do livro não pode ser negativo ou inexistente.");
        } else {
            this.preco = preco;
        }
    }

    public int getPaginas() {
        return paginas;
    }

    public void setPaginas(int paginas) {
        if (paginas < 0) {
            System.out.println("O número de páginas não pode ser negativo.");
        } else {
            this.paginas = paginas;
        }
    }
}
