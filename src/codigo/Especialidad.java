package codigo;

import java.util.ArrayList;
import java.util.List;

public class Especialidad {
    private String codigo;
    private String nombre;
    private String descripcion;
    private List<Medico> medicos;

    public Especialidad(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.medicos = new ArrayList<>();
    }

    public void agregarMedico(Medico medico) {
        if (medico != null && !medicos.contains(medico)) {
            medicos.add(medico);
        }
    }
}