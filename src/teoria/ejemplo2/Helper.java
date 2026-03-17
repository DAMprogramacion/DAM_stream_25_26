package teoria.ejemplo2;

import java.time.LocalDate;
import java.time.Period;

public class Helper {
    public static int calcularEdad(Persona persona) {
        Period period = Period.between(persona.getFechaNacimiento(), LocalDate.now());
        return period.getYears();
    }
}
