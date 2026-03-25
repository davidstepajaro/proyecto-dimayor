package vista;

import java.util.Scanner;
import controlador.DimayorController;
import modelo.Equipo;
import modelo.EquipoInternacional;

public class Main {

    // VALIDAR NOMBRE (solo letras y espacios)
    public static String leerNombre(Scanner sc, String mensaje) {
        String texto;

        while (true) {
            System.out.print(mensaje);
            texto = sc.nextLine().trim();

            if (texto.isEmpty()) {
                System.out.println("Error: el nombre no puede estar vacio");
            } 
            else if (!texto.matches("[a-zA-Z ]+")) {
                System.out.println("Error: solo se permiten letras y espacios");
            } 
            else {
                return texto;
            }
        }
    }

    // VALIDAR ENTEROS
    public static int leerEntero(Scanner sc, String mensaje) {
        int valor;

        while (true) {
            System.out.print(mensaje);

            if (sc.hasNextInt()) {
                valor = sc.nextInt();

                if (valor >= 0) {
                    sc.nextLine();
                    return valor;
                } else {
                    System.out.println("Error: no se permiten numeros negativos");
                }
            } else {
                System.out.println("Error: entrada invalida, ingrese un numero");
                sc.next();
            }
        }
    }

    // VALIDAR PARTIDOS (limite razonable)
    public static int leerPartidos(Scanner sc, String mensaje) {
        int valor;

        while (true) {
            valor = leerEntero(sc, mensaje);

            if (valor <= 100) {
                return valor;
            } else {
                System.out.println("Error: numero de partidos no valido (maximo 100)");
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        DimayorController control = new DimayorController();

        int opcion;

        do {
            System.out.println("\n=== DIMAYOR MENU ===");
            System.out.println("1. Registrar equipo");
            System.out.println("2. Listado equipos");
            System.out.println("3. Mostrar mayor puntaje");
            System.out.println("4. Buscar equipo por nombre");
            System.out.println("5. Equipos con mayor puntaje");
            System.out.println("0. Salir");

            opcion = leerEntero(sc, "Opcion: ");

            switch (opcion) {

                case 1:

                    String nombre = leerNombre(sc, "Nombre equipo: ");

                    int pg = leerPartidos(sc, "PG: ");
                    int pe = leerPartidos(sc, "PE: ");
                    int pp = leerPartidos(sc, "PP: ");

                    int pj = pg + pe + pp;
                    System.out.println("PJ: " + pj);

                    int tipo;
                    while (true) {
                        tipo = leerEntero(sc, "Es internacional? (1=SI / 0=NO): ");
                        if (tipo == 0 || tipo == 1) break;
                        System.out.println("Error: solo 1 o 0");
                    }

                    if (tipo == 1) {
                        int bonus = leerPartidos(sc, "Bonus: ");
                        control.registrarEquipo(new EquipoInternacional(nombre, pg, pe, pp, bonus));
                    } else {
                        control.registrarEquipo(new Equipo(nombre, pg, pe, pp));
                    }

                    break;

                case 2:
                    System.out.println("\n=== LISTADO ===");
                    for (Equipo e : control.obtenerLista()) {
                        System.out.println("Nombre: " + e.getNombre());
                        System.out.println("PG: " + e.getPg());
                        System.out.println("PE: " + e.getPe());
                        System.out.println("PP: " + e.getPp());
                        System.out.println("PJ: " + e.getPj());
                        System.out.println("Puntos: " + e.calcularPuntos());
                        System.out.println("----------------------");
                    }
                    break;

                case 3:
                    System.out.println("Mayor puntaje: " + control.mayorPuntaje());
                    break;

                case 4:
                    String buscar = leerNombre(sc, "Nombre a buscar: ");
                    Equipo encontrado = control.buscar(buscar);

                    if (encontrado != null) {
                        System.out.println("\n=== EQUIPO ENCONTRADO ===");
                        System.out.println("Nombre: " + encontrado.getNombre());
                        System.out.println("PG: " + encontrado.getPg());
                        System.out.println("PE: " + encontrado.getPe());
                        System.out.println("PP: " + encontrado.getPp());
                        System.out.println("PJ: " + encontrado.getPj());
                        System.out.println("Puntos: " + encontrado.calcularPuntos());
                    } else {
                        System.out.println("No existe");
                    }
                    break;

                case 5:
                    int max = control.mayorPuntaje();
                    int contador = 0;

                    System.out.println("\n=== MEJORES EQUIPOS ===");

                    for (Equipo e : control.obtenerLista()) {
                        if (e.calcularPuntos() == max) {
                            System.out.println("Nombre: " + e.getNombre());
                            contador++;
                        }
                    }

                    System.out.println("Cantidad: " + contador);
                    break;
            }

        } while (opcion != 0);

        sc.close();
    }
}