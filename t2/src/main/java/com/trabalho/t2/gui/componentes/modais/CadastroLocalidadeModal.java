package com.trabalho.t2.gui.componentes.modais;

import com.trabalho.t2.dados.CadastroLocalidade;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.component.textfield.TextField;

public class CadastroLocalidadeModal extends VerticalLayout {

    public CadastroLocalidadeModal(
            CadastroLocalidade cadastroLocalidade,
            Dialog modal,
            Runnable atualizarTabela) {

        H2 titulo = new H2("Cadastrar localidade");

        Button sair = new Button("X", event -> modal.close());

        HorizontalLayout header = new HorizontalLayout(titulo, sair);

        header.setWidthFull();
        header.setJustifyContentMode(JustifyContentMode.BETWEEN);
        header.setAlignItems(Alignment.CENTER);
        header.getStyle().set("border-bottom", "1px solid black");

        TextField cep = new TextField("CEP");
        cep.setPlaceholder("8 caracteres");

        TextField nome = new TextField("Nome");
        nome.setPlaceholder("Nome da localidade");

        TextField eleitores = new TextField("Quantidade de eleitores");
        eleitores.setPlaceholder("Ex.: 1000000");

        Select<String> tipo = new Select<>();
        tipo.setLabel("Tipo de localidade");
        tipo.setPlaceholder("Selecione");
        tipo.setItems("MUNICIPAL", "ESTADUAL", "NACIONAL");

        cep.setWidthFull();
        nome.setWidthFull();
        eleitores.setWidthFull();
        tipo.setWidthFull();

        Button cancelar = new Button("Cancelar", event -> modal.close());

        Button salvar = new Button("Salvar", event -> {
            if (tipo.getValue() == null) {
                Notification.show("Selecione o tipo de localidade.");
                return;
            }

            String mensagem = cadastroLocalidade.cadastrarLocalidade(
                eleitores.getValue().trim(),
                cep.getValue().trim(),
                nome.getValue().trim(),
                tipo.getValue()
            );

            Notification.show(mensagem);

            if (mensagem.trim().equals("Localidade criada com sucesso.")) {
                atualizarTabela.run();
                modal.close();
            }
        });

        HorizontalLayout botoes = new HorizontalLayout(cancelar, salvar);

        botoes.setWidthFull();
        botoes.setJustifyContentMode(JustifyContentMode.END);

        add(header);
        add(cep);
        add(nome);
        add(eleitores);
        add(tipo);
        add(botoes);
    }
}