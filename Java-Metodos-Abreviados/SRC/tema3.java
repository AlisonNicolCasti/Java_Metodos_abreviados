package SRC;
public class tema3 {
    public static void main(String[] args) {
        String unido = String.join(", ", "Java", "Python", "Go");
        System.out.println(unido);

        String msg = String.format("Hola, %s. Tienes %d mensajes.", "Ana", 5);
        System.out.println(msg);
    }
}
