package com.trabalho.t2.gui.componentes.modais;

import com.trabalho.t2.dados.CadastroCandidato;
import com.trabalho.t2.dados.Candidato;
import com.trabalho.t2.dados.Governador;
import com.trabalho.t2.dados.Presidente;
import com.trabalho.t2.dados.Situacao;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class DetalhesCandidatoModal extends VerticalLayout {

    public DetalhesCandidatoModal(
            Candidato candidato,
            CadastroCandidato cadastroCandidato,
            Dialog modal,
            Runnable atualizarTabela,
            Runnable processarVotosPendentes) {

        H2 titulo = new H2("Detalhes do candidato");

        Button sair = new Button("X", event -> modal.close());

        HorizontalLayout header = new HorizontalLayout(titulo, sair);

        header.setWidthFull();
        header.setJustifyContentMode(JustifyContentMode.BETWEEN);
        header.setAlignItems(Alignment.CENTER);
        header.getStyle().set("border-bottom", "1px solid black");

        H1 nome = new H1(candidato.getNome());

        Span numero = new Span(
                "Número: " + candidato.getNumero());

        Paragraph partido = new Paragraph(
                "Partido: " + candidato.getPartido().getNome()
                        + " - " + candidato.getPartido().getCodigo());

        Paragraph localidade = new Paragraph(
                "Localidade: " + candidato.getLocalidade().getNome()
                        + " - CEP: " + candidato.getLocalidade().getCep());

        ComboBox<Situacao> situacaoTipo = new ComboBox<>("Situação");

        situacaoTipo.setItems(Situacao.values());
        situacaoTipo.setItemLabelGenerator(Situacao::getDescricao);
        situacaoTipo.setClearButtonVisible(false);
        situacaoTipo.setValue(candidato.getSituacaoEnum());

        Paragraph perguntaRemocao = new Paragraph(
                "Deseja confirmar a remoção deste candidato?");

        Button cancelarRemocao = new Button("Cancelar", event -> {
            situacaoTipo.setValue(candidato.getSituacaoEnum());
        });

        Button confirmarRemocao = new Button("Confirmar remoção", event -> {
            String mensagem = cadastroCandidato.alterarSituacao(
                    candidato,
                    Situacao.REMOVIDO);

            Notification.show(mensagem);
            if (candidato.getSituacaoEnum() == Situacao.ELEGIVEL
                    || candidato.getSituacaoEnum() == Situacao.REMOVIDO) processarVotosPendentes.run();
            situacaoTipo.setValue(candidato.getSituacaoEnum());
            atualizarTabela.run();

            
            if (candidato.getSituacaoEnum() == Situacao.REMOVIDO) {
                modal.close();
            }
        });

        HorizontalLayout botoesRemocao = new HorizontalLayout(
                cancelarRemocao,
                confirmarRemocao);

        VerticalLayout confirmacao = new VerticalLayout(
                perguntaRemocao,
                botoesRemocao);

        confirmacao.setPadding(false);
        confirmacao.setVisible(false);

       
        situacaoTipo.addValueChangeListener(event -> {
            confirmacao.setVisible(false);
        });

        Button salvarSituacao = new Button("Salvar situação", event -> {
            Situacao novaSituacao = situacaoTipo.getValue();

            if (novaSituacao == null) {
                Notification.show("Selecione uma situação.");
                return;
            }

            if (novaSituacao == Situacao.REMOVIDO
                    && candidato.getSituacaoEnum() != Situacao.REMOVIDO) {
                confirmacao.setVisible(true);
                return;
            }

            
            String mensagem = cadastroCandidato.alterarSituacao(
                    candidato,
                    novaSituacao);

            Notification.show(mensagem);
            if (candidato.getSituacaoEnum() == Situacao.ELEGIVEL
                    || candidato.getSituacaoEnum() == Situacao.REMOVIDO) processarVotosPendentes.run();
            situacaoTipo.setValue(candidato.getSituacaoEnum());
            atualizarTabela.run();
        });

        add(header);
        add(nome);
        add(numero);
        add(partido);
        add(localidade);

        if (candidato instanceof Presidente) {
            Presidente presidente = (Presidente) candidato;

            add(new Paragraph("Tipo: Presidente"));
            add(new Paragraph(
                    "Patrimônio: " + presidente.getPatrimonio()));
        } else if (candidato instanceof Governador) {
            Governador governador = (Governador) candidato;

            add(new Paragraph("Tipo: Governador"));
            add(new Paragraph(
                    "Escolaridade: " + governador.getEscolaridade()));
        }

        add(situacaoTipo, salvarSituacao, confirmacao);
    }
}
