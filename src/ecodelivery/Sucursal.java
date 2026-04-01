/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ecodelivery;

import java.util.ArrayList;
import java.util.List;

public class Sucursal {
    private String nombre;
    private List<Transporte> transportes;

    public Sucursal(String nombre) {
        this.nombre = nombre;
        this.transportes = new ArrayList<>();
    }

    public void agregarTransporte(Transporte t) {
        transportes.add(t);
        System.out.println("Transporte " + t.getNumeroSerie() + " agregado a " + nombre);
    }

    public void removerTransporte(Transporte t) {
        transportes.remove(t);
        System.out.println("Transporte " + t.getNumeroSerie() + " removido de " + nombre);
    }

    public List<Transporte> getTransportes() { return transportes; }
    public String getNombre() { return nombre; }

    @Override
    public String toString() {
        return "Sucursal: " + nombre + " (" + transportes.size() + " transportes)";
    }
}