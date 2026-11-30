package com.trabalho.t2.gui.componentes.modais;

import com.trabalho.t2.dados.CadastroCandidato;
import com.trabalho.t2.dados.CadastroLocalidade;
import com.trabalho.t2.dados.Candidato;
import com.trabalho.t2.dados.CadastroVoto;
import com.trabalho.t2.dados.Localidade;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.timepicker.TimePicker;

public class CadastroVotoModal extends VerticalLayout {

    public CadastroVotoModal(
            CadastroCandidato cadastroCandidato,
            CadastroLocalidade cadastroLocalidade,
            CadastroVoto cadastroVoto,
            Dialog modal, Runnable atualizarTabela) {

        H2 titulo = new H2("Cadastrar voto");

        Button sair = new Button("X", event -> modal.close());

        HorizontalLayout header = new HorizontalLayout(titulo, sair);

        header.setWidthFull();
        header.setJustifyContentMode(JustifyContentMode.BETWEEN);
        header.setAlignItems(Alignment.CENTER);
        header.getStyle().set("border-bottom", "1px solid black");

        IntegerField id = new IntegerField("Identificador do voto");

        TimePicker hora = new TimePicker("Hora do voto");

        Select<Candidato> candidato = new Select<>();
        candidato.setLabel("Candidato");
        candidato.setItems(cadastroCandidato.getCandidatos());
        candidato.setItemLabelGenerator(c ->
            c.getNumero() + " - " + c.getNome()
        );

        Select<Localidade> localidade = new Select<>();
        localidade.setLabel("Localidade do voto");
        localidade.setItems(cadastroLocalidade.getLocalidades());
        localidade.setItemLabelGenerator(l ->
            l.getNome() + " - " + l.getCep()
        );

        FormLayout formulario = new FormLayout();

        formulario.setResponsiveSteps(
            new FormLayout.ResponsiveStep("0", 1),
            new FormLayout.ResponsiveStep("500px", 2)
        );

        formulario.add(id, hora, candidato, localidade);

        Button cancelar = new Button("Cancelar", event -> modal.close());

        Button salvar = new Button("Salvar", event -> {
            if (id.getValue() == null) {
                Notification.show("Informe o identificador do voto.");
                return;
            }

            if (hora.getValue() == null) {
                Notification.show("Informe a hora do voto.");
                return;
            }

            if (candidato.getValue() == null) {
                Notification.show("Selecione um candidato.");
                return;
            }

            if (localidade.getValue() == null) {
                Notification.show("Selecione uma localidade.");
                return;
            }

           
            String mensagem = cadastroVoto.cadastrarVoto(id.getValue(), hora.getValue(),
                candidato.getValue(), localidade.getValue());
            Notification.show(mensagem);
            if ("Voto cadastrado com sucesso.".equals(mensagem)) {
                atualizarTabela.run();
                modal.close();
            }
        });

        HorizontalLayout botoes = new HorizontalLayout(cancelar, salvar);

        botoes.setWidthFull();
        botoes.setJustifyContentMode(JustifyContentMode.END);

        add(header);
        add(formulario);
        add(botoes);
    }
}
