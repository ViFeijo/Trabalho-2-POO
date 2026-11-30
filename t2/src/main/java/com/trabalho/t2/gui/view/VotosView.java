package com.trabalho.t2.gui.view;

import com.trabalho.t2.dados.CadastroCandidato;
import com.trabalho.t2.dados.CadastroLocalidade;
import com.trabalho.t2.dados.Sistema;
import com.trabalho.t2.app.AppACMEPolling;
import com.trabalho.t2.dados.CadastroVoto;
import com.trabalho.t2.dados.Voto;
import com.trabalho.t2.gui.MainLayout;
import com.trabalho.t2.gui.componentes.modais.CadastroVotoModal;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.VaadinSession;

@Route(value = "votos", layout = MainLayout.class)
@PageTitle("Votos")
public class VotosView extends VerticalLayout {

    public VotosView() {
        H1 tituloPagina = new H1("Votos");

        Button cadastroBotao = new Button("+ Cadastrar voto");

        HorizontalLayout headerPagina = new HorizontalLayout(
            tituloPagina,
            cadastroBotao
        );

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
            sistema = new AppACMEPolling().getSistema();
            sessao.setAttribute(Sistema.class, sistema);
        }
        Sistema sistemaAtual = sistema;

        CadastroCandidato cadastroCandidato =
            sistema.getCadastroCandidato();

        CadastroLocalidade cadastroLocalidade =
            sistema.getCadastroLocalidade();

        CadastroVoto cadastroVoto = sistema.getCadastroVoto();
        Grid<Voto> tabela = new Grid<>(Voto.class, false);
        Paragraph pendentes = new Paragraph();
        tabela.addColumn(Voto::getId).setHeader("Identificador");
        tabela.addColumn(Voto::getHorario).setHeader("Hora");
        tabela.addColumn(v -> v.getCandidato().getNome()).setHeader("Candidato");
        tabela.addColumn(v -> v.getLocalidade().getNome()).setHeader("Localidade");
        tabela.setWidthFull();
        tabela.setAllRowsVisible(true);
        Runnable atualizarTabela = () -> {
            tabela.setItems(cadastroVoto.getVotos());
            int quantidade = sistemaAtual.getApuraVotos().getVotosPendentes().size();
            pendentes.setText(quantidade + " voto(s) aguardando candidato elegível.");
            pendentes.setVisible(quantidade > 0);
        };
        atualizarTabela.run();

        cadastroBotao.addClickListener(event -> {
            Dialog modal = new Dialog();

            CadastroVotoModal conteudo = new CadastroVotoModal(
                cadastroCandidato,
                cadastroLocalidade,
                cadastroVoto,
                modal, atualizarTabela
            );

            modal.add(conteudo);
            modal.open();
        });

        add(headerPagina, pendentes, tabela);
    }
}
