package com.trabalho.t2.gui.componentes;

import java.util.List;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.sidenav.SideNav;
import com.vaadin.flow.component.sidenav.SideNavItem;
import com.vaadin.flow.theme.lumo.LumoUtility.Margin.Minus.Bottom;
import com.vaadin.flow.component.html.Span;

public class Aside extends VerticalLayout {
    public Aside() {
        H3 TituloPaginas = new H3("Paginas");

        Button inicio = new Button("Inicio");
        Button partidos = new Button("Partidos");
        Button localidades = new Button("Localidades");
        Button candidatos = new Button("Candidatos");
        Button votos = new Button("Votos");
        Button resultados = new Button("Resultados");
        Button arquivos = new Button("Arquivos");

        inicio.addClickListener(e -> getUI().ifPresent(ui -> ui.navigate("")));
        partidos.addClickListener(e -> getUI().ifPresent(ui -> ui.navigate("partidos")));
        localidades.addClickListener(e -> getUI().ifPresent(ui -> ui.navigate("localidades")));
        candidatos.addClickListener(e -> getUI().ifPresent(ui -> ui.navigate("candidatos")));
        votos.addClickListener(e -> getUI().ifPresent(ui -> ui.navigate("votos")));
        resultados.addClickListener(e -> getUI().ifPresent(ui -> ui.navigate("resultados")));
        arquivos.addClickListener(e -> getUI().ifPresent(ui -> ui.navigate("arquivos")));

        setWidthFull();

        add(TituloPaginas);
        add(inicio);
        add(partidos);
        add(localidades);
        add(candidatos);
        add(votos);
        add(resultados);
        add(arquivos);

        List<Button> botoes = List.of(inicio, partidos, localidades, candidatos, votos, resultados, arquivos);
        for (Button botao : botoes) {
            botao.setWidthFull();
            botao.setHeight("44px");
            botao.getStyle()
                    .set("color", "#000000")
                    .set("justify-content", "flex-start")
                    .set("border-radius", "8px")
                    .set("font-size", "24px");
        }
    }
}
