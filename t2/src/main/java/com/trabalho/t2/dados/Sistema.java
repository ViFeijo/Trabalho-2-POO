package com.trabalho.t2.dados;

public class Sistema {
    private CadastroPartido cadastroPartido;
    private CadastroLocalidade cadastroLocalidade;
    private CadastroCandidato cadastroCandidato;
    private Relatorios relatorios;

    public Sistema() {
        cadastroPartido = new CadastroPartido();
        cadastroLocalidade = new CadastroLocalidade();

        cadastroCandidato = new CadastroCandidato(
                cadastroPartido,
                cadastroLocalidade);
        relatorios = new Relatorios(cadastroPartido, cadastroLocalidade, cadastroCandidato);
    }

    public String relatorioPartido() {
        return relatorios.relatorioPartido();
    }

    public String relatorioCandidato() {
        return relatorios.relatorioCandidato();
    }
}
