package ejercicio;

import java.util.ArrayList;
import java.util.List;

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



}
