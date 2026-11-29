package com.trabalho.t2.dados;

import com.trabalho.t2.exceptions.*;

import java.util.ArrayList;
import java.util.Collections;

public class CadastroVoto {
    private ArrayList<Voto> votos;
    private CadastroCandidato cadastroCandidato;
    private CadastroPartido cadastroPartido;
    private CadastroLocalidade cadastroLocalidade;

    public CadastroVoto(CadastroCandidato cc, CadastroPartido cp, CadastroLocalidade cl) {
        votos = new ArrayList<>(10);
        cadastroCandidato = cc;
        cadastroPartido = cp;
        cadastroLocalidade = cl;
    }

    public ArrayList<Voto> getVotos() {
        return new ArrayList<>(votos);
    }

    public String cadastrarVoto(String hora, String numeroCandidato, String codigoPartido, String cep) {
        String dadosValidos = validadorDados(hora, numeroCandidato, codigoPartido, cep);
        if (dadosValidos != null)
            return dadosValidos;

        int candidatoInt = Integer.parseInt(numeroCandidato);
        Candidato candidato = cadastroCandidato.candidatoExiste(candidatoInt);
        candidato.aumentaVotos();
        candidato.setHoraUltimo(Integer.parseInt(hora));

        int partidoInt = Integer.parseInt(codigoPartido);
        Partido partido = cadastroPartido.partidoExiste(partidoInt);
        partido.aumentaVotos();

        Localidade localidade = cadastroLocalidade.LocalidadeExiste(cep);
        localidade.aumentaVotos();

        int id = votos.size();

        Voto novoVoto = new Voto(id, Integer.parseInt(hora));
        votos.add(novoVoto);

        Collections.sort(votos, (p1, p2) -> {
            return Integer.compare(p1.getId(), p2.getId());
        });

        Collections.reverse(votos);

        return "Candidato criado com sucesso. ";
    }

    private String validadorDados(String hora, String numeroCandidato, String codigoPartido, String cep) {
        try {
            int horaInt = Integer.parseInt(hora);
            if (horaInt < 8 || horaInt > 17)
                throw new HoraInvalidaException("O horario de voto é só das 8 até as 17.");

            int partidoInt = Integer.parseInt(codigoPartido);
            if (partidoInt < 0)
                throw new NumberFormatException(codigoPartido + " Precisa ser um número positivo.");
            if (cadastroPartido.partidoExiste(partidoInt) == null)
                throw new NullPointerException("Esse partido não existe.");

            int numeroCandidatoInt = Integer.parseInt(numeroCandidato);
            if (numeroCandidatoInt < 0)
                throw new NumberFormatException(numeroCandidato + " Precisa ser um número positivo.");

            if (cadastroCandidato.candidatoExiste(numeroCandidatoInt) == null)
                throw new NullPointerException("Esse candidato não existe.");

            if (cadastroLocalidade.LocalidadeExiste(cep) == null) {
                throw new NullPointerException("Essa localidade não existe.");
            }

            return null;
        } catch (HoraInvalidaException exception) {
            return exception.getMessage();
        } catch (NumberFormatException exception) {
            return "Isso não parece ser um número válido.";
        } catch (IllegalArgumentException exception) {
            return exception.getMessage();
        } catch (NullPointerException exception) {
            return exception.getMessage();
        }
    }
}
