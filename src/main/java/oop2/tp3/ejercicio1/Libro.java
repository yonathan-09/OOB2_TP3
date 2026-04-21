package oop2.tp3.ejercicio1;

public class Libro {
	public static final int INFANTILES = 2;
    public static final int REGULARES = 0;
    public static final int NUEVO_LANZAMIENTO = 1;
    
    private String nombre;
    private int codigoPrecio;

    public Libro(String nombre, int priceCode) {
        this.nombre = nombre;
        this.codigoPrecio = priceCode;
    }

    // la logica aca: El libro sabe cuanto cuesta segun los dias
    public double calcularMonto(int diasAlquilados) {
        double monto = 0;
        switch (this.codigoPrecio) {
            case REGULARES:
                monto += 2;
                if (diasAlquilados > 2)
                    monto += (diasAlquilados - 2) * 1.5;
                break;
            case NUEVO_LANZAMIENTO:
                monto += diasAlquilados * 3;
                break;
            case INFANTILES:
                monto += 1.5;
                if (diasAlquilados > 3)
                    monto += (diasAlquilados - 3) * 1.5;
                break;
        }
        return monto;
    }

    // El libro sabe cuantos puntos otorga
    public int calcularPuntos(int diasAlquilados) {
        int puntos = 1;
        if ((this.codigoPrecio == NUEVO_LANZAMIENTO) && diasAlquilados > 1) {
            puntos++;
        }
        return puntos;
    }

    public int codigoPrecio() { return codigoPrecio; }
    public String nombre() { return nombre; }
}