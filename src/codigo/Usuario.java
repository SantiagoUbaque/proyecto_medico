package codigo;

import java.time.LocalDate;
import java.time.Period;

public abstract class Usuario {
    protected String identificacion;
    protected String nombres;
    protected String apellidos;
    protected String email;
    protected String contrasena;
    protected String telefono;
    protected String barrio;
    protected LocalDate fechaNacimiento;

    public Usuario(String identificacion, String nombres, String apellidos, String email, String contrasena,
                   String telefono, String barrio, String fechaNacimiento) {
        this.identificacion = identificacion;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.email = email;
        this.contrasena = contrasena;
        this.telefono = telefono;
        this.barrio = barrio;
        this.fechaNacimiento = LocalDate.parse(fechaNacimiento);
    }

    public boolean autenticar(String identificacion, String contrasena) {
        return this.identificacion.equals(identificacion) && this.contrasena.equals(contrasena);
    }

    public int calcularEdad() {
        return Period.between(fechaNacimiento, LocalDate.now()).getYears();
    }

    public String recibirCorreo(String mensaje) {
        System.out.println("Email enviado a " + email + ": " + mensaje);
        return "Correo recibido exitosamente por " + obtenerNombreCompleto();
    }

    public String obtenerIdentificacion() { return identificacion; }
    public String obtenerApellidos() { return apellidos; }
    public String obtenerNombreCompleto() { return nombres + " " + apellidos; }
}