package model;



public class Moto extends Vehiculo {

    private int cilindraje;

    public Moto(String marca, String modelo, int anio, double consumoPorKm, int cilindraje) {
        super(marca, modelo, anio, consumoPorKm);
        this.cilindraje = cilindraje;
    }

    @Override
    public double calcularCostoViaje(double distanciaKm) {
        double precioCombustiblePorUnidad = 1200;
        return distanciaKm * getConsumoPorKm() * precioCombustiblePorUnidad;
    }

    public int getCilindraje() {
        return cilindraje;
    }

    @Override
    public String toString() {
        return "Moto{" +
                "marca='" + getMarca() + '\'' +
                ", modelo='" + getModelo() + '\'' +
                ", anio=" + getAnio() +
                ", consumoPorKm=" + getConsumoPorKm() +
                ", cilindraje=" + cilindraje +
                '}';
    }
}