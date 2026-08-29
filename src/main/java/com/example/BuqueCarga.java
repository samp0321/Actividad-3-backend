package com.example;

public class BuqueCarga extends Transporte {
    private int cantidadContenedores;

    public BuqueCarga (String idTransporte, double combustible, double capacidadCarga, int cantidadContenedores) {
        super(idTransporte, combustible, capacidadCarga);
        this.cantidadContenedores = cantidadContenedores;
    }

    public int getCantidadContenedores() {
        return cantidadContenedores;
    }

    public void setCantidadContenedores(int cantidadContenedores) {
        this.cantidadContenedores = cantidadContenedores;  
    }
    public void atracarEnPuerto() {
        System.out.println("El transporte " + this.getIdTransporte() + " está listo para descarga.");
    }
    

    public void mostrarDatos() {
        System.out.println("===== INFORMACIÓN DEL BUQUE =====");
        System.out.println("ID Transporte: " + this.getIdTransporte());
        System.out.println("Combustible: " + this.getCombustible());
        System.out.println("Capacidad de Carga: " + this.getCapacidadCarga());
        System.out.println("Cantidad de Contenedores: " + this.cantidadContenedores);
        
        double costoViaje = this.getCombustible() * 1.5;
        System.out.println("Costo de Viaje: $" + costoViaje + " USD");
    }
}
