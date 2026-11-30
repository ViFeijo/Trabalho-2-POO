package com.trabalho.t2.gui;

import com.trabalho.t2.gui.componentes.Header;
import org.springframework.context.ConfigurableApplicationContext;
import com.vaadin.flow.component.applayout.AppLayout;
import com.trabalho.t2.gui.componentes.Aside;
public class MainLayout extends AppLayout  {
    
    public MainLayout(ConfigurableApplicationContext contexto){
        Header header = new Header();
        Aside aside = new Aside(contexto);
        addToDrawer(aside);
        addToNavbar(header);
        
    }
}
