package model;

import java.util.Date;

public class ExcursionCultural extends ServicioTuristico {

    private String tematicaCultural;
    private String lugarHistorico;
    private boolean incluyeMuseo;

    @Override
    public void mostrarInformacion() {
        System.out.println(this);
    }

    public ExcursionCultural(String nombre, String duracion, boolean incluyeSeguro, String tematicaCultural, String lugarHistorico, boolean incluyeMuseo) {
        super(nombre, duracion, incluyeSeguro);
        this.tematicaCultural = tematicaCultural;
        this.lugarHistorico = lugarHistorico;
        this.incluyeMuseo = incluyeMuseo;
    }

    public String getTematicaCultural() {
        return tematicaCultural;
    }

    public void setTematicaCultural(String tematicaCultural) {
        this.tematicaCultural = tematicaCultural;
    }

    public String getLugarHistorico() {
        return lugarHistorico;
    }

    public void setLugarHistorico(String lugarHistorico) {
        this.lugarHistorico = lugarHistorico;
    }

    public boolean isIncluyeMuseo() {
        return incluyeMuseo;
    }

    public void setIncluyeMuseo(boolean incluyeMuseo) {
        this.incluyeMuseo = incluyeMuseo;
    }

    @Override
    public String toString() {
        return """
    %s

    ======== EXCURSIÓN CULTURAL ========
    Temática cultural : %s
    Lugar histórico   : %s
    Incluye museo     : %s
    """.formatted(
                super.toString(),
                tematicaCultural,
                lugarHistorico,
                incluyeMuseo ? "Sí" : "No"
        );
    }
}
