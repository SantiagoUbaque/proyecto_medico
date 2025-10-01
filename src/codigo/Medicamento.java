package codigo;

public class Medicamento {
    private String nombre;
    private String dosis;
    private String frecuencia;
    private String viaAdministracion;

    public Medicamento(String nombre, String dosis, String frecuencia, String viaAdministracion) {
        this.nombre = nombre;
        this.dosis = dosis;
        this.frecuencia = frecuencia;
        this.viaAdministracion = viaAdministracion;
    }

    public String obtenerNombre() { return nombre; }
    public String obtenerDosis() { return dosis; }
    public String obtenerFrecuencia() { return frecuencia; }

}