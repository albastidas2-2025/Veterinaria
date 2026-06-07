package vista;

import logica.VeterinariaServicio;

import java.util.Scanner;

public class Menu {

    private final VeterinariaServicio servicio = new VeterinariaServicio();
    private final Scanner sc= new Scanner(System.in);

    public void iniciar() {
        int opcion;
        do {
            mostrarMenuPrincipal();
            opcion = leerEntero("Seleccione una opción: ");
            switch (opcion) {
                case 1 -> PantallaRegistrarDueno.mostrar(sc, servicio);
                case 2 -> PantallaRegistrarMascota.mostrar(sc, servicio);
                case 3 -> PantallaRegistrarConsulta.mostrar(sc, servicio);
                case 4 -> PantallaListarMascotas.mostrar(servicio);
                case 5 -> PantallaHistorialConsultas.mostrar(sc, servicio);
                case 6 -> PantallaCostoTotal.mostrar(sc, servicio);
                case 0 -> System.out.println("\nHasta pronto. ¡Que tengan un excelente día!\n");
                default -> System.out.println("  Opción inválida. Intente de nuevo.\n");
            }
        } while (opcion != 0);
        sc.close();
    }

    private void mostrarMenuPrincipal() {
        System.out.println("\n|======================================|");
        System.out.println("|   SISTEMA DE GESTIÓN VETERINARIA     |");
        System.out.println("|======================================|");
        System.out.println("|  1. Registrar dueño                  |");
        System.out.println("|  2. Registrar mascota                |");
        System.out.println("|  3. Registrar consulta               |");
        System.out.println("|  4. Listar todas las mascotas        |");
        System.out.println("|  5. Historial de consultas           |");
        System.out.println("|  6. Costo total por mascota          |");
        System.out.println("|  0. Salir                            |");
        System.out.println("|======================================|");
    }
    //validar entero
    public static int leerEntero(String mensaje) {
        Scanner sc2 = new Scanner(System.in);
        while (true) {
            System.out.print(mensaje);
            String entrada = sc2.nextLine().trim();
            if (entrada.matches("-?\\d+")) {
                return Integer.parseInt(entrada);
            }
            System.out.println(" Entrada invalida. Debe ingresar un numero entero.");
        }
    }
}
