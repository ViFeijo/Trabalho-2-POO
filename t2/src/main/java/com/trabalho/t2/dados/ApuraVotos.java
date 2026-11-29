package com.trabalho.t2.dados;

public class ApuraVotos {
    private CadastroCandidato cadastroCandidato;
    private CadastroPartido cadastroPartido;
    private CadastroLocalidade cadastroLocalidade;

    public ApuraVotos(CadastroCandidato cc, CadastroPartido cp, CadastroLocalidade cl) {
        cadastroCandidato = cc;
        cadastroPartido = cp;
        cadastroLocalidade = cl;
    }

    public String eleitoLocalidade(String cep) {
        Localidade l = cadastroLocalidade.LocalidadeExiste(cep);
        Candidato eleito = null;
        int votos = 0;
        int horaUltimo = 0;

        for (Candidato c : cadastroCandidato.getCandidatos()) {
            if (c.getLocalidade() == l) {
                if (c.getVotos() > votos) {
                    votos = c.getVotos();
                    horaUltimo = c.getHoraUltimo();
                    eleito = c;
                }
                if (c.getVotos() == votos && c.getHoraUltimo() < horaUltimo) {
                    eleito = c;
                }
            }
        }
        if (votos == 0) {
            return "Não há nenhum eleito em " + l.getNome();
        }
        return eleito.getDescricao();
    }

    public String partidoMaisVotado(String codigo) {
        validadorDados(codigo);
        Partido maisVotado = null;
        int votos = 0;

        for (Partido p : cadastroPartido.getPartidos()) {
            if (p.getVotos() > 0) {
                maisVotado = p;
            }
        }

        if (votos == 0) {
            return "Não tem nenhum partido com votos.";
        }
        return maisVotado.getNome() + " - " + maisVotado.getCodigo() + " - " + maisVotado.getVotos();
    }

    private String validadorDados(String codigo) {
        try {
            int partidoInt = Integer.parseInt(codigo);
            if (partidoInt < 0)
                throw new NumberFormatException(codigo + " Precisa ser um número positivo.");
            if (partidoInt <= 0)
                throw new IllegalArgumentException("O número precisa ser maior que 0.");
            if (cadastroPartido.partidoExiste(partidoInt) == null)
                throw new NullPointerException("Esse partido não existe");
            return null;
        } catch (NumberFormatException exception) {
            return codigo + " Não é um número.";
        } catch (IllegalArgumentException exception) {
            return exception.getMessage();
        } catch (NullPointerException exception) {
            return exception.getMessage();
        }
    }
}
