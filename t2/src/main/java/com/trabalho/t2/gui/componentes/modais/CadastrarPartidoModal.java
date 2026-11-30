package com.trabalho.t2.gui.componentes.modais;

import com.trabalho.t2.dados.CadastroPartido;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextField;

public class CadastrarPartidoModal extends VerticalLayout {

    public CadastrarPartidoModal(CadastroPartido cadastroPartido, Dialog modal, Runnable atualizarTabela){

        H1 titulo = new H1("Cadastrar Partido");
        Button sair = new Button("X", event -> modal.close());
        HorizontalLayout headerCadastro = new HorizontalLayout(titulo, sair);

       

        IntegerField codigo = new IntegerField("Codigo");
        TextField nome = new TextField("Nome");
        
         Button salvar = new Button("Salvar", event -> {
            if(codigo.getValue() == null){
                Notification.show("Coloque numero no partido");
                modal.close();
                return;
            }
            String mensagem = cadastroPartido.cadastrarPartido(String.valueOf(codigo.getValue()), nome.getValue());

            Notification.show(mensagem);
            atualizarTabela.run();
            modal.close();
        });

        Button cancelar = new Button("Cancelar", event -> modal.close());
        HorizontalLayout footerCadastro = new HorizontalLayout(salvar, cancelar); 

        headerCadastro.setWidthFull();
        headerCadastro.setJustifyContentMode(JustifyContentMode.BETWEEN);
        headerCadastro.setAlignItems(Alignment.CENTER);
        headerCadastro.getStyle().set("border-bottom", "1px solid black");

        

        add(headerCadastro);
        add(codigo);
        add(nome);
        add(footerCadastro);
        
    }
}
