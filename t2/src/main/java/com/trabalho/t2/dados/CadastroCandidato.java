package com.trabalho.t2.dados;

import com.trabalho.t2.exceptions.*;

import java.util.ArrayList;
import java.util.Collections;

public class CadastroCandidato {
    private ArrayList<Candidato> candidatos;
    private CadastroPartido cadastroPartido;
    private CadastroLocalidade cadastroLocalidade;

    public CadastroCandidato(CadastroPartido cp, CadastroLocalidade cl) {
        candidatos = new ArrayList<>(10);
        cadastroPartido = cp;
        cadastroLocalidade = cl;
    }

    public ArrayList<Candidato> getCandidatos() {
        return new ArrayList<>(candidatos);
    }

    void substituirCandidatos(ArrayList<Candidato> candidatos) {
        this.candidatos = candidatos;
    }

    public String cadastrarCandidato(String numero, String nome, String codigoPartido, String cep,
            String tipo, String dadoEspecifico) {
        String erro = validadorDados(numero, nome, codigoPartido, cep);
        if (erro != null) return erro;
        Partido partido = cadastroPartido.partidoExiste(Integer.parseInt(codigoPartido));
        Localidade localidade = cadastroLocalidade.LocalidadeExiste(cep);
        Candidato candidato;
        if ("Presidente".equals(tipo)) {
            try {
                double patrimonio = Double.parseDouble(dadoEspecifico);
                if (!Double.isFinite(patrimonio)) return "Patrimônio inválido.";
                candidato = new Presidente(Integer.parseInt(numero), nome, patrimonio, partido, localidade);
            } catch (NumberFormatException | NullPointerException e) {
                return "Patrimônio inválido.";
            }
        } else if ("Governador".equals(tipo)) {
            if (dadoEspecifico == null || dadoEspecifico.trim().isEmpty()) return "Informe a escolaridade.";
            candidato = new Governador(Integer.parseInt(numero), nome, dadoEspecifico.trim(), partido, localidade);
        } else {
            return "Tipo de candidato inválido.";
        }
        candidatos.add(candidato);
        partido.getCandidatos().add(candidato);
        candidatos.sort((c1, c2) -> Integer.compare(c2.getNumero(), c1.getNumero()));
        return "Candidato criado com sucesso.";
    }

    public String cadastrarCandidato(String numero, String nome, String codigoPartido, String cep) {
        String dadosValidos = validadorDados(numero, nome, codigoPartido, cep);
        if (dadosValidos != null)
            return dadosValidos;

        int partidoInt = Integer.parseInt(codigoPartido);

        Partido partido = cadastroPartido.partidoExiste(partidoInt);
        Localidade localidade = cadastroLocalidade.LocalidadeExiste(cep);

        Candidato novoCandidato = new Candidato(Integer.parseInt(numero), nome, partido, localidade, 0, 0);
        candidatos.add(novoCandidato);
        partido.getCandidatos().add(novoCandidato);

        Collections.sort(candidatos, (p1, p2) -> {
            return Integer.compare(p1.getNumero(), p2.getNumero());
        });

        Collections.reverse(candidatos);

        return "Candidato criado com sucesso. ";
    }

    private String validadorDados(String numero, String nome, String codigoPartido, String cep) {
        try {
            if (nome == null || nome.trim().length() == 0)
                throw new IllegalArgumentException("Nome inválido.");

            int numeroInt = Integer.parseInt(numero);
            if (numeroInt < 0)
                throw new NumberFormatException(numero + " Precisa ser um número positivo.");
            if (numeroInt <= 0)
                throw new IllegalArgumentException("O número precisa ser maior que 0.");

            if (candidatoExiste(numeroInt) != null)
                throw new DadosRepetidosException("Esse candidato já existe.");

            int partidoInt = Integer.parseInt(codigoPartido);
            if (partidoInt < 0)
                throw new NumberFormatException(codigoPartido + " Precisa ser um número positivo.");
            if (partidoInt <= 0)
                throw new IllegalArgumentException("O número precisa ser maior que 0.");

            if (cadastroPartido.partidoExiste(partidoInt) == null)
                throw new NullPointerException("Esse partido não existe.");

            if (cadastroLocalidade.LocalidadeExiste(cep) == null) {
                throw new NullPointerException("Essa localidade não existe.");
            }

            return null;
        } catch (NumberFormatException exception) {
            return numero + " Não é um número.";
        } catch (IllegalArgumentException exception) {
            return exception.getMessage();
        } catch (DadosRepetidosException exception) {
            return exception.getMessage();
        } catch (NullPointerException exception) {
            return exception.getMessage();
        }
    }

    public Candidato candidatoExiste(int numero) {
        for (Candidato c : candidatos) {
            if (numero == c.getNumero())
                return c;
        }
        return null;
    }

    public String alterarSituacao(String numero, String novaSituacao) {
        String erro = validadorDadosSituacao(numero);
        if (erro != null) return erro;
        try {
            return alterarSituacao(candidatoExiste(Integer.parseInt(numero)), Situacao.deTexto(novaSituacao));
        } catch (IllegalArgumentException e) {
            return "Situação inválida.";
        }
    }

    public String alterarSituacao(Candidato candidato, Situacao novaSituacao) {
        if (candidato == null || !candidatos.contains(candidato)) return "Candidato não encontrado.";
        if (novaSituacao == null) return "Selecione uma situação.";
        Situacao atual = candidato.getSituacaoEnum();
        if (atual == novaSituacao) return "O candidato já está nessa situação.";
        boolean permitida = (atual == Situacao.PRE_CANDIDATO && (novaSituacao == Situacao.ELEGIVEL
                || novaSituacao == Situacao.INELEGIVEL || novaSituacao == Situacao.REMOVIDO))
                || (atual == Situacao.INELEGIVEL && (novaSituacao == Situacao.ELEGIVEL || novaSituacao == Situacao.REMOVIDO))
                || (atual == Situacao.ELEGIVEL && novaSituacao == Situacao.INELEGIVEL);
        if (!permitida) return "Essa alteração de situação não é permitida.";
        candidato.setSituacao(novaSituacao);
        return "Situação alterada com sucesso.";
    }

    String finalizarApuracao(ArrayList<Candidato> eleitos) {
        boolean encontrou = false;
        for (Candidato candidato : candidatos) {
            if (candidato.getSituacaoEnum() == Situacao.ELEGIVEL) {
                candidato.setSituacao(eleitos.contains(candidato) ? Situacao.ELEITO : Situacao.NAO_ELEITO);
                encontrou = true;
            }
        }
        return encontrou ? "Apuração finalizada." : "Não há candidatos elegíveis para apurar.";
    }

    public String removerCandidato(String numero, boolean confirmar) {
        String erro = validadorDadosSituacao(numero);
        if (erro != null) return erro;
        Candidato candidato = candidatoExiste(Integer.parseInt(numero));

        if (!confirmar) {
            return "Remoção cancelada.";
        }

        return alterarSituacao(candidato, Situacao.REMOVIDO);
    }

    private String validadorDadosSituacao(String numero) {
        try {
            int numeroInt = Integer.parseInt(numero);
            if (numeroInt < 0)
                throw new NumberFormatException(numero + " Precisa ser um número positivo.");
            if (numeroInt <= 0)
                throw new IllegalArgumentException("O número precisa ser maior que 0.");

            if (candidatoExiste(numeroInt) == null) {
                throw new IllegalArgumentException("Esse candidato não existe.");
            }
            return null;
        } catch (NumberFormatException exception) {
            return numero + " Não é um número.";
        } catch (IllegalArgumentException exception) {
            return exception.getMessage();
        } catch (NullPointerException exception) {
            return exception.getMessage();
        }
    }
}
