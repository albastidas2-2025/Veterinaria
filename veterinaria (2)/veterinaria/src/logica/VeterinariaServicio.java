package logica;

import modelo.Consulta;
import modelo.Dueno;
import modelo.Mascota;

import java.util.ArrayList;
import java.util.List;

public class VeterinariaServicio {

    private List<Dueno>    duenos    = new ArrayList<>();
    private List<Mascota>  mascotas  = new ArrayList<>();
    private List<Consulta> consultas = new ArrayList<>();
    private static final String SOLO_LETRAS = "[a-zA-ZáéíóúÁÉÍÓÚñÑüÜ ]+";
    //Registro de Dueño
    public String registrarDueno(String nombre, String cedula, String telefono) {
        if (nombre == null || nombre.trim().isEmpty())
            return "ERROR: El nombre no puede estar vacio.";
        if (!nombre.trim().matches(SOLO_LETRAS))
            return "ERROR: El nombre solo puede contener letras y espacios.";
        if (cedula == null || !cedula.matches("\\d{10}"))
            return "ERROR: La cédula debe tener exactamente 10 digitos numericos.";
        if (telefono == null || !telefono.matches("\\d{7,10}"))
            return "ERROR: El telefono debe tener entre 7 y 10 dígitos.";
        if (buscarDuenoPorCedula(cedula) != null)
            return "ERROR: Ya existe un dueño registrado con la cédula " + cedula + ".";
        duenos.add(new Dueno(nombre.trim(), cedula.trim(), telefono.trim()));
        return "OK: Dueño '" + nombre.trim() + "' registrado exitosamente.";
    }
    //Registro Mascota
    public String registrarMascota(String nombre, String especie, String raza,
                                   String edadStr, String cedulaDueno) {
        if (nombre == null || nombre.trim().isEmpty())
            return "ERROR: El nombre de la mascota no puede estar vacío.";
        if (!nombre.trim().matches(SOLO_LETRAS))
            return "ERROR: El nombre de la mascota solo puede contener letras y espacios.";
        if (especie == null || especie.trim().isEmpty())
            return "ERROR: La especie no puede estar vacía.";
        if (!especie.trim().matches(SOLO_LETRAS))
            return "ERROR: La especie solo puede contener letras y espacios.";
        if (raza == null || raza.trim().isEmpty())
            return "ERROR: La raza no puede estar vacía.";
        if (!raza.trim().matches(SOLO_LETRAS))
            return "ERROR: La raza solo puede contener letras y espacios.";
        int edad;
        try {
            edad = Integer.parseInt(edadStr.trim());
            if (edad < 0 || edad > 50)
                return "ERROR: La edad debe ser un número entre 0 y 50.";
        } catch (NumberFormatException e) {
            return "ERROR: La edad debe ser un número entero válido.";
        }
        if (buscarDuenoPorCedula(cedulaDueno) == null)
            return "ERROR: No existe ningún dueño con la cédula " + cedulaDueno + ".";
        mascotas.add(new Mascota(nombre.trim(), especie.trim(),
                                 raza.trim(), edad, cedulaDueno.trim()));
        return "OK: Mascota '" + nombre.trim() + "' registrada exitosamente.";
    }
    //Registrar consulta
    public String registrarConsulta(String nombreMascota, String fecha,
                                    String motivo, String diagnostico,
                                    String costoStr) {
        if (nombreMascota == null || nombreMascota.trim().isEmpty())
            return "ERROR: El nombre de la mascota no puede estar vacío.";
        if (!nombreMascota.trim().matches(SOLO_LETRAS))
            return "ERROR: El nombre de la mascota solo puede contener letras y espacios.";
        if (fecha == null || !fecha.matches("\\d{4}-\\d{2}-\\d{2}"))
            return "ERROR: La fecha debe tener el formato YYYY-MM-DD (ej: 2024-03-15).";
        String[] partes = fecha.split("-");
        int anio = Integer.parseInt(partes[0]);
        int mes  = Integer.parseInt(partes[1]);
        int dia  = Integer.parseInt(partes[2]);
        if (anio < 1900 || anio > 2026)
            return "ERROR: El año debe estar entre 1900 y 2026.";
        if (mes < 1 || mes > 12)
            return "ERROR: El mes debe estar entre 01 y 12.";
        int maxDia = diasDelMes(mes, anio);
        if (dia < 1 || dia > maxDia)
            return "ERROR: El mes " + mes + "/" + anio + " solo tiene " + maxDia + " días.";
        if (motivo == null || motivo.trim().isEmpty())
            return "ERROR: El motivo no puede estar vacío.";
        if (!motivo.trim().matches(SOLO_LETRAS))
            return "ERROR: El motivo solo puede contener letras y espacios.";
        if (diagnostico == null || diagnostico.trim().isEmpty())
            return "ERROR: El diagnóstico no puede estar vacío.";
        if (!diagnostico.trim().matches(SOLO_LETRAS))
            return "ERROR: El diagnóstico solo puede contener letras y espacios.";
        double costo;
        try {
            costo = Double.parseDouble(costoStr.trim());
            if (costo <= 0)
                return "ERROR: El costo debe ser mayor que $0.00.";
        } catch (NumberFormatException e) {
            return "ERROR: El costo debe ser un número decimal válido (ej: 25.50).";
        }
        if (buscarMascotaPorNombre(nombreMascota) == null)
            return "ERROR: No existe ninguna mascota llamada '" + nombreMascota + "'.";
        consultas.add(new Consulta(nombreMascota.trim(), fecha.trim(),
                                   motivo.trim(), diagnostico.trim(), costo));
        return "OK: Consulta registrada exitosamente para '" + nombreMascota.trim() + "'.";
    }
    //Validacion para el dia del mes si es bisiesto o no
    private int diasDelMes(int mes, int anio) {
        return switch (mes) {
            case 1, 3, 5, 7, 8, 10, 12 -> 31;
            case 4, 6, 9, 11            -> 30;
            case 2 -> (anio % 4 == 0 && (anio % 100 != 0 || anio % 400 == 0)) ? 29 : 28;
            default -> 30;
        };
    }
    //Listar mascotas con su dueño
    public String listarMascotas() {
        if (mascotas.isEmpty())
            return "INFO: No hay mascotas registradas aún.";
        StringBuilder sb = new StringBuilder();
        sb.append("---------------------------------------\n");
        sb.append("         LISTADO DE MASCOTAS           \n");
        sb.append("---------------------------------------\n");
        for (Mascota m : mascotas) {
            Dueno d = buscarDuenoPorCedula(m.getCedulaDueno());
            sb.append("Nombre:  ").append(m.getNombre()).append("\n");
            sb.append("Especie: ").append(m.getEspecie())
              .append(" | Raza: ").append(m.getRaza())
              .append(" | Edad: ").append(m.getEdad()).append(" años\n");
            sb.append("Dueño:   ")
              .append(d != null ? d.getNombre() + " (Tel: " + d.getTelefono() + ")" : "Sin dueño")
              .append("\n");
            sb.append("------------------------------------\n");
        }
        return sb.toString();
    }
    //Historiañ de consultas
    public String historialConsultas(String nombreMascota) {
        if (nombreMascota == null || nombreMascota.trim().isEmpty())
            return "ERROR: Debe ingresar el nombre de la mascota.";
        if (buscarMascotaPorNombre(nombreMascota) == null)
            return "ERROR: No existe ninguna mascota llamada '" + nombreMascota + "'.";
        List<Consulta> resultado = new ArrayList<>();
        for (Consulta c : consultas)
            if (c.getNombreMascota().equalsIgnoreCase(nombreMascota.trim()))
                resultado.add(c);
        if (resultado.isEmpty())
            return "INFO: La mascota '" + nombreMascota + "' no tiene consultas registradas.";
        StringBuilder sb = new StringBuilder();
        sb.append("---------------------------------------\n");
        sb.append(" HISTORIAL DE: ").append(nombreMascota.toUpperCase()).append("\n");
        sb.append("---------------------------------------\n");
        for (Consulta c : resultado) {
            sb.append(c.toString()).append("\n");
            sb.append("------------------------------------\n");
        }
        return sb.toString();
    }
    //Costo de consultas por mascota
    public String costoTotalMascota(String nombreMascota) {
        if (nombreMascota == null || nombreMascota.trim().isEmpty())
            return "ERROR: Debe ingresar el nombre de la mascota.";
        if (buscarMascotaPorNombre(nombreMascota) == null)
            return "ERROR: No existe ninguna mascota llamada '" + nombreMascota + "'.";
        double total = 0;
        int    count = 0;
        for (Consulta c : consultas) {
            if (c.getNombreMascota().equalsIgnoreCase(nombreMascota.trim())) {
                total += c.getCosto();
                count++;
            }
        }
        if (count == 0)
            return "INFO: La mascota '" + nombreMascota + "' no tiene consultas registradas.";

        return "═--------------------------------------\n" +
               " COSTO TOTAL — " + nombreMascota.toUpperCase() + "\n" +
               "---------------------------------------\n" +
               "Consultas realizadas : " + count + "\n" +
               "Total acumulado      : $" + String.format("%.2f", total) + "\n" +
               "---------------------------------------\n";
    }
    //metodos de busqueda
    public Dueno buscarDuenoPorCedula(String cedula) {
        for (Dueno d : duenos)
            if (d.getCedula().equals(cedula))
                return d;
        return null;
    }

    public Mascota buscarMascotaPorNombre(String nombre) {
        for (Mascota m : mascotas)
            if (m.getNombre().equalsIgnoreCase(nombre))
                return m;
        return null;
    }
}
