/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ecodelivery;

import java.util.ArrayList;
import java.util.List;

public class DiarioMantenimiento {
    private final String numeroSerieTransporte;
    private List<String> registros;

    public DiarioMantenimiento(String numeroSerie) {
        this.numeroSerieTransporte = numeroSerie;
        this.registros = new ArrayList<>();
    }

    public void agregarRegistro(String evento) {
        registros.add("[" + java.time.LocalDate.now() + "] " + evento);
    }

    public List<String> getRegistros() {
        return registros;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(" Diario de: ").append(numeroSerieTransporte).append(" \n");
        for (String r : registros) sb.append(r).append("\n");
        return sb.toString();
    }
}
