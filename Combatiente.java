public abstract class Combatiente {
    protected String nombre;
    protected int vida;
    protected int ataque;
    protected Habilidad habilidad;

    public Combatiente(String nombre, int vida, int ataque, Habilidad habilidad) {
        this.nombre = nombre;
        this.vida = vida;
        this.ataque = ataque;
        this.habilidad = habilidad;
    }

    public void atacar(Combatiente objetivo) {
        objetivo.recibirDanio(ataque);
    }

    public void usarHabilidad(Combatiente objetivo) {
        habilidad.aplicar(this, objetivo);
    }

    public void recibirDanio(int cantidad) {
        vida -= cantidad;
        if (vida < 0) vida = 0;
    }

    public String getNombre() { return nombre; }
    public int getVida() { return vida; }
}