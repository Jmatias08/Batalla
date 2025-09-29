public abstract class Combatiente {
    protected String nombre;
    protected int puntosVida;
    protected int puntosVidaMax;
    protected int poderAtaque;
    protected boolean estaVivo;

    public Combatiente(String nombre, int hp, int atk) {
        this.nombre = nombre;
        this.puntosVida = hp;
        this.puntosVidaMax = hp;
        this.poderAtaque = atk;
        this.estaVivo = true;
    }

    public String atacar(Combatiente objetivo) {
        if (!estaVivo) return nombre + " no puede atacar.";
        objetivo.recibirDaño(poderAtaque);
        return nombre + " atacó a " + objetivo.getNombre() + " causando " + poderAtaque + " de daño.";
    }

    public void recibirDaño(int daño) {
        puntosVida -= daño;
        if (puntosVida <= 0) {
            puntosVida = 0;
            estaVivo = false;
        }
    }

    public boolean estaVivo() { return estaVivo; }
    public String getNombre() { return nombre; }
    public int getPuntosVida() { return puntosVida; }

    public abstract String tomarTurno(Batalla batalla);

    @Override
    public String toString() {
        return nombre + " [HP: " + puntosVida + "/" + puntosVidaMax + "]";
    }
}
