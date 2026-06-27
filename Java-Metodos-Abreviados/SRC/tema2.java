package SRC;
import java.util.*;
import java.util.stream.*;

public class tema2 {
    record Empleado(String nombre, String depto) {}

    public static void main(String[] args) {
        List<Empleado> empleados = List.of(
            new Empleado("Ana", "TI"),
            new Empleado("Luis", "RRHH"),
            new Empleado("Pedro", "TI")
        );
        Map<String, List<Empleado>> porDepto =
            empleados.stream()
                .collect(Collectors.groupingBy(Empleado::depto));
        porDepto.forEach((d, lista) ->
            System.out.println(d + ": " + lista.size()));
    }
}

