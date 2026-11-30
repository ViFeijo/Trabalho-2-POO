package com.trabalho.t2.app;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

import com.trabalho.t2.dados.ApuraVotos;
import com.trabalho.t2.dados.Sistema;

public class AppACMEPolling {
    private Sistema sistema;

    public AppACMEPolling() {
        inicializar();
    }

    public void inicializar() {
        sistema = new Sistema();
        StringBuilder erros = new StringBuilder();
        lerCadastros("PARTIDOS.CSV", 2, erros);
        lerCadastros("LOCALIDADES.CSV", 4, erros);
        lerCadastros("CANDIDATOS.CSV", 6, erros);
        ApuraVotos apuracao = sistema.getApuraVotos();
        String errosVotos = apuracao.lerVotos(sistema.getCadastroVoto(), Path.of("dados", "VOTOS.CSV"));
        if (!errosVotos.isEmpty()) erros.append(errosVotos);
        sistema.setMensagemInicializacao(erros.length() == 0 ? "Arquivos iniciais carregados. "
                : "Inicialização: " + erros);
    }

    private void lerCadastros(String nome, int quantidadeCampos, StringBuilder erros) {
        try (BufferedReader leitor = Files.newBufferedReader(Path.of("dados", nome), StandardCharsets.UTF_8)) {
            String cabecalho = leitor.readLine();
            if (cabecalho == null || separarCampos(cabecalho).size() != quantidadeCampos) {
                erros.append(nome).append(": cabeçalho inválido. ");
                return;
            }
            String linha;
            int numeroLinha = 1;
            while ((linha = leitor.readLine()) != null) {
                numeroLinha++;
                if (linha.trim().isEmpty()) continue;
                try {
                    ArrayList<String> campos = separarCampos(linha);
                    if (campos.size() != quantidadeCampos) throw new IllegalArgumentException("Quantidade de campos inválida.");
                    String resultado;
                    if (nome.equals("PARTIDOS.CSV")) {
                        resultado = sistema.getCadastroPartido().cadastrarPartido(campos.get(0), campos.get(1));
                    } else if (nome.equals("LOCALIDADES.CSV")) {
                        resultado = sistema.getCadastroLocalidade().cadastrarLocalidade(
                                campos.get(2), campos.get(0), campos.get(1), campos.get(3));
                    } else {
                        String tipo = campos.get(4).equals("1") ? "Presidente"
                                : campos.get(4).equals("2") ? "Governador" : null;
                        if (tipo == null) throw new IllegalArgumentException("Tipo de candidato inválido.");
                        resultado = sistema.getCadastroCandidato().cadastrarCandidato(
                                campos.get(0), campos.get(1), campos.get(2), campos.get(3), tipo, campos.get(5));
                    }
                    if (!resultado.toLowerCase().contains("sucesso"))
                        erros.append(nome).append(" linha ").append(numeroLinha).append(": ").append(resultado).append(" ");
                } catch (RuntimeException e) {
                    erros.append(nome).append(" linha ").append(numeroLinha).append(": ")
                            .append(e.getMessage() == null ? "Dados inválidos." : e.getMessage()).append(" ");
                }
            }
        } catch (IOException e) {
            erros.append(nome).append(": arquivo não encontrado ou não pôde ser lido. ");
        }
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

    public Sistema getSistema() { return sistema; }
}
