package com.trabalho.t2.dados;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalTime;
import java.util.ArrayList;

public class Persistencia {
    public String salvar(String nome, CadastroPartido cadastroPartido, CadastroLocalidade cadastroLocalidade,
            CadastroCandidato cadastroCandidato, CadastroVoto cadastroVoto, ApuraVotos apuraVotos) {
        try {
            validarNome(nome);
            ArrayList<String> partidos = linhasPartidos(cadastroPartido);
            ArrayList<String> localidades = linhasLocalidades(cadastroLocalidade);
            ArrayList<String> candidatos = linhasCandidatos(cadastroCandidato);
            ArrayList<String> votos = linhasVotos(cadastroVoto);
            ArrayList<String> pendentes = linhasVotosPendentes(apuraVotos);
            validarLinhas(partidos, 2);
            validarLinhas(localidades, 4);
            validarLinhas(candidatos, 7);
            validarLinhas(votos, 4);
            validarLinhas(pendentes, 4);
            File pasta = new File("dados");
            if (!pasta.exists() && !pasta.mkdirs()) return "Erro ao salvar os dados.";
            gravar(new File(pasta, nome + "_PARTIDOS.CSV"), "cod;nome", partidos);
            gravar(new File(pasta, nome + "_LOCALIDADES.CSV"), "cep;nome;qtd_eleitores;tipo_local", localidades);
            gravar(new File(pasta, nome + "_CANDIDATOS.CSV"), "numero;nome;codigo;cep;tipo;patrimonio_escolaridade;situacao", candidatos);
            gravar(new File(pasta, nome + "_VOTOS.CSV"), "id;hora;numero;cep", votos);
            gravar(new File(pasta, nome + "_VOTOS_PENDENTES.CSV"), "id;hora;numero;cep", pendentes);
            return "Dados salvos com sucesso.";
        } catch (Exception e) {
            return "Erro ao salvar os dados.";
        }
    }

    public String carregar(String nome, CadastroPartido cadastroPartido, CadastroLocalidade cadastroLocalidade,
            CadastroCandidato cadastroCandidato, CadastroVoto cadastroVoto, ApuraVotos apuraVotos) {
        try {
            validarNome(nome);
            File pasta = new File("dados");
            ArrayList<Partido> partidos = lerPartidos(ler(new File(pasta, nome + "_PARTIDOS.CSV"), 2));
            ArrayList<Localidade> localidades = lerLocalidades(ler(new File(pasta, nome + "_LOCALIDADES.CSV"), 4));
            ArrayList<Candidato> candidatos = lerCandidatos(ler(new File(pasta, nome + "_CANDIDATOS.CSV"), 7), partidos, localidades);
            ArrayList<Voto> votos = lerVotos(ler(new File(pasta, nome + "_VOTOS.CSV"), 4), candidatos, localidades);
            ArrayList<Voto> pendentes = new ArrayList<>();
            File arquivoPendentes = new File(pasta, nome + "_VOTOS_PENDENTES.CSV");
            if (arquivoPendentes.exists()) pendentes = lerVotosPendentes(ler(arquivoPendentes, 4), votos);
            cadastroPartido.substituirPartidos(partidos);
            cadastroLocalidade.substituirLocalidades(localidades);
            cadastroCandidato.substituirCandidatos(candidatos);
            cadastroVoto.substituirVotos(votos);
            apuraVotos.substituirVotosPendentes(pendentes);
            String resultado = apuraVotos.processarVotosPendentes(cadastroVoto);
            return "Dados carregados com sucesso." + (resultado.isEmpty() ? "" : " " + resultado);
        } catch (Exception e) {
            return "Erro ao carregar os dados.";
        }
    }

    private ArrayList<String> linhasPartidos(CadastroPartido cadastro) {
        ArrayList<String> linhas = new ArrayList<>();
        for (Partido partido : cadastro.getPartidos()) linhas.add(partido.getCodigo() + ";" + partido.getNome());
        return linhas;
    }

    private ArrayList<String> linhasLocalidades(CadastroLocalidade cadastro) {
        ArrayList<String> linhas = new ArrayList<>();
        for (Localidade localidade : cadastro.getLocalidades())
            linhas.add(localidade.getCep() + ";" + localidade.getNome() + ";" + localidade.getQtdEleitores()
                    + ";" + localidade.getTipoLocalidade().name());
        return linhas;
    }

