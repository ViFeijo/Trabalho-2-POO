package com.trabalho.t2.dados;

public class Localidade {
    private long qtdEleitores;
    private String cep;
    private String nome;
    private TipoLocalidade tipo;
    private int votos;

    public Localidade(long qtdEleitores, String cep, String nome, TipoLocalidade tipo, int votos) {
        this(qtdEleitores, cep, nome, tipo);
        this.votos = votos;
    }

    public int getVotos() {
        return votos;
    }

    public void aumentaVotos() {
        votos++;
    }

    void zerarVotos() {
        votos = 0;
    }

    public Localidade(long qtdEleitores, String cep, String nome, TipoLocalidade tipo) {
        this.qtdEleitores = qtdEleitores;
        this.cep = cep;
        this.nome = nome;
        this.tipo = tipo;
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

    public String getDescricao() {
        return getNome() + " - " + getQtdEleitores() + " - " + getCep() + " - " + getTipoLocalidade() + " - Votos: " + votos;
    }
}
