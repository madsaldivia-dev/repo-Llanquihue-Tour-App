package ui;

import data.GestorEntidades;

import javax.swing.*;
import java.awt.*;

public class PanelListado extends JPanel {

    private final GestorEntidades gestor;

    private final JTextArea areaTexto  = new JTextArea();

    public PanelListado (GestorEntidades gestor){

        this.gestor = gestor;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        areaTexto.setEditable(false);
        areaTexto.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        areaTexto.setLineWrap(true);
        areaTexto.setWrapStyleWord(true);
        add(new JScrollPane(areaTexto), BorderLayout.CENTER);

        JButton botonResumenes = new JButton("Ver resúmenes");
        botonResumenes.addActionListener(e -> mostrarResumenes());

        JButton botonDetalle = new JButton("Detalle por tipo");
        botonDetalle.addActionListener(e -> mostrarDetalle());

        JButton botonConteo = new JButton("Conteo por tipo");
        botonConteo.addActionListener(e -> mostrarConteo());

        // Carga entidades de ejemplo en el gestor; se deshabilita para no duplicarlas.
        JButton botonEjemplo = new JButton("Cargar datos de ejemplo");
        botonEjemplo.addActionListener(e -> {
            gestor.cargarDatosEjemplo();
            botonEjemplo.setEnabled(false);
            mostrarResumenes();
        });

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelBotones.add(botonResumenes);
        panelBotones.add(botonDetalle);
        panelBotones.add(botonConteo);
        panelBotones.add(botonEjemplo);
        add(panelBotones, BorderLayout.NORTH);

        mostrarResumenes();

    }
    /**
     * Muestra el resumen de cada entidad (polimorfismo con Registrable).
     */
    public void mostrarResumenes() {
        areaTexto.setText("=== RESÚMENES (%d entidades) ===\n%s".formatted(
                gestor.total(), gestor.obtenerResumenes()));
        areaTexto.setCaretPosition(0);
    }

    /**
     * Muestra el detalle específico de cada entidad según su tipo (instanceof).
     */
    private void mostrarDetalle() {
        areaTexto.setText("=== DETALLE POR TIPO ===\n" + gestor.obtenerDetallePorTipo());
        areaTexto.setCaretPosition(0);
    }

    /**
     * Muestra cuántas entidades hay de cada tipo.
     */
    private void mostrarConteo() {
        areaTexto.setText("=== CONTEO POR TIPO ===\n" + gestor.contarPorTipo());
        areaTexto.setCaretPosition(0);
    }

}
