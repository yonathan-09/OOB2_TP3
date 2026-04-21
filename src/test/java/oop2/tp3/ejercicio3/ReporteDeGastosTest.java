package oop2.tp3.ejercicio3;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ReporteDeGastosTest {
	@Test
    public void testReporteConExcesoYComida() {
        Gasto cenaCara = new Gasto();
        cenaCara.tipoGasto = TipoDeGasto.CENA;
        cenaCara.monto = 6000;

        ReporteDeGastos reporte = new ReporteDeGastos();
        String salida = reporte.imprimir(List.of(cenaCara));

        assertTrue(salida.contains("Cena\t6000\tX"));
        assertTrue(salida.contains("Gastos de comida: 6000"));
        assertTrue(salida.contains("Total de gastos: 6000"));
    }

    @Test
    public void testReporteSinExceso() {
        Gasto auto = new Gasto();
        auto.tipoGasto = TipoDeGasto.ALQUILER_AUTO;
        auto.monto = 1000;

        ReporteDeGastos reporte = new ReporteDeGastos();
        String salida = reporte.imprimir(List.of(auto));

        assertTrue(salida.contains("Alquiler de Autos\t1000\t "));
        assertTrue(salida.contains("Gastos de comida: 0"));
    }
}
