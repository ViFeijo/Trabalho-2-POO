package com.trabalho.t2.gui.view;

import com.trabalho.t2.dados.CadastroCandidato;
import com.trabalho.t2.dados.CadastroLocalidade;
import com.trabalho.t2.dados.Sistema;
import com.trabalho.t2.gui.MainLayout;
import com.trabalho.t2.gui.componentes.modais.CadastroVotoModal;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.VaadinSession;

@Route(value = "votos", layout = MainLayout.class)
@PageTitle("Votos")
public class VotosView extends VerticalLayout {

    public VotosView() {
        H1 tituloPagina = new H1("Votos");

        Button cadastroBotao = new Button("+ Cadastrar voto");

        HorizontalLayout headerPagina = new HorizontalLayout(
            tituloPagina,
            cadastroBotao
        );

        headerPagina.setWidthFull();
        headerPagina.setJustifyContentMode(JustifyContentMode.BETWEEN);
        headerPagina.setAlignItems(Alignment.CENTER);

        cadastroBotao.setWidth("300px");
        cadastroBotao.setHeight("44px");

        cadastroBotao.getStyle()
            .set("color", "#FFFFFF")
            .set("justify-content", "center")
            .set("border-radius", "8px")
            .set("font-size", "20px")
            .set("background-color", "#1746e8");

        Span subTitulo = new Span(
            "Cadastre os votos para os candidatos da eleição."
        );

        VaadinSession sessao = VaadinSession.getCurrent();

        Sistema sistema = sessao.getAttribute(Sistema.class);

        if (sistema == null) {
            sistema = new Sistema();
            sessao.setAttribute(Sistema.class, sistema);
        }

        CadastroCandidato cadastroCandidato =
            sistema.getCadastroCandidato();

        CadastroLocalidade cadastroLocalidade =
            sistema.getCadastroLocalidade();

        cadastroBotao.addClickListener(event -> {
            Dialog modal = new Dialog();

            CadastroVotoModal conteudo = new CadastroVotoModal(
                cadastroCandidato,
                cadastroLocalidade,
                modal
            );

            modal.add(conteudo);
            modal.open();
        });

        add(headerPagina, subTitulo);
    }
}