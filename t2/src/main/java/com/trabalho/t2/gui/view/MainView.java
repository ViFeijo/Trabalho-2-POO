package com.trabalho.t2.gui.view;

import com.trabalho.t2.gui.MainLayout;
import com.trabalho.t2.dados.Sistema;
import com.trabalho.t2.app.AppACMEPolling;
import com.vaadin.flow.server.VaadinSession;

import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Paragraph;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;


@Route(value = "", layout = MainLayout.class)
@PageTitle("HomePage")
public class MainView extends VerticalLayout {

    public MainView() {

        H1 titulo = new H1("ELEICOES 2067 AO VIVO");

        VerticalLayout banner = new VerticalLayout(titulo);

        banner.getStyle()
                .set("background-color", "#1746e8")
                .set("color", "white")
                .set("border-radius", "16px")
                .set("padding", "30px");
                
        titulo.getStyle().set("color", "white");

        add(banner);

        VaadinSession sessao = VaadinSession.getCurrent();
        Sistema sistema = sessao.getAttribute(Sistema.class);
        if (sistema == null) {
            sistema = new AppACMEPolling().getSistema();
            sessao.setAttribute(Sistema.class, sistema);
        }
        if (!"Arquivos iniciais carregados. ".equals(sistema.getMensagemInicializacao())) {
            add(new Paragraph(sistema.getMensagemInicializacao()));
        }

    }

}
