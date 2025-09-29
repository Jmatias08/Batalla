public class Explorador extends Jugador {
    public Explorador(String nombre) {
        super(nombre, 90, 15, "Explorador");
    }

    @Override
    protected void inicializarInventario() {
        inventario.add(new ItemCuracion("Poción Mediana", 3, 20));
        inventario.add(new ItemPotenciador("Poción de Precisión", 2, 8, 3));
    }

    @Override
    public String tomarTurno(Batalla batalla) {
        Combatiente enemigo = batalla.obtenerPrimerEnemigoVivo();
        if (enemigo != null) return atacar(enemigo);
        return nombre + " no tiene a quién atacar.";
    }
}
