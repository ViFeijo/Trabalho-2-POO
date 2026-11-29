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

    public String cadastrarCandidato(String numero, String nome, String codigoPartido, String cep) {
        String dadosValidos = validadorDados(numero, nome, codigoPartido, cep);
        if (dadosValidos != null)
            return dadosValidos;

        int partidoInt = Integer.parseInt(codigoPartido);

        Partido partido = cadastroPartido.partidoExiste(partidoInt);
        Localidade localidade = cadastroLocalidade.LocalidadeExiste(cep);

        Candidato novoCandidato = new Candidato(Integer.parseInt(numero), nome, partido, localidade, 0, 0);
        candidatos.add(novoCandidato);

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
        validadorDadosSituacao(numero);
        Candidato candidato = candidatoExiste(Integer.parseInt(numero));

        candidato.setSituacao(novaSituacao);

        return "Situação do candidato alterada com sucesso.";
    }

    public String removerCandidato(String numero, boolean confirmar) {
        validadorDadosSituacao(numero);
        Candidato candidato = candidatoExiste(Integer.parseInt(numero));

        if (!confirmar) {
            return "Remoção cancelada.";
        }

        candidato.setSituacao("removido");

        return "Candidato removido com sucesso.";
    }

    private String validadorDadosSituacao(String numero) {
        try {
            int numeroInt = Integer.parseInt(numero);
            if (numeroInt < 0)
                throw new NumberFormatException(numero + " Precisa ser um número positivo.");
            if (numeroInt <= 0)
                throw new IllegalArgumentException("O número precisa ser maior que 0.");

            if (candidatoExiste(numeroInt) == null) {
                throw new DadosRepetidosException("Esse candidato não existe.");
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
