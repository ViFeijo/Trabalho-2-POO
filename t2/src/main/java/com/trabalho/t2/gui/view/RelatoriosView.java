package com.trabalho.t2.gui.view;

import com.trabalho.t2.dados.Relatorios;
import com.trabalho.t2.dados.Sistema;
import com.trabalho.t2.gui.MainLayout;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Pre;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.VaadinSession;

@Route(value = "relatorios", layout = MainLayout.class)
@PageTitle("Relatórios")
public class RelatoriosView extends VerticalLayout {
    public RelatoriosView() {
        Sistema sistema = VaadinSession.getCurrent().getAttribute(Sistema.class);
        if (sistema == null) {
            sistema = new com.trabalho.t2.app.AppACMEPolling().getSistema();
            VaadinSession.getCurrent().setAttribute(Sistema.class, sistema);
        }
        Relatorios relatorios = new Relatorios(sistema.getCadastroPartido(),
                sistema.getCadastroLocalidade(), sistema.getCadastroCandidato());
        add(new H1("Relatórios"), new H2("Partidos"), new Pre(relatorios.relatorioPartido()),
                new H2("Localidades"), new Pre(relatorios.relatorioLocalidade()),
                new H2("Candidatos"), new Pre(relatorios.relatorioCandidato()));
    }
}
