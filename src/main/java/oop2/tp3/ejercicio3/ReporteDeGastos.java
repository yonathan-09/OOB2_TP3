package oop2.tp3.ejercicio3;

import java.time.LocalDate;
import java.util.List;

enum TipoDeGasto {
    CENA, DESAYUNO, ALQUILER_AUTO
}

class Gasto {
	TipoDeGasto tipoGasto;
    int monto;

    public boolean esComida() {
        return tipoGasto == TipoDeGasto.CENA || tipoGasto == TipoDeGasto.DESAYUNO;
    }

    public boolean tieneExceso() {
        return (tipoGasto == TipoDeGasto.CENA && monto > 5000)
                || (tipoGasto == TipoDeGasto.DESAYUNO && monto > 1000);
    }

    public String nombre() {
        return switch (tipoGasto) {
            case CENA -> "Cena";
            case DESAYUNO -> "Desayuno";
            case ALQUILER_AUTO -> "Alquiler de Autos";
        };
    }
}

public class ReporteDeGastos {
	// Constructor solicitado por el enunciado
    public ReporteDeGastos() {
    }

    public String imprimir(List<Gasto> gastos) {
        StringBuilder sb = new StringBuilder();
        int total = 0;
        int gastosDeComida = 0;

        // Encabezado
        sb.append("Expenses ").append(LocalDate.now()).append("\n");

        // Cuerpo del reporte
        for (Gasto gasto : gastos) {
            if (gasto.esComida()) {
                gastosDeComida += gasto.monto;
            }

            String marcaExceso = gasto.tieneExceso() ? "X" : " ";
            
            sb.append(gasto.nombre()).append("\t")
              .append(gasto.monto).append("\t")
              .append(marcaExceso).append("\n");

            total += gasto.monto;
        }

        // Pie del reporte
        sb.append("Gastos de comida: ").append(gastosDeComida).append("\n");
        sb.append("Total de gastos: ").append(total);
        
        return sb.toString();
    }
}
