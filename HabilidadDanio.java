public class HabilidadDanio extends Habilidad {
    @Override
    public void aplicar(Combatiente usuario, Combatiente objetivo) {
        objetivo.recibirDanio(25);
    }
}