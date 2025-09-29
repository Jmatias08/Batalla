public class Esqueleto extends Enemigo {
    public Esqueleto(String nombre) {
        super(nombre, 60, 12, "Esqueleto");
    }

    @Override
    public String tomarTurno(Batalla batalla) {
        return atacar(batalla.getJugador());
    }

    @Override
    public String habilidadEspecial(Combatiente objetivo, Batalla batalla) {
        return nombre + " intentó esquivar.";
    }
}
