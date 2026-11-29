
package com.trabalho.t2.dados;

public class Sistema {
    private CadastroPartido cadastroPartido;
    private CadastroLocalidade cadastroLocalidade;
    private CadastroCandidato cadastroCandidato;
    private Relatorios relatorios;
    private CadastroVoto cadastroVoto;
    private ApuraVotos apuraVotos;

    public Sistema() {
        cadastroPartido = new CadastroPartido();
        cadastroLocalidade = new CadastroLocalidade();

        cadastroCandidato = new CadastroCandidato(
                cadastroPartido,
                cadastroLocalidade);
        cadastroVoto = new CadastroVoto(cadastroCandidato, cadastroPartido, cadastroLocalidade);
        relatorios = new Relatorios(cadastroPartido, cadastroLocalidade, cadastroCandidato);
        cadastroVoto = new CadastroVoto(
                cadastroCandidato,
                cadastroPartido,
                cadastroLocalidade);
    }

    public String relatorioPartido() {
        return relatorios.relatorioPartido();
    }

    public String relatorioCandidato() {
        return relatorios.relatorioCandidato();
    }

    public String relatorioLocalidade() {
        return relatorios.relatorioLocalidade();

    }
}
