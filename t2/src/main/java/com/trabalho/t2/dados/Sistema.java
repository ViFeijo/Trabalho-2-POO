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

    public static void main(String[] args) {
        Sistema sistema = new Sistema();

        System.out.println("===== CADASTRANDO PARTIDOS =====");

        System.out.println(sistema.cadastroPartido.cadastrarPartido("10", "Partido A"));
        System.out.println(sistema.cadastroPartido.cadastrarPartido("20", "Partido B"));
        System.out.println(sistema.cadastroPartido.cadastrarPartido("30", "Partido C"));

        // Partido repetido
        System.out.println(sistema.cadastroPartido.cadastrarPartido("10", "Partido D"));

        System.out.println("\n===== CADASTRANDO LOCALIDADES =====");

        System.out.println(sistema.cadastroLocalidade.cadastrarLocalidade(
                "1000000", "12345678", "Porto Alegre", "MUNICIPAL"));

        System.out.println(sistema.cadastroLocalidade.cadastrarLocalidade(
                "5000000", "87654321", "Rio Grande do Sul", "ESTADUAL"));

        System.out.println("\n===== CADASTRANDO CANDIDATOS =====");

        System.out.println(sistema.cadastroCandidato.cadastrarCandidato(
                "100", "João", "10", "12345678"));

        System.out.println(sistema.cadastroCandidato.cadastrarCandidato(
                "200", "Maria", "10", "12345678"));

        System.out.println(sistema.cadastroCandidato.cadastrarCandidato(
                "150", "Pedro", "20", "87654321"));

        System.out.println(sistema.cadastroCandidato.cadastrarCandidato(
                "300", "Ana", "30", "12345678"));

        // Candidato repetido
        System.out.println(sistema.cadastroCandidato.cadastrarCandidato(
                "100", "Carlos", "20", "87654321"));

        // Partido inexistente
        System.out.println(sistema.cadastroCandidato.cadastrarCandidato(
                "400", "Lucas", "99", "12345678"));

        // Localidade inexistente
        System.out.println(sistema.cadastroCandidato.cadastrarCandidato(
                "500", "Julia", "10", "11111111"));

        System.out.println("\n===== CANDIDATOS CADASTRADOS =====");

        for (Candidato c : sistema.cadastroCandidato.getCandidatos()) {
            System.out.println(c.getDescricao());
        }

        System.out.println("\n===== RELATÓRIO DE PARTIDOS =====");

        System.out.println(sistema.relatorioPartido());

        System.out.println("\n===== RELATÓRIO DE CANDIDATOS =====");

        System.out.println(sistema.relatorioCandidato());

        System.out.println("\n===== RELATÓRIO DE LOCALIDADES =====");

        System.out.println(sistema.relatorioLocalidade());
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
