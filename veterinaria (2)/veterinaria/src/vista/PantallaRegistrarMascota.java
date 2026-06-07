package vista;

import logica.VeterinariaServicio;

import java.util.Scanner;

public class PantallaRegistrarMascota {

    public static void mostrar(Scanner sc, VeterinariaServicio servicio) {
        System.out.println("\n|======================================|");
        System.out.println("|         REGISTRAR MASCOTA            |");
        System.out.println("|======================================|");

        // ── Nombre ───────────────────────────────────────────────
        String nombre;
        while (true) {
            System.out.print("  Nombre       : ");
            nombre = sc.nextLine().trim();
            if (nombre.isEmpty()) {
                System.out.println("  El nombre no puede estar vacío. Intente de nuevo.");
            } else if (!nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑüÜ ]+")) {
                System.out.println("  El nombre solo puede contener letras y espacios. Intente de nuevo.");
            } else {
                break;
            }
        }

        //especie
        String especie;
        while (true) {
            System.out.print("  Especie      : ");
            especie = sc.nextLine().trim();
            if (especie.isEmpty()) {
                System.out.println("  La especie no puede estar vacia. Intente de nuevo.");
            } else if (!especie.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑüÜ ]+")) {
                System.out.println("  La especie solo puede contener letras y espacios. Intente de nuevo.");
            } else {
                break;
            }
        }
        //raza
        String raza;
        while (true) {
            System.out.print("  Raza         : ");
            raza = sc.nextLine().trim();
            if (raza.isEmpty()) {
                System.out.println("  La raza no puede estar vacia. Intente de nuevo.");
            } else if (!raza.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑüÜ ]+")) {
                System.out.println("  La raza solo puede contener letras y espacios. Intente de nuevo.");
            } else {
                break;
            }
        }

        //edad
        String edadStr;
        while (true) {
            System.out.print("  Edad (años)  : ");
            edadStr = sc.nextLine().trim();
            if (!edadStr.matches("\\d+")) {
                System.out.println("  La edad debe ser un número entero. Intente de nuevo.");
            } else {
                int edad = Integer.parseInt(edadStr);
                if (edad < 0 || edad > 50) {
                    System.out.println(" La edad debe estar entre 0 y 50. Intente de nuevo.");
                } else {
                    break;
                }
            }
        }
        //cedula de dueño guardado
        String cedulaDueno;
        while (true) {
            System.out.print("  Cédula dueño : ");
            cedulaDueno = sc.nextLine().trim();
            if (!cedulaDueno.matches("\\d{10}")) {
                System.out.println("  La cédula debe tener 10 dígitos numéricos. Intente de nuevo.");
            } else if (servicio.buscarDuenoPorCedula(cedulaDueno) == null) {
                System.out.println("  No existe ningun dueño con la cedula " + cedulaDueno + ". Intente de nuevo.");
            } else {
                break;
            }
        }
        //guardado
        String resultado = servicio.registrarMascota(nombre, especie, raza, edadStr, cedulaDueno);
        System.out.println("\n   " + resultado.substring(4));
    }
}
