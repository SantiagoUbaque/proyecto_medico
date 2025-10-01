package codigo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FormulaMedica {
    private LocalDate fechaEmision;
    private String instrucciones;
    private String duracionTratamiento;
    private Medico medico;
    private Paciente paciente;
    private List<Medicamento> medicamentos;

    public FormulaMedica(String instrucciones, String duracionTratamiento, Medico medico) {
        this.fechaEmision = LocalDate.now();
        this.instrucciones = instrucciones;
        this.duracionTratamiento = duracionTratamiento;
        this.medico = medico;
        this.medicamentos = new ArrayList<>();
    }

    public void asignarPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public List<Medicamento> obtenerMedicamentos() {
        return new ArrayList<>(medicamentos);
    }

    public void agregarMedicamento(Medicamento medicamento) {
        if (medicamento != null) medicamentos.add(medicamento);
    }

    public String enviarAlPaciente() {
        if (paciente == null) return "Error: No hay paciente asignado";

        StringBuilder mensaje = new StringBuilder();
        mensaje.append("Fórmula médica emitida por Dr. ").append(medico.obtenerApellidos())
                .append("\nFecha: ").append(fechaEmision)
                .append("\nInstrucciones: ").append(instrucciones)
                .append("\nDuración del tratamiento: ").append(duracionTratamiento);

        if (!medicamentos.isEmpty()) {
            mensaje.append("\n\nMedicamentos recetados:");
            for (Medicamento med : medicamentos) {
                mensaje.append("\n- ").append(med.obtenerNombre())
                        .append(" | Dosis: ").append(med.obtenerDosis())
                        .append(" | Frecuencia: ").append(med.obtenerFrecuencia());
            }
        }

        return paciente.recibirCorreo(mensaje.toString());
    }
}