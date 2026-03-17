package teoria.ejemplo2;

import java.util.*;

public class Aula {
    private String nombreAula;
    private final List<Persona> alumnos = new ArrayList<>();

    public Aula(String nombreAula) {
        this.nombreAula = nombreAula;
    }

    public String getNombreAula() {
        return nombreAula;
    }

    //crud
    public List<Persona> getAlumnos() {
        return alumnos;
    }

    //crud
    public void addAlumno(Persona persona) {
        alumnos.add(persona);
    }

    //crud
    public List<Persona> getListaAlumnoOrdenadaAlfebeticamente() {
        return alumnos.stream().
                sorted(Comparator.comparing(Persona::getNombrePersona)).
                toList();
    }

    public Optional<Persona> getAlumnoByDNIOpt(String dni) {

        return alumnos.stream().
                filter(persona -> persona.getDni().equalsIgnoreCase(dni)).
                findFirst();

    }

    public Persona getAlumnoByDNI(String dni) {
        for (Persona persona : alumnos)
            if (persona.getDni().equalsIgnoreCase(dni))
                return persona;

        return null;
    }
    public List<Persona> getAlumnosOrdenadorPorEdad () {
        return alumnos.stream().
                sorted(Comparator.comparing(Persona::getFechaNacimiento)).
                toList();

    }
    public List<Persona> getAlumnosMayorEdad() {
        return alumnos.stream().
            filter(persona -> Helper.calcularEdad(persona) >= 18).
            toList();

    }
    public OptionalInt obtenerEdadMayorAlumno () {
        return alumnos.stream().
                mapToInt(persona -> Helper.calcularEdad(persona)).
                max();
    }

    public int obtenerEdadMayorAlumnoInt () {
        return alumnos.stream().
                mapToInt(persona -> Helper.calcularEdad(persona)).
                max().getAsInt();
    }

}







