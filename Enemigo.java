public class Enemigo extends Combatiente {
    private boolean jefe;

    public Enemigo(String nombre, boolean jefe) {
        super(
            nombre,
            jefe ? 200 : 100,
            jefe ? 30 : 15,
            jefe ? new Habilidad.HabilidadDanioExtra() : new Habilidad.HabilidadDanio()
        );
        this.jefe = jefe;
    }

    public boolean isJefe() { return jefe; }
}