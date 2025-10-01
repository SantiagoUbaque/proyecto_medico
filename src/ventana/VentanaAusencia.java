package ventana;

import codigo.Cita;
import codigo.Medico;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaAusencia extends JFrame {
    private PanelMedico dashboard;
    private Cita cita;
    private Medico medico;
    private JTextArea txtMotivo;
    private JButton btnConfirm, btnClose;

    public VentanaAusencia(PanelMedico dashboard, Cita cita, Medico medico) {
        this.dashboard = dashboard;
        this.cita = cita;
        this.medico = medico;

        setTitle("Registrar Inasistencia");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(dashboard);
        setResizable(false);

        initComponents();
        layoutComponents();
        addListeners();
    }

    private void initComponents() {
        txtMotivo = new JTextArea(5, 30);
        btnConfirm = new JButton("Confirmar Inasistencia");
        btnClose = new JButton("Cerrar");

        txtMotivo.setLineWrap(true);
    }

    private void layoutComponents() {
        setLayout(new BorderLayout());

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        int row = 0;

        // Información del paciente
        String infoPaciente = cita.obtenerPaciente().obtenerNombreCompleto() +
                " | ID: " + cita.obtenerPaciente().obtenerIdentificacion() +
                " | Edad: " + cita.obtenerPaciente().calcularEdad() + " años";
        JLabel lblPaciente = new JLabel(infoPaciente);
        lblPaciente.setFont(new Font("Arial", Font.BOLD, 14));

        gbc.gridx = 0; gbc.gridy = row++; gbc.gridwidth = 2;
        mainPanel.add(lblPaciente, gbc);

        // Motivo de inasistencia
        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = row;
        mainPanel.add(new JLabel("Motivo de la Inasistencia:"), gbc);

        gbc.gridx = 0; gbc.gridy = row++; gbc.gridwidth = 2;
        mainPanel.add(new JScrollPane(txtMotivo), gbc);

        // Botones
        gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(btnConfirm);
        buttonPanel.add(btnClose);
        mainPanel.add(buttonPanel, gbc);

        add(mainPanel, BorderLayout.CENTER);
    }

    private void addListeners() {
        btnConfirm.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                confirmAbsence();
            }
        });

        btnClose.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }

    private void confirmAbsence() {
        String motivo = txtMotivo.getText().trim();
        if (motivo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor ingrese el motivo de la inasistencia");
            return;
        }

        boolean resultado = medico.registrarInasistencia(cita);

        if (resultado) {
            cita.modificarObservaciones(motivo);
            JOptionPane.showMessageDialog(this, "Inasistencia registrada exitosamente");
            dashboard.refreshAppointments();
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Error al registrar inasistencia", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}