package model;

import java.util.List;

public class Tour2 {

private String codigo;
private String nombre;
private String descripcion;
private Double precioBase;
private Guia guiaTuristico;
private Proveedor proveedor;
private List<Parada> itinerario;

    public Tour2(String codigo, String nombre, String descripcion, Double precioBase, Guia guiaTuristico, Proveedor proveedor, List<Parada> itinerario) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precioBase = precioBase;
        this.guiaTuristico = guiaTuristico;
        this.proveedor = proveedor;
        this.itinerario = itinerario;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Double getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(Double precioBase) {
        this.precioBase = precioBase;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }

    public Guia getGuiaTuristico() {
        return guiaTuristico;
    }

    public void setGuiaTuristico(Guia guiaTuristico) {
        this.guiaTuristico = guiaTuristico;
    }

    public List<Parada> getItinerario() {
        return itinerario;
    }

    public void setItinerario(List<Parada> itinerario) {
        this.itinerario = itinerario;
    }


    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();

        sb.append("""
            ========== TOUR ==========
            Código      : %s
            Nombre      : %s
            Descripción : %s
            Precio Base : %.0f

            """.formatted(
                codigo,
                nombre,
                descripcion,
                precioBase
        ));

        sb.append("GUÍA ASIGNADO\n");
        sb.append(guiaTuristico).append("\n");

        sb.append("PROVEEDOR\n");
        sb.append(proveedor).append("\n");

        sb.append("ITINERARIO\n");

        for (Parada parada : itinerario) {
            sb.append(parada).append("\n");
        }

        sb.append("============================");

        return sb.toString();
    }

}
