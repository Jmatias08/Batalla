import java.util.*;

public class ControladorBatalla {
    private Batalla batalla;
    private VistaBatalla vista;

    public ControladorBatalla(Jugador jugador, List<Enemigo> enemigos, Scanner sc) {
        this.batalla = new Batalla(jugador, enemigos);
        this.vista = new VistaBatalla(sc);
    }

    public Batalla getBatalla() {
        return batalla;
    }

    public List<String> ejecutarTurnoJugador(Jugador jugador) {
        List<String> acciones = new ArrayList<>();
        int opcion = vista.mostrarMenuJugador();

        switch (opcion) {
            case 1: {
                Combatiente objetivo = batalla.obtenerPrimerEnemigoVivo();
                if (objetivo != null) {
                    acciones.add(jugador.atacar(objetivo));
                }
                break;
            }
            case 2: {
                Item item = vista.elegirItem(jugador.getInventario());
                if (item != null) {
                    acciones.add(jugador.usarItem(item, jugador));
                } else {
                    acciones.add("No se seleccionó un item. Se pierde el turno.");
                }
                break;
            }
            case 3: {
                acciones.add(jugador.getNombre() + " pasó el turno.");
                break;
            }
            default: {
                acciones.add("Opción inválida. " + jugador.getNombre() + " pierde el turno.");
                break;
            }
        }
        return acciones;
    }

    public List<String> ejecutarTurnosEnemigos() {
    List<String> acciones = new ArrayList<>();
    List<Enemigo> copia = new ArrayList<>(batalla.getEnemigos());
    
    for (Enemigo e : copia) {
        if (e.estaVivo()) {
            acciones.add(e.tomarTurno(batalla));
        }
    }
    return acciones;
    }
}
