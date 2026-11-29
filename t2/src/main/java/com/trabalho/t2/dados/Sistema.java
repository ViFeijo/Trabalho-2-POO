
package com.trabalho.t2.dados;

public class Sistema {
    private CadastroPartido cadastroPartido;
    private CadastroLocalidade cadastroLocalidade;
    private CadastroCandidato cadastroCandidato;
    private CadastroVoto cadastroVoto;
    private ApuraVotos apuraVotos;

    public Sistema() {
        cadastroPartido = new CadastroPartido();
        cadastroLocalidade = new CadastroLocalidade();

        cadastroCandidato = new CadastroCandidato(
                cadastroPartido,
                cadastroLocalidade);

        cadastroVoto = new CadastroVoto(
                cadastroCandidato,
                cadastroPartido,
                cadastroLocalidade);

        apuraVotos = new ApuraVotos(cadastroCandidato, cadastroPartido, cadastroLocalidade);
    }
}
