package model;



public abstract class Vehiculo {

    private String marca;
    private String modelo;
    private int anio;
    private double consumoPorKm;

    public Vehiculo(String marca, String modelo, int anio, double consumoPorKm) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.consumoPorKm = consumoPorKm;
    }

    public abstract double calcularCostoViaje(double distanciaKm);

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAnio() {
        return anio;
    }

    public double getConsumoPorKm() {
        return consumoPorKm;
    }
}