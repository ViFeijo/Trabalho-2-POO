package com.trabalho.t2.dados;

import java.util.ArrayList;

public class Partido {
    private int codigo;
    private String nome;
    private ArrayList<Candidato> candidatos;
    private int votos;

    public Partido(int codigo, String nome, int votos) {
        this.codigo = codigo;
        this.nome = nome;
        candidatos = new ArrayList<Candidato>();
        this.votos = votos;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public ArrayList<Candidato> getCandidatos() {
        return candidatos;
    }

    public int getVotos() {
        return votos;
    }

    public void aumentaVotos() {
        this.votos += 1;
    }
}
