public class ItemPotenciador extends Item {
    private int bonusAtaque;
    private int duracionTurnos;

    public ItemPotenciador(String nombre, int cantidad, int bonusAtaque, int duracionTurnos) {
        super(nombre, cantidad, "Potenciador");
        this.bonusAtaque = bonusAtaque;
        this.duracionTurnos = duracionTurnos;
    }

    @Override
    public String usar(Combatiente objetivo) {
        if (!tieneUsos()) return nombre + " no tiene usos.";
        objetivo.poderAtaque += bonusAtaque; // simple
        return "Se usó " + nombre + " en " + objetivo.getNombre() +
               " (+ " + bonusAtaque + " ATK por " + duracionTurnos + " turnos)";
    }
}
