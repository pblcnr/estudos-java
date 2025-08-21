package com.pblcnr.POO.associacao.um;

public class Livro {
    private String titulo;
    private double preco;
    private int paginas;
    private Autor autor;

    public Livro(String titulo, Autor autor) {
        this.titulo = titulo;
        this.autor = autor;
        preco = 0.0;
        paginas = 0;
    }

    public Livro(String titulo, double preco, int paginas, Autor autor) {
        this(titulo, autor);
        this.preco = preco;
        this.paginas = paginas;
    }

    public void exibirDetalhes() {
        System.out.println("Titulo: " + titulo);
        System.out.println("Preço: " + preco);
        System.out.println("Autor: " + autor.getNome());
    }

    public void exibirDetalhes(boolean completo) {
        if (completo) {
            exibirDetalhes();
            System.out.println("Nacionalidade do Autor: " + autor.getNacionalidade());
            System.out.println("Ano de nascimento do Autor: " + autor.getAnoNascimento());
        }
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if (preco > 0.0) {
            this.preco = preco;
        }
    }

    public int getPaginas() {
        return paginas;
    }

    public void setPaginas(int paginas) {
        if (paginas > 0) {
            this.paginas = paginas;
        }
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }
}
