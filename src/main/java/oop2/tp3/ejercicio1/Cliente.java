package oop2.tp3.ejercicio1;

import java.util.ArrayList;
import java.util.List;

public class Cliente {
	private List<Alquiler> alquileres = new ArrayList<>();
    private String name;

    public Cliente(String nombre) {
        this.name = nombre;
    }

    public Object[] calcularDeudaYPuntosObtenidos() {
        double total = 0;
        int puntosAlquilerFrecuente = 0;

        for (Alquiler alquiler : alquileres) {
            // Ya no hay switch, solo llamadas a metodos del objeto alquiler
            total += alquiler.calcularMonto();
            puntosAlquilerFrecuente += alquiler.calcularPuntos();
        }

        return new Object[]{total, puntosAlquilerFrecuente};
    }

    public void alquilar(Alquiler rental) {
        alquileres.add(rental);
    }
}