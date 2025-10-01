package ventana;

import codigo.Cita;
import codigo.Medico;
import codigo.FormulaMedica;
import codigo.ExamenRecomendado;
import codigo.Medicamento;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class VentanaCita extends JFrame {
    private PanelMedico dashboard;
    private Cita cita;
    private Medico medico;
    private JTextArea txtDescripcion, txtFormula, txtExamenes;
    private JButton btnSendClose, btnClose;

    public VentanaCita(PanelMedico dashboard, Cita cita, Medico medico) {
        this.dashboard = dashboard;
        this.cita = cita;
        this.medico = medico;

        setTitle("Atender Cita - " + cita.obtenerPaciente().obtenerNombreCompleto());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(500, 600);
        setLocationRelativeTo(dashboard);
        setResizable(false);

        initComponents();
        layoutComponents();
        addListeners();
    }

    private void initComponents() {
        txtDescripcion = new JTextArea(5, 30);
        txtFormula = new JTextArea(3, 30);
        txtExamenes = new JTextArea(3, 30);

        btnSendClose = new JButton("Enviar y Cerrar Cita");
        btnClose = new JButton("Cerrar");

        // Configurar áreas de texto
        txtDescripcion.setLineWrap(true);
        txtFormula.setLineWrap(true);
        txtExamenes.setLineWrap(true);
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

        // Descripción de la cita
        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = row;
        mainPanel.add(new JLabel("Descripción de la Cita:"), gbc);

        gbc.gridx = 0; gbc.gridy = row++; gbc.gridwidth = 2;
        mainPanel.add(new JScrollPane(txtDescripcion), gbc);

        // Fórmula médica
        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = row;
        mainPanel.add(new JLabel("Fórmula médica:"), gbc);

        gbc.gridx = 0; gbc.gridy = row++; gbc.gridwidth = 2;
        mainPanel.add(new JScrollPane(txtFormula), gbc);

        // Exámenes recomendados
        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = row;
        mainPanel.add(new JLabel("Exámenes Recomendados:"), gbc);

        gbc.gridx = 0; gbc.gridy = row++; gbc.gridwidth = 2;
        mainPanel.add(new JScrollPane(txtExamenes), gbc);

        // Botones
        gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(btnSendClose);
        buttonPanel.add(btnClose);
        mainPanel.add(buttonPanel, gbc);

        add(mainPanel, BorderLayout.CENTER);
    }

    private void addListeners() {
        btnSendClose.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                processAppointment();
            }
        });

        btnClose.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }

    private void processAppointment() {
        String descripcion = txtDescripcion.getText().trim();
        if (descripcion.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor ingrese una descripción de la cita");
            return;
        }

        // Crear fórmula médica si se especificó
        FormulaMedica formula = null;
        String textoFormula = txtFormula.getText().trim();
        if (!textoFormula.isEmpty()) {
            formula = medico.crearFormulaMedica(textoFormula, "7 días");
            formula.asignarPaciente(cita.obtenerPaciente());

            // Agregar medicamento de ejemplo
            Medicamento medicamento = new Medicamento("Paracetamol", "500mg", "Cada 8 horas", "Oral");
            formula.agregarMedicamento(medicamento);
        }

        // Crear exámenes recomendados si se especificaron
        List<ExamenRecomendado> examenes = new ArrayList<>();
        String textoExamenes = txtExamenes.getText().trim();
        if (!textoExamenes.isEmpty()) {
            ExamenRecomendado examen = new ExamenRecomendado("Hemograma", textoExamenes,
                    "Ayuno de 8 horas", "Rutina", cita.obtenerPaciente());
            examenes.add(examen);
        }

        // Atender la cita
        boolean resultado = medico.atenderCita(cita, descripcion, formula, examenes);

        if (resultado) {
            JOptionPane.showMessageDialog(this, "Cita atendida exitosamente");
            dashboard.refreshAppointments();
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Error al atender la cita", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}