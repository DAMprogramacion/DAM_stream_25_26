package teoria.ejemplo2;

import java.time.LocalDate;
import java.util.Objects;

public class Persona {
    private final String dni;
    private String nombrePersona;
    private final LocalDate fechaNacimiento;

    public Persona(LocalDate fechaNacimiento, String nombrePersona, String dni) {
        this.fechaNacimiento = fechaNacimiento;
        this.nombrePersona = nombrePersona;
        this.dni = dni;
    }

    public String getDni() {
        return dni;
    }

    public String getNombrePersona() {
        return nombrePersona;
    }

    public void setNombrePersona(String nombrePersona) {
        this.nombrePersona = nombrePersona;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    @Override
    public String toString() {
        return "Persona{" +
                "dni='" + dni + '\'' +
                ", nombrePersona='" + nombrePersona + '\'' +
                ", fechaNacimiento=" + fechaNacimiento +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Persona persona = (Persona) o;
        return Objects.equals(dni.toLowerCase(), persona.dni.toLowerCase());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(dni);
    }
}
