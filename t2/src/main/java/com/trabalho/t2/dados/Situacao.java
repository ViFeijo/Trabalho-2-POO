package com.trabalho.t2.dados;

public enum Situacao {
    PRE_CANDIDATO("Pré-candidato"),
    ELEGIVEL("Elegível"),
    INELEGIVEL("Inelegível"),
    REMOVIDO("Removido"),
    ELEITO("Eleito"),
    NAO_ELEITO("Não eleito");

    private final String descricao;

    private Situacao(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    public static Situacao deTexto(String texto) {
        for (Situacao situacao : values()) {
            if (situacao.name().equalsIgnoreCase(texto)
                    || situacao.getDescricao().equalsIgnoreCase(texto)) {
                return situacao;
            }
        }
        throw new IllegalArgumentException("Situação inválida: " + texto);
    }
}
