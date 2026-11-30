package com.trabalho.t2.dados;

import java.util.ArrayList;

public class Sistema {
    private CadastroPartido cadastroPartido;
    private CadastroLocalidade cadastroLocalidade;
    private CadastroCandidato cadastroCandidato;

    public Sistema() {
        cadastroPartido = new CadastroPartido();
        cadastroLocalidade = new CadastroLocalidade();

        cadastroCandidato = new CadastroCandidato(
                cadastroPartido,
                cadastroLocalidade);

        cadastroLocalidade.cadastrarLocalidade(
        "1000000",      
        "11111111",      
        "Rio Grande do Sul",
        "ESTADUAL"
    );

    }

    public CadastroPartido getCadastroPartido() {
        return cadastroPartido;
    }

    public CadastroCandidato getCadastroCandidato() {
        return cadastroCandidato;
    }

    public CadastroLocalidade getCadastroLocalidade() {
        return cadastroLocalidade;
    }

}
