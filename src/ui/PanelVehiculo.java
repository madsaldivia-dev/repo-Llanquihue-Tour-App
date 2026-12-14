package ui;

import data.GestorEntidades;
import model.Registrable;
import model.Vehiculo;

import javax.swing.*;
import java.awt.*;

/**
 * Formulario para registrar un vehículo de la agencia.
 */
public class PanelVehiculo extends PanelFormulario {

    private final JTextField campoPatente = agregarCampo("Patente");
    private final JTextField campoMarca = agregarCampo("Marca");
    private final JTextField campoCapacidad = agregarCampo("Capacidad (pasajeros)");
    private final JTextArea areaListado = new JTextArea();

    public PanelVehiculo(GestorEntidades gestor) {
        super(gestor, "Nuevo vehículo");
        areaListado.setEditable(false);
        areaListado.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        areaListado.setLineWrap(true);
        areaListado.setWrapStyleWord(true);

        JScrollPane scroll = new JScrollPane(areaListado);
        scroll.setBorder(BorderFactory.createTitledBorder("Vehículos registrados"));
        agregarBajoCampos(scroll);

        refrescarLista();
    }
    /**
     * Vuelve a cargar el listado desde el gestor.
     */
    public void refrescarLista() {

        areaListado.setText(gestor.obtenerVehiculos());
        areaListado.setCaretPosition(0);
    }
    @Override
    protected void alGuardar() {
        refrescarLista();
    }

    @Override
    protected Registrable crearEntidad() {
        int capacidad = entero(campoCapacidad, "Capacidad");
        if (capacidad <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser mayor que cero");
        }
        alGuardar();
        return new Vehiculo(
                requerido(campoPatente, "Patente").toUpperCase(),
                requerido(campoMarca, "Marca"),
                capacidad
        );

    }



}