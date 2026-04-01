/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ecodelivery;

public class BicicletaElectrica extends Transporte implements Electrico {
    private double factorDesgasteLlantas;
    private double nivelBateria;

    public BicicletaElectrica(String numeroSerie, double capacidadMaximaKg, double factorDesgaste) {
        super(numeroSerie, capacidadMaximaKg);
        this.factorDesgasteLlantas = factorDesgaste;
        this.nivelBateria = 100.0;
    }

    @Override
    public double calcularTarifaBase(double distanciaKm, double parametroExtra) {
        return distanciaKm * factorDesgasteLlantas;
    }

    @Override
    public void iniciarCargaRapida() {
        nivelBateria = 100.0;
        getDiario().agregarRegistro("Carga rapida completada. Bateria al 100%.");
        System.out.println("[" + getNumeroSerie() + "] Bicicleta cargada. Bateria al 100%.");
    }

    @Override
    public double getNivelBateria() { return nivelBateria; }
}