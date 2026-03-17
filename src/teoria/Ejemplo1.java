package teoria;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Ejemplo1 {
    public static void main(String[] args) {
        List<String> nombres = Arrays.asList("juan", "pedro", "elena", "esperanza", "roy", "josé");
        System.out.println(nombres);
        nombres.forEach(nombre -> System.out.println(nombre)); //mostrar cada elemento en consola en una única línea
        System.out.println("=====================");
        nombres.stream(). ////mostrar cada elemento que empieza por j en consola en una única línea
                    filter(nombre -> nombre.startsWith("j")).
                    forEach(System.out::println);
        System.out.println("=====================");
        nombres.stream(). //mostrar la lista ordenada alfabéticament
                    sorted().
                    forEach(nombre -> System.out.println(nombre));
        System.out.println("=====================");
        nombres.stream(). //mostrar la lista ordenada alfabéticamente en orden inverso
                sorted(Comparator.reverseOrder()).
                forEach(nombre -> System.out.println(nombre));
        System.out.println("=====================");
        long nombre5omas = nombres.stream(). //quiero saber cuantos nombres tienen 5 o más caracteres
                filter(nombre -> nombre.length() >= 5).
                count();
        System.out.printf("Nombres con 5 o más caracteres %d%n", nombre5omas);
        System.out.println("=====================");
        List<String> nombreEmpiezaPorJOAcabanPorA = nombres.stream(). // una lista con nombres que empiecen por j o acaben en a
                filter (nombre -> nombre.startsWith("j") || nombre.endsWith("a")).
                toList();
        nombreEmpiezaPorJOAcabanPorA.forEach(System.out::println);
        System.out.println("=====================");
        List<String> nombreMayusculaOrdenadoNoAlf = nombres.stream(). //lista con los nombre en mayúscula, ordenados alfabéticamente al revéz de Z a A
                                           // map(nombre -> nombre.toUpperCase()).
                                            map(String::toUpperCase).
                                            sorted(Comparator.reverseOrder()).
                                            collect(Collectors.toList());
        System.out.println(nombreMayusculaOrdenadoNoAlf);
        nombreMayusculaOrdenadoNoAlf.forEach(nombre -> System.out.printf("%s ", nombre));
    }

}
