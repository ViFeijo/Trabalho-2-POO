package com.trabalho.t2.dados;

import java.util.ArrayList;
import java.util.Collections;

import com.trabalho.t2.exceptions.DadosRepetidosException;

public class CadastroPartido {
    private ArrayList<Partido> partidos;

    public CadastroPartido() {
        partidos = new ArrayList<>(10);
    }

    public ArrayList<Partido> getPartidos() {
        return new ArrayList<>(partidos);
    }

    void substituirPartidos(ArrayList<Partido> partidos) {
        this.partidos = partidos;
    }

    public String cadastrarPartido(String codigo, String nome) {
        String dadosValidos = validadorDados(codigo, nome);
        if (dadosValidos != null)
            return dadosValidos;

        int codigoInt = Integer.parseInt(codigo);

        Partido novoPartido = new Partido(codigoInt, nome);
        partidos.add(novoPartido);

        Collections.sort(partidos, (p1, p2) -> {
            return Integer.compare(p1.getCodigo(), p2.getCodigo());
        });

        return "Partido criado com sucesso. ";
    }

    private String validadorDados(String codigo, String nome) {
        try {
            if (nome == null || nome.trim().length() == 0)
                throw new IllegalArgumentException("Nome inválido.");

            int codigoInt = Integer.parseInt(codigo);
            if (codigoInt <= 0)
                throw new IllegalArgumentException("O número precisa ser maior que 0.");
            if (partidoExiste(codigoInt) != null)
                throw new DadosRepetidosException("Esse partido já existe.");
            return null;
        } catch (NumberFormatException exception) {
            return codigo + " Não é um número válido.";
        } catch (IllegalArgumentException exception) {
            return exception.getMessage();
        } catch (DadosRepetidosException exception) {
            return exception.getMessage();
        }
    }

    public Partido partidoExiste(int codigo) {
        for (Partido p : partidos) {
            if (codigo == p.getCodigo())
                return p;
        }
        return null;
    }
}
