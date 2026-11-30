package com.trabalho.t2.gui.componentes.modais;

import com.trabalho.t2.dados.CadastroCandidato;
import com.trabalho.t2.dados.CadastroLocalidade;
import com.trabalho.t2.dados.CadastroPartido;
import com.trabalho.t2.dados.Localidade;
import com.trabalho.t2.dados.Partido;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.value.ValueChangeMode;

public class CadastroCandidatoModal extends VerticalLayout {

    public CadastroCandidatoModal(
            CadastroCandidato cadastroCandidato,
            CadastroPartido cadastroPartido,
            CadastroLocalidade cadastroLocalidade,
            Dialog modal,
            Runnable atualizarTabela) {

        H1 titulo = new H1("Cadastrar candidato");
        Button sair = new Button("X", event -> modal.close());

        HorizontalLayout headerCadastro = new HorizontalLayout(titulo, sair);
        headerCadastro.setWidthFull();
        headerCadastro.setJustifyContentMode(JustifyContentMode.BETWEEN);
        headerCadastro.setAlignItems(Alignment.CENTER);
        headerCadastro.getStyle().set("border-bottom", "1px solid black");

        TextField numeroAdicional = new TextField("Número adicional");
        numeroAdicional.setPlaceholder("Opcional");
        numeroAdicional.setValueChangeMode(ValueChangeMode.EAGER);

        TextField nome = new TextField("Nome");
        nome.setPlaceholder("Nome completo");

        Select<Partido> partido = new Select<>();
        partido.setLabel("Partido");
        partido.setPlaceholder("Selecione");
        partido.setItems(cadastroPartido.getPartidos());
        partido.setItemLabelGenerator(p ->
            p.getNome() + " - " + p.getCodigo()
        );

        Select<Localidade> localidade = new Select<>();
        localidade.setLabel("Localidade");
        localidade.setPlaceholder("Selecione");
        localidade.setItems(cadastroLocalidade.getLocalidades());
        localidade.setItemLabelGenerator(Localidade::getNome);

        Select<String> tipo = new Select<>();
        tipo.setLabel("Tipo");
        tipo.setItems("Presidente", "Governador");
        tipo.setValue("Presidente");

        NumberField patrimonio = new NumberField("Patrimônio");
        TextField escolaridade = new TextField("Escolaridade");

        escolaridade.setVisible(false);

        tipo.addValueChangeListener(event -> {
            patrimonio.setVisible("Presidente".equals(event.getValue()));
            escolaridade.setVisible("Governador".equals(event.getValue()));
        });

        FormLayout formulario = new FormLayout();
        formulario.setResponsiveSteps(
            new FormLayout.ResponsiveStep("0", 1),
            new FormLayout.ResponsiveStep("500px", 2)
        );

        formulario.add(
            numeroAdicional, nome,
            partido, localidade,
            tipo, patrimonio,
            escolaridade
        );

        Span numeroFinalTexto = new Span(
            "Número final: selecione um partido"
        );

        Runnable atualizarNumero = () -> {
            Partido selecionado = partido.getValue();

            if (selecionado == null) {
                numeroFinalTexto.setText(
                    "Número final: selecione um partido"
                );
                return;
            }

            String numeroFinal = selecionado.getCodigo()
                + numeroAdicional.getValue().trim();

            numeroFinalTexto.setText("Número final: " + numeroFinal);
        };

        partido.addValueChangeListener(event -> atualizarNumero.run());
        numeroAdicional.addValueChangeListener(event -> atualizarNumero.run());

        Button cancelar = new Button("Cancelar", event -> modal.close());

        Button salvar = new Button("Salvar", event -> {
            if (partido.getValue() == null) {
                Notification.show("Selecione um partido.");
                return;
            }

            if (localidade.getValue() == null) {
                Notification.show("Selecione uma localidade.");
                return;
            }

            if (nome.getValue().trim().isEmpty()) {
                Notification.show("Digite o nome do candidato.");
                return;
            }

            String adicional = numeroAdicional.getValue().trim();

            if (!adicional.isEmpty() && !adicional.matches("[0-9]+")) {
                Notification.show(
                    "O número adicional deve conter apenas números."
                );
                return;
            }

            String dadoEspecifico;

            if ("Presidente".equals(tipo.getValue())) {
                if (patrimonio.getValue() == null) {
                    Notification.show("Informe o patrimônio.");
                    return;
                }

                dadoEspecifico = String.valueOf(patrimonio.getValue());
            } else if ("Governador".equals(tipo.getValue())) {
                dadoEspecifico = escolaridade.getValue().trim();

                if (dadoEspecifico.isEmpty()) {
                    Notification.show("Informe a escolaridade.");
                    return;
                }
            } else {
                Notification.show("Selecione o tipo de candidato.");
                return;
            }

            String numeroFinal = partido.getValue().getCodigo() + adicional;
     

            String mensagem = cadastroCandidato.cadastrarCandidato(
                numeroFinal,
                nome.getValue().trim(),
                String.valueOf(partido.getValue().getCodigo()),
                localidade.getValue().getCep(),
                tipo.getValue(),
                dadoEspecifico
            );

            Notification.show(mensagem);

            if (mensagem.trim().equals("Candidato criado com sucesso.")) {
                atualizarTabela.run();
                modal.close();
            }
        });

        HorizontalLayout botoes = new HorizontalLayout(cancelar, salvar);
        botoes.setWidthFull();
        botoes.setJustifyContentMode(JustifyContentMode.END);

        add(headerCadastro);
        add(formulario);
        add(numeroFinalTexto);
        add(botoes);
    }
}