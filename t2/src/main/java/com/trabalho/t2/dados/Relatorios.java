package com.trabalho.t2.dados;

import java.util.ArrayList;

public class Relatorios {
    private CadastroPartido cadastroPartido;
    private CadastroLocalidade cadastroLocalidade;
    private CadastroCandidato cadastroCandidato;

    public Relatorios(CadastroPartido cadastroPartido, CadastroLocalidade cadastroLocalidade,
            CadastroCandidato cadastroCandidato) {
        this.cadastroPartido = cadastroPartido;
        this.cadastroLocalidade = cadastroLocalidade;
        this.cadastroCandidato = cadastroCandidato;
    }

    public String relatorioPartido() {
        if (cadastroPartido.getPartidos().isEmpty()) return "Não há partidos cadastrados.";
        String relatorio = "";

        ArrayList<Partido> partidos = cadastroPartido.getPartidos();
        ArrayList<Candidato> candidatos = cadastroCandidato.getCandidatos();

        for (Partido p : partidos) {
            relatorio += "Partido: \n";
            relatorio += p.getNome() + " - " + p.getCodigo() + " - Votos: " + p.getVotos() + "\n";

            relatorio += "Candidato(s): \n";
            for (Candidato c : candidatos) {
                if (c.getPartido().getCodigo() == p.getCodigo()) {
                    relatorio += c.getDescricao() + "\n";
                }
            }
        }

        return relatorio;
    }

    public String relatorioCandidato() {
        if (cadastroCandidato.getCandidatos().isEmpty()) return "Não há candidatos cadastrados.";
        String relatorio = "";

        ArrayList<Partido> partidos = cadastroPartido.getPartidos();
        ArrayList<Candidato> candidatos = cadastroCandidato.getCandidatos();

        for (Candidato c : candidatos) {
            relatorio += "Candidato: \n";
            relatorio += c.getDescricao() + "\n";

            for (Partido p : partidos) {
                if (c.getPartido().getCodigo() == p.getCodigo()) {
                    relatorio += "Partido: \n";
                    relatorio += p.getNome() + "\n";
                    relatorio += p.getCodigo() + "\n";
                }
            }
        }

        return relatorio;

    }

    public String relatorioLocalidade() {
        if (cadastroLocalidade.getLocalidades().isEmpty()) return "Não há localidades cadastradas.";
        String relatorio = "";

        ArrayList<Localidade> localidades = cadastroLocalidade.getLocalidades();
        ArrayList<Candidato> candidatos = cadastroCandidato.getCandidatos();

        for (Localidade l : localidades) {
            relatorio += "Localidade: \n";
            relatorio += l.getDescricao() + "\n";

            relatorio += "Candidato(s): \n";
            for (Candidato c : candidatos) {
                if (c.getLocalidade() == l) {
                    relatorio += c.getDescricao() + "\n";
                }
            }
        }

        return relatorio;

    }
}
