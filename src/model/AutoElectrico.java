package model;

public class AutoElectrico extends VehiculoElectrico {

    private int numeroPuertas;

    public AutoElectrico(String marca, String modelo, int anio, double consumoPorKm,
                         double capacidadBateria, double nivelCarga, int numeroPuertas) {
        super(marca, modelo, anio, consumoPorKm, capacidadBateria, nivelCarga);
        this.numeroPuertas = numeroPuertas;
    }

    @Override
    public double calcularCostoViaje(double distanciaKm) {
        double precioEnergiaPorKw = 800;
        return distanciaKm * getConsumoPorKm() * precioEnergiaPorKw;
    }

    public int getNumeroPuertas() {
        return numeroPuertas;
    }

    @Override
    public String toString() {
        return "AutoElectrico{" +
                "marca='" + getMarca() + '\'' +
                ", modelo='" + getModelo() + '\'' +
                ", anio=" + getAnio() +
                ", consumoPorKm=" + getConsumoPorKm() +
                ", capacidadBateria=" + getCapacidadBateria() +
                ", nivelCarga=" + getNivelCarga() +
                ", numeroPuertas=" + numeroPuertas +
                '}';
    }
}