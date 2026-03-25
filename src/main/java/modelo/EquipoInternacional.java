package modelo;

public class EquipoInternacional extends Equipo {

    private int bonus;

    public EquipoInternacional(String nombre, int pg, int pe, int pp, int bonus) {
        super(nombre, pg, pe, pp);
        this.bonus = bonus;
    }

    @Override
    public int calcularPuntos() {
        return super.calcularPuntos() + bonus;
    }
}