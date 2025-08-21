package com.pblcnr.POO.classesabstratas.dois;

public class Estagiario extends Funcionario {
    private String instituicao;
    private int cargaHorariaSemanal;

    public Estagiario(String nome, String cpf, double salarioBase, TipoContrato tipo, String instituicao, int cargaHorariaSemanal) {
        super(nome, cpf, salarioBase, TipoContrato.ESTAGIARIO);
        this.instituicao = instituicao;
        this.cargaHorariaSemanal = cargaHorariaSemanal;
    }

    @Override
    public double calcularSalarioFinal() {
        return salarioBase;
    }

    @Override
    public double calcularBeneficios() {
        return salarioBase * 0.06;
    }

    public boolean podeSerEfetivado() {
        return cargaHorariaSemanal >= 25;
    }

    public String getInstituicao() {
        return instituicao;
    }

    public void setInstituicao(String instituicao) {
        this.instituicao = instituicao;
    }

    public int getCargaHorariaSemanal() {
        return cargaHorariaSemanal;
    }

    public void setCargaHorariaSemanal(int cargaHorariaSemanal) {
        if (cargaHorariaSemanal >= 20 && cargaHorariaSemanal < 30) {
            this.cargaHorariaSemanal = cargaHorariaSemanal;
        }
    }
}
