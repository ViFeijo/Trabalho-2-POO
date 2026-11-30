package com.trabalho.t2.dados;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalTime;

public class ApuraVotos {
    private CadastroCandidato cadastroCandidato;
    private CadastroPartido cadastroPartido;
    private CadastroLocalidade cadastroLocalidade;
    private Queue<Voto> votosPendentes;

    public ApuraVotos(CadastroCandidato cc, CadastroPartido cp, CadastroLocalidade cl) {
        cadastroCandidato = cc;
        cadastroPartido = cp;
        cadastroLocalidade = cl;
        votosPendentes = new LinkedList<>();
    }

    public String lerVotos(CadastroVoto cadastroVoto, Path arquivo) {
        StringBuilder erros = new StringBuilder();
        try (BufferedReader leitor = Files.newBufferedReader(arquivo, StandardCharsets.UTF_8)) {
            String cabecalho = leitor.readLine();
            if (cabecalho == null || separarCampos(cabecalho).size() != 4)
                return "VOTOS.CSV: cabeçalho inválido.";
            String linha;
            int numeroLinha = 1;
            while ((linha = leitor.readLine()) != null) {
                numeroLinha++;
                if (linha.trim().isEmpty()) continue;
                try {
                    ArrayList<String> campos = separarCampos(linha);
                    if (campos.size() != 4) throw new IllegalArgumentException();
                    int id = Integer.parseInt(campos.get(0));
                    if (id <= 0) throw new IllegalArgumentException();
                    if (cadastroVoto.existeId(id) || existeIdPendente(id)) {
                        erros.append("VOTOS.CSV linha ").append(numeroLinha).append(": ID repetido. ");
                        continue;
                    }
                    votosPendentes.add(new Voto(id, Integer.parseInt(campos.get(1)),
                            Integer.parseInt(campos.get(2)), campos.get(3), numeroLinha));
                } catch (RuntimeException e) {
                    erros.append("VOTOS.CSV linha ").append(numeroLinha).append(": Dados inválidos. ");
                }
            }
        } catch (IOException e) {
            return "Não foi possível ler " + arquivo + ".";
        }

        erros.append(processarVotosPendentes(cadastroVoto));
        if (!votosPendentes.isEmpty()) {
            erros.append(votosPendentes.size()).append(" voto(s) aguardando candidato elegível. ");
        }
        return erros.toString();
    }

    public String processarVotosPendentes(CadastroVoto cadastroVoto) {
        StringBuilder erros = new StringBuilder();
        int contabilizados = 0;
        int quantidadeNaFila = votosPendentes.size();
        for (int i = 0; i < quantidadeNaFila; i++) {
            Voto voto = votosPendentes.poll();
            try {
                Candidato candidato = cadastroCandidato.candidatoExiste(voto.getNumeroCandidato());
                Localidade localidade = cadastroLocalidade.LocalidadeExiste(voto.getCep());
                if (candidato == null || localidade == null) {
                    erros.append("VOTOS.CSV linha ").append(voto.getLinhaArquivo()).append(": candidato ou localidade não encontrado. ");
                    continue;
                }
                if (voto.getHora() < 8 || voto.getHora() > 17) {
                    erros.append("VOTOS.CSV linha ").append(voto.getLinhaArquivo()).append(": horário inválido. ");
                    continue;
                }
                if (!candidato.getLocalidade().getCep().equals(localidade.getCep())) {
                    erros.append("VOTOS.CSV linha ").append(voto.getLinhaArquivo()).append(": o candidato pertence a outra localidade. ");
                    continue;
                }
                Situacao situacao = candidato.getSituacaoEnum();
                if (situacao == Situacao.REMOVIDO) {
                    erros.append("VOTOS.CSV linha ").append(voto.getLinhaArquivo()).append(": candidato removido. ");
                    continue;
                }
                if (situacao == Situacao.PRE_CANDIDATO || situacao == Situacao.INELEGIVEL) {
                    votosPendentes.add(voto);
                    continue;
                }
                String resultado = cadastroVoto.cadastrarVoto(voto.getId(), LocalTime.of(voto.getHora(), 0), candidato, localidade);
                if (resultado.toLowerCase().contains("sucesso")) contabilizados++;
                else
                    erros.append("VOTOS.CSV linha ").append(voto.getLinhaArquivo()).append(": ").append(resultado).append(" ");
            } catch (RuntimeException e) {
                erros.append("VOTOS.CSV linha ").append(voto.getLinhaArquivo()).append(": Dados inválidos. ");
            }
        }
        if (contabilizados > 0) erros.insert(0, contabilizados + " voto(s) contabilizado(s). ");
        return erros.toString();
    }

    public ArrayList<Voto> getVotosPendentes() {
        return new ArrayList<>(votosPendentes);
    }

    public void substituirVotosPendentes(ArrayList<Voto> votos) {
        votosPendentes.clear();
        votosPendentes.addAll(votos);
    }

    private boolean existeIdPendente(int id) {
        for (Voto voto : votosPendentes) if (voto.getId() == id) return true;
        return false;
    }

    private ArrayList<String> separarCampos(String linha) {
        ArrayList<String> campos = new ArrayList<>();
        int inicio = 0;
        int separador;
        while ((separador = linha.indexOf(';', inicio)) >= 0) {
            campos.add(linha.substring(inicio, separador).trim());
            inicio = separador + 1;
        }
        campos.add(linha.substring(inicio).trim());
        return campos;
    }

    public String eleitoLocalidade(String cep) {
        Localidade l = cadastroLocalidade.LocalidadeExiste(cep);
        if (l == null) return "Localidade não encontrada.";
        Candidato eleito = null;
        int votos = 0;

        for (Candidato c : cadastroCandidato.getCandidatos()) {
            if (c.getLocalidade() == l && (c.getSituacaoEnum() == Situacao.ELEGIVEL
                    || c.getSituacaoEnum() == Situacao.ELEITO)) {
                if (c.getVotos() > votos) {
                    votos = c.getVotos();
                    eleito = c;
                }
                if (c.getVotos() == votos && c.getHorarioUltimo() != null && eleito != null
                        && eleito.getHorarioUltimo() != null && c.getHorarioUltimo().isBefore(eleito.getHorarioUltimo())) {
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
                votos = p.getVotos();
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
