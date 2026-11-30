package com.trabalho.t2.gui.componentes;

import java.util.List;
import org.springframework.context.ConfigurableApplicationContext;
import com.trabalho.t2.gui.componentes.modais.FinalizarSistemaModal;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;


public class Aside extends VerticalLayout {
    public Aside(ConfigurableApplicationContext contexto) {
        H3 TituloPaginas = new H3("Paginas");

        Button inicio = new Button("Inicio");
        Button partidos = new Button("Partidos");
        Button localidades = new Button("Localidades");
        Button candidatos = new Button("Candidatos");
        Button votos = new Button("Votos");
        Button resultados = new Button("Resultados");
        Button relatorios = new Button("Relatórios");
        Button arquivos = new Button("Arquivos");
        Button finalizar = new Button("Finalizar sistema");
        finalizar.addClickListener(e -> {
            Dialog modal = new Dialog();
            modal.add(new FinalizarSistemaModal(contexto, modal));
            modal.open();
        });

        inicio.addClickListener(e -> getUI().ifPresent(ui -> ui.navigate("")));
        partidos.addClickListener(e -> getUI().ifPresent(ui -> ui.navigate("partidos")));
        localidades.addClickListener(e -> getUI().ifPresent(ui -> ui.navigate("localidades")));
        candidatos.addClickListener(e -> getUI().ifPresent(ui -> ui.navigate("candidatos")));
        votos.addClickListener(e -> getUI().ifPresent(ui -> ui.navigate("votos")));
        resultados.addClickListener(e -> getUI().ifPresent(ui -> ui.navigate("resultados")));
        relatorios.addClickListener(e -> getUI().ifPresent(ui -> ui.navigate("relatorios")));
        arquivos.addClickListener(e -> getUI().ifPresent(ui -> ui.navigate("arquivos")));

        setWidthFull();

        add(TituloPaginas);
        add(inicio);
        add(partidos);
        add(localidades);
        add(candidatos);
        add(votos);
        add(resultados);
        add(relatorios);
        add(arquivos);
        add(finalizar);

        List<Button> botoes = List.of(inicio, partidos, localidades, candidatos, votos, resultados, relatorios, arquivos, finalizar);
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