    private ArrayList<String> linhasCandidatos(CadastroCandidato cadastro) {
        ArrayList<String> linhas = new ArrayList<>();
        for (Candidato candidato : cadastro.getCandidatos()) {
            String tipo = "";
            String extra = "";
            if (candidato instanceof Presidente) {
                tipo = "1";
                extra = Double.toString(((Presidente) candidato).getPatrimonio());
            } else if (candidato instanceof Governador) {
                tipo = "2";
                extra = ((Governador) candidato).getEscolaridade();
            }
            linhas.add(candidato.getNumero() + ";" + candidato.getNome() + ";" + candidato.getPartido().getCodigo()
                    + ";" + candidato.getLocalidade().getCep() + ";" + tipo + ";" + extra + ";" + candidato.getSituacao());
        }
        return linhas;
    }

    private ArrayList<String> linhasVotos(CadastroVoto cadastro) {
        ArrayList<String> linhas = new ArrayList<>();
        for (Voto voto : cadastro.getVotos())
            linhas.add(voto.getId() + ";" + voto.getHorario() + ";" + voto.getCandidato().getNumero()
                    + ";" + voto.getLocalidade().getCep());
        return linhas;
    }

    private ArrayList<String> linhasVotosPendentes(ApuraVotos apuraVotos) {
        ArrayList<String> linhas = new ArrayList<>();
        for (Voto voto : apuraVotos.getVotosPendentes())
            linhas.add(voto.getId() + ";" + voto.getHora() + ";" + voto.getNumeroCandidato() + ";" + voto.getCep());
        return linhas;
    }

    private ArrayList<Voto> lerVotosPendentes(ArrayList<String> linhas, ArrayList<Voto> votosContados) {
        ArrayList<Voto> pendentes = new ArrayList<>();
        int numeroLinha = 1;
        for (String linha : linhas) {
            numeroLinha++;
            ArrayList<String> campos = separarCampos(linha);
            if (campos.size() != 4) throw new IllegalArgumentException();
            int id = Integer.parseInt(campos.get(0));
            for (Voto voto : votosContados) if (voto.getId() == id) throw new IllegalArgumentException();
            for (Voto voto : pendentes) if (voto.getId() == id) throw new IllegalArgumentException();
            int hora = Integer.parseInt(campos.get(1));
            int numero = Integer.parseInt(campos.get(2));
            if (id <= 0 || hora < 0 || hora > 23 || numero <= 0 || campos.get(3).isBlank())
                throw new IllegalArgumentException();
            pendentes.add(new Voto(id, hora, numero, campos.get(3), numeroLinha));
        }
        return pendentes;
    }

    private void validarNome(String nome) {
        if (nome == null || !nome.matches("[A-Za-z0-9_-]+")) throw new IllegalArgumentException();
    }

    private void validarLinhas(ArrayList<String> linhas, int quantidadeCampos) {
        for (String linha : linhas) {
            if (linha.contains("\n") || linha.contains("\r")
                    || separarCampos(linha).size() != quantidadeCampos)
                throw new IllegalArgumentException();
        }
    }

