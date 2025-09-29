import java.util.ArrayList;
import java.util.List;

public abstract class Jugador extends Combatiente {
    protected List<Item> inventario;
    protected String rol;

    public Jugador(String nombre, int hp, int atk, String rol) {
        super(nombre, hp, atk);
        this.rol = rol;
        this.inventario = new ArrayList<>();
        inicializarInventario();
    }

    public boolean agregarItem(Item item) {
        if (inventario.size() < 5) {
            inventario.add(item);
            return true;
        }
        return false;
    }

    public boolean tieneItems() { return !inventario.isEmpty(); }
    public List<Item> getInventario() { return inventario; }

    public String usarItem(Item item, Combatiente objetivo) {
        if (!inventario.contains(item)) return nombre + " no tiene ese item.";
        String msg = item.usar(objetivo);
        item.reducirCantidad();
        if (!item.tieneUsos()) inventario.remove(item);
        return msg;
    }

    protected abstract void inicializarInventario();
}
