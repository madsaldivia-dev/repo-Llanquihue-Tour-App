package model;

import java.util.Date;

public class RutaGastronomica extends ServicioTuristico {

    private String cocinaDestacada;
    private int cantidadParadas;
    private boolean incluyeAlmuerzo;

    @Override
    public void mostrarInformacion() {
        System.out.println(this);
    }

    public RutaGastronomica(String nombre, String duracion, boolean incluyeSeguro, String cocinaDestacada, int cantidadParadas, boolean incluyeAlmuerzo) {
        super(nombre, duracion, incluyeSeguro);
        this.cocinaDestacada = cocinaDestacada;
        this.cantidadParadas = cantidadParadas;
        this.incluyeAlmuerzo = incluyeAlmuerzo;
    }

    public int getCantidadParadas() {
        return cantidadParadas;
    }

    public void setCantidadParadas(int cantidadParadas) {
        this.cantidadParadas = cantidadParadas;
    }

    public String getCocinaDestacada() {
        return cocinaDestacada;
    }

    public void setCocinaDestacada(String cocinaDestacada) {
        this.cocinaDestacada = cocinaDestacada;
    }

    public boolean isIncluyeAlmuerzo() {
        return incluyeAlmuerzo;
    }

    public void setIncluyeAlmuerzo(boolean incluyeAlmuerzo) {
        this.incluyeAlmuerzo = incluyeAlmuerzo;
    }

    @Override
    public String toString() {
        return """
    %s
    ======== RUTA GASTRONÓMICA ========
    Cocina destacada       : %s
    Cantidad paradas       : %d
    Incluye almuerzo       : %s
    ==================================
    """.formatted(
                super.toString(),
                cocinaDestacada,
                cantidadParadas,
                incluyeAlmuerzo ? "Sí" : "No"
        );
    }

}
