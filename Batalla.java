import java.util.ArrayList;
import java.util.List;

public class Batalla {
    private Jugador jugador;
    private List<Enemigo> enemigos;
    private boolean terminada;

    public Batalla(Jugador jugador, List<Enemigo> enemigos) {
        this.jugador = jugador;
        this.enemigos = new ArrayList<>(enemigos);
        this.terminada = false;
    }

    public Jugador getJugador() { return jugador; }
    public List<Enemigo> getEnemigos() { return enemigos; }
    public boolean isTerminada() { return terminada; }

    public Combatiente obtenerPrimerEnemigoVivo() {
        for (Enemigo e : enemigos) if (e.estaVivo()) return e;
        return null;
    }

    public void addEnemigo(Enemigo e) { enemigos.add(e); }

   public void verificarFin() {
    if (!jugador.estaVivo()) {
        terminada = true;
        return;
    }
    boolean enemigosVivos = false;
    for (Enemigo e : enemigos) {
        if (e.estaVivo()) {
            enemigosVivos = true;
            break;
        }
    }
    if (!enemigosVivos) {
        terminada = true;
    }
}


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Jugador: ").append(jugador).append("\n");
        sb.append("Enemigos:\n");
        for (Enemigo e : enemigos) sb.append(" - ").append(e).append("\n");
        return sb.toString();
    }
}
