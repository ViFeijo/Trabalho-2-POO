package com.trabalho.t2.dados;

public class Presidente extends Candidato {
    private double patrimonio;

    public Presidente(int numero, String nome, double patrimonio, Partido partido, Localidade localidade) {
        this(numero, nome, patrimonio, partido, localidade, 0, 0);
    }

    public Presidente(int numero, String nome, double patrimonio, Partido partido, Localidade localidade, int votos,
            int horaUltimo) {
        super(numero, nome, partido, localidade, votos, horaUltimo);
        this.patrimonio = patrimonio;
    }

    public double getPatrimonio() {
        return patrimonio;
    }

    @Override
    public String getDescricao() {
        return super.getDescricao() + " - Patrimônio: " + patrimonio;
    }
}
