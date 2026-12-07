package data;

import model.ExcursionCultural;
import model.PaseosLacustres;
import model.RutaGastronomica;
import model.ServicioTuristico;

import java.util.ArrayList;
import java.util.List;

public class GestorServicios {

    private List<ServicioTuristico> servicios;

    public GestorServicios() {
        servicios = new ArrayList<>();
        cargarServicios();
    }

    private void cargarServicios() {

        // Rutas gastronómicas
        servicios.add(new RutaGastronomica(
                "Sabores del Sur",
                "4:30",
                true,
                "Comida Chilota",
                3,
                true
        ));

        servicios.add(new RutaGastronomica(
                "Sabores de la Patagonia",
                "5:00",
                true,
                "Cocina Patagónica",
                5,
                true
        ));

        // Excursiones culturales
        servicios.add(new ExcursionCultural(
                "Historia de Chiloé",
                "6:30",
                true,
                "Cultura Chilota",
                "Fuerte San Antonio",
                false
        ));

        servicios.add(new ExcursionCultural(
                "Circuito Patrimonial de Chiloé",
                "3:30",
                true,
                "Cultura Chilota",
                "Iglesias Patrimoniales de Chiloé",
                true
        ));

        // Paseos lacustres
        servicios.add(new PaseosLacustres(
                "Navegación Lago Llanquihue",
                "2:00",
                true,
                "Catamarán",
                "1:30",
                true
        ));

        servicios.add(new PaseosLacustres(
                "Paseo Todos los Santos",
                "3:00",
                true,
                "Lancha",
                "2:00",
                false
        ));
    }

    public void mostrarServicios() {

        for (ServicioTuristico servicio : servicios) {
            servicio.mostrarInformacion();
        }

    }
}