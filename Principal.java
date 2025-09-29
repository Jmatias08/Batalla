import java.util.*;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Elige tu clase:");
        System.out.println("1) Guerrero");
        System.out.println("2) Explorador");
        int opcion = sc.nextInt();
        sc.nextLine();

        Jugador jugador = (opcion == 1) ? new Guerrero("Conan") : new Explorador("Lara");

        List<Enemigo> enemigos = new ArrayList<>();
        enemigos.add(new Orco("Gorok"));
        enemigos.add(new Esqueleto("Huesitos"));
        enemigos.add(new JefeOrco("Grum"));
        enemigos.add(new JefeEsqueleto("Nekros"));

        ControladorBatalla ctrl = new ControladorBatalla(jugador, enemigos, sc);

        while (!ctrl.getBatalla().isTerminada()) {
            System.out.println("\n--- Estado ---");
            System.out.println(ctrl.getBatalla());

            // turno jugador
            List<String> accionesJ = ctrl.ejecutarTurnoJugador(jugador);
            accionesJ.forEach(System.out::println);

            // turnos enemigos
            List<String> accionesE = ctrl.ejecutarTurnosEnemigos();
            accionesE.forEach(System.out::println);

            ctrl.getBatalla().verificarFin();
        }

        System.out.println("\nLa batalla ha terminado.");
        sc.close();
    }
}
