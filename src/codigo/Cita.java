package codigo;

import java.util.ArrayList;
import java.util.List;

public class Cita {
    private String fecha;
    private String hora;
    private String estado;
    private String descripcion;
    private String observaciones;
    private boolean pacientePresente;
    private Paciente paciente;
    private Medico medico;
    private static List<Cita> todasLasCitas = new ArrayList<>();

    public Cita(String fecha, String hora, Paciente paciente, Medico medico) {
        this.fecha = fecha;
        this.hora = hora;
        this.paciente = paciente;
        this.medico = medico;
        this.estado = "PENDIENTE";
        this.pacientePresente = false;
    }

    public boolean cancelar() {
        if (this.estado.equals("PENDIENTE")) {
            this.estado = "CANCELADA";
            return true;
        }
        return false;
    }

    public String obtenerInformacion() {
        return String.format("Cita - %s %s | Paciente: %s | Médico: Dr. %s | Estado: %s",
                fecha, hora, paciente.obtenerNombreCompleto(),
                medico.obtenerApellidos(), estado);
    }

    // Getters y Setters
    public String obtenerFecha() { return fecha; }
    public String obtenerHora() { return hora; }
    public String obtenerEstado() { return estado; }
    public void modificarEstado(String estado) { this.estado = estado; }

    public String obtenerDescripcion() { return descripcion; }
    public void modificarDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String obtenerObservaciones() { return observaciones; }
    public void modificarObservaciones(String observaciones) { this.observaciones = observaciones; }

    public boolean obtenerPacientePresente() { return pacientePresente; }
    public void modificarPacientePresente(boolean presente) { this.pacientePresente = presente; }

    public Paciente obtenerPaciente() { return paciente; }
    public Medico obtenerMedico() { return medico; }

    // Métodos estáticos
    public static List<Cita> obtenerTodasLasCitas() { return new ArrayList<>(todasLasCitas); }
    public static void registrarCita(Cita cita) {
        if (cita != null) todasLasCitas.add(cita);
    }
}