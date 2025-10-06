package com.ventas.app;

import com.ventas.app.config.DatabaseConfig;
import com.ventas.app.ui.DashboardFrame;

import javax.swing.SwingUtilities;

/**
 * Punto de entrada del sistema de ventas.
 * <p>
 * Esta clase inicializa la conexión a la base de datos y levanta el dashboard
 * principal desarrollado con Swing. El proyecto está pensado para ser abierto
 * directamente en NetBeans como un proyecto Maven.
 */
public class MainApp {

    public static void main(String[] args) {
        // Inicializa el pool de conexiones antes de abrir la UI
        DatabaseConfig.initialize();

        SwingUtilities.invokeLater(() -> {
            DashboardFrame frame = new DashboardFrame();
            frame.setVisible(true);
        });
    }
}
