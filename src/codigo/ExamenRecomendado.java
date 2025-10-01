package codigo;

public class ExamenRecomendado {
    private String tipoExamen;
    private String descripcion;
    private String instrucciones;
    private String urgencia;
    private Paciente paciente;

    public ExamenRecomendado(String tipoExamen, String descripcion, String instrucciones, String urgencia, Paciente paciente) {
        this.tipoExamen = tipoExamen;
        this.descripcion = descripcion;
        this.instrucciones = instrucciones;
        this.urgencia = urgencia;
        this.paciente = paciente;
    }

    public String enviarAlPaciente() {
        String mensaje = "Examen recomendado: " + tipoExamen +
                "\nDescripción: " + descripcion +
                "\nInstrucciones: " + instrucciones +
                "\nUrgencia: " + urgencia;

        if (paciente != null) {
            return paciente.recibirCorreo(mensaje);
        }
        return "Error: No se pudo enviar el examen recomendado";
    }
}