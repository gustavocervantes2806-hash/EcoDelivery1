/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ecodelivery;

public class Furgoneta extends Transporte {
    private double consumoCombustiblePorKm;

    public Furgoneta(String numeroSerie, double capacidadMaximaKg, double consumo) {
        super(numeroSerie, capacidadMaximaKg);
        this.consumoCombustiblePorKm = consumo;
    }

    @Override
    public double calcularTarifaBase(double distanciaKm, double precioPorLitro) {
        double tarifaBase = 5.0;
        return tarifaBase + (distanciaKm * consumoCombustiblePorKm * precioPorLitro);
    }
}