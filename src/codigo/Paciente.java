package codigo;

import java.util.ArrayList;
import java.util.List;

public class Paciente extends Usuario {
    private static List<Paciente> pacientesRegistrados = new ArrayList<>();

    public Paciente(String identificacion, String nombres, String apellidos,
                    String email, String contrasena, String telefono,
                    String barrio, String fechaNacimiento) {
        super(identificacion, nombres, apellidos, email, contrasena, telefono, barrio, fechaNacimiento);
    }

    public static List<Paciente> obtenerPacientesRegistrados() { return new ArrayList<>(pacientesRegistrados); }
    public static void registrarPaciente(Paciente paciente) {
        if (paciente != null && !pacientesRegistrados.contains(paciente)) {
            pacientesRegistrados.add(paciente);
        }
    }
}