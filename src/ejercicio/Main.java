package ejercicio;

import java.time.LocalDate;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        Futbolista f1 = new Futbolista("1", Puesto.PORTERO, LocalDate.of(2000, 1, 1), "juan");
        Futbolista f2 = new Futbolista("2", Puesto.DEFENSA, LocalDate.of(2001, 1, 1), "juan antonio");
        Futbolista f3 = new Futbolista("3", Puesto.DEFENSA, LocalDate.of(2002, 1, 1), "antonio");
        Futbolista f4 = new Futbolista("4", Puesto.DEFENSA, LocalDate.of(2003, 1, 1), "luis antonio");
        Futbolista f5 = new Futbolista("5", Puesto.DEFENSA, LocalDate.of(2004, 1, 1), "antonio josé");
        Futbolista f6 = new Futbolista("6", Puesto.CENTROCAMPISTA, LocalDate.of(2005, 1, 1), "antonio luis");
        Futbolista f7 = new Futbolista("7", Puesto.CENTROCAMPISTA, LocalDate.of(2006, 1, 1), "antonio emilio");
        Futbolista f8 = new Futbolista("8", Puesto.CENTROCAMPISTA, LocalDate.of(2007, 1, 1), "emilio");
        Futbolista f9 = new Futbolista("9", Puesto.DELANTERO, LocalDate.of(2008, 1, 1), "arturo");
        Futbolista f10 = new Futbolista("10", Puesto.DELANTERO, LocalDate.of(2009, 1, 1), "rafael");
        Futbolista f11 = new Futbolista("11", Puesto.DELANTERO, LocalDate.of(2010, 1, 1), "arturo roberto");
        EquipoFutlbol equipoFutlbol = new EquipoFutlbol("DAM_1");
        equipoFutlbol.addFutbolista(f8); equipoFutlbol.addFutbolista(f9); equipoFutlbol.addFutbolista(f10);
        equipoFutlbol.addFutbolista(f11); equipoFutlbol.addFutbolista(f7); equipoFutlbol.addFutbolista(f6);
        equipoFutlbol.addFutbolista(f3); equipoFutlbol.addFutbolista(f4); equipoFutlbol.addFutbolista(f5);
        equipoFutlbol.addFutbolista(f2); equipoFutlbol.addFutbolista(f1);
        System.out.println("=========Edad media jugadores============");
        System.out.printf("Edad media %.2f%n", equipoFutlbol.obtenerEdadMediaJugadores());
        System.out.println("=======nombre jugadores alfabéticamente=========");
        equipoFutlbol.obtenerListaNombreJugadoresAlfab().forEach(System.out::println);
        System.out.println("=======nombre jugadores alfabéticamente sub 21=========");
        equipoFutlbol.obtenerListaNombreJugadoresSub21Alfab().forEach(System.out::println);
        System.out.println("========defensas==================");
        equipoFutlbol.obtenerListaJugadoresPorPuesto(Puesto.DEFENSA).forEach(System.out::println);
        System.out.println("==============mayor y menor edad==============");
        Optional<Futbolista[]> futbolistas = equipoFutlbol.obtenerJugadoresMenorYMasEdad();
        if (futbolistas.isPresent()) {
            System.out.printf("Menor edad: %s%n", futbolistas.get()[1]);
            System.out.printf("Mayor edad: %s%n", futbolistas.get()[0]);
        } else
            System.out.println("no hay jugadores");
    }
}
