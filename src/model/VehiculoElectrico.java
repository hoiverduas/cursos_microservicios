package model;

public abstract class VehiculoElectrico extends Vehiculo {

    private double capacidadBateria;
    private double nivelCarga;

    public VehiculoElectrico(String marca, String modelo, int anio, double consumoPorKm,
                             double capacidadBateria, double nivelCarga) {
        super(marca, modelo, anio, consumoPorKm);
        this.capacidadBateria = capacidadBateria;
        this.nivelCarga = nivelCarga;
    }

    public double getCapacidadBateria() {
        return capacidadBateria;
    }

    public double getNivelCarga() {
        return nivelCarga;
    }
}