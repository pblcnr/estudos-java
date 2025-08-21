package com.pblcnr.POO.associacao.dois;

public class Cliente {
    private String nome;
    private String email;
    private String telefone;
    private Endereco endereco;

    public Cliente(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }

    public Cliente(String nome, String email, Endereco endereco) {
        this(nome, email);
        this.endereco = endereco;
    }

    public Cliente(String nome, String email, Endereco endereco, String telefone) {
        this(nome, email, endereco);
        this.telefone = telefone;
    }

    public void cadastrarEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public void cadastrarEndereco(String rua, String numero, String cidade, String cep) {
        endereco.setRua(rua);
        endereco.setNumero(numero);
        endereco.setCidade(cidade);
        endereco.setCep(cep);
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Email: " + email);
        System.out.println("Telefone: " + telefone);
        System.out.println("Endereço: " + endereco.getRua() + " " + endereco.getNumero() + " - " + endereco.getCidade() + " CEP: " + endereco.getCep());
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email.contains("@")) {
            this.email = email;
        }
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }
}
