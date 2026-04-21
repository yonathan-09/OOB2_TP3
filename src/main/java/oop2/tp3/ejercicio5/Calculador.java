package oop2.tp3.ejercicio5;

import java.util.List;
/**
 * Genera el reporte de facturacion.
 * Delega todo el calculo a cada Evento (Tell Don't Ask), sin preguntar por el tipo.
 */
public class Calculador {

    public String reporte(Factura factura, List<Evento> eventos) {
    	float totalAmount = 0;
        float creditos = 0;
        var result = "Facturación para " + factura.nombreCliente() + System.lineSeparator();

        for (var actuacion : factura.actuaciones()) {

            Evento evento = eventos.stream()
                    .filter(e -> e.nombreEvento().equals(actuacion.nombreEvento()))
                    .findFirst()
                    .orElseThrow(() -> new RuntimeException("Evento no encontrado"));

            // Tell Don't Ask: le decimos al evento que calcule, no le preguntamos su tipo
            float monto = evento.calcularMonto(actuacion.numberoEspectadores());
            creditos += evento.calcularCreditos(actuacion.numberoEspectadores());

            result += actuacion.nombreEvento() + ": " + monto
                    + ". Asientos: " + actuacion.numberoEspectadores()
                    + System.lineSeparator();
            totalAmount += monto;
        }

        result += "Monto ganado: " + totalAmount + System.lineSeparator();
        result += "Créditos ganados: " + creditos + System.lineSeparator();

        return result;
    }
}
