package controlador;

import java.util.ArrayList;
import modelo.Equipo;

public class DimayorController {

    private ArrayList<Equipo> lista = new ArrayList<>();

    // POLIMORFISMO
    public void registrarEquipo(Equipo e) {
        lista.add(e);
    }

    public ArrayList<Equipo> obtenerLista() {
        return lista;
    }

    // MAYOR PUNTAJE
    public int mayorPuntaje() {
        int max = 0;
        for (Equipo e : lista) {
            if (e.calcularPuntos() > max) {
                max = e.calcularPuntos();
            }
        }
        return max;
    }

    // SOBRECARGA
    public Equipo buscar(String nombre) {
        for (Equipo e : lista) {
            if (e.getNombre().equalsIgnoreCase(nombre)) {
                return e;
            }
        }
        return null;
    }

    public Equipo buscar(int index) {
        if (index >= 0 && index < lista.size()) {
            return lista.get(index);
        }
        return null;
    }

    // CONTAR CUÁNTOS TIENEN EL MAYOR
    public int contarMejores() {
        int max = mayorPuntaje();
        int cont = 0;

        for (Equipo e : lista) {
            if (e.calcularPuntos() == max) {
                cont++;
            }
        }
        return cont;
    }
}