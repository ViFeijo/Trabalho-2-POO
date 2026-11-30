package com.trabalho.t2.dados;

import java.util.ArrayList;

public class Partido {
    private int codigo;
    private String nome;
    private ArrayList<Candidato> candidatos;
    private int votos;

    public Partido(int codigo, String nome) {
        this.codigo = codigo;
        this.nome = nome;
        candidatos = new ArrayList<Candidato>();
    }

    public int getCodigo() {
        return codigo;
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

    public String getNome() {
        return nome;
    }

    public ArrayList<Candidato> getCandidatos() {
        return candidatos;
    }

    public String getDescricao() {
        return codigo + " - " + nome + " - " + votos;
    }
}
