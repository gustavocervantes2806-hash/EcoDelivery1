/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ecodelivery;

public class Drone extends Transporte implements Electrico {
    private double nivelBateria;

    public Drone(String numeroSerie, double capacidadMaximaKg) {
        super(numeroSerie, capacidadMaximaKg);
        this.nivelBateria = 100.0;
    }

    @Override
    public double calcularTarifaBase(double pesoPaquete, double altitudVuelo) {
        double factorComplejidad = 0.05;
        return pesoPaquete * altitudVuelo * factorComplejidad;
    }

    @Override
    public void iniciarCargaRapida() {
        nivelBateria = 100.0;
        getDiario().agregarRegistro("Carga rapida completada. Bateria al 100%.");
        System.out.println("[" + getNumeroSerie() + "] Drone cargado. Bateria al 100%.");
    }

    @Override
    public double getNivelBateria() { return nivelBateria; }
}