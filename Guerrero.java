public class Guerrero extends Jugador {
    public Guerrero(String nombre) {
        super(nombre, 120, 20, "Guerrero");
    }

    @Override
    protected void inicializarInventario() {
        inventario.add(new ItemCuracion("Poción Pequeña", 2, 25));
        inventario.add(new ItemPotenciador("Brebaje de Furia", 1, 10, 2));
    }

    @Override
    public String tomarTurno(Batalla batalla) {
        Combatiente enemigo = batalla.obtenerPrimerEnemigoVivo();
        if (enemigo != null) return atacar(enemigo);
        return nombre + " no tiene a quién atacar.";
    }
}
