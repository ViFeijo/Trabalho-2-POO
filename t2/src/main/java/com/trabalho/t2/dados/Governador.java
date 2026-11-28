package com.trabalho.t2.dados;

public class Governador extends Candidato {
    private String escolaridade;

    public Governador(int numero, String nome, String escolaridade, Partido partido, Localidade localidade) {
        super(numero, nome, partido, localidade);
        this.escolaridade = escolaridade;
    }

    public String getEscolaridade() {
        return escolaridade;
    }

    @Override
    public String getDescricao() {
        return getNome() + " - " + getNumero() + " - " + getSituacao() + " - " + getEscolaridade();
    }
}