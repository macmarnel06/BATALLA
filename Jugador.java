public class Jugador extends Combatiente {
    private String tipo;
    private int inventario;

    public Jugador(String nombre, String tipo) {
        super(nombre, tipo.equals("Guerrero") ? 150 : 100, 20, new HabilidadDanio());
        this.tipo = tipo;
        this.inventario = tipo.equals("Explorador") ? 5 : 2;
        if (tipo.equals("Guerrero")) this.vida += 50;
    }

    public String getTipo() { return tipo; }
    public int getInventario() { return inventario; }
}