package ventana;

import codigo.Medico;
import codigo.Cita;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class PanelMedico extends JFrame {
    private Medico medico;
    private VentanaInicio ventanaInicio;
    private JLabel lblWelcome, lblCitasHoy, lblCitasAtendidas;
    private JButton btnToday, btnHistory, btnLogout;
    private JPanel cardsPanel;
    private CardLayout cardLayout;
    private JList<String> todayAppointmentsList;
    private DefaultListModel<String> todayListModel;
    private JList<String> historyList;
    private DefaultListModel<String> historyListModel;

    public PanelMedico(Medico medico, VentanaInicio ventanaInicio) {
        this.medico = medico;
        this.ventanaInicio = ventanaInicio;

        setTitle("Dashboard Médico");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        initComponents();
        layoutComponents();
        addListeners();
        loadAppointments();
    }

    private void initComponents() {
        lblWelcome = new JLabel("Bienvenido Dr. " + medico.obtenerApellidos());
        lblWelcome.setFont(new Font("Arial", Font.BOLD, 24));

        lblCitasHoy = new JLabel("0");
        lblCitasHoy.setFont(new Font("Arial", Font.BOLD, 36));

        lblCitasAtendidas = new JLabel("0");
        lblCitasAtendidas.setFont(new Font("Arial", Font.BOLD, 36));

        btnToday = new JButton("Citas de Hoy");
        btnHistory = new JButton("Historial");
        btnLogout = new JButton("Cerrar Sesión");

        cardLayout = new CardLayout();
        cardsPanel = new JPanel(cardLayout);

        todayListModel = new DefaultListModel<>();
        todayAppointmentsList = new JList<>(todayListModel);
        todayAppointmentsList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        historyListModel = new DefaultListModel<>();
        historyList = new JList<>(historyListModel);
    }

    private void layoutComponents() {
        setLayout(new BorderLayout());

        // Panel superior
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel welcomePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        welcomePanel.add(lblWelcome);
        topPanel.add(welcomePanel, BorderLayout.WEST);

        JPanel logoutPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        logoutPanel.add(btnLogout);
        topPanel.add(logoutPanel, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);

        // Panel de estadísticas
        JPanel statsPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        statsPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JPanel todayPanel = createStatPanel("Citas Programadas", lblCitasHoy);
        JPanel attendedPanel = createStatPanel("Citas Atendidas", lblCitasAtendidas);

        statsPanel.add(todayPanel);
        statsPanel.add(attendedPanel);

        add(statsPanel, BorderLayout.CENTER);

        // Panel de navegación y contenido
        JPanel contentPanel = new JPanel(new BorderLayout());

        // Botones de navegación
        JPanel navPanel = new JPanel(new FlowLayout());
        navPanel.add(btnToday);
        navPanel.add(btnHistory);

        contentPanel.add(navPanel, BorderLayout.NORTH);

        // Panel de cards
        cardsPanel.add(createTodayPanel(), "TODAY");
        cardsPanel.add(createHistoryPanel(), "HISTORY");
        contentPanel.add(cardsPanel, BorderLayout.CENTER);

        add(contentPanel, BorderLayout.SOUTH);
    }

    private JPanel createStatPanel(String title, JLabel valueLabel) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        panel.setBackground(Color.WHITE);

        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        valueLabel.setHorizontalAlignment(SwingConstants.CENTER);

        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(valueLabel, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createTodayPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel title = new JLabel("Citas para Hoy");
        title.setFont(new Font("Arial", Font.BOLD, 16));

        JScrollPane scrollPane = new JScrollPane(todayAppointmentsList);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton btnAttend = new JButton("Atender");
        JButton btnAbsence = new JButton("Registrar Inasistencia");

        buttonPanel.add(btnAttend);
        buttonPanel.add(btnAbsence);

        panel.add(title, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        // Listeners para botones de citas de hoy
        btnAttend.addActionListener(e -> attendAppointment());
        btnAbsence.addActionListener(e -> registerAbsence());

        return panel;
    }

    private JPanel createHistoryPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel title = new JLabel("Historial de Citas");
        title.setFont(new Font("Arial", Font.BOLD, 16));

        JScrollPane scrollPane = new JScrollPane(historyList);

        panel.add(title, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private void addListeners() {
        btnToday.addActionListener(e -> cardLayout.show(cardsPanel, "TODAY"));
        btnHistory.addActionListener(e -> {
            loadHistory();
            cardLayout.show(cardsPanel, "HISTORY");
        });

        btnLogout.addActionListener(e -> logout());
    }

    private void loadAppointments() {
        String today = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        List<Cita> citasHoy = medico.obtenerCitasDelDia(today);

        lblCitasHoy.setText(String.valueOf(citasHoy.size()));

        // Contar citas atendidas
        long atendidas = Cita.obtenerTodasLasCitas().stream()
                .filter(c -> c.obtenerMedico().equals(medico) &&
                        c.obtenerEstado().equals("ATENDIDA"))
                .count();
        lblCitasAtendidas.setText(String.valueOf(atendidas));

        // Cargar lista de citas de hoy
        todayListModel.clear();
        for (Cita cita : citasHoy) {
            String item = cita.obtenerPaciente().obtenerNombreCompleto() + " - " +
                    cita.obtenerPaciente().obtenerIdentificacion() + " - " +
                    cita.obtenerHora();
            todayListModel.addElement(item);
        }
    }

    private void loadHistory() {
        String today = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        List<Cita> historial = medico.obtenerHistorialAtenciones(today);

        historyListModel.clear();
        for (Cita cita : historial) {
            String item = cita.obtenerPaciente().obtenerNombreCompleto() + " - " +
                    cita.obtenerEstado() + " - " + cita.obtenerHora();
            historyListModel.addElement(item);
        }
    }

    private void attendAppointment() {
        int selectedIndex = todayAppointmentsList.getSelectedIndex();
        if (selectedIndex == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una cita para atender");
            return;
        }

        String today = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        List<Cita> citasHoy = medico.obtenerCitasDelDia(today);

        if (selectedIndex < citasHoy.size()) {
            Cita citaSeleccionada = citasHoy.get(selectedIndex);
            VentanaCita detailWindow = new VentanaCita(this, citaSeleccionada, medico);
            detailWindow.setVisible(true);
        }
    }

    private void registerAbsence() {
        int selectedIndex = todayAppointmentsList.getSelectedIndex();
        if (selectedIndex == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una cita para registrar inasistencia");
            return;
        }

        String today = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        List<Cita> citasHoy = medico.obtenerCitasDelDia(today);

        if (selectedIndex < citasHoy.size()) {
            Cita citaSeleccionada = citasHoy.get(selectedIndex);
            VentanaAusencia ventanaAusencia = new VentanaAusencia(this, citaSeleccionada, medico);
            ventanaAusencia.setVisible(true);
        }
    }

    private void logout() {
        this.dispose();
        ventanaInicio.setVisible(true);
    }

    public void refreshAppointments() {
        loadAppointments();
    }
}