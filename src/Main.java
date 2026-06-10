
import model.Auto;
import model.AutoElectrico;
import model.Moto;
import model.Vehiculo;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        double distanciaViaje = 100;

        List<Vehiculo> vehiculos = new ArrayList<>();

        vehiculos.add(new Auto("Toyota", "Corolla", 2020, 0.07, 4));
        vehiculos.add(new Moto("Yamaha", "FZ", 2021, 0.03, 150));
        vehiculos.add(new AutoElectrico("Tesla", "Model 3", 2023, 0.15, 60, 50, 4));
        vehiculos.add(new AutoElectrico("Renault", "Zoe", 2022, 0.12, 52, 40, 4));

        System.out.println("COSTO DEL VIAJE PARA CADA VEHICULO");
        System.out.println("-----------------------------------");

        for (Vehiculo vehiculo : vehiculos) {
            double costo = vehiculo.calcularCostoViaje(distanciaViaje);

            System.out.println(vehiculo);
            System.out.println("Costo del viaje: $" + costo);
            System.out.println();
        }

        Vehiculo vehiculoOptimo = buscarVehiculoMasEconomico(vehiculos, distanciaViaje);

        System.out.println("VEHICULO MAS ECONOMICO");
        System.out.println("----------------------");
        System.out.println(vehiculoOptimo);
        System.out.println("Costo menor: $" + vehiculoOptimo.calcularCostoViaje(distanciaViaje));
    }

    public static Vehiculo buscarVehiculoMasEconomico(List<Vehiculo> flota, double distanciaKm) {

        Vehiculo vehiculoMasEconomico = flota.get(0);
        double menorCosto = vehiculoMasEconomico.calcularCostoViaje(distanciaKm);

        for (Vehiculo vehiculo : flota) {
            double costoActual = vehiculo.calcularCostoViaje(distanciaKm);

            if (costoActual < menorCosto) {
                menorCosto = costoActual;
                vehiculoMasEconomico = vehiculo;
            }
        }

        return vehiculoMasEconomico;
    }
}