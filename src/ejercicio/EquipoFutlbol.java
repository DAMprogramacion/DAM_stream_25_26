package ejercicio;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class EquipoFutlbol {
    private String nombreEquipo;
    private final List<Futbolista> futbolistas = new ArrayList<>();

    public EquipoFutlbol(String nombreEquipo) {
        this.nombreEquipo = nombreEquipo;
    }

    public String getNombreEquipo() {
        return nombreEquipo;
    }

    public void setNombreEquipo(String nombreEquipo) {
        this.nombreEquipo = nombreEquipo;
    }

    public List<Futbolista> getFutbolistas() {
        return futbolistas;
    }
    //CRUD
    public void addFutbolista(Futbolista futbolista) {
        futbolistas.add(futbolista);
    }
    public boolean eliminarFutbolista(Futbolista futbolista) {
        return  futbolistas.remove(futbolista);
    }
    public void actualizarPuesto (Futbolista futbolistaNuevoPuesto) {
        for (Futbolista futbolista : futbolistas)
            if (futbolista.equals(futbolistaNuevoPuesto)) {
                futbolista.setPuesto(futbolistaNuevoPuesto.getPuesto());
                return;
            }
    }
    //Método que devuelva la edad media de los jugadores.
    public double obtenerEdadMediaJugadores() {

        return futbolistas.stream().
                mapToInt(jugador -> Helper.calcularEdadFutbolista(jugador)).
                average().orElse(-1);
    }
    //Método que devuelva una lista de todos los nombres de los jugadores
    //ordenada alfabéticamente.
    public List<String> obtenerListaNombreJugadoresAlfab() {
        return  futbolistas.stream().
                map(Futbolista::getNombreFutbolista).
                sorted().
                toList();
    }
    //Método que devuelva una lista de los nombres de los jugadores sub
    //21, ordenada alfabéticamente.
    public List<String> obtenerListaNombreJugadoresSub21Alfab() {
        return  futbolistas.stream().
                filter(jugador -> Helper.calcularEdadFutbolista(jugador) <= 21).
                map(Futbolista::getNombreFutbolista).
                sorted().
                toList();
    }
    //Método que devuelva una lista de jugadores que jueguen en un puesto dado.
    public List<Futbolista> obtenerListaJugadoresPorPuesto(Puesto puesto) {
        return futbolistas.stream().
                filter(jugador -> jugador.getPuesto() == puesto).
                toList();
    }
    //Método que devuelva el jugador de mayor edad y otro método que nos devuelva
    // el juagdor de menor edad.
    public Optional<Futbolista[]> obtenerJugadoresMenorYMasEdad() {
        Futbolista[] jugadores = new Futbolista[2];

        List<Futbolista> futbolistasOrdenadosPorEdad = futbolistas.stream().
                sorted(Comparator.comparing(Futbolista::getFechaNacimiento)).
                toList();
                if (futbolistas.isEmpty())
                    return Optional.empty();
                jugadores[1] = futbolistasOrdenadosPorEdad.getLast();
                jugadores[0] = futbolistasOrdenadosPorEdad.getFirst();
        return Optional.of(jugadores);
    }



}




