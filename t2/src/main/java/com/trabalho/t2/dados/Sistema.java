package com.trabalho.t2.dados;

public class Sistema {
    private CadastroPartido cadastroPartido;
    private CadastroLocalidade cadastroLocalidade;
    private CadastroCandidato cadastroCandidato;
    private CadastroVoto cadastroVoto;
    private ApuraVotos apuraVotos;
    private String mensagemInicializacao;
    private Persistencia persistencia;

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
        mensagemInicializacao = "Sistema iniciado.";
        persistencia = new Persistencia();
    }

    public CadastroPartido getCadastroPartido() { return cadastroPartido; }
    public CadastroLocalidade getCadastroLocalidade() { return cadastroLocalidade; }
    public CadastroCandidato getCadastroCandidato() { return cadastroCandidato; }
    public CadastroVoto getCadastroVoto() { return cadastroVoto; }
    public ApuraVotos getApuraVotos() { return apuraVotos; }

    public String getMensagemInicializacao() { return mensagemInicializacao; }

    public void setMensagemInicializacao(String mensagem) { mensagemInicializacao = mensagem; }

    public String salvarDados(String nomeArquivo) {
        return persistencia.salvar(nomeArquivo, cadastroPartido, cadastroLocalidade, cadastroCandidato,
                cadastroVoto, apuraVotos);
    }

    public String carregarDados(String nomeArquivo) {
        return persistencia.carregar(nomeArquivo, cadastroPartido, cadastroLocalidade, cadastroCandidato,
                cadastroVoto, apuraVotos);
    }
}
