package SRC;
public class tema1 {
    sealed interface Forma permits Circulo, Rectangulo {}
    record Circulo(double radio) implements Forma {}
    record Rectangulo(double ancho, double alto) implements Forma {}

    static double area(Forma f) {
        return switch (f) {
            case Circulo c -> Math.PI * c.radio() * c.radio();
            case Rectangulo r -> r.ancho() * r.alto();
        };
    }
    public static void main(String[] args) {
        System.out.println(area(new Circulo(5)));
    }
}
