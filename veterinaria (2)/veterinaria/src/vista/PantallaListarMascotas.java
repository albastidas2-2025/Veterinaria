package vista;

import logica.VeterinariaServicio;

public class PantallaListarMascotas {

    public static void mostrar(VeterinariaServicio servicio) {
        System.out.println();
        System.out.println(servicio.listarMascotas());
    }
}
