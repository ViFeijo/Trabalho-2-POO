package com.trabalho.t2.dados;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class FilaVotosTest {
    @TempDir
    Path pastaTemporaria;

    @Test
    void guardaVotosInelegiveisEContaQuandoCandidatoFicaElegivel() throws Exception {
        Sistema sistema = criarSistema();
        Path arquivo = pastaTemporaria.resolve("VOTOS.CSV");
        Files.writeString(arquivo,
                "id;hora;numero;cep\n"
                        + "1;9;10;11111-11\n"
                        + "2;10;99;11111-11\n"
                        + "3;25;10;11111-11\n",
                StandardCharsets.UTF_8);

        sistema.getApuraVotos().lerVotos(sistema.getCadastroVoto(), arquivo);
        assertEquals(1, sistema.getApuraVotos().getVotosPendentes().size());
        assertEquals(0, sistema.getCadastroVoto().getVotos().size());

        Candidato candidato = sistema.getCadastroCandidato().candidatoExiste(10);
        assertTrue(sistema.getCadastroCandidato().alterarSituacao(candidato, Situacao.ELEGIVEL)
                .contains("sucesso"));
        sistema.getApuraVotos().processarVotosPendentes(sistema.getCadastroVoto());

        assertEquals(1, sistema.getCadastroVoto().getVotos().size());
        assertEquals(1, sistema.getCadastroVoto().getVotos().get(0).getId());
        assertEquals(0, sistema.getApuraVotos().getVotosPendentes().size());
        assertEquals(1, candidato.getVotos());
    }

    @Test
    void salvaERestauraVotosPendentes() throws Exception {
        Sistema original = criarSistema();
        Path arquivoVotos = pastaTemporaria.resolve("VOTOS.CSV");
        Files.writeString(arquivoVotos, "id;hora;numero;cep\n7;11;10;11111-11\n", StandardCharsets.UTF_8);
        original.getApuraVotos().lerVotos(original.getCadastroVoto(), arquivoVotos);
        String nome = "teste_fila_" + UUID.randomUUID().toString().replace("-", "");

        try {
            assertEquals("Dados salvos com sucesso.", original.salvarDados(nome));
            Sistema restaurado = new Sistema();
            assertTrue(restaurado.carregarDados(nome).startsWith("Dados carregados com sucesso."));
            assertEquals(1, restaurado.getApuraVotos().getVotosPendentes().size());
            assertEquals(0, restaurado.getCadastroVoto().getVotos().size());

            Candidato candidato = restaurado.getCadastroCandidato().candidatoExiste(10);
            restaurado.getCadastroCandidato().alterarSituacao(candidato, Situacao.ELEGIVEL);
            restaurado.getApuraVotos().processarVotosPendentes(restaurado.getCadastroVoto());

            assertEquals(1, restaurado.getCadastroVoto().getVotos().size());
            assertEquals(0, restaurado.getApuraVotos().getVotosPendentes().size());
        } finally {
            Files.deleteIfExists(Path.of("dados", nome + "_PARTIDOS.CSV"));
            Files.deleteIfExists(Path.of("dados", nome + "_LOCALIDADES.CSV"));
            Files.deleteIfExists(Path.of("dados", nome + "_CANDIDATOS.CSV"));
            Files.deleteIfExists(Path.of("dados", nome + "_VOTOS.CSV"));
            Files.deleteIfExists(Path.of("dados", nome + "_VOTOS_PENDENTES.CSV"));
        }
    }

    private Sistema criarSistema() {
        Sistema sistema = new Sistema();
        sistema.getCadastroPartido().cadastrarPartido("1", "Partido teste");
        sistema.getCadastroLocalidade().cadastrarLocalidade("2", "11111-11", "Local teste", "MUNICIPAL");
        sistema.getCadastroCandidato().cadastrarCandidato(
                "10", "Candidata teste", "1", "11111-11", "Presidente", "1000");
        return sistema;
    }
}
