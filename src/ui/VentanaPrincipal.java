package ui;

import data.GestorEntidades;

import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {

    /**
            * Permite ejecutar la interfaz gráfica directamente,
     * sin pasar por la clase Main.
            *
            * @param args argumentos de línea de comandos (no utilizados).
            */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }

    public VentanaPrincipal (){

        super("Llanquihue Tour - Gestión de entidades");

        GestorEntidades gestor = new GestorEntidades();

        PanelListado panelListado = new PanelListado(gestor);
        PanelGuia panelGuia = new PanelGuia(gestor);
        PanelVehiculo panelVehiculo = new PanelVehiculo(gestor);
        JTabbedPane pestanas = new JTabbedPane();

        pestanas.addTab("Guía",panelGuia);
        pestanas.addTab("Vehículo", panelVehiculo);
        pestanas.addTab("Registros",panelListado);

        // Al abrir la pestaña de listado se refresca con los últimos datos.
        pestanas.addChangeListener(e -> {
            if (pestanas.getSelectedComponent() == panelListado) {
                panelListado.mostrarResumenes();
            }
        });

        add(pestanas);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(520, 400));
        setSize(620, 720);
        setLocationRelativeTo(null);

    }


}
