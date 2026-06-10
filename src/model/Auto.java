package model;

public class Auto extends Vehiculo {

    private int numeroPuertas;

    public Auto(String marca, String modelo, int anio, double consumoPorKm, int numeroPuertas) {
        super(marca, modelo, anio, consumoPorKm);
        this.numeroPuertas = numeroPuertas;
    }

    @Override
    public double calcularCostoViaje(double distanciaKm) {
        double precioCombustiblePorUnidad = 4200;
        return distanciaKm * getConsumoPorKm() * precioCombustiblePorUnidad;
    }

    public int getNumeroPuertas() {
        return numeroPuertas;
    }

    @Override
    public String toString() {
        return "Auto{" +
                "marca='" + getMarca() + '\'' +
                ", modelo='" + getModelo() + '\'' +
                ", anio=" + getAnio() +
                ", consumoPorKm=" + getConsumoPorKm() +
                ", numeroPuertas=" + numeroPuertas +
                '}';
    }
}