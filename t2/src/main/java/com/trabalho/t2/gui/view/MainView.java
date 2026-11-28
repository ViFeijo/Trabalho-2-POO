package com.trabalho.t2.gui.view;

import com.trabalho.t2.gui.MainLayout;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.component.html.Span;

@Route(value = "", layout = MainLayout.class)
@PageTitle("HomePage")
public class MainView extends VerticalLayout {

    public MainView() {

        H1 titulo = new H1("ELEICOES 2067 AO VIVO");

        Paragraph descricao = new Paragraph(
                "Eleicoes de 2067, ao vivo e a cores, consulte resultados agora");

        VerticalLayout banner = new VerticalLayout(titulo, descricao);

        banner.getStyle()
                .set("background-color", "#1746e8")
                .set("color", "white")
                .set("border-radius", "16px")
                .set("padding", "30px");
                
        titulo.getStyle().set("color", "white");

        add(banner);

    }

}
