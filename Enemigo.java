public abstract class Enemigo extends Combatiente {
    protected String tipo;

    public Enemigo(String nombre, int hp, int atk, String tipo) {
        super(nombre, hp, atk);
        this.tipo = tipo;
    }

    public abstract String habilidadEspecial(Combatiente objetivo, Batalla batalla);
}
