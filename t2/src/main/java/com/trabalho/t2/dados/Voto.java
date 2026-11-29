package com.trabalho.t2.dados;

public class Voto {
    private int id;
    private int hora;

    public Voto(int id, int hora) {
        this.id = id;
        this.hora = hora;
    }

    public int getHora() {
        return hora;
    }

    public int getId() {
        return id;
    }
}
