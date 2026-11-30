package com.trabalho.t2.gui;

import com.trabalho.t2.gui.componentes.Header;
import com.vaadin.flow.component.applayout.AppLayout;
import com.trabalho.t2.gui.componentes.Aside;
public class MainLayout extends AppLayout  {
    
    public MainLayout(){
        Header header = new Header();
        Aside aside = new Aside();
        addToDrawer(aside);
        addToNavbar(header);
        
    }
}
