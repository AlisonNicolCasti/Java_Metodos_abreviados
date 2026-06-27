package SRC;
import java.util.Map;

public class tema5 {
    public static void main(String[] args) {
        Map<String, Integer> votos = Map.of("Java", 150, "Python", 200);
        int votosCpp = votos.getOrDefault("C++", 0);
        System.out.println("Votos C++: " + votosCpp);
    }
}
