package com.trabalho.t2.dados;

public class Candidato {
    private int numero;
    private String nome;
    private Situacao situacao;
    private Partido partido;
    private Localidade localidade;

    public Candidato(int numero, String nome, Partido partido, Localidade localidade) {
        this.numero = numero;
        this.nome = nome;
        situacao = Situacao.PRE_CANDIDATO;
        this.partido = partido;
        this.localidade = localidade;
    }

    public String getNome() {
        return nome;
    }

    public int getNumero() {
        return numero;
    }

    public Situacao getSituacao() {
        return situacao;
    }

    public Localidade getLocalidade() {
        return localidade;
    }

    public Partido getPartido() {
        return partido;
    }

    public void setSituacao(Situacao situacao) {
        this.situacao = situacao;
    }

    public String getDescricao() {
        return getNome() + " - " + getNumero() + " - " + getSituacao();
    }
}