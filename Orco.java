public class Orco extends Enemigo {
    public Orco(String nombre) {
        super(nombre, 80, 18, "Orco");
    }

    @Override
    public String tomarTurno(Batalla batalla) {
        return atacar(batalla.getJugador());
    }

    @Override
    public String habilidadEspecial(Combatiente objetivo, Batalla batalla) {
        int daño = (int)(poderAtaque * 1.5);
        objetivo.recibirDaño(daño);
        return nombre + " usó ataque destructivo causando " + daño;
    }
}
