package com.trabalho.t2.gui.componentes.modais;

import com.trabalho.t2.dados.CadastroCandidato;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.trabalho.t2.dados.Candidato;
import com.trabalho.t2.dados.Localidade;
import java.util.ArrayList;

public class DetalhesLocalidadeModal extends VerticalLayout {

    public DetalhesLocalidadeModal(
            Localidade localidade,
            CadastroCandidato cadastroCandidato,
            Dialog modal) {

        H2 titulo = new H2("Detalhes da localidade");

        Button sair = new Button("X", event -> modal.close());

        HorizontalLayout header = new HorizontalLayout(titulo, sair);

        header.setWidthFull();
        header.setJustifyContentMode(JustifyContentMode.BETWEEN);
        header.setAlignItems(Alignment.CENTER);
        header.getStyle().set("border-bottom", "1px solid black");

        Paragraph nome = new Paragraph(
            "Nome: " + localidade.getNome()
        );

        Paragraph cep = new Paragraph(
            "CEP: " + localidade.getCep()
        );

        Paragraph eleitores = new Paragraph(
            "Quantidade de eleitores: " + localidade.getQtdEleitores()
        );

        Paragraph tipo = new Paragraph(
            "Tipo: " + localidade.getTipoLocalidade().getTipo()
        );

        H2 tituloCandidatos = new H2("Candidatos vinculados");

        ArrayList<Candidato> candidatosDaLocalidade = new ArrayList<>();

        for (Candidato candidato : cadastroCandidato.getCandidatos()) {
            Localidade localidadeCandidato = candidato.getLocalidade();

            if (localidadeCandidato != null
                    && localidade.getCep().equals(
                        localidadeCandidato.getCep()
                    )) {
                candidatosDaLocalidade.add(candidato);
            }
        }

        add(header);
        add(nome);
        add(cep);
        add(eleitores);
        add(tipo);
        add(tituloCandidatos);

        if (candidatosDaLocalidade.isEmpty()) {
            add(new Paragraph(
                "Nenhum candidato vinculado a esta localidade."
            ));
        } else {
            Grid<Candidato> tabelaCandidatos =
                new Grid<>(Candidato.class, false);

            tabelaCandidatos.addColumn(Candidato::getNumero)
                .setHeader("Número");

            tabelaCandidatos.addColumn(Candidato::getNome)
                .setHeader("Nome");

            tabelaCandidatos.addColumn(candidato ->
                candidato.getSituacao().getDescricao()
            ).setHeader("Situação");

            tabelaCandidatos.setItems(candidatosDaLocalidade);
            tabelaCandidatos.setWidthFull();
            tabelaCandidatos.setAllRowsVisible(true);

            add(tabelaCandidatos);
        }
    }
}