package vista;

import logica.VeterinariaServicio;

import java.util.Scanner;

public class PantallaRegistrarConsulta {

    public static void mostrar(Scanner sc, VeterinariaServicio servicio) {
        System.out.println("\n|======================================|");
        System.out.println("|         REGISTRAR CONSULTA             |");
        System.out.println("|========================================|");

        //Verificar si hay mascota o no
        String nombreMascota;
        while (true) {
            System.out.print("  Nombre mascota     : ");
            nombreMascota = sc.nextLine().trim();
            if (nombreMascota.isEmpty()) {
                System.out.println("El nombre no puede estar vacio. Intente de nuevo.");
            } else if (!nombreMascota.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑüÜ ]+")) {
                System.out.println("El nombre solo puede contener letras y espacios. Intente de nuevo.");
            } else if (servicio.buscarMascotaPorNombre(nombreMascota) == null) {
                System.out.println("No existe ninguna mascota llamada '" + nombreMascota + "'. Intente de nuevo.");
            } else {
                break;
            }
        }

        //formato de fechas
        String fecha;
        while (true) {
            System.out.print("  Fecha (YYYY-MM-DD)  : ");
            fecha = sc.nextLine().trim();
            String error = validarFecha(fecha);
            if (error != null) {
                System.out.println("" + error + " Intente de nuevo.");
            } else {
                break;
            }
        }
        //motivo
        String motivo;
        while (true) {
            System.out.print("  Motivo              : ");
            motivo = sc.nextLine().trim();
            if (motivo.isEmpty()) {
                System.out.println("El motivo no puede estar vacio. Intente de nuevo.");
            } else if (!motivo.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑüÜ ]+")) {
                System.out.println("El motivo solo puede contener letras y espacios. Intente de nuevo.");
            } else {
                break;
            }
        }

        //diagnostico
        String diagnostico;
        while (true) {
            System.out.print("  Diagnóstico         : ");
            diagnostico = sc.nextLine().trim();
            if (diagnostico.isEmpty()) {
                System.out.println("El diagnóstico no puede estar vacío. Intente de nuevo.");
            } else if (!diagnostico.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑüÜ ]+")) {
                System.out.println("El diagnóstico solo puede contener letras y espacios. Intente de nuevo.");
            } else {
                break;
            }
        }

        //costo
        String costoStr;
        while (true) {
            System.out.print(" Costo ($)           : ");
            costoStr = sc.nextLine().trim();
            if (!costoStr.matches("\\d+(\\.\\d+)?")) {
                System.out.println(" El costo debe ser un numero decimal positivo (ej: 25.50). Intente de nuevo.");
            } else if (Double.parseDouble(costoStr) <= 0) {
                System.out.println(" El costo debe ser mayor que $0.00. Intente de nuevo.");
            } else {
                break;
            }
        }
        //guardado
        String resultado = servicio.registrarConsulta(nombreMascota, fecha, motivo, diagnostico, costoStr);
        System.out.println("\n   " + resultado.substring(4));
    }
    //validacion completa de la fecha
    private static String validarFecha(String fecha) {
        if (fecha == null || !fecha.matches("\\d{4}-\\d{2}-\\d{2}"))
            return "La fecha debe tener el formato YYYY-MM-DD (ej: 2024-03-15).";
        String[] partes = fecha.split("-");
        int anio = Integer.parseInt(partes[0]);
        int mes  = Integer.parseInt(partes[1]);
        int dia  = Integer.parseInt(partes[2]);
        if (anio < 1900 || anio > 2026)
            return "El año debe estar entre 1900 y 2026.";
        if (mes < 1 || mes > 12)
            return "El mes debe estar entre 01 y 12.";
        int maxDia = diasDelMes(mes, anio);
        if (dia < 1 || dia > maxDia)
            return "El mes " + mes + "/" + anio + " solo tiene " + maxDia + " dias.";
        return null;
    }
    private static int diasDelMes(int mes, int anio) {
        return switch (mes) {
            case 1, 3, 5, 7, 8, 10, 12 -> 31;
            case 4, 6, 9, 11            -> 30;
            case 2 -> (anio % 4 == 0 && (anio % 100 != 0 || anio % 400 == 0)) ? 29 : 28;
            default -> 30;
        };
    }
}
