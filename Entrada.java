package Command;
import java.util.Scanner;
public class Entrada {
    private Scanner in = new Scanner(System.in);
    public String capturar(String mensaje) {
        System.out.println(mensaje);
        return in.nextLine();
    }
}