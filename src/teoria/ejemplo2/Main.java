package teoria.ejemplo2;

import java.time.LocalDate;
import java.util.Optional;
import java.util.OptionalInt;

public class Main {
    public static void main(String[] args) {
        Aula aula = new Aula("1.7");
        Persona p1 = new Persona(LocalDate.of(2000,1,5), "juan", "1");
        Persona p2 = new Persona(LocalDate.of(2010,1,5), "emilia", "2");
        Persona p3 = new Persona(LocalDate.of(2012,1,5), "esperanza", "3");
        Persona p4 = new Persona(LocalDate.of(2001,1,5), "juani", "4");
        aula.addAlumno(p1);
        aula.addAlumno(p2);
        aula.addAlumno(p3);
        aula.addAlumno(p4);
        System.out.println(aula.getAlumnos());
        aula.getAlumnos().stream().
                          map(Persona::getNombrePersona).
                          forEach(System.out::println);
        System.out.println("==================================");
        aula.getListaAlumnoOrdenadaAlfebeticamente().stream().
                          map(persona -> persona.getNombrePersona()).
                          forEach(persona -> System.out.println(persona));
        System.out.println("===========");
        Persona persona = aula.getAlumnoByDNI("5"); //no existe el dni 5
        if (persona != null)
            System.out.printf("La persona con dni 5 se llama %s%n", persona.getNombrePersona());
        else
            System.out.println("no existe esa persona");
        Optional<Persona> persona1 = aula.getAlumnoByDNIOpt("5");
        if (persona1.isPresent())
            System.out.printf("La persona con dni 5 se llama %s%n", persona1.get().getNombrePersona());
        else
            System.out.println("no existe esa persona");
        Optional<Persona> persona2 = aula.getAlumnoByDNIOpt("1");
        if (persona2.isPresent())
            System.out.printf("La persona con dni 1 se llama %s%n", persona2.get().getNombrePersona());
        else
            System.out.println("no existe esa persona");
        System.out.println("======de mayor a menor=====");
        aula.getAlumnosOrdenadorPorEdad().forEach(person -> System.out.println(person.getNombrePersona()));
        System.out.println("====mayor edad===============");
        OptionalInt oEdadMayor = aula.obtenerEdadMayorAlumno();
        if (oEdadMayor.isPresent())
            System.out.printf("La edad mayor es %d%n", oEdadMayor.getAsInt());
    }
}
