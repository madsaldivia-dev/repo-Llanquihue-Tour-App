package ui;

import data.GestorEntidades;
import model.Registrable;
import util.RutInvalidoException;

import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.ArrayList;
import java.util.List;

/**
 * Panel base para los formularios de ingreso de entidades.
 * Se encarga del diseño, de los botones Guardar y Limpiar, y de
 * mostrar los errores de validación. Cada subclase define sus campos
 * y cómo construir su entidad en crearEntidad() (polimorfismo).
 */
public abstract class PanelFormulario extends JPanel {


    protected final GestorEntidades gestor;
    private final JPanel panelCampos = new JPanel(new GridBagLayout());
    private final List<JTextField> campos = new ArrayList<>();
    private int fila = 0;
    private final JPanel contenedor = new JPanel(new BorderLayout());

    /**
     * @param gestor gestor donde se guardará la entidad creada.
     * @param titulo título que se muestra sobre el formulario.
     */
    protected PanelFormulario(GestorEntidades gestor, String titulo) {
        this.gestor = gestor;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel etiquetaTitulo = new JLabel(titulo);
        etiquetaTitulo.setFont(etiquetaTitulo.getFont().deriveFont(Font.BOLD, 16f));
        add(etiquetaTitulo, BorderLayout.NORTH);

        // El contenedor evita que los campos se estiren a lo alto del panel.
        contenedor.add(panelCampos, BorderLayout.NORTH);
        add(contenedor, BorderLayout.CENTER);

        JButton botonGuardar = new JButton("Guardar");
        botonGuardar.addActionListener(e -> guardar());

        JButton botonLimpiar = new JButton("Limpiar");
        botonLimpiar.addActionListener(e -> limpiar());

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelBotones.add(botonLimpiar);
        panelBotones.add(botonGuardar);
        add(panelBotones, BorderLayout.SOUTH);
    }
    /**
     * Construye la entidad a partir de los campos del formulario.
     *
     * @return entidad lista para guardarse en el gestor.
     * @throws RutInvalidoException     si el RUT ingresado no es válido.
     * @throws IllegalArgumentException si algún dato es inválido o falta.
     */
    protected abstract Registrable crearEntidad() throws RutInvalidoException;

    /**
     * Agrega una fila "etiqueta + campo de texto" al formulario.
     *
     * @param etiqueta texto descriptivo del campo.
     * @return el campo creado, para que la subclase lo lea después.
     */
    protected JTextField agregarCampo(String etiqueta) {
        return agregarCampo(etiqueta, "");
    }

    /**
     * Agrega un campo con un valor inicial (que se restaura al limpiar).
     */
    protected JTextField agregarCampo(String etiqueta, String valorInicial) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridy = fila++;
        c.insets = new Insets(3, 3, 3, 3);
        c.anchor = GridBagConstraints.WEST;

        c.gridx = 0;
        panelCampos.add(new JLabel(etiqueta + ":"), c);

        JTextField campo = new JTextField(valorInicial, 22);
        campo.putClientProperty("valorInicial", valorInicial);
        c.gridx = 1;
        c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        panelCampos.add(campo, c);

        campos.add(campo);
        return campo;
    }
    /**
     * Lee un campo obligatorio.
     *
     * @throws IllegalArgumentException si el campo está vacío.
     */
    protected String requerido(JTextField campo, String nombre) {
        String texto = campo.getText().trim();
        if (texto.isEmpty()) {
            throw new IllegalArgumentException("El campo \"" + nombre + "\" es obligatorio");
        }
        return texto;
    }

    /**
     * Lee un campo obligatorio y lo convierte a entero.
     *
     * @throws IllegalArgumentException si está vacío o no es un número entero.
     */
    protected int entero(JTextField campo, String nombre) {
        String texto = requerido(campo, nombre);
        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("El campo \"" + nombre + "\" debe ser un número entero");
        }
    }

    /**
     * Lee un campo obligatorio y lo convierte a número decimal.
     *
     * @throws IllegalArgumentException si está vacío o no es un número.
     */
    protected double decimal(JTextField campo, String nombre) {
        String texto = requerido(campo, nombre);
        try {
            return Double.parseDouble(texto);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("El campo \"" + nombre + "\" debe ser un número");
        }
    }

    /**
     * Crea la entidad, la guarda en el gestor y muestra su resumen.
     * Los errores de validación se informan con un cuadro de mensaje.
     */
    private void guardar() {
        try {
            Registrable entidad = crearEntidad();
            gestor.agregar(entidad);
            alGuardar();
            limpiar();
            JOptionPane.showMessageDialog(this, entidad.mostrarResumen(),
                    "Entidad registrada", JOptionPane.INFORMATION_MESSAGE);

        } catch (RutInvalidoException | IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(),
                    "Datos inválidos", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Restaura todos los campos a su valor inicial.
     */
    private void limpiar() {
        for (JTextField campo : campos) {
            campo.setText((String) campo.getClientProperty("valorInicial"));
        }
    }
    /**
     * Se ejecuta después de guardar una entidad con éxito.
     * Las subclases pueden sobrescribirlo para refrescar su vista.
     */
    protected void alGuardar() {
    }

    /**
     * Agrega un componente (por ejemplo un listado) debajo de los campos.
     *
     * @param componente componente a mostrar.
     */
    protected void agregarBajoCampos(JComponent componente) {
        contenedor.add(componente, BorderLayout.CENTER);
    }
}





