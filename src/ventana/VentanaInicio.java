package ventana;

import codigo.Medico;
import codigo.Paciente;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaInicio extends JFrame {
    private JTextField txtIdentificacion;
    private JPasswordField txtContrasena;
    private JButton btnLogin, btnRegister;

    public VentanaInicio() {
        setTitle("Sistema Médico - Iniciar Sesión");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);
        setResizable(false);

        initComponents();
        layoutComponents();
        addListeners();
    }

    private void initComponents() {
        txtIdentificacion = new JTextField(20);
        txtContrasena = new JPasswordField(20);
        btnLogin = new JButton("Iniciar Sesión");
        btnRegister = new JButton("Registrarse");
    }

    private void layoutComponents() {
        setLayout(new BorderLayout());

        // Panel principal
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Título
        JLabel lblTitle = new JLabel("Iniciar Sesión");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);

        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        mainPanel.add(lblTitle, gbc);

        // Campos de entrada
        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 1;
        mainPanel.add(new JLabel("Correo / Identificación:"), gbc);

        gbc.gridx = 1; gbc.gridy = 1;
        mainPanel.add(txtIdentificacion, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        mainPanel.add(new JLabel("Contraseña:"), gbc);

        gbc.gridx = 1; gbc.gridy = 2;
        mainPanel.add(txtContrasena, gbc);

        // Botones
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(btnLogin);
        buttonPanel.add(btnRegister);
        mainPanel.add(buttonPanel, gbc);

        add(mainPanel, BorderLayout.CENTER);
    }

    private void addListeners() {
        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                login();
            }
        });

        btnRegister.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openRegisterWindow();
            }
        });
    }

    private void login() {
        String identificacion = txtIdentificacion.getText().trim();
        String contrasena = new String(txtContrasena.getPassword());

        if (identificacion.isEmpty() || contrasena.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor complete todos los campos", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Buscar médico
        for (Medico medico : Medico.obtenerMedicosRegistrados()) {
            if (medico.autenticar(identificacion, contrasena)) {
                openDoctorDashboard(medico);
                return;
            }
        }

        // Buscar paciente
        for (Paciente paciente : Paciente.obtenerPacientesRegistrados()) {
            if (paciente.autenticar(identificacion, contrasena)) {
                JOptionPane.showMessageDialog(this, "Bienvenido paciente: " + paciente.obtenerNombreCompleto());
                return;
            }
        }

        JOptionPane.showMessageDialog(this, "Credenciales incorrectas", "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void openRegisterWindow() {
        VentanaRegistro ventanaRegistro = new VentanaRegistro(this);
        ventanaRegistro.setVisible(true);
        this.setVisible(false);
    }

    private void openDoctorDashboard(Medico medico) {
        PanelMedico dashboard = new PanelMedico(medico, this);
        dashboard.setVisible(true);
        this.setVisible(false);
    }
}