package com.ventas.app.ui;

import javax.swing.JFrame;
import javax.swing.JTabbedPane;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;

/**
 * Ventana principal que actúa como dashboard del sistema.
 * La implementación completa del layout se deja como trabajo
 * posterior, pero aquí se define la estructura base compatible
 * con NetBeans GUI Builder.
 */
public class DashboardFrame extends JFrame {

    private final SideMenuPanel sideMenuPanel;
    private final JTabbedPane contentTabs;

    public DashboardFrame() {
        super("Sistema de Ventas Moderno");
        this.sideMenuPanel = new SideMenuPanel();
        this.contentTabs = new JTabbedPane(SwingConstants.TOP);
        configureWindow();
    }

    private void configureWindow() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(sideMenuPanel, BorderLayout.WEST);

        contentTabs.addTab("Facturación", new FacturacionPanel());
        contentTabs.addTab("Gestión de Facturación", new GestionFacturacionPanel());
        contentTabs.addTab("Clientes", new ClientesPanel());
        contentTabs.addTab("Gestión de Clientes", new GestionClientesPanel());
        contentTabs.addTab("Materiales", new MaterialesPanel());
        contentTabs.addTab("Usuarios", new UsuariosPanel());
        contentTabs.addTab("Gestión de Usuarios", new GestionUsuariosPanel());
        contentTabs.addTab("Analítica", new ReportesPanel());

        getContentPane().add(contentTabs, BorderLayout.CENTER);
        pack();
    }
}
