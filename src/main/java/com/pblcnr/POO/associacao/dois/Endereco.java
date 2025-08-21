package com.pblcnr.POO.associacao.dois;

public class Endereco {
    private String rua;
    private String numero;
    private String cidade;
    private String cep;

    public Endereco(String rua, String numero, String cidade, String cep) {
        this.rua = rua;
        this.numero = numero;
        this.cidade = cidade;
        this.cep = cep;
    }

    public String enderecoCompleto() {
        return String.format("Rua %s, %s - %s - CEP: %s", rua, numero, cidade, cep);
    }

    public String getRua() {
        return rua;
    }

    public void setRua(String rua) {
        this.rua = rua;
    }

    public String  getNumero() {
        return numero;
    }

    public void setNumero(String  numero) {
        this.numero = numero;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        if (cep.length() == 8) {
            this.cep = cep;
        }
    }
}
