/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ecodelivery;

import java.io.*;
import java.util.List;

public class GestorPedidos {

    public static void procesarPedidos(String archivoPedidos,
                                       String archivoReporte,
                                       List<Transporte> flota) {
        StringBuilder reporte = new StringBuilder();
        reporte.append(" REPORTE DIARIO EcoDelivery \n");
        reporte.append("Fecha: ").append(java.time.LocalDate.now()).append("\n\n");

        try (BufferedReader br = new BufferedReader(new FileReader(archivoPedidos))) {
            String linea;
            int numPedido = 0;

            while ((linea = br.readLine()) != null) {
                linea = linea.trim();
                if (linea.isEmpty() || linea.startsWith("#")) continue;
                numPedido++;

                try {
                    String[] partes = linea.split(",");
                    if (partes.length < 3) {
                        throw new IllegalArgumentException("Formato invalido: " + linea);
                    }

                    String serie = partes[0].trim();
                    double peso = Double.parseDouble(partes[1].trim());
                    double paramExtra = Double.parseDouble(partes[2].trim());

                    Transporte transporte = buscarTransporte(serie, flota);
                    if (transporte == null) {
                        throw new IllegalArgumentException("Transporte no encontrado: " + serie);
                    }

                    transporte.cargarPaquete(peso);
                    double tarifa = transporte.calcularTarifaBase(peso, paramExtra);

                    reporte.append("Pedido #").append(numPedido).append(": OK\n");
                    reporte.append("  Transporte: ").append(serie).append("\n");
                    reporte.append("  Peso: ").append(peso).append(" kg\n");
                    reporte.append("  Tarifa: $").append(String.format("%.2f", tarifa)).append("\n\n");

                } catch (ExcesoDePesoException e) {
                    reporte.append("Pedido #").append(numPedido)
                           .append(": ERROR - ").append(e.getMessage()).append("\n\n");
                } catch (NumberFormatException e) {
                    reporte.append("Pedido #").append(numPedido)
                           .append(": ERROR - Número invalido en: ").append(linea).append("\n\n");
                } catch (IllegalArgumentException e) {
                    reporte.append("Pedido #").append(numPedido)
                           .append(": ERROR - ").append(e.getMessage()).append("\n\n");
                }
            }

        } catch (FileNotFoundException e) {
            reporte.append("ERROR: No se encontro el archivo ").append(archivoPedidos).append("\n");
        } catch (IOException e) {
            reporte.append("ERROR al leer archivo: ").append(e.getMessage()).append("\n");
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivoReporte))) {
            bw.write(reporte.toString());
            System.out.println("Reporte generado: " + archivoReporte);
        } catch (IOException e) {
            System.err.println("Error al escribir reporte: " + e.getMessage());
        }
    }

    private static Transporte buscarTransporte(String serie, List<Transporte> flota) {
        for (Transporte t : flota) {
            if (t.getNumeroSerie().equalsIgnoreCase(serie)) return t;
        }
        return null;
    }
}