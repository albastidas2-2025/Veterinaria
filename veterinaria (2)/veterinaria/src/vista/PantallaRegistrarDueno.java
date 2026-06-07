package vista;

import logica.VeterinariaServicio;

import java.util.Scanner;

public class PantallaRegistrarDueno {

    public static void mostrar(Scanner sc, VeterinariaServicio servicio) {
        System.out.println("\n|======================================|");
        System.out.println("|         REGISTRAR DUEÑO              |");
        System.out.println("|======================================|");

        // ── Nombre: solo letras y espacios ──────────────────────
        String nombre;
        while (true) {
            System.out.print("  Nombre   : ");
            nombre = sc.nextLine().trim();
            if (nombre.isEmpty()) {
                System.out.println("  El nombre no puede estar vacío. Intente de nuevo.");
            } else if (!nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑüÜ ]+")) {
                System.out.println(" El nombre solo puede contener letras y espacios. Intente de nuevo.");
            } else {
                break;
            }
        }

        //validacion de cedula
        String cedula;
        while (true) {
            System.out.print("  Cédula   : ");
            cedula = sc.nextLine().trim();
            if (!cedula.matches("\\d{10}")) {
                System.out.println("  La cédula debe tener exactamente 10 dígitos numéricos. Intente de nuevo.");
            } else if (servicio.buscarDuenoPorCedula(cedula) != null) {
                System.out.println(" Ya existe un dueño con la cédula " + cedula + ". Intente con otra.");
            } else {
                break;
            }
        }

        //telefono validacion
        String telefono;
        while (true) {
            System.out.print("  Teléfono : ");
            telefono = sc.nextLine().trim();
            if (!telefono.matches("\\d{10}")) {
                System.out.println("  El teléfono debe tener exactamente 10 dígitos. Intente de nuevo.");
            } else if (!telefono.startsWith("09")) {
                System.out.println("  El teléfono debe comenzar con 09. Intente de nuevo.");
            } else {
                break;
            }
        }

        //guardado
        String resultado = servicio.registrarDueno(nombre, cedula, telefono);
        System.out.println("\n   " + resultado.substring(4));
    }
}
