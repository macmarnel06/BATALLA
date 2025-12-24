import java.util.Scanner;

public class ControladorBatalla {
    private VistaBatalla vista;
    private Scanner scanner;
    private Jugador jugador;
    private Enemigo enemigo;

    public ControladorBatalla(Scanner scanner) {
        this.scanner = scanner;
        this.vista = new VistaBatalla();
    }

    public void iniciarBatalla() {
        jugador = crearJugador();
        enemigo = crearEnemigo();
        vista.mostrarInicio(jugador, enemigo);

        while (jugador.getVida() > 0 && enemigo.getVida() > 0) {
            vista.mostrarTurno(jugador, enemigo);
            jugador.atacar(enemigo);
            if (enemigo.getVida() > 0) {
                enemigo.atacar(jugador);
            }
        }
        determinarVictoria();
        terminarPartida();
    }

    private Jugador crearJugador() {
        vista.mostrarMensaje("Ingrese nombre del jugador:");
        String nombre = scanner.nextLine();
        vista.mostrarMensaje("Tipo de jugador (1: Guerrero, 2: Explorador):");
        int tipo = Integer.parseInt(scanner.nextLine());
        return new Jugador(nombre, tipo == 1 ? "Guerrero" : "Explorador");
    }

    private Enemigo crearEnemigo() {
        vista.mostrarMensaje("¿El enemigo es jefe? (s/n):");
        boolean esJefe = scanner.nextLine().equalsIgnoreCase("s");
        return new Enemigo("Enemigo", esJefe);
    }

    private void determinarVictoria() {
        if (jugador.getVida() > 0) {
            vista.mostrarMensaje("¡Has ganado la batalla!");
        } else {
            vista.mostrarMensaje("Has sido derrotado.");
        }
    }

    private void terminarPartida() {
        vista.mostrarMensaje("Fin de la partida.");
    }
}
