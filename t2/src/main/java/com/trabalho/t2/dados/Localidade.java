package com.trabalho.t2.dados;

public class Localidade {
    private long qtdEleitores;
    private String cep;
    private String nome;
    private TipoLocalidade tipo;
    private int votos;

    public Localidade(long qtdEleitores, String cep, String nome, TipoLocalidade tipo, int votos) {
        this.qtdEleitores = qtdEleitores;
        this.cep = cep;
        this.nome = nome;
        this.tipo = tipo;
        this.votos = votos;
    }

    public long getQtdEleitores() {
        return qtdEleitores;
    }

    public String getNome() {
        return nome;
    }

    public String getCep() {
        return cep;
    }

    public TipoLocalidade getTipoLocalidade() {
        return tipo;
    }

    public int getVotos() {
        return votos;
    }

    public void aumentaVotos() {
        this.votos += 1;
    }

    public String getDescricao() {
        return getNome() + " - " + getQtdEleitores() + " - " + getCep() + " - " + getTipoLocalidade();
    }
}