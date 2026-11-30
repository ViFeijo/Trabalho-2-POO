package com.trabalho.t2.gui.componentes;

import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.html.Span;

public class Header extends HorizontalLayout {

    public Header() {
        H2 titulo = new H2("Trabalho 2 de POO");
        Span nomes = new Span("Vitor Feijó, Miguel Dutra e Murilo Dos Anjos");

        setWidthFull();
        setJustifyContentMode(JustifyContentMode.BETWEEN);
        add(titulo);
        add(nomes);

    }

}
