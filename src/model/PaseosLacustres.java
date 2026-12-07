package model;

import java.util.Date;

public class PaseosLacustres extends ServicioTuristico{

    private String tipoEmbarcacion;
    private String duracionNavegacion;
    private boolean incluyeGuia;

    @Override
    public void mostrarInformacion() {
        System.out.println(this);
    }

    public PaseosLacustres(String nombre, String duracion, boolean incluyeSeguro, String tipoEmbarcacion, String duracionNavegacion, boolean incluyeGuia) {
        super(nombre, duracion, incluyeSeguro);
        this.tipoEmbarcacion = tipoEmbarcacion;
        this.duracionNavegacion = duracionNavegacion;
        this.incluyeGuia = incluyeGuia;
    }

    public String getTipoEmbarcacion() {
        return tipoEmbarcacion;
    }

    public void setTipoEmbarcacion(String tipoEmbarcacion) {
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    public String getDuracionNavegacion() {
        return duracionNavegacion;
    }

    public void setDuracionNavegacion(String duracionNavegacion) {
        this.duracionNavegacion = duracionNavegacion;
    }

    public boolean isIncluyeGuia() {
        return incluyeGuia;
    }

    public void setIncluyeGuia(boolean incluyeGuia) {
        this.incluyeGuia = incluyeGuia;
    }

    @Override
    public String toString() {
        return """
    %s

    ======== PASEO LACUSTRE ========
    Tipo embarcación    : %s
    Duración navegación : %s horas
    Incluye guía        : %s
    ===============================
    """.formatted(
                super.toString(),
                tipoEmbarcacion,
                duracionNavegacion,
                incluyeGuia ? "Sí" : "No"
        );
    }

}
