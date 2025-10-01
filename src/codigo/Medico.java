package codigo;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Medico extends Usuario {
    private Especialidad especialidad;
    private boolean estadoActivo;
    private static List<Medico> medicosRegistrados = new ArrayList<>();

    public Medico(String identificacion, String nombres, String apellidos,
                  String email, String contrasena, String telefono,
                  String barrio, String fechaNacimiento, Especialidad especialidad) {
        super(identificacion, nombres, apellidos, email, contrasena, telefono, barrio, fechaNacimiento);
        this.especialidad = especialidad;
        this.estadoActivo = true;
        especialidad.agregarMedico(this);
    }

    public List<Cita> obtenerCitasDelDia(String fecha) {
        return Cita.obtenerTodasLasCitas().stream()
                .filter(cita -> cita.obtenerMedico().equals(this) &&
                        cita.obtenerFecha().equals(fecha) &&
                        cita.obtenerEstado().equals("PENDIENTE"))
                .collect(Collectors.toList());
    }

    public boolean atenderCita(Cita cita, String descripcion, FormulaMedica formula, List<ExamenRecomendado> examenes) {
        if (cita == null || !cita.obtenerMedico().equals(this)) return false;

        cita.modificarDescripcion(descripcion);
        cita.modificarEstado("ATENDIDA");
        cita.modificarPacientePresente(true);

        if (formula != null) {
            formula.enviarAlPaciente();
        }

        if (examenes != null && !examenes.isEmpty()) {
            examenes.forEach(examen -> examen.enviarAlPaciente());
        }

        return true;
    }

    public boolean registrarInasistencia(Cita cita) {
        if (cita == null || !cita.obtenerMedico().equals(this)) return false;

        cita.modificarEstado("INASISTENCIA");
        cita.modificarPacientePresente(false);
        return true;
    }

    public List<Cita> obtenerHistorialAtenciones(String fecha) {
        return Cita.obtenerTodasLasCitas().stream()
                .filter(cita -> cita.obtenerMedico().equals(this) &&
                        cita.obtenerFecha().equals(fecha) &&
                        !cita.obtenerEstado().equals("PENDIENTE"))
                .collect(Collectors.toList());
    }

    public FormulaMedica crearFormulaMedica(String instrucciones, String duracionTratamiento) {
        return new FormulaMedica(instrucciones, duracionTratamiento, this);
    }

    public static List<Medico> obtenerMedicosRegistrados() { return new ArrayList<>(medicosRegistrados); }
    public static void registrarMedico(Medico medico) {
        if (medico != null && !medicosRegistrados.contains(medico)) {
            medicosRegistrados.add(medico);
        }
    }
}