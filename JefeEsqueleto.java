public class JefeEsqueleto extends Esqueleto {
    private int invocaciones = 0;

    public JefeEsqueleto(String nombre) {
        super(nombre);
        this.puntosVidaMax = 100;
        this.puntosVida = puntosVidaMax;
        this.poderAtaque += 5;
    }

    @Override
    public String tomarTurno(Batalla batalla) {
        if (invocaciones < 2) {
            Esqueleto nuevo = new Esqueleto(getNombre() + "-Minion" + (invocaciones + 1));
            batalla.addEnemigo(nuevo);
            invocaciones++;
            return getNombre() + " invocó un esqueleto aliado.";
        }
        return super.tomarTurno(batalla);
    }
}
