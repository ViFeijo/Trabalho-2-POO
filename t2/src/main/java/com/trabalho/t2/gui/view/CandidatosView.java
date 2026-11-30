package com.trabalho.t2.gui.view;

import java.util.ArrayList;

import com.trabalho.t2.dados.Candidato;
import com.trabalho.t2.dados.Governador;
import com.trabalho.t2.dados.Presidente;
import com.trabalho.t2.gui.MainLayout;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route(value = "candidatos", layout = MainLayout.class)
@PageTitle("Candidatos")
public class CandidatosView extends VerticalLayout {

    public CandidatosView() {
        H1 tituloPagina = new H1("Candidato");

        Button cadastroBotao = new Button("+ Cadastrar Candidato");

        HorizontalLayout headerPagina = new HorizontalLayout(tituloPagina, cadastroBotao);
        Span subTitulo = new Span("Cadastre candidatos e acompanhe suas situações durante o processo eleitoral.");

        headerPagina.setWidthFull();
        headerPagina.setJustifyContentMode(JustifyContentMode.BETWEEN);
        headerPagina.setAlignItems(Alignment.CENTER);

        cadastroBotao.setWidthFull();
        cadastroBotao.setHeight("44px");
        cadastroBotao.setWidth("300px");
        cadastroBotao.getStyle()
                .set("color", "#FFFFFF")
                .set("justify-content", "center")
                .set("border-radius", "8px")
                .set("font-size", "24px")
                .set("background-color", "#1746e8");

                ComboBox<String> filtro = new ComboBox<>("Filtro de Tipo:");
        filtro.setItems("Todos", "Presidente", "Governador");
        filtro.setValue("Todos");
        filtro.isReadOnly();

        Grid<Candidato> tabelaCandidatos = new Grid<>(Candidato.class, false);
        
        tabelaCandidatos.addColumn(Candidato::getNumero).setHeader("Numero");
        tabelaCandidatos.addColumn(Candidato::getNome).setHeader("Nome");
        
        tabelaCandidatos.addColumn(candidato -> {
            if(candidato instanceof Presidente) return "Presidente";
            if(candidato instanceof Governador) return "Governador";

            return "nao definido";
        }).setHeader("Tipo");
        tabelaCandidatos.addColumn(Candidato::getPartido).setHeader("Partido");
        tabelaCandidatos.addColumn(Candidato::getLocalidade).setHeader("Localidade");
        tabelaCandidatos.addColumn(Candidato::getSituacao).setHeader("Situação");
        
        tabelaCandidatos.setItems();
        tabelaCandidatos.setAllRowsVisible(true);
        
        filtro.addValueChangeListener(event -> {
            String tipo = event.getValue();

            ArrayList<Candidato> filtrados = new ArrayList<>();

            filtrados.forEach(candidato -> {
                if ("Todos".equals(tipo)) {
                    filtrados.add(candidato);
                } else if ("Presidente".equals(tipo) && candidato instanceof Presidente){
                    filtrados.add(candidato);
                } else if("Governador".equals(tipo) && candidato instanceof Governador){
                    filtrados.add(candidato);
                }
            });
        });
        add(headerPagina);
        add(subTitulo);
        add(filtro);
        add(tabelaCandidatos);
    }

}
