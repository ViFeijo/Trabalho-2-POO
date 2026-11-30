package com.trabalho.t2.dados;

import java.time.LocalTime;

public class Voto {
    private int id;
    private int hora;
    private LocalTime horario;
    private Candidato candidato;
    private Localidade localidade;
    private int numeroCandidato;
    private String cep;
    private int linhaArquivo;

    public Voto(int id, int hora) {
        this.id = id;
        this.hora = hora;
        this.horario = LocalTime.of(hora, 0);
    }

    public Voto(int id, LocalTime horario, Candidato candidato, Localidade localidade) {
        this.id = id;
        this.hora = horario.getHour();
        this.horario = horario;
        this.candidato = candidato;
        this.localidade = localidade;
        this.numeroCandidato = candidato == null ? 0 : candidato.getNumero();
        this.cep = localidade == null ? "" : localidade.getCep();
    }

    public Voto(int id, int hora, int numeroCandidato, String cep) {
        this(id, hora, numeroCandidato, cep, 0);
    }

    public Voto(int id, int hora, int numeroCandidato, String cep, int linhaArquivo) {
        this.id = id;
        this.hora = hora;
        this.candidato = null;
        this.localidade = null;
        this.numeroCandidato = numeroCandidato;
        this.cep = cep;
        this.linhaArquivo = linhaArquivo;
    }

    public LocalTime getHorario() { return horario; }
    public Candidato getCandidato() { return candidato; }
    public Localidade getLocalidade() { return localidade; }

    public int getHora() {
        return hora;
    }

    public int getId() {
        return id;
    }

    public int getNumeroCandidato() { return numeroCandidato; }
    public String getCep() { return cep; }
    public int getLinhaArquivo() { return linhaArquivo; }

    public String getDescricao() {
        return id + " - " + hora + " - " + numeroCandidato + " - " + cep;
    }
}
