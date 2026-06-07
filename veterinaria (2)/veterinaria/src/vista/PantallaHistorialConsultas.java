package vista;

import logica.VeterinariaServicio;

import java.util.Scanner;

public class PantallaHistorialConsultas {

    public static void mostrar(Scanner sc, VeterinariaServicio servicio) {
        System.out.println("\n|======================================|");
        System.out.println("|       HISTORIAL DE CONSULTAS         |");
        System.out.println("|======================================|");

        String nombre;
        while (true) {
            System.out.print("  Nombre de la mascota : ");
            nombre = sc.nextLine().trim();
            if (nombre.isEmpty()) {
                System.out.println("Debe ingresar un nombre. Intente de nuevo.");
            } else if (!nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑüÜ ]+")) {
                System.out.println("El nombre solo puede contener letras y espacios. Intente de nuevo.");
            } else if (servicio.buscarMascotaPorNombre(nombre) == null) {
                System.out.println("No existe ninguna mascota llamada '" + nombre + "'. Intente de nuevo.");
            } else {
                break;
            }
        }

        System.out.println();
        System.out.println(servicio.historialConsultas(nombre));
    }
}
