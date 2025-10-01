import ventana.VentanaInicio;
import codigo.Medico;
import codigo.Paciente;
import codigo.Especialidad;
import codigo.Cita;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Datos de prueba
        initializeSampleData();

        // Mostrar ventana de login
        SwingUtilities.invokeLater(() -> {
            VentanaInicio ventanaInicio = new VentanaInicio();
            ventanaInicio.setVisible(true);
        });
    }

    private static void initializeSampleData() {
        // Especialidades
        Especialidad cardiologia = new Especialidad("CAR001", "Cardiología");
        Especialidad pediatria = new Especialidad("PED001", "Pediatría");

        // Médicos de prueba
        Medico medico1 = new Medico("123456", "Santiago", "Ubaque",
                "s.ubaque@hospital.com", "123", "3001234567",
                "Centro", "1980-05-15", cardiologia);
        Medico.registrarMedico(medico1);

        // Pacientes de prueba
        Paciente paciente1 = new Paciente("1023735823", "Samantha Noemi", "Pérez Catelo",
                "samantha@email.com", "123", "3001112233",
                "Norte", "2006-01-20");
        Paciente.registrarPaciente(paciente1);

        Paciente paciente2 = new Paciente("1023755823", "Santiago", "Legarda Varón",
                "santiago@email.com", "123", "3002223344",
                "Sur", "1995-03-10");
        Paciente.registrarPaciente(paciente2);

        Paciente paciente3 = new Paciente("125765422", "Laura Nataly", "Bautista Suarez",
                "laura@email.com", "123", "3003334455",
                "Este", "1990-07-25");
        Paciente.registrarPaciente(paciente3);

        // Citas de prueba para hoy
        Cita cita1 = new Cita(java.time.LocalDate.now().toString(), "09:00", paciente1, medico1);
        Cita cita2 = new Cita(java.time.LocalDate.now().toString(), "10:00", paciente2, medico1);
        Cita cita3 = new Cita(java.time.LocalDate.now().toString(), "11:00", paciente3, medico1);

        Cita.registrarCita(cita1);
        Cita.registrarCita(cita2);
        Cita.registrarCita(cita3);

        // Algunas citas atendidas
        Cita citaAtendida = new Cita("2024-01-15", "14:00", paciente1, medico1);
        citaAtendida.modificarEstado("ATENDIDA");
        citaAtendida.modificarDescripcion("Control rutinario");
        Cita.registrarCita(citaAtendida);
    }
}