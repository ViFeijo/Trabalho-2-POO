package com.trabalho.t2.dados;

import java.time.LocalTime;

public class Candidato {
    private int numero;
    private String nome;
    private String situacao;
    private Partido partido;
    private Localidade localidade;
    private int votos;
    private int horaUltimo;
    private LocalTime horarioUltimo;

    public Candidato(int numero, String nome, Partido partido, Localidade localidade, int votos, int horaUltimo) {
        this.numero = numero;
        this.nome = nome;
        situacao = "pré-candidato";
        this.partido = partido;
        this.localidade = localidade;
        this.votos = votos;
        this.horaUltimo = horaUltimo;
        if (horaUltimo >= 0 && horaUltimo <= 23 && votos > 0) {
            horarioUltimo = LocalTime.of(horaUltimo, 0);
        }
    }

    public Candidato(int numero, String nome, Partido partido, Localidade localidade) {
        this(numero, nome, partido, localidade, 0, 0);
    }

    public String getNome() {
        return nome;
    }

    public int getNumero() {
        return numero;
    }

    public String getSituacao() {
        return situacao;
    }

    public Situacao getSituacaoEnum() {
        return Situacao.deTexto(situacao);
    }

    public Localidade getLocalidade() {
        return localidade;
    }

    public Partido getPartido() {
        return partido;
    }

    public int getVotos() {
        return votos;
    }

    public void setSituacao(String situacao) {
        this.situacao = situacao;
    }

    public void setSituacao(Situacao situacao) {
        this.situacao = situacao.getDescricao();
    }

    public void aumentaVotos() {
        this.votos += 1;
    }

    void zerarVotos() {
        votos = 0;
        horaUltimo = 0;
        horarioUltimo = null;
    }

    public LocalTime getHorarioUltimo() {
        return horarioUltimo;
    }

    void registrarHorarioVoto(LocalTime hora) {
        if (horarioUltimo == null || hora.isAfter(horarioUltimo)) {
            horarioUltimo = hora;
            horaUltimo = hora.getHour();
        }
    }

    public int getHoraUltimo() {
        return horaUltimo;
    }

    public void setHoraUltimo(int horaUltimo) {
        this.horaUltimo = horaUltimo;
    }

    public String getDescricao() {
        return "Número: " + numero
                + " - Nome: " + nome
                + " - Situação: " + situacao
                + " - Partido: " + partido.getNome()
                + " (" + partido.getCodigo() + ")"
                + " - Localidade: " + localidade.getNome()
                + " (" + localidade.getCep() + ")"
                + " - Votos: " + votos
                + " - Horário do último voto: " + (horarioUltimo == null ? "nenhum" : horarioUltimo);
    }
}
