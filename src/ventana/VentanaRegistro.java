package ventana;

import codigo.Medico;
import codigo.Paciente;
import codigo.Especialidad;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaRegistro extends JFrame {
    private VentanaInicio ventanaInicio;
    private JTextField txtEmail, txtIdentificacion, txtNombres, txtDireccion, txtTelefono, txtFechaNacimiento;
    private JPasswordField txtContrasena;
    private JComboBox<String> cmbTipoUsuario, cmbEspecialidad;
    private JButton btnRegister;

    public VentanaRegistro(VentanaInicio ventanaInicio) {
        this.ventanaInicio = ventanaInicio;
        setTitle("Registro de Usuario");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(500, 500);
        setLocationRelativeTo(null);
        setResizable(false);

        initComponents();
        layoutComponents();
        addListeners();
    }

    private void initComponents() {
        txtEmail = new JTextField(20);
        txtIdentificacion = new JTextField(20);
        txtNombres = new JTextField(20);
        txtDireccion = new JTextField(20);
        txtTelefono = new JTextField(20);
        txtFechaNacimiento = new JTextField(20);
        txtContrasena = new JPasswordField(20);

        cmbTipoUsuario = new JComboBox<>(new String[]{"Médico", "Paciente"});
        cmbEspecialidad = new JComboBox<>(new String[]{"Cardiología", "Pediatría", "Dermatología", "Neurología"});

        btnRegister = new JButton("Registrarse");

        // Placeholder para fecha
        txtFechaNacimiento.setText("YYYY-MM-DD");
    }

    private void layoutComponents() {
        setLayout(new BorderLayout());

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        int row = 0;

        // Tipo de usuario
        gbc.gridx = 0; gbc.gridy = row;
        mainPanel.add(new JLabel("Tipo de Usuario:"), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        mainPanel.add(cmbTipoUsuario, gbc);

        // Correo electrónico
        gbc.gridx = 0; gbc.gridy = row;
        mainPanel.add(new JLabel("Correo Electrónico:"), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        mainPanel.add(txtEmail, gbc);

        // Identificación
        gbc.gridx = 0; gbc.gridy = row;
        mainPanel.add(new JLabel("Número de Identificación:"), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        mainPanel.add(txtIdentificacion, gbc);

        // Nombres y apellidos
        gbc.gridx = 0; gbc.gridy = row;
        mainPanel.add(new JLabel("Nombres y Apellidos:"), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        mainPanel.add(txtNombres, gbc);

        // Dirección
        gbc.gridx = 0; gbc.gridy = row;
        mainPanel.add(new JLabel("Dirección:"), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        mainPanel.add(txtDireccion, gbc);

        // Teléfono
        gbc.gridx = 0; gbc.gridy = row;
        mainPanel.add(new JLabel("Teléfono:"), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        mainPanel.add(txtTelefono, gbc);

        // Fecha de nacimiento
        gbc.gridx = 0; gbc.gridy = row;
        mainPanel.add(new JLabel("Fecha de Nacimiento (YYYY-MM-DD):"), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        mainPanel.add(txtFechaNacimiento, gbc);

        // Especialidad (solo para médicos)
        gbc.gridx = 0; gbc.gridy = row;
        mainPanel.add(new JLabel("Especialidad:"), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        mainPanel.add(cmbEspecialidad, gbc);

        // Contraseña
        gbc.gridx = 0; gbc.gridy = row;
        mainPanel.add(new JLabel("Contraseña:"), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        mainPanel.add(txtContrasena, gbc);

        // Botón de registro
        gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        mainPanel.add(btnRegister, gbc);

        add(mainPanel, BorderLayout.CENTER);
    }

    private void addListeners() {
        btnRegister.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registerUser();
            }
        });
    }

    private void registerUser() {
        try {
            String tipoUsuario = (String) cmbTipoUsuario.getSelectedItem();
            String email = txtEmail.getText().trim();
            String identificacion = txtIdentificacion.getText().trim();
            String nombresCompletos = txtNombres.getText().trim();
            String direccion = txtDireccion.getText().trim();
            String telefono = txtTelefono.getText().trim();
            String fechaNacimiento = txtFechaNacimiento.getText().trim();
            String contrasena = new String(txtContrasena.getPassword());

            // Validaciones básicas
            if (email.isEmpty() || identificacion.isEmpty() || nombresCompletos.isEmpty() ||
                    direccion.isEmpty() || telefono.isEmpty() || fechaNacimiento.isEmpty() || contrasena.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor complete todos los campos", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Separar nombres y apellidos (asumiendo formato "Nombres Apellidos")
            String[] nombresArray = nombresCompletos.split(" ", 2);
            String nombres = nombresArray[0];
            String apellidos = nombresArray.length > 1 ? nombresArray[1] : "";

            if (tipoUsuario.equals("Médico")) {
                String especialidadNombre = (String) cmbEspecialidad.getSelectedItem();
                Especialidad especialidad = new Especialidad("ESP-" + identificacion, especialidadNombre);

                Medico medico = new Medico(identificacion, nombres, apellidos, email, contrasena,
                        telefono, direccion, fechaNacimiento, especialidad);
                Medico.registrarMedico(medico);

                JOptionPane.showMessageDialog(this, "Médico registrado exitosamente");
            } else {
                Paciente paciente = new Paciente(identificacion, nombres, apellidos, email, contrasena,
                        telefono, direccion, fechaNacimiento);
                Paciente.registrarPaciente(paciente);

                JOptionPane.showMessageDialog(this, "Paciente registrado exitosamente");
            }

            // Regresar al login
            this.dispose();
            ventanaInicio.setVisible(true);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error en el registro: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}