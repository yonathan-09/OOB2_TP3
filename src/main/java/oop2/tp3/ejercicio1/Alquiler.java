package oop2.tp3.ejercicio1;

public class Alquiler {
	private CopiaLibro copia;
    private int diasAlquilados;

    public Alquiler(CopiaLibro copia, int diasAlquilados) {
        this.copia = copia;
        this.diasAlquilados = diasAlquilados;
    }

    // Enviamos el calculo al libro
    public double calcularMonto() {
        return copia.libro().calcularMonto(this.diasAlquilados);
    }

    public int calcularPuntos() {
        return copia.libro().calcularPuntos(this.diasAlquilados);
    }

    public int diasAlquilados() { return this.diasAlquilados; }
    public CopiaLibro copia() { return this.copia; }
}
