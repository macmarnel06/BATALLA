public class VistaBatalla {
    public void mostrarInicio(Jugador jugador, Enemigo enemigo) {
        System.out.println("¡Comienza la batalla!");
        System.out.println("Jugador: " + jugador.getNombre() + " (" + jugador.getTipo() + ")");
        System.out.println("Enemigo: " + enemigo.getNombre() + (enemigo.isJefe() ? " [Jefe]" : ""));
    }

    public void mostrarTurno(Jugador jugador, Enemigo enemigo) {
        System.out.println("Jugador vida: " + jugador.getVida() + " | Enemigo vida: " + enemigo.getVida());
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
}