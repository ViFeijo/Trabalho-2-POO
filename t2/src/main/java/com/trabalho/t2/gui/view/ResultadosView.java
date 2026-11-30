package com.trabalho.t2.gui.view;

import com.trabalho.t2.dados.CadastroLocalidade;
import com.trabalho.t2.dados.Localidade;
import com.trabalho.t2.dados.Sistema;
import com.trabalho.t2.gui.MainLayout;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.VaadinSession;

@Route(value = "resultados", layout = MainLayout.class)
@PageTitle("Resultados")
public class ResultadosView extends VerticalLayout {

    public ResultadosView() {
        H1 tituloPagina = new H1("Resultados");

        Paragraph descricao = new Paragraph(
            "Consulte os resultados da eleição."
        );

        VaadinSession sessao = VaadinSession.getCurrent();

        Sistema sistema = sessao.getAttribute(Sistema.class);

        if (sistema == null) {
            sistema = new Sistema();
            sessao.setAttribute(Sistema.class, sistema);
        }

        CadastroLocalidade cadastroLocalidade =
            sistema.getCadastroLocalidade();

        
        H2 tituloEleito = new H2("Eleito por localidade");

        Select<Localidade> localidade = new Select<>();
        localidade.setLabel("Localidade");
        localidade.setPlaceholder("Selecione");
        localidade.setItems(cadastroLocalidade.getLocalidades());

        localidade.setItemLabelGenerator(l ->
            l.getNome() + " - " + l.getCep()
        );

        Button consultarEleito = new Button("Consultar eleito", event -> {
            if (localidade.getValue() == null) {
                Notification.show("Selecione uma localidade.");
                return;
            }

          
            Notification.show("A consulta de eleito ainda não foi implementada.");
        });

        VerticalLayout secaoEleito = new VerticalLayout(
            tituloEleito,
            localidade,
            consultarEleito
        );

        
        H2 tituloPartido = new H2("Partido com mais votos válidos");

        Paragraph descricaoPartido = new Paragraph(
            "Consulte o partido e os candidatos que receberam votos válidos."
        );

        Button consultarPartido = new Button("Consultar partido", event -> {
           
            Notification.show("A consulta de partido ainda não foi implementada.");
        });

        VerticalLayout secaoPartido = new VerticalLayout(
            tituloPartido,
            descricaoPartido,
            consultarPartido
        );

      
        secaoEleito.getStyle()
            .set("background-color", "white")
            .set("border", "1px solid #dce3ed")
            .set("border-radius", "12px")
            .set("padding", "24px");

        secaoPartido.getStyle()
            .set("background-color", "white")
            .set("border", "1px solid #dce3ed")
            .set("border-radius", "12px")
            .set("padding", "24px");

        HorizontalLayout secoes = new HorizontalLayout(
            secaoEleito,
            secaoPartido
        );

        secoes.setWidthFull();
        secoes.getStyle().set("flex-wrap", "wrap");

        add(tituloPagina, descricao, secoes);
    }
}