package com.trabalho.t2.dados;

import java.util.ArrayList;

import org.jetbrains.kotlin.it.unimi.dsi.fastutil.ints.i;

public class ApuraVotos {
    private CadastroCandidato cadastroCandidato;
    private CadastroPartido cadastroPartido;
    private CadastroLocalidade cadastroLocalidade;

    public ApuraVotos(CadastroCandidato cc, CadastroPartido cp, CadastroLocalidade cl) {
        cadastroCandidato = cc;
        cadastroPartido = cp;
        cadastroLocalidade = cl;
    }

    public String eleitoLocalidade(String cep) {
        Localidade l = cadastroLocalidade.LocalidadeExiste(cep);
        Candidato eleito = null;
        int votos = 0;
        int horaUltimo = 0;

        for (Candidato c : cadastroCandidato.getCandidatos()) {
            if (c.getLocalidade() == l) {
                if (c.getVotos() > votos) {
                    votos = c.getVotos();
                    horaUltimo = c.getHoraUltimo();
                    eleito = c;
                }
                if (c.getVotos() == votos && c.getHoraUltimo() < horaUltimo) {
                    eleito = c;
                }
            }
        }
        if (votos == 0) {
            return "Não há nenhum eleito em " + l.getNome();
        }
        return eleito.getDescricao();
    }

    public String partidoMaisVotado() {
        ArrayList<Partido> partidos = cadastroPartido.getPartidos();
        validadorDados(partidos);
        Partido maisVotado = null;
        int votos = 0;

        for (Partido p : cadastroPartido.getPartidos()) {
            if (p.getVotos() > votos) {
                maisVotado = p;
            }
        }

        if (votos == 0) {
            return "Não tem nenhum partido com votos.";
        }
        return maisVotado.getNome() + " - " + maisVotado.getCodigo() + " - " + maisVotado.getVotos();
    }

    private String validadorDados(ArrayList<Partido> partidos) {
        try {
            if (partidos.size() == 0)
                throw new NullPointerException("Não temos partidos cadastrados ainda!");
            return "ok";
        } catch (NullPointerException exception) {
            return exception.getMessage();
        }
    }
}
