package com.trabalho.t2.dados;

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
        return Persistencia.salvar(nomeArquivo, cadastroPartido, cadastroLocalidade, cadastroCandidato);
    }

    public String carregarDados(String nomeArquivo) {
        return Persistencia.carregar(nomeArquivo, cadastroPartido, cadastroLocalidade, cadastroCandidato);
    }
}
