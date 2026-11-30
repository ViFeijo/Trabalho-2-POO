package com.trabalho.t2.gui.componentes.modais;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;

public class SalvarDadosModal extends VerticalLayout {

    public SalvarDadosModal(Dialog modal) {
        H2 titulo = new H2("Salvar dados");

        Button sair = new Button("X", event -> modal.close());

        HorizontalLayout header = new HorizontalLayout(titulo, sair);

        header.setWidthFull();
        header.setJustifyContentMode(JustifyContentMode.BETWEEN);
        header.setAlignItems(Alignment.CENTER);
        header.getStyle().set("border-bottom", "1px solid black");

        TextField nomeArquivo = new TextField("Nome do arquivo");
        nomeArquivo.setPlaceholder("Ex.: SALVO");
        nomeArquivo.setHelperText("Digite o nome sem extensão.");
        nomeArquivo.setWidthFull();

        Button cancelar = new Button("Cancelar", event -> modal.close());

        Button salvar = new Button("Salvar", event -> {
            String nome = nomeArquivo.getValue().trim();

            if (nome.isEmpty()) {
                Notification.show("Informe o nome do arquivo.");
                return;
            }

            Notification.show("Falta o terminar o back");
        });

        HorizontalLayout botoes = new HorizontalLayout(cancelar, salvar);

        botoes.setWidthFull();
        botoes.setJustifyContentMode(JustifyContentMode.END);

        add(header);
        add(nomeArquivo);
        add(botoes);
    }
} 