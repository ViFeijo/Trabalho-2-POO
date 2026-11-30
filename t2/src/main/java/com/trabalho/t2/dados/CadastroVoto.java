package com.trabalho.t2.dados;

import com.trabalho.t2.exceptions.*;

import java.util.ArrayList;
import java.util.Collections;
import java.time.LocalTime;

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

    public boolean existeId(int id) {
        for (Voto voto : votos) if (voto.getId() == id) return true;
        return false;
    }

    void substituirVotos(ArrayList<Voto> votos) {
        this.votos = votos;
        for (Candidato c : cadastroCandidato.getCandidatos()) c.zerarVotos();
        for (Partido p : cadastroPartido.getPartidos()) p.zerarVotos();
        for (Localidade l : cadastroLocalidade.getLocalidades()) l.zerarVotos();
        for (Voto voto : votos) registrarContadores(voto);
    }

    private void registrarContadores(Voto voto) {
        Candidato candidato = voto.getCandidato();
        candidato.aumentaVotos();
        candidato.registrarHorarioVoto(voto.getHorario());
        candidato.getPartido().aumentaVotos();
        voto.getLocalidade().aumentaVotos();
    }

    public String cadastrarVoto(int id, LocalTime hora, Candidato candidato, Localidade localidade) {
        for (Candidato c : cadastroCandidato.getCandidatos())
            if (c.getSituacaoEnum() == Situacao.ELEITO || c.getSituacaoEnum() == Situacao.NAO_ELEITO)
                return "A apuração já foi finalizada.";
        if (id <= 0) return "Identificador inválido.";
        for (Voto voto : votos) if (voto.getId() == id) return "Já existe um voto com esse identificador.";
        if (hora == null || hora.isBefore(LocalTime.of(8, 0)) || hora.isAfter(LocalTime.of(17, 0)))
            return "O voto deve ser entre 08:00 e 17:00.";
        if (candidato == null || !cadastroCandidato.getCandidatos().contains(candidato)) return "Candidato inválido.";
        if (localidade == null || !cadastroLocalidade.getLocalidades().contains(localidade)) return "Localidade inválida.";
        if (candidato.getSituacaoEnum() != Situacao.ELEGIVEL) return "O candidato não está elegível.";
        if (!candidato.getLocalidade().getCep().equals(localidade.getCep())) return "O candidato pertence a outra localidade.";
        if (localidade.getVotos() >= localidade.getQtdEleitores()) return "A localidade já atingiu a quantidade de eleitores.";
        Voto voto = new Voto(id, hora, candidato, localidade);
        votos.add(voto);
        registrarContadores(voto);
        votos.sort((v1, v2) -> Integer.compare(v2.getId(), v1.getId()));
        return "Voto cadastrado com sucesso.";
    }

    public long contarVotos(Candidato candidato) {
        return candidato.getVotos();
    }

    public Candidato eleito(Localidade localidade) {
        Candidato vencedor = null;
        for (Candidato c : cadastroCandidato.getCandidatos()) {
            Situacao situacao = c.getSituacaoEnum();
            if ((situacao != Situacao.ELEGIVEL && situacao != Situacao.ELEITO)
                    || !c.getLocalidade().getCep().equals(localidade.getCep()) || c.getVotos() == 0) continue;
            if (vencedor == null || c.getVotos() > vencedor.getVotos()
                    || (c.getVotos() == vencedor.getVotos() && c.getHorarioUltimo().isBefore(vencedor.getHorarioUltimo())))
                vencedor = c;
        }
        return vencedor;
    }

    public Partido partidoMaisVotado(CadastroPartido partidos) {
        Partido vencedor = null;
        for (Partido partido : partidos.getPartidos())
            if (partido.getVotos() > 0 && (vencedor == null || partido.getVotos() > vencedor.getVotos())) vencedor = partido;
        return vencedor;
    }

    public String finalizarApuracao() {
        for (Candidato c : cadastroCandidato.getCandidatos())
            if (c.getSituacaoEnum() == Situacao.ELEITO || c.getSituacaoEnum() == Situacao.NAO_ELEITO)
                return "A apuração já foi finalizada.";
        ArrayList<Candidato> eleitos = new ArrayList<>();
        for (Localidade localidade : cadastroLocalidade.getLocalidades()) {
            Candidato vencedor = eleito(localidade);
            if (vencedor != null) eleitos.add(vencedor);
        }
        return cadastroCandidato.finalizarApuracao(eleitos);
    }

    public String cadastrarVoto(String hora, String numeroCandidato, String codigoPartido, String cep) {
        String dadosValidos = validadorDados(hora, numeroCandidato, codigoPartido, cep);
        if (dadosValidos != null)
            return dadosValidos;

        Candidato candidato = cadastroCandidato.candidatoExiste(Integer.parseInt(numeroCandidato));
        if (candidato.getPartido().getCodigo() != Integer.parseInt(codigoPartido)) return "O candidato pertence a outro partido.";
        int id = 1;
        for (Voto voto : votos) if (voto.getId() >= id) id = voto.getId() + 1;
        return cadastrarVoto(id, LocalTime.of(Integer.parseInt(hora), 0), candidato,
                cadastroLocalidade.LocalidadeExiste(cep));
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
