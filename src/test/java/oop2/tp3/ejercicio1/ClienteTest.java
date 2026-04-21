package oop2.tp3.ejercicio1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ClienteTest {

	@Test
    public void testCalcularDeudaYPuntos() {
        Libro elTunel = new Libro("El Túnel", Libro.REGULARES);
        Libro infantil = new Libro("Pinocho", Libro.INFANTILES);
        Libro estreno = new Libro("Dune 2", Libro.NUEVO_LANZAMIENTO);

        Cliente javier = new Cliente("Javier");
        javier.alquilar(new Alquiler(new CopiaLibro(elTunel), 5)); // Reg: 2 + (3*1.5) = 6.5
        javier.alquilar(new Alquiler(new CopiaLibro(infantil), 4)); // Inf: 1.5 + (1*1.5) = 3.0
        javier.alquilar(new Alquiler(new CopiaLibro(estreno), 2)); // Est: 2 * 3 = 6.0

        Object[] resultado = javier.calcularDeudaYPuntosObtenidos();
        
        assertEquals(15.5, (double)resultado[0]);
        assertEquals(4, (int)resultado[1]); // 3 base + 1 bono estreno
    }

}
