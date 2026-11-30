package com.trabalho.t2.gui.view;

import com.trabalho.t2.gui.MainLayout;
import com.trabalho.t2.gui.componentes.modais.CarregarDadosModal;
import com.trabalho.t2.gui.componentes.modais.SalvarDadosModal;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route(value = "arquivos", layout = MainLayout.class)
@PageTitle("Arquivos")
public class ArquivosView extends VerticalLayout {

    public ArquivosView() {
        H1 tituloPagina = new H1("Arquivos");

        Paragraph descricao = new Paragraph(
            "Salve os dados do sistema ou carregue dados salvos anteriormente."
        );

    
        H2 tituloSalvar = new H2("Salvar dados");

        Paragraph descricaoSalvar = new Paragraph(
            "Salve os dados cadastrados em um arquivo."
        );

        Button salvar = new Button("Salvar dados", event -> {
            Dialog modal = new Dialog();

            SalvarDadosModal conteudo = new SalvarDadosModal(modal);

            modal.add(conteudo);
            modal.open();
        });

        VerticalLayout cardSalvar = new VerticalLayout(
            tituloSalvar,
            descricaoSalvar,
            salvar
        );

        H2 tituloCarregar = new H2("Carregar dados");

        Paragraph descricaoCarregar = new Paragraph(
            "Carregue dados salvos anteriormente."
        );

        Button carregar = new Button("Carregar dados", event -> {
            Dialog modal = new Dialog();

            CarregarDadosModal conteudo = new CarregarDadosModal(modal);

            modal.add(conteudo);
            modal.open();
        });

        VerticalLayout cardCarregar = new VerticalLayout(
            tituloCarregar,
            descricaoCarregar,
            carregar
        );

        cardSalvar.getStyle()
            .set("background-color", "white")
            .set("border", "1px solid #dce3ed")
            .set("border-radius", "12px")
            .set("padding", "24px");

        cardCarregar.getStyle()
            .set("background-color", "white")
            .set("border", "1px solid #dce3ed")
            .set("border-radius", "12px")
            .set("padding", "24px");

        HorizontalLayout cards = new HorizontalLayout(cardSalvar, cardCarregar);

        cards.setWidthFull();
        cards.getStyle().set("flex-wrap", "wrap");

        add(tituloPagina, descricao, cards);
    }
}