package com.trabalho.t2.dados;

import com.trabalho.t2.exceptions.*;

import java.util.ArrayList;

public class CadastroCandidato {
    private ArrayList<Candidato> candidatos;

    public CadastroCandidato() {
        candidatos = new ArrayList<>(10);
    }

    public String cadastrarCandidato(String numero, String nome, String codigoPartido, String cep) {
        String dadosValidos = validadorDados(numero, nome, codigoPartido, cep);
        if (dadosValidos != null)
            return dadosValidos;

        Candidato novoCandidato = new Candidato(Integer.parseInt(numero), nome);
        candidatos.add(novoCandidato);
        for (Candidato c : candidatos) {
            System.out.println(c.getSituacao() + c.getNome());
        }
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

            if (candidatoExiste(numeroInt))
                throw new DadosRepetidosException("Esse candidato já existe.");

            int partidoInt = Integer.parseInt(codigoPartido);
            if (partidoInt < 0)
                throw new NumberFormatException(codigoPartido + " Precisa ser um número positivo.");
            if (partidoInt <= 0)
                throw new IllegalArgumentException("O número precisa ser maior que 0.");

            CadastroPartido cp = new CadastroPartido();
            if (!cp.partidoExiste(partidoInt))
                throw new NullPointerException("Esse partido não existe.");

            CadastroLocalidade cl = new CadastroLocalidade();
            if (!cl.LocalidadeExiste(cep)) {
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

    private boolean candidatoExiste(int numero) {
        for (Candidato c : candidatos) {
            if (numero == c.getNumero())
                return true;
        }
        return false;
    }
}
