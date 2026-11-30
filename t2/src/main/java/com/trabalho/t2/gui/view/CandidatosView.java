package com.trabalho.t2.gui.view;

import java.util.ArrayList;

import com.trabalho.t2.dados.CadastroCandidato;
import com.trabalho.t2.dados.CadastroLocalidade;
import com.trabalho.t2.dados.CadastroPartido;
import com.trabalho.t2.dados.Candidato;
import com.trabalho.t2.dados.Governador;
import com.trabalho.t2.dados.Presidente;
import com.trabalho.t2.dados.Sistema;
import com.trabalho.t2.app.AppACMEPolling;
import com.trabalho.t2.gui.MainLayout;
import com.trabalho.t2.gui.componentes.modais.CadastroCandidatoModal;
import com.trabalho.t2.gui.componentes.modais.DetalhesCandidatoModal;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.VaadinSession;

@Route(value = "candidatos", layout = MainLayout.class)
@PageTitle("Candidatos")
public class CandidatosView extends VerticalLayout {

    public CandidatosView() {
        H1 tituloPagina = new H1("Candidato");

        Button cadastroBotao = new Button("+ Cadastrar Candidato");

        HorizontalLayout headerPagina = new HorizontalLayout(tituloPagina, cadastroBotao);
        VaadinSession sessao = VaadinSession.getCurrent();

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

        Sistema sistema = sessao.getAttribute(Sistema.class);

        if (sistema == null) {
            sistema = new AppACMEPolling().getSistema();
            sessao.setAttribute(Sistema.class, sistema);
        }
        Sistema sistemaAtual = sistema;

        CadastroCandidato cadastroCandidato = sistema.getCadastroCandidato();
        CadastroPartido cadastroPartido = sistema.getCadastroPartido();
        CadastroLocalidade cadastroLocalidade = sistema.getCadastroLocalidade();

        ComboBox<String> filtro = new ComboBox<>("Filtro de Tipo:");
        filtro.setItems("Todos", "Presidente", "Governador");
        filtro.setValue("Todos");

        Grid<Candidato> tabelaCandidatos = new Grid<>(Candidato.class, false);
        Paragraph semCandidatos = new Paragraph("Nenhum candidato cadastrado.");

        tabelaCandidatos.addColumn(Candidato::getNumero).setHeader("Numero");
        tabelaCandidatos.addColumn(Candidato::getNome).setHeader("Nome");

        tabelaCandidatos.addColumn(candidato -> {
            if (candidato instanceof Presidente)
                return "Presidente";
            if (candidato instanceof Governador)
                return "Governador";

            return "nao definido";
        }).setHeader("Tipo");

        tabelaCandidatos.addColumn(candidato -> candidato.getPartido().getNome()).setHeader("Partido");
        tabelaCandidatos.addColumn(candidato -> candidato.getLocalidade().getNome()).setHeader("Localidade");

        tabelaCandidatos.addColumn(Candidato::getSituacao).setHeader("Situação");
        

        tabelaCandidatos.setItems();
        tabelaCandidatos.setAllRowsVisible(true);

        Runnable atualizarTabela = () -> {
            String tipo = filtro.getValue();

            ArrayList<Candidato> filtrados = new ArrayList<>();

            for (Candidato candidato : cadastroCandidato.getCandidatos()) {
                if ("Todos".equals(tipo)) {
                    filtrados.add(candidato);
                } else if ("Presidente".equals(tipo)
                        && candidato instanceof Presidente) {
                    filtrados.add(candidato);
                } else if ("Governador".equals(tipo)
                        && candidato instanceof Governador) {
                    filtrados.add(candidato);
                }
            }

            tabelaCandidatos.setItems(filtrados);
            semCandidatos.setVisible(cadastroCandidato.getCandidatos().isEmpty());
        };
        tabelaCandidatos.addComponentColumn(candidato -> {
            Button detalhes = new Button("Detalhes");

            detalhes.addClickListener(event -> {
                Dialog modal = new Dialog();

                DetalhesCandidatoModal conteudo = new DetalhesCandidatoModal(
                        candidato,
                        cadastroCandidato,
                        modal,
                        atualizarTabela,
                        () -> {
                            String resultado = sistemaAtual.getApuraVotos()
                                    .processarVotosPendentes(sistemaAtual.getCadastroVoto());
                            if (!resultado.isEmpty()) com.vaadin.flow.component.notification.Notification.show(resultado);
                        });

                modal.add(conteudo);
                modal.open();
            });

            return detalhes;
        }).setHeader("Ações");

        atualizarTabela.run();
        filtro.addValueChangeListener(event -> {
            atualizarTabela.run();
        });

        cadastroBotao.addClickListener(event -> {
            Dialog modal = new Dialog();

            CadastroCandidatoModal conteudo = new CadastroCandidatoModal(cadastroCandidato, cadastroPartido,
                    cadastroLocalidade, modal, atualizarTabela);

            modal.add(conteudo);
            modal.open();
        });

        add(headerPagina);
        add(filtro);
        add(semCandidatos);
        add(tabelaCandidatos);
    }

}
