/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class Equipo {

    protected String nombre;
    protected int pg, pe, pp, pj;

    public Equipo(String nombre, int pg, int pe, int pp) {
        this.nombre = nombre;
        this.pg = pg;
        this.pe = pe;
        this.pp = pp;
        this.pj = pg + pe + pp;
    }

    // POLIMORFISMO
    public int calcularPuntos() {
        return (pg * 3) + pe;
    }

    public String getNombre() { return nombre; }
    public int getPg() { return pg; }
    public int getPe() { return pe; }
    public int getPp() { return pp; }
    public int getPj() { return pj; }
}