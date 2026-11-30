package com.trabalho.t2.gui.view;

import com.trabalho.t2.dados.Sistema;
import com.trabalho.t2.app.AppACMEPolling;
import com.trabalho.t2.gui.MainLayout;
import com.trabalho.t2.gui.componentes.modais.CadastrarPartidoModal;
import com.trabalho.t2.gui.componentes.modais.DetalhesPartidoModal;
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
import com.trabalho.t2.dados.CadastroPartido;
import com.trabalho.t2.dados.Partido;


@Route(value = "partidos", layout = MainLayout.class)
@PageTitle("Partidos")
public class PartidosView extends VerticalLayout {
    public PartidosView() {
        H1 partidosTitulo = new H1("Partidos");
        
        Button cadastroPartidosBotao = new Button("+ Cadastrar Partido");

        HorizontalLayout partidosFaixa = new HorizontalLayout(partidosTitulo, cadastroPartidosBotao);
        VaadinSession sessao = VaadinSession.getCurrent();

        partidosFaixa.setWidthFull();
        partidosFaixa.setJustifyContentMode(JustifyContentMode.BETWEEN);
        partidosFaixa.setAlignItems(Alignment.CENTER);

        cadastroPartidosBotao.setWidthFull();
        cadastroPartidosBotao.setHeight("44px");
        cadastroPartidosBotao.setWidth("300px");
        cadastroPartidosBotao.getStyle()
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
        CadastroPartido cadastroPartido = sistema.getCadastroPartido();

        Grid<Partido> tabelaPartidos = new Grid<>(Partido.class, false);
        Paragraph semPartidos = new Paragraph("Nenhum partido cadastrado.");
        Runnable atualizarTabela = () -> {
            tabelaPartidos.setItems(cadastroPartido.getPartidos());
            semPartidos.setVisible(cadastroPartido.getPartidos().isEmpty());
        };

        cadastroPartidosBotao.addClickListener(event -> {
            Dialog modalCadastro = new Dialog();
            
            CadastrarPartidoModal conteudo = new CadastrarPartidoModal(cadastroPartido, modalCadastro, atualizarTabela);

            modalCadastro.add(conteudo);
            modalCadastro.open();
        });

        tabelaPartidos.addColumn(Partido::getCodigo).setHeader("Codigo").setWidth("190px").setFlexGrow(0);
        tabelaPartidos.addColumn(Partido::getNome).setHeader("NOME").setWidth("190px").setFlexGrow(1);

        tabelaPartidos.addComponentColumn(partido -> {
            Button detalhes = new Button("Detalhes");

            detalhes.getStyle()
                    .set("color", "#1746e8")
                    .set("background-color", "transparent");

            detalhes.addClickListener(event -> {
                Dialog modalDetalhes = new Dialog();

                DetalhesPartidoModal conteudo = new DetalhesPartidoModal(partido, modalDetalhes);

                modalDetalhes.add(conteudo);
                modalDetalhes.open();
            });
            return detalhes;
        }).setHeader("AÇOES");

        atualizarTabela.run();

        
        add(partidosFaixa);
        add(semPartidos);
        add(tabelaPartidos);
        
    }
}
