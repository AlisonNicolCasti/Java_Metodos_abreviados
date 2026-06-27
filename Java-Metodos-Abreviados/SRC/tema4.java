package SRC;
import java.util.function.*;

public class tema4 {
    public static void main(String[] args) {
        Function<String, Integer> longitud = String::length;
        Predicate<Integer> mayor5 = n -> n > 5;
        Consumer<String> imprimir = System.out::println;
        Supplier<String> saludo = () -> "Hola, mundo";

        String palabra = "Programacion";
        int len = longitud.apply(palabra);
        if (mayor5.test(len)) imprimir.accept(saludo.get());
    }
}
