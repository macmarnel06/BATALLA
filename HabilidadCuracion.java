public class HabilidadCuracion extends Habilidad {
    @Override
    public void aplicar(Combatiente usuario, Combatiente objetivo) {
        usuario.vida += 20;
    }
}