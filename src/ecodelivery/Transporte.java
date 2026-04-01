/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ecodelivery;

public abstract class Transporte {
    private final String numeroSerie;
    private final double capacidadMaximaKg;
    private double cargaActualKg;
    private boolean disponible;
    private final DiarioMantenimiento diario;

    public Transporte(String numeroSerie, double capacidadMaximaKg) {
        this.numeroSerie = numeroSerie;
        this.capacidadMaximaKg = capacidadMaximaKg;
        this.cargaActualKg = 0;
        this.disponible = true;
        this.diario = new DiarioMantenimiento(numeroSerie);
        diario.agregarRegistro("Transporte creado.");
    }

    public String getNumeroSerie() { return numeroSerie; }
    public double getCapacidadMaximaKg() { return capacidadMaximaKg; }
    public double getCargaActualKg() { return cargaActualKg; }
    public boolean isDisponible() { return disponible; }
    public DiarioMantenimiento getDiario() { return diario; }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public void cargarPaquete(double pesoKg) throws ExcesoDePesoException {
        if (pesoKg + cargaActualKg > capacidadMaximaKg) {
            throw new ExcesoDePesoException(
                "Peso excede la capacidad. Max: " + capacidadMaximaKg +
                " kg, Actual: " + cargaActualKg +
                " kg, Intento: " + pesoKg + " kg"
            );
        }
        cargaActualKg += pesoKg;
        diario.agregarRegistro("Paquete cargado: " + pesoKg + " kg.");
    }

    public void descargar() {
        diario.agregarRegistro("Descargado. Carga anterior: " + cargaActualKg + " kg.");
        cargaActualKg = 0;
    }

    public abstract double calcularTarifaBase(double distanciaKm, double parametroExtra);

    @Override
    public String toString() {
        return getClass().getSimpleName() + " [Serie: " + numeroSerie +
               ", Cap: " + capacidadMaximaKg + "kg, Disponible: " + disponible + "]";
    }
}