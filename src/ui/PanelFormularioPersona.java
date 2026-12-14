package ui;


import data.GestorEntidades;
import model.Direccion;
import model.Rut;
import util.RutInvalidoException;

import javax.swing.*;

/**
 * Panel base para los formularios de entidades que son personas
 * (guías, colaboradores externos). Agrega los campos comunes de
 * Persona: nombre, apellido, RUT, contacto y dirección.
 */
public abstract class PanelFormularioPersona extends PanelFormulario{

    private final JTextField campoNombre = agregarCampo("Nombre");
    private final JTextField campoApellido = agregarCampo("Apellido");
    private final JTextField campoRut = agregarCampo("RUT (12345678-5)");
    private final JTextField campoEmail = agregarCampo("Email");
    private final JTextField campoTelefono = agregarCampo("Teléfono");
    private final JTextField campoCalle = agregarCampo("Calle");
    private final JTextField campoNumero = agregarCampo("Número");
    private final JTextField campoComuna = agregarCampo("Comuna");
    private final JTextField campoRegion = agregarCampo("Región");

    /**
     * @param gestor gestor donde se guardará la entidad creada.
     * @param titulo título que se muestra sobre el formulario.
     */
    protected PanelFormularioPersona(GestorEntidades gestor, String titulo) {
        super(gestor, titulo);
    }

    protected String leerNombre() {
        return requerido(campoNombre, "Nombre");
    }

    protected String leerApellido() {
        return requerido(campoApellido, "Apellido");
    }

    protected String leerEmail() {
        String email = requerido(campoEmail, "Email");
        if (!email.contains("@")) {
            throw new IllegalArgumentException("El email debe contener '@'");
        }
        return email;
    }

    protected String leerTelefono() {
        return requerido(campoTelefono, "Teléfono");
    }

    protected String leerRut() throws RutInvalidoException {
      return campoRut.getText();
    }

    protected Direccion leerDireccion() {
        return new Direccion(
                requerido(campoComuna, "Comuna"),
                requerido(campoCalle, "Calle"),
                requerido(campoRegion, "Región"),
                entero(campoNumero, "Número")
        );
    }
}

