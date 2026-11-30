package com.trabalho.t2.gui.view;

import com.trabalho.t2.dados.CadastroLocalidade;
import com.trabalho.t2.dados.Localidade;
import com.trabalho.t2.dados.Sistema;
import com.trabalho.t2.app.AppACMEPolling;
import com.trabalho.t2.dados.CadastroVoto;
import com.trabalho.t2.dados.Candidato;
import com.trabalho.t2.dados.Partido;
import com.trabalho.t2.gui.MainLayout;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.VaadinSession;

@Route(value = "resultados", layout = MainLayout.class)
@PageTitle("Resultados")
public class ResultadosView extends VerticalLayout {

    public ResultadosView() {
        H1 tituloPagina = new H1("Resultados");

        VaadinSession sessao = VaadinSession.getCurrent();

        Sistema sistema = sessao.getAttribute(Sistema.class);

        if (sistema == null) {
            sistema = new AppACMEPolling().getSistema();
            sessao.setAttribute(Sistema.class, sistema);
        }

        CadastroLocalidade cadastroLocalidade =
            sistema.getCadastroLocalidade();
        CadastroVoto cadastroVoto = sistema.getCadastroVoto();
        Sistema sistemaAtual = sistema;

        
        H2 tituloEleito = new H2("Eleito por localidade");

        Select<Localidade> localidade = new Select<>();
        localidade.setLabel("Localidade");
        localidade.setItems(cadastroLocalidade.getLocalidades());

        localidade.setItemLabelGenerator(l ->
            l.getNome() + " - " + l.getCep()
        );

        Paragraph resultadoEleito = new Paragraph();
        Button consultarEleito = new Button("Consultar eleito", event -> {
            if (localidade.getValue() == null) {
                Notification.show("Selecione uma localidade.");
                return;
            }

          
            Candidato eleito = cadastroVoto.eleito(localidade.getValue());
            if (eleito == null) {
                resultadoEleito.setText("Não há eleito nesta localidade.");
            } else {
                resultadoEleito.setText(eleito.getDescricao() + " - Partido: " + eleito.getPartido().getNome()
                    + " - Votos: " + cadastroVoto.contarVotos(eleito));
            }
        });

        VerticalLayout secaoEleito = new VerticalLayout(
            tituloEleito,
            localidade,
            consultarEleito, resultadoEleito
        );

        
        H2 tituloPartido = new H2("Partido com mais votos válidos");

        Paragraph resultadoPartido = new Paragraph();
        Button consultarPartido = new Button("Consultar partido", event -> {
           
            if (sistemaAtual.getCadastroPartido().getPartidos().isEmpty()) {
                resultadoPartido.setText("Não há partidos cadastrados.");
                return;
            }
            Partido partido = cadastroVoto.partidoMaisVotado(sistemaAtual.getCadastroPartido());
            if (partido == null) {
                resultadoPartido.setText("Nenhum partido recebeu votos válidos.");
                return;
            }
            String texto = partido.getCodigo() + " - " + partido.getNome();
            for (Candidato c : partido.getCandidatos()) {
                long total = cadastroVoto.contarVotos(c);
                if (total > 0) texto += " | " + c.getNome() + ": " + total + " voto(s)";
            }
            resultadoPartido.setText(texto);
        });

        VerticalLayout secaoPartido = new VerticalLayout(
            tituloPartido,
            consultarPartido, resultadoPartido
        );

      
        secaoEleito.getStyle()
            .set("background-color", "white")
            .set("border", "1px solid #dce3ed")
            .set("border-radius", "12px")
            .set("padding", "24px");

        secaoPartido.getStyle()
            .set("background-color", "white")
            .set("border", "1px solid #dce3ed")
            .set("border-radius", "12px")
            .set("padding", "24px");

        HorizontalLayout secoes = new HorizontalLayout(
            secaoEleito,
            secaoPartido
        );

        Button finalizarApuracao = new Button("Finalizar apuração", event -> {
            String mensagem = cadastroVoto.finalizarApuracao();
            Notification.show(mensagem);
        });

        secoes.setWidthFull();
        secoes.getStyle().set("flex-wrap", "wrap");

        add(tituloPagina, secoes, finalizarApuracao);
    }
}
