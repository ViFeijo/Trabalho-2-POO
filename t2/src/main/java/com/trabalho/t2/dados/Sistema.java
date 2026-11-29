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
    }

    public String salvarDados(String nomeArquivo) {
        return "Não implementado.";
    }

    public String carregarDados(String nomeArquivo) {
        return "Não implementado.";
    }
}
