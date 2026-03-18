package ejercicio;

import java.time.LocalDate;
import java.time.Period;

public class Helper {
    public static int calcularEdadFutbolista(Futbolista futbolista){
        Period period = Period.between(futbolista.getFechaNacimiento(), LocalDate.now());
        return period.getYears();
    }
}
