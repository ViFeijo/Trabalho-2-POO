package com.trabalho.t2.dados;

import java.io.*;
import java.util.ArrayList;

public class Persistencia {

    public static String salvar(String nome, CadastroPartido cadastroPartido, CadastroLocalidade cadastroLocalidade,
            CadastroCandidato cadastroCandidato) {
        try {
            ArrayList<Partido> partidos = cadastroPartido.getPartidos();
            ArrayList<Localidade> localidades = cadastroLocalidade.getLocalidades();
            ArrayList<Candidato> candidatos = cadastroCandidato.getCandidatos();

            File pasta = new File("dados");
            if (!pasta.exists())
                pasta.mkdir();

            ArrayList<String> linhas = new ArrayList<String>();
            for (Partido p : partidos)
                linhas.add(p.getCodigo() + ";" + p.getNome());
            gravar(new File(pasta, nome + ".partidos"), linhas);

            linhas = new ArrayList<String>();
            for (Localidade l : localidades)
                linhas.add(l.getQtdEleitores() + ";" + l.getCep() + ";" + l.getNome() + ";"
                        + l.getTipoLocalidade().name());
            gravar(new File(pasta, nome + ".localidades"), linhas);

            linhas = new ArrayList<String>();
            for (Candidato c : candidatos) {
                String classe = "Candidato";
                String extra = "";
                if (c instanceof Presidente) {
                    classe = "Presidente";
                    extra = Double.toString(((Presidente) c).getPatrimonio());
                } else if (c instanceof Governador) {
                    classe = "Governador";
                    extra = ((Governador) c).getEscolaridade();
                }
                linhas.add(classe + ";" + c.getNumero() + ";" + c.getNome() + ";" + c.getSituacao() + ";"
                        + c.getPartido().getCodigo() + ";" + c.getLocalidade().getCep() + ";" + extra);
            }
            gravar(new File(pasta, nome + ".candidatos"), linhas);

            return "Dados salvos com sucesso.";
        } catch (Exception e) {
            return "Erro ao salvar os dados.";
        }
    }

    public static String carregar(String nome, CadastroPartido cadastroPartido, CadastroLocalidade cadastroLocalidade,
            CadastroCandidato cadastroCandidato) {
        try {
            File pasta = new File("dados");

            ArrayList<Partido> partidos = lerPartidos(ler(new File(pasta, nome + ".partidos")));
            ArrayList<Localidade> localidades = lerLocalidades(ler(new File(pasta, nome + ".localidades")));
            ArrayList<Candidato> candidatos = lerCandidatos(ler(new File(pasta, nome + ".candidatos")),
                    partidos, localidades);

            cadastroPartido.substituirPartidos(partidos);
            cadastroLocalidade.substituirLocalidades(localidades);
            cadastroCandidato.substituirCandidatos(candidatos);

            return "Dados carregados com sucesso.";
        } catch (Exception e) {
            return "Erro ao carregar os dados.";
        }
    }

    private static void gravar(File arquivo, ArrayList<String> linhas) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(arquivo), "UTF-8"))) {
            for (String linha : linhas)
                bw.write(linha + "\n");
        }
    }

    private static ArrayList<String> ler(File arquivo) throws IOException {
        ArrayList<String> linhas = new ArrayList<String>();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(arquivo), "UTF-8"))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                if (linha.trim().length() > 0)
                    linhas.add(linha);
            }
        }
        return linhas;
    }

    private static ArrayList<Partido> lerPartidos(ArrayList<String> linhas) {
        ArrayList<Partido> lista = new ArrayList<Partido>();
        for (String linha : linhas) {
            String[] campos = linha.split(";", -1);
            lista.add(new Partido(Integer.parseInt(campos[0]), campos[1]));
        }
        return lista;
    }

    private static ArrayList<Localidade> lerLocalidades(ArrayList<String> linhas) {
        ArrayList<Localidade> lista = new ArrayList<Localidade>();
        for (String linha : linhas) {
            String[] campos = linha.split(";", -1);
            lista.add(new Localidade(Long.parseLong(campos[0]), campos[1], campos[2],
                    TipoLocalidade.valueOf(campos[3])));
        }
        return lista;
    }

    private static ArrayList<Candidato> lerCandidatos(ArrayList<String> linhas, ArrayList<Partido> partidos,
            ArrayList<Localidade> localidades) {
        ArrayList<Candidato> lista = new ArrayList<Candidato>();
        for (String linha : linhas) {
            String[] campos = linha.split(";", -1);
            int numero = Integer.parseInt(campos[1]);
            Partido partido = acharPartido(partidos, Integer.parseInt(campos[4]));
            Localidade localidade = acharLocalidade(localidades, campos[5]);

            Candidato c;
            if (campos[0].equals("Candidato"))
                c = new Candidato(numero, campos[2], partido, localidade);
            else if (campos[0].equals("Presidente"))
                c = new Presidente(numero, campos[2], Double.parseDouble(campos[6]), partido, localidade);
            else if (campos[0].equals("Governador"))
                c = new Governador(numero, campos[2], campos[6], partido, localidade);
            else
                throw new IllegalArgumentException();

            c.setSituacao(campos[3]);
            lista.add(c);
        }
        return lista;
    }

    private static Partido acharPartido(ArrayList<Partido> lista, int codigo) {
        for (Partido p : lista) {
            if (p.getCodigo() == codigo)
                return p;
        }
        return null;
    }

    private static Localidade acharLocalidade(ArrayList<Localidade> lista, String cep) {
        for (Localidade l : lista) {
            if (l.getCep().equals(cep))
                return l;
        }
        return null;
    }
}
