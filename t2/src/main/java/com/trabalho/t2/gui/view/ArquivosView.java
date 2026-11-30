package com.trabalho.t2.gui.view;

import com.trabalho.t2.gui.MainLayout;
import com.trabalho.t2.dados.Sistema;
import com.trabalho.t2.app.AppACMEPolling;
import com.vaadin.flow.server.VaadinSession;
import com.trabalho.t2.gui.componentes.modais.CarregarDadosModal;
import com.trabalho.t2.gui.componentes.modais.SalvarDadosModal;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route(value = "arquivos", layout = MainLayout.class)
@PageTitle("Arquivos")
public class ArquivosView extends VerticalLayout {

    public ArquivosView() {
        VaadinSession sessao = VaadinSession.getCurrent();
        Sistema sistema = sessao.getAttribute(Sistema.class);
        if (sistema == null) {
            sistema = new AppACMEPolling().getSistema();
            sessao.setAttribute(Sistema.class, sistema);
        }
        Sistema sistemaAtual = sistema;
        H1 tituloPagina = new H1("Arquivos");

        H2 tituloSalvar = new H2("Salvar dados");

        Button salvar = new Button("Salvar", event -> {
            Dialog modal = new Dialog();

            SalvarDadosModal conteudo = new SalvarDadosModal(sistemaAtual, modal);

            modal.add(conteudo);
            modal.open();
        });

        VerticalLayout cardSalvar = new VerticalLayout(
            tituloSalvar,
            salvar
        );

        H2 tituloCarregar = new H2("Carregar dados");

        Button carregar = new Button("Carregar", event -> {
            Dialog modal = new Dialog();

            CarregarDadosModal conteudo = new CarregarDadosModal(sistemaAtual, modal);

            modal.add(conteudo);
            modal.open();
        });

        VerticalLayout cardCarregar = new VerticalLayout(
            tituloCarregar,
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

        add(tituloPagina, cards);
    }
}
