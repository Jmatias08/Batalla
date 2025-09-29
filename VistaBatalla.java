import java.util.List;
import java.util.Scanner;

public class VistaBatalla {
    private final Scanner sc;

    public VistaBatalla(Scanner sc) { this.sc = sc; }

    public int mostrarMenuJugador() {
        System.out.println("Elige acción:");
        System.out.println("1) Atacar");
        System.out.println("2) Usar item");
        System.out.println("3) Pasar turno");
        return Integer.parseInt(sc.nextLine());
    }

    public Item elegirItem(List<Item> items) {
        if (items.isEmpty()) return null;
        for (int i=0;i<items.size();i++) {
            System.out.println((i+1) + ") " + items.get(i));
        }
        int idx = Integer.parseInt(sc.nextLine()) - 1;
        return (idx>=0 && idx<items.size()) ? items.get(idx) : null;
    }
}
