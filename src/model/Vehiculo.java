package model;

public class Vehiculo implements Registrable{

    private String patente;
    private String marca;
    private int capacidad;

    public Vehiculo(String patente, String marca, int capacidad) {
        this.patente = patente;
        this.marca = marca;
        this.capacidad = capacidad;
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = patente;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    @Override
    public String mostrarResumen() {
        return "[VEHÍCULO] Patente: %s | Marca: %s | Capacidad: %d pasajeros".formatted(
                patente,
                marca,
                capacidad
        );
    }

    @Override
    public String toString() {
        return mostrarResumen();
    }
}
