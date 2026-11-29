package com.trabalho.t2.dados;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

public class Persistencia {
    public static String salvar(String nome, CadastroPartido partidos, CadastroLocalidade localidades,
            CadastroCandidato candidatos) {
        Path[] tmp = new Path[3];
        try {
            nome = nome(nome);
            String[] texto = {
                    partidos(partidos.getPartidos()),
                    localidades(localidades.getLocalidades()),
                    candidatos(candidatos.getCandidatos())
            };
            Path dir = Path.of("dados");
            Files.createDirectories(dir);
            String[] ext = { ".partidos", ".localidades", ".candidatos" };
            for (int i = 0; i < 3; i++) {
                tmp[i] = dir.resolve(nome + ext[i] + ".tmp");
                Files.writeString(tmp[i], texto[i], StandardCharsets.UTF_8);
            }
            for (int i = 0; i < 3; i++) {
                // shortcut: se o 2º move falhar, o 1º final já foi trocado; cópia do antigo se isso aparecer
                Files.move(tmp[i], dir.resolve(nome + ext[i]), StandardCopyOption.REPLACE_EXISTING);
                tmp[i] = null;
            }
            return "Dados salvos com sucesso.";
        } catch (Exception e) {
            for (Path p : tmp)
                if (p != null)
                    try {
                        Files.deleteIfExists(p);
                    } catch (IOException ignored) {
                    }
            return "Erro ao salvar os dados.";
        }
    }

    public static String carregar(String nome, CadastroPartido partidos, CadastroLocalidade localidades,
            CadastroCandidato candidatos) {
        try {
            nome = nome(nome);
            Path dir = Path.of("dados");
            var p = lerPartidos(dir.resolve(nome + ".partidos"));
            var l = lerLocalidades(dir.resolve(nome + ".localidades"));
            var c = lerCandidatos(dir.resolve(nome + ".candidatos"), p, l);
            partidos.substituirPartidos(p);
            localidades.substituirLocalidades(l);
            candidatos.substituirCandidatos(c);
            return "Dados carregados com sucesso.";
        } catch (Exception e) {
            return "Erro ao carregar os dados.";
        }
    }

    private static String nome(String nome) {
        if (nome == null || !nome.trim().matches("[\\p{L}\\p{N}_-]+"))
            throw new IllegalArgumentException();
        return nome.trim();
    }

    private static String campo(String s) {
        if (s == null || s.indexOf(';') >= 0 || s.indexOf('\n') >= 0 || s.indexOf('\r') >= 0)
            throw new IllegalArgumentException();
        return s;
    }

    private static String partidos(List<Partido> lista) {
        var sb = new StringBuilder();
        for (Partido p : lista)
            sb.append(p.getCodigo()).append(';').append(campo(p.getNome())).append('\n');
        return sb.toString();
    }

    private static String localidades(List<Localidade> lista) {
        var sb = new StringBuilder();
        for (Localidade l : lista)
            sb.append(l.getQtdEleitores()).append(';').append(l.getCep()).append(';')
                    .append(campo(l.getNome())).append(';').append(l.getTipoLocalidade().name()).append('\n');
        return sb.toString();
    }

    private static String candidatos(List<Candidato> lista) {
        var sb = new StringBuilder();
        for (Candidato c : lista) {
            String extra = "";
            if (c instanceof Presidente p)
                extra = Double.toString(p.getPatrimonio());
            else if (c instanceof Governador g)
                extra = campo(g.getEscolaridade());
            sb.append(c.getClass().getSimpleName()).append(';').append(c.getNumero()).append(';')
                    .append(campo(c.getNome())).append(';').append(campo(c.getSituacao())).append(';')
                    .append(c.getPartido().getCodigo()).append(';').append(c.getLocalidade().getCep()).append(';')
                    .append(extra).append('\n');
        }
        return sb.toString();
    }

    private static ArrayList<Partido> lerPartidos(Path path) throws IOException {
        var lista = new ArrayList<Partido>();
        var codigos = new HashSet<Integer>();
        for (String linha : Files.readAllLines(path, StandardCharsets.UTF_8)) {
            if (linha.isBlank())
                continue;
            String[] f = linha.split(";", -1);
            if (f.length != 2)
                throw new IllegalArgumentException();
            int codigo = Integer.parseInt(f[0]);
            if (!codigos.add(codigo))
                throw new IllegalArgumentException();
            lista.add(new Partido(codigo, f[1]));
        }
        return lista;
    }

    private static ArrayList<Localidade> lerLocalidades(Path path) throws IOException {
        var lista = new ArrayList<Localidade>();
        var ceps = new HashSet<String>();
        for (String linha : Files.readAllLines(path, StandardCharsets.UTF_8)) {
            if (linha.isBlank())
                continue;
            String[] f = linha.split(";", -1);
            if (f.length != 4)
                throw new IllegalArgumentException();
            if (!ceps.add(f[1]))
                throw new IllegalArgumentException();
            lista.add(new Localidade(Long.parseLong(f[0]), f[1], f[2], TipoLocalidade.valueOf(f[3])));
        }
        return lista;
    }

    private static ArrayList<Candidato> lerCandidatos(Path path, ArrayList<Partido> partidos,
            ArrayList<Localidade> localidades) throws IOException {
        var porCodigo = new HashMap<Integer, Partido>();
        for (Partido p : partidos)
            porCodigo.put(p.getCodigo(), p);
        var porCep = new HashMap<String, Localidade>();
        for (Localidade l : localidades)
            porCep.put(l.getCep(), l);
        var lista = new ArrayList<Candidato>();
        var numeros = new HashSet<Integer>();
        for (String linha : Files.readAllLines(path, StandardCharsets.UTF_8)) {
            if (linha.isBlank())
                continue;
            String[] f = linha.split(";", -1);
            if (f.length != 7)
                throw new IllegalArgumentException();
            int numero = Integer.parseInt(f[1]);
            if (!numeros.add(numero))
                throw new IllegalArgumentException();
            Partido partido = porCodigo.get(Integer.parseInt(f[4]));
            Localidade localidade = porCep.get(f[5]);
            if (partido == null || localidade == null)
                throw new IllegalArgumentException();
            Candidato c = switch (f[0]) {
                case "Candidato" -> {
                    if (!f[6].isEmpty())
                        throw new IllegalArgumentException();
                    yield new Candidato(numero, f[2], partido, localidade);
                }
                case "Presidente" -> new Presidente(numero, f[2], Double.parseDouble(f[6]), partido, localidade);
                case "Governador" -> new Governador(numero, f[2], f[6], partido, localidade);
                default -> throw new IllegalArgumentException();
            };
            c.setSituacao(f[3]);
            lista.add(c);
        }
        return lista;
    }
}
