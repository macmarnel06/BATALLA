public abstract class Habilidad {
    public abstract void aplicar(Combatiente usuario, Combatiente objetivo);

    public static class HabilidadDanio extends Habilidad {
        @Override
        public void aplicar(Combatiente usuario, Combatiente objetivo) {
            objetivo.recibirDanio(25);
        }
    }

    public static class HabilidadCuracion extends Habilidad {
        @Override
        public void aplicar(Combatiente usuario, Combatiente objetivo) {
            usuario.vida += 20;
        }
    }

    public static class HabilidadDanioExtra extends Habilidad {
        @Override
        public void aplicar(Combatiente usuario, Combatiente objetivo) {
            objetivo.recibirDanio(40);
        }
    }
}