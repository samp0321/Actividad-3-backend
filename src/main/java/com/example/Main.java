package com.example;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        CamionDeReparto camion = new CamionDeReparto("CAM-001", 50.0, 2000.0, true);
        BuqueCarga buque = new BuqueCarga("BUQ-001", 50.0, 50000.0, 50);

        System.out.println("PRUEBA DE SETTER");
        camion.setCombustible(-20);
        System.out.println("Combustible actual del camión tras asignar -20: " + camion.getCombustible());
        camion.setCombustible(50);

        ArrayList<Transporte> flota = new ArrayList<>();
        flota.add(camion);
        flota.add(buque);

        for (Transporte vehiculo : flota) {
            System.out.println("Vehículo " + vehiculo.getIdTransporte() + " - Combustible inicial: " + vehiculo.getCombustible());
            vehiculo.viajar(100);
            System.out.println("Vehículo " + vehiculo.getIdTransporte() + " - Combustible tras 100km: " + vehiculo.getCombustible() + "\n");
        }

        buque.atracarEnPuerto();
        buque.mostrarDatos();
    }
}