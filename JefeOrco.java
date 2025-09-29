public class JefeOrco extends Orco {
    private int regeneracion;

    public JefeOrco(String nombre) {
        super(nombre);
        this.puntosVidaMax = 140;
        this.puntosVida = puntosVidaMax;
        this.poderAtaque += 8;
        this.regeneracion = 10;
    }

    @Override
    public String tomarTurno(Batalla batalla) {
        this.puntosVida = Math.min(puntosVidaMax, puntosVida + regeneracion);
        return getNombre() + " se regenera " + regeneracion + " HP y " + super.tomarTurno(batalla);
    }
}
