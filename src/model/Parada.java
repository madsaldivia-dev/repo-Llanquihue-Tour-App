package model;

public class Parada {

    private String lugar;
    private String horaEstimada;
    private String descripcion;
    private String codigo;

    public Parada (){

    }

    public Parada(String lugar, String horaEstimada, String descripcion, String codigo) {
        this.lugar = lugar;
        this.horaEstimada = horaEstimada;
        this.descripcion = descripcion;
        this.codigo = codigo;
    }

    public String getLugar() {
        return lugar;
    }

    public void setLugar(String lugar) {
        this.lugar = lugar;
    }

    public String getHoraEstimada() {
        return horaEstimada;
    }

    public void setHoraEstimada(String horaEstimada) {
        this.horaEstimada = horaEstimada;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    @Override
    public String toString() {
        return """
            ========== PARADA ==========
            Código          : %s
            Lugar           : %s
            Hora estimada   : %s
            Descripción     : %s
            ============================
            """.formatted(
                codigo,
                lugar,
                horaEstimada,
                descripcion
        );
    }
}

