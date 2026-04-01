/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ecodelivery;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // --- Crear transportes ---
        Drone drone1 = new Drone("DRN-001", 5.0);
        BicicletaElectrica bici1 = new BicicletaElectrica("BIC-001", 20.0, 1.5);
        Furgoneta fur1 = new Furgoneta("FUR-001", 500.0, 0.08);

        // --- Crear flota ---
        List<Transporte> flota = new ArrayList<>();
        flota.add(drone1);
        flota.add(bici1);
        flota.add(fur1);

        // --- Crear sucursales ---
        Sucursal sucursalNorte = new Sucursal("Norte");
        sucursalNorte.agregarTransporte(drone1);
        sucursalNorte.agregarTransporte(bici1);

        Sucursal sucursalSur = new Sucursal("Sur");
        sucursalSur.agregarTransporte(fur1);

        // --- Carga eléctrica ---
        System.out.println("\n--- Carga Electrica ---");
        drone1.iniciarCargaRapida();
        bici1.iniciarCargaRapida();

        // --- Prueba de encapsulamiento ---
        System.out.println("\n--- Prueba de encapsulamiento ---");
        try {
            drone1.cargarPaquete(3.0);
            System.out.println("Carga exitosa: 3.0 kg en " + drone1.getNumeroSerie());
            drone1.cargarPaquete(4.0); // Esto lanzará excepción
        } catch (ExcesoDePesoException e) {
            System.out.println("ERROR controlado: " + e.getMessage());
        }

        // --- Procesar pedidos ---
        System.out.println("\n--- Procesando pedidos ---");
        GestorPedidos.procesarPedidos("pedidos.txt", "reporte_diario.txt", flota);

        // --- Mostrar diarios ---
        System.out.println("\n--- Diarios de Mantenimiento ---");
        for (Transporte t : flota) {
            System.out.println(t.getDiario());
        }

        // --- Estado sucursales ---
        System.out.println("\n--- Estado de Sucursales ---");
        System.out.println(sucursalNorte);
        System.out.println(sucursalSur);
    }
}