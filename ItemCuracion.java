public class ItemCuracion extends Item {
    private int valorCuracion;

    public ItemCuracion(String nombre, int cantidad, int valorCuracion) {
        super(nombre, cantidad, "Curacion");
        this.valorCuracion = valorCuracion;
    }

    @Override
    public String usar(Combatiente objetivo) {
        if (!tieneUsos()) return nombre + " no tiene usos.";
        if (!objetivo.estaVivo()) return objetivo.getNombre() + " está muerto.";
        objetivo.puntosVida = Math.min(objetivo.puntosVidaMax, objetivo.puntosVida + valorCuracion);
        return "Se usó " + nombre + " en " + objetivo.getNombre() + " (+ " + valorCuracion + " HP)";
    }
}
