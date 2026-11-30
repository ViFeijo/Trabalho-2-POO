package com.trabalho.t2.gui.componentes.modais;

import com.trabalho.t2.dados.Partido;
import com.trabalho.t2.dados.Presidente;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import java.util.ArrayList;

import com.trabalho.t2.dados.Candidato;
import com.trabalho.t2.dados.Governador;

public class DetalhesPartidoModal extends VerticalLayout{
    
    public DetalhesPartidoModal(Partido partido, Dialog modal){

        H1 detalhesPartido = new H1("Detalhes do partido");
        Button sair = new Button("X", event -> modal.close());
        HorizontalLayout headerDetalhes = new HorizontalLayout(detalhesPartido, sair);

        headerDetalhes.setWidthFull();
        headerDetalhes.setJustifyContentMode(JustifyContentMode.BETWEEN);
        headerDetalhes.setAlignItems(Alignment.CENTER);
        headerDetalhes.getStyle().set("border-bottom", "1px solid black");

    
        Paragraph codigoP = new Paragraph( 
            "Codigo: " +
            String.valueOf(partido.getCodigo())
        ); 
    
        Paragraph nomePartidop = new Paragraph("Nome: " +partido.getNome()); 
        
        HorizontalLayout dados = new HorizontalLayout(codigoP, nomePartidop);

        dados.setWidthFull();
        dados.setJustifyContentMode(JustifyContentMode.BETWEEN);
        dados.setAlignItems(Alignment.CENTER);
        
        H2 candidatosVinculados = new H2("Candidatos Vinculados ao " + partido.getNome());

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
        tabelaCandidatos.setItems(partido.getCandidatos());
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
            tabelaCandidatos.setItems(filtrados);
        });

        Paragraph semCandidatos = new Paragraph(
            "Sem nenhum candidato deste partido"
        );

        
        add(headerDetalhes);
        add(dados);
        add(candidatosVinculados);
        if(partido.getCandidatos().isEmpty()){
            add(semCandidatos);
        } else {
            add(filtro);
            add(tabelaCandidatos);
        }
   
        
    }
}
