package ui;

import data.GestorDatos2;
import data.GestorEntidades;
import model.Guia;
import model.Registrable;
import model.Vehiculo;
import util.RutInvalidoException;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;

public class PanelGuia extends PanelFormularioPersona {

    private final JTextField campoIdiomas = agregarCampo("Idiomas (separados por coma)");
    private final JTextField campoExperiencia = agregarCampo("Años de experiencia");
    private final JTextField campoEspecialidades = agregarCampo("Especialidades (separadas por coma)");
    private final JTextArea areaTexto = new JTextArea();


    public PanelGuia(GestorEntidades gestor) {
        super(gestor, "Nuevo guía turístico");

        areaTexto.setEditable(false);
        areaTexto.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        areaTexto.setLineWrap(true);
        areaTexto.setWrapStyleWord(true);

        JScrollPane scroll = new JScrollPane(areaTexto);
        scroll.setBorder(BorderFactory.createTitledBorder("Guías registrados"));
        agregarBajoCampos(scroll);

        refrescarLista();
    }

    public void mostrarResumenes() {
        areaTexto.setText("=== RESÚMENES (%d entidades) ===\n%s".formatted(
                gestor.total(), gestor.obtenerResumenes()));
        areaTexto.setCaretPosition(0);
    }
    private void mostrarGuias() {
        areaTexto.setText("=== Guias ===\n" + gestor.obtenerGuias());
        areaTexto.setCaretPosition(0);
    }
    public void refrescarLista() {

        areaTexto.setText(gestor.obtenerGuias());
        areaTexto.setCaretPosition(0);
    }

    @Override
    protected void alGuardar() {
        refrescarLista();
    }

    @Override
    protected Registrable crearEntidad() throws RutInvalidoException {

        return gestor.agregarGuia( leerNombre(),leerApellido(), leerDireccion(),leerRut(),leerEmail(),leerTelefono(),
                requerido(campoIdiomas, "idiomas"), entero(campoExperiencia,"Anios de experiencia"), campoEspecialidades.getText()
        );

    }
}
