package com.trabalho.t2.gui.componentes.modais;

import org.springframework.context.ConfigurableApplicationContext;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class FinalizarSistemaModal extends VerticalLayout {
    public FinalizarSistemaModal(ConfigurableApplicationContext contexto, Dialog modal) {
        H2 titulo = new H2("Finalizar sistema");
        Paragraph mensagem = new Paragraph("Deseja finalizar a aplicação? Salve os dados antes de sair.");
        Button cancelar = new Button("Cancelar", e -> modal.close());
        Button confirmar = new Button("Finalizar", e -> {
            modal.close();
            new Thread(() -> contexto.close()).start();
        });
        add(titulo, mensagem, new HorizontalLayout(cancelar, confirmar));
    }
}
