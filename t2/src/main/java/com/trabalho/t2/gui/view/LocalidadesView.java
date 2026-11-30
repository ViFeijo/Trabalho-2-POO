package com.trabalho.t2.gui.view;

import java.util.ArrayList;

import com.trabalho.t2.dados.CadastroCandidato;
import com.trabalho.t2.dados.CadastroLocalidade;
import com.trabalho.t2.dados.Localidade;
import com.trabalho.t2.dados.Sistema;
import com.trabalho.t2.gui.MainLayout;
import com.trabalho.t2.gui.componentes.modais.CadastroLocalidadeModal;
import com.trabalho.t2.gui.componentes.modais.DetalhesLocalidadeModal;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.VaadinSession;

@Route(value = "localidades", layout = MainLayout.class)
@PageTitle("Localidades")
public class LocalidadesView extends VerticalLayout {

    public LocalidadesView() {
        H1 tituloPagina = new H1("Localidades");

        Button cadastroBotao = new Button("+ Cadastrar localidade");

        HorizontalLayout headerPagina = new HorizontalLayout(
                tituloPagina,
                cadastroBotao);

        Span subTitulo = new Span(
                "Cadastre e consulte as localidades participantes da eleição.");

        headerPagina.setWidthFull();
        headerPagina.setJustifyContentMode(JustifyContentMode.BETWEEN);
        headerPagina.setAlignItems(Alignment.CENTER);

        cadastroBotao.setWidth("300px");
        cadastroBotao.setHeight("44px");

        cadastroBotao.getStyle()
                .set("color", "#FFFFFF")
                .set("justify-content", "center")
                .set("border-radius", "8px")
                .set("font-size", "20px")
                .set("background-color", "#1746e8");

        VaadinSession sessao = VaadinSession.getCurrent();

        Sistema sistema = sessao.getAttribute(Sistema.class);

        if (sistema == null) {
            sistema = new Sistema();
            sessao.setAttribute(Sistema.class, sistema);
        }

        CadastroLocalidade cadastroLocalidade = sistema.getCadastroLocalidade();

        CadastroCandidato cadastroCandidato = sistema.getCadastroCandidato();

        Grid<Localidade> tabelaLocalidades = new Grid<>(Localidade.class, false);

        tabelaLocalidades.addColumn(Localidade::getCep)
                .setHeader("CEP");

        tabelaLocalidades.addColumn(Localidade::getNome)
                .setHeader("Nome");

        tabelaLocalidades.addColumn(Localidade::getQtdEleitores)
                .setHeader("Eleitores");

        tabelaLocalidades.addColumn(localidade -> localidade.getTipoLocalidade().getTipo()).setHeader("Tipo");

        tabelaLocalidades.setWidthFull();
        tabelaLocalidades.setAllRowsVisible(true);

        Paragraph semLocalidades = new Paragraph(
                "Nenhuma localidade cadastrada.");

        Runnable atualizarTabela = () -> {
            ArrayList<Localidade> localidades = cadastroLocalidade.getLocalidades();

            localidades.sort((l1, l2) -> l1.getCep().compareTo(l2.getCep()));

            tabelaLocalidades.setItems(localidades);
            semLocalidades.setVisible(localidades.isEmpty());
        };

        tabelaLocalidades.addComponentColumn(localidade -> {
            Button detalhes = new Button("Detalhes");

            detalhes.getStyle()
                    .set("color", "#1746e8")
                    .set("background-color", "transparent");

            detalhes.addClickListener(event -> {
                Dialog modal = new Dialog();

                DetalhesLocalidadeModal conteudo = new DetalhesLocalidadeModal(
                        localidade,
                        cadastroCandidato,
                        modal);

                modal.add(conteudo);
                modal.open();
            });

            return detalhes;
        }).setHeader("Ações");

        cadastroBotao.addClickListener(event -> {
            Dialog modal = new Dialog();

            CadastroLocalidadeModal conteudo = new CadastroLocalidadeModal(
                    cadastroLocalidade,
                    modal,
                    atualizarTabela);

            modal.add(conteudo);
            modal.open();
        });

        atualizarTabela.run();

        add(
                headerPagina,
                subTitulo,
                semLocalidades,
                tabelaLocalidades);
    }
}