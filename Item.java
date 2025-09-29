public abstract class Item {
    protected String nombre;
    protected int cantidad;
    protected String tipo;

    public Item(String nombre, int cantidad, String tipo) {
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.tipo = tipo;
    }

    public abstract String usar(Combatiente objetivo);

    public void reducirCantidad() { cantidad = Math.max(0, cantidad - 1); }
    public boolean tieneUsos() { return cantidad > 0; }

    @Override
    public String toString() { return nombre + " x" + cantidad; }
}