    private void gravar(File arquivo, String cabecalho, ArrayList<String> linhas) throws IOException {
        try (BufferedWriter escritor = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(arquivo), StandardCharsets.UTF_8))) {
            escritor.write(cabecalho);
            escritor.newLine();
            for (String linha : linhas) {
                escritor.write(linha);
                escritor.newLine();
            }
        }
    }

    private ArrayList<String> ler(File arquivo, int quantidadeCampos) throws IOException {
        ArrayList<String> linhas = new ArrayList<>();
        try (BufferedReader leitor = new BufferedReader(new InputStreamReader(new FileInputStream(arquivo), StandardCharsets.UTF_8))) {
            String cabecalho = leitor.readLine();
            if (cabecalho == null || separarCampos(cabecalho).size() != quantidadeCampos)
                throw new IllegalArgumentException();
            String linha;
            while ((linha = leitor.readLine()) != null) if (!linha.trim().isEmpty()) linhas.add(linha);
        }
        return linhas;
    }

    private ArrayList<Partido> lerPartidos(ArrayList<String> linhas) {
        ArrayList<Partido> partidos = new ArrayList<>();
        for (String linha : linhas) {
            ArrayList<String> campos = separarCampos(linha);
            if (campos.size() != 2) throw new IllegalArgumentException();
            int codigo = Integer.parseInt(campos.get(0));
            if (codigo <= 0 || campos.get(1).isBlank()) throw new IllegalArgumentException();
            for (Partido partido : partidos) if (partido.getCodigo() == codigo) throw new IllegalArgumentException();
            partidos.add(new Partido(codigo, campos.get(1)));
        }
        return partidos;
    }

    private ArrayList<Localidade> lerLocalidades(ArrayList<String> linhas) {
        ArrayList<Localidade> localidades = new ArrayList<>();
        for (String linha : linhas) {
            ArrayList<String> campos = separarCampos(linha);
            if (campos.size() != 4) throw new IllegalArgumentException();
            if (!campos.get(0).matches("[0-9]{5}-[0-9]{2}") || campos.get(1).isBlank()) throw new IllegalArgumentException();
            if (Long.parseLong(campos.get(2)) < 0) throw new IllegalArgumentException();
            for (Localidade localidade : localidades) if (localidade.getCep().equals(campos.get(0))) throw new IllegalArgumentException();
            localidades.add(new Localidade(Long.parseLong(campos.get(2)), campos.get(0), campos.get(1),
                    TipoLocalidade.valueOf(campos.get(3))));
        }
        return localidades;
    }

    private ArrayList<Candidato> lerCandidatos(ArrayList<String> linhas, ArrayList<Partido> partidos,
            ArrayList<Localidade> localidades) {
        ArrayList<Candidato> candidatos = new ArrayList<>();
        for (String linha : linhas) {
            ArrayList<String> campos = separarCampos(linha);
            if (campos.size() != 7) throw new IllegalArgumentException();
            int numero = Integer.parseInt(campos.get(0));
            if (numero <= 0 || campos.get(1).isBlank()) throw new IllegalArgumentException();
            for (Candidato c : candidatos) if (c.getNumero() == numero) throw new IllegalArgumentException();
            Partido partido = acharPartido(partidos, Integer.parseInt(campos.get(2)));
            Localidade localidade = acharLocalidade(localidades, campos.get(3));
            if (partido == null || localidade == null) throw new IllegalArgumentException();
            Candidato candidato;
            if (campos.get(4).equals("1")) candidato = new Presidente(numero, campos.get(1), Double.parseDouble(campos.get(5)), partido, localidade);
            else if (campos.get(4).equals("2")) candidato = new Governador(numero, campos.get(1), campos.get(5), partido, localidade);
            else throw new IllegalArgumentException();
            candidato.setSituacao(Situacao.deTexto(campos.get(6)));
            candidatos.add(candidato);
            partido.getCandidatos().add(candidato);
        }
        return candidatos;
    }

    private ArrayList<Voto> lerVotos(ArrayList<String> linhas, ArrayList<Candidato> candidatos,
            ArrayList<Localidade> localidades) {
        ArrayList<Voto> votos = new ArrayList<>();
        for (String linha : linhas) {
            ArrayList<String> campos = separarCampos(linha);
            if (campos.size() != 4) throw new IllegalArgumentException();
            int id = Integer.parseInt(campos.get(0));
            if (id <= 0) throw new IllegalArgumentException();
            for (Voto voto : votos) if (voto.getId() == id) throw new IllegalArgumentException();
            Candidato candidato = acharCandidato(candidatos, Integer.parseInt(campos.get(2)));
            Localidade localidade = acharLocalidade(localidades, campos.get(3));
            if (candidato == null || localidade == null) throw new IllegalArgumentException();
            LocalTime hora = campos.get(1).contains(":") ? LocalTime.parse(campos.get(1))
                    : LocalTime.of(Integer.parseInt(campos.get(1)), 0);
            if (hora.isBefore(LocalTime.of(8, 0)) || hora.isAfter(LocalTime.of(17, 0))) throw new IllegalArgumentException();
            votos.add(new Voto(id, hora, candidato, localidade));
        }
        votos.sort((a, b) -> Integer.compare(b.getId(), a.getId()));
        return votos;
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

    private Partido acharPartido(ArrayList<Partido> lista, int codigo) {
        for (Partido partido : lista) if (partido.getCodigo() == codigo) return partido;
        return null;
    }

    private Localidade acharLocalidade(ArrayList<Localidade> lista, String cep) {
        for (Localidade localidade : lista) if (localidade.getCep().equals(cep)) return localidade;
        return null;
    }

    private Candidato acharCandidato(ArrayList<Candidato> lista, int numero) {
        for (Candidato candidato : lista) if (candidato.getNumero() == numero) return candidato;
        return null;
    }
}
