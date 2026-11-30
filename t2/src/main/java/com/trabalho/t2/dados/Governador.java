package com.trabalho.t2.dados;

public class Governador extends Candidato {
    private String escolaridade;

    public Governador(int numero, String nome, String escolaridade, Partido partido, Localidade localidade) {
        this(numero, nome, escolaridade, partido, localidade, 0, 0);
    }

    public Governador(int numero, String nome, String escolaridade, Partido partido, Localidade localidade, int votos,
            int horaUltimo) {
        super(numero, nome, partido, localidade, votos, horaUltimo);
        this.escolaridade = escolaridade;
    }

    public String getEscolaridade() {
        return escolaridade;
    }

    @Override
    public String getDescricao() {
        return super.getDescricao() + " - Escolaridade: " + escolaridade;
    }
}
