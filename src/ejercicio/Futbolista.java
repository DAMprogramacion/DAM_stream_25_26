package ejercicio;

import java.time.LocalDate;
import java.util.Objects;

public class Futbolista {
    private String nombreFutbolista;
    private final LocalDate fechaNacimiento;
    private Puesto puesto;
    private final String dni;

    public Futbolista(String dni, Puesto puesto, LocalDate fechaNacimiento, String nombreFutbolista) {
        this.dni = dni;
        this.puesto = puesto;
        this.fechaNacimiento = fechaNacimiento;
        this.nombreFutbolista = nombreFutbolista;
    }

    public String getNombreFutbolista() {
        return nombreFutbolista;
    }

    public void setNombreFutbolista(String nombreFutbolista) {
        this.nombreFutbolista = nombreFutbolista;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public Puesto getPuesto() {
        return puesto;
    }

    public void setPuesto(Puesto puesto) {
        this.puesto = puesto;
    }

    public String getDni() {
        return dni;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Futbolista that = (Futbolista) o;
        return Objects.equals(dni.toLowerCase(), that.dni.toLowerCase());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(dni);
    }

    @Override
    public String toString() {
        //Gabriel Rodrı́guez,21,PORTERO,12345678A
        return String.format("%s,%d,%s,%S",  nombreFutbolista,
                Helper.calcularEdadFutbolista(this), puesto, dni);
    }
}
