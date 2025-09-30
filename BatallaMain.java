import java.util.Scanner;

public class BatallaMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ControladorBatalla controlador = new ControladorBatalla(scanner);
        controlador.iniciarBatalla();
    }
}