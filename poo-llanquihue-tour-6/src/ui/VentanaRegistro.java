package ui;

import model.ColaboradorExterno;
import data.GestorEntidades;
import model.GuiaTuristico;
import model.Registrable;
import model.Vehiculo;

import javax.swing.*;
import java.awt.*;

/**
 * Ventana principal de registro de entidades de la agencia. Permite ingresar
 * guías turísticos y vehículos mediante formularios, y visualizar los datos de
 * la colección: resumen de todas las entidades, capacidad total de la flota y
 * directorio de contacto de las personas.
 *
 * <p>La ventana no almacena objetos: delega toda la gestión de datos en
 * {@link GestorEntidades}, limitándose a construir entidades a partir de lo que
 * el usuario escribe y a mostrar los resultados que el gestor calcula.
 */
public class VentanaRegistro extends JFrame {

    private final GestorEntidades gestor;

    private JComboBox<String> comboTipo;
    private JPanel panelFormularios;

    // Campos del formulario de colaborador externo
    private JTextField txtNombreColaborador;
    private JTextField txtRutColaborador;
    private JTextField txtTelefonoColaborador;
    private JTextField txtEmpresa;
    private JTextField txtServicio;

    // Campos del formulario de guía
    private JTextField txtNombreGuia;
    private JTextField txtRut;
    private JTextField txtTelefono;
    private JTextField txtIdiomas;

    // Campos del formulario de vehículo
    private JTextField txtNombreVehiculo;
    private JTextField txtPatente;
    private JTextField txtTipo;
    private JTextField txtCapacidad;

    private JTextArea areaSalida;

    /**
     * Construye la ventana de registro asociada a un gestor de entidades.
     *
     * @param gestor el gestor que administra la colección de entidades
     */
    public VentanaRegistro(GestorEntidades gestor) {
        this.gestor = gestor;

        setTitle("Registro de Entidades - Llanquihue Tour");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(750, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        add(construirPanelIngreso(), BorderLayout.NORTH);
        add(construirPanelSalida(), BorderLayout.CENTER);
    }

    /**
     * Construye la parte superior: selector de tipo, formularios intercambiables
     * y botón para guardar.
     *
     * @return el panel de ingreso de datos
     */
    private JPanel construirPanelIngreso() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));

        // Selector de tipo de entidad
        JPanel panelTipo = new JPanel();
        panelTipo.add(new JLabel("Tipo de entidad:"));
        comboTipo = new JComboBox<>(new String[]{"Guia Turistico", "Vehiculo", "Colaborador Externo"});
        panelTipo.add(comboTipo);
        panel.add(panelTipo, BorderLayout.NORTH);

        // Formularios intercambiables (uno por tipo)
        panelFormularios = new JPanel(new CardLayout());
        panelFormularios.add(construirFormularioGuia(), "Guia Turistico");
        panelFormularios.add(construirFormularioVehiculo(), "Vehiculo");
        panelFormularios.add(construirFormularioColaborador(), "Colaborador Externo");
        panel.add(panelFormularios, BorderLayout.CENTER);

        // Al cambiar el combo, se muestra el formulario correspondiente
        comboTipo.addActionListener(e -> {
            CardLayout cl = (CardLayout) panelFormularios.getLayout();
            cl.show(panelFormularios, (String) comboTipo.getSelectedItem());
        });

        JButton btnGuardar = new JButton("Guardar entidad");
        btnGuardar.addActionListener(e -> guardarEntidad());
        panel.add(btnGuardar, BorderLayout.SOUTH);

        return panel;
    }

    /**
     * @return el formulario con los campos propios de un guía turístico
     */
    private JPanel construirFormularioGuia() {
        JPanel panel = new JPanel(new GridLayout(4, 2, 5, 5));
        txtNombreGuia = new JTextField();
        txtRut = new JTextField();
        txtTelefono = new JTextField();
        txtIdiomas = new JTextField();

        panel.add(new JLabel("Nombre:"));
        panel.add(txtNombreGuia);
        panel.add(new JLabel("RUT:"));
        panel.add(txtRut);
        panel.add(new JLabel("Telefono:"));
        panel.add(txtTelefono);
        panel.add(new JLabel("Idiomas:"));
        panel.add(txtIdiomas);
        return panel;
    }

    /**
     * @return el formulario con los campos propios de un vehículo
     */
    private JPanel construirFormularioVehiculo() {
        JPanel panel = new JPanel(new GridLayout(4, 2, 5, 5));
        txtNombreVehiculo = new JTextField();
        txtPatente = new JTextField();
        txtTipo = new JTextField();
        txtCapacidad = new JTextField();

        panel.add(new JLabel("Nombre:"));
        panel.add(txtNombreVehiculo);
        panel.add(new JLabel("Patente:"));
        panel.add(txtPatente);
        panel.add(new JLabel("Tipo:"));
        panel.add(txtTipo);
        panel.add(new JLabel("Capacidad:"));
        panel.add(txtCapacidad);
        return panel;
    }

    /**
     * @return el formulario con los campos propios de un colaborador externo
     */
    private JPanel construirFormularioColaborador() {
        JPanel panel = new JPanel(new GridLayout(5, 2, 5, 5));
        txtNombreColaborador = new JTextField();
        txtRutColaborador = new JTextField();
        txtTelefonoColaborador = new JTextField();
        txtEmpresa = new JTextField();
        txtServicio = new JTextField();

        panel.add(new JLabel("Nombre:"));
        panel.add(txtNombreColaborador);
        panel.add(new JLabel("RUT:"));
        panel.add(txtRutColaborador);
        panel.add(new JLabel("Telefono:"));
        panel.add(txtTelefonoColaborador);
        panel.add(new JLabel("Empresa:"));
        panel.add(txtEmpresa);
        panel.add(new JLabel("Servicio que presta:"));
        panel.add(txtServicio);
        return panel;
    }

    /**
     * Construye la parte inferior: botones de consulta y área de resultados.
     *
     * @return el panel de salida
     */
    private JPanel construirPanelSalida() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));

        JPanel panelBotones = new JPanel();
        JButton btnResumenes = new JButton("Ver resumenes");
        JButton btnCapacidad = new JButton("Capacidad de flota");
        JButton btnDirectorio = new JButton("Directorio");
        panelBotones.add(btnResumenes);
        panelBotones.add(btnCapacidad);
        panelBotones.add(btnDirectorio);
        panel.add(panelBotones, BorderLayout.NORTH);

        areaSalida = new JTextArea();
        areaSalida.setEditable(false);
        panel.add(new JScrollPane(areaSalida), BorderLayout.CENTER);

        btnResumenes.addActionListener(e -> areaSalida.setText(gestor.listarResumenes()));
        btnCapacidad.addActionListener(e -> areaSalida.setText(
                "Capacidad total de la flota: " + gestor.calcularCapacidadFlota() + " pasajeros"));
        btnDirectorio.addActionListener(e -> areaSalida.setText(gestor.generarDirectorio()));

        return panel;
    }

    /**
     * Lee el formulario activo, construye la entidad correspondiente y la agrega
     * a la colección. Captura los errores de validación del dominio y el error
     * de formato de la capacidad para informarlos sin que la aplicación falle.
     */
    private void guardarEntidad() {
        String tipo = (String) comboTipo.getSelectedItem();
        try {

            Registrable nueva;
            if ("Guia Turistico".equals(tipo)) {
                nueva = new GuiaTuristico(
                        txtNombreGuia.getText(),
                        txtRut.getText(),
                        txtTelefono.getText(),
                        txtIdiomas.getText());
            } else if ("Vehiculo".equals(tipo)) {
                int capacidad = Integer.parseInt(txtCapacidad.getText().trim());
                nueva = new Vehiculo(
                        txtNombreVehiculo.getText(),
                        txtPatente.getText(),
                        txtTipo.getText(),
                        capacidad);
            } else {
                nueva = new ColaboradorExterno(
                        txtNombreColaborador.getText(),
                        txtRutColaborador.getText(),
                        txtTelefonoColaborador.getText(),
                        txtEmpresa.getText(),
                        txtServicio.getText());
            }


            gestor.agregar(nueva);
            JOptionPane.showMessageDialog(this,
                    "Entidad registrada:\n" + nueva.mostrarResumen());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "La capacidad debe ser un numero entero.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}