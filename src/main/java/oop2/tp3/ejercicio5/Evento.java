package oop2.tp3.ejercicio5;
/**
 * Representa un evento del sistema.
 * Internamente envia el calculo a la implementacion de TipoEvento correspondiente,
 * aplicando polimorfismo y Tell Don't Ask
 */
public class Evento {
	private final String nombreEvento;
    private final TipoEvento tipoEvento;

    public Evento(String nombreEvento, String tipo) {
        this.nombreEvento = nombreEvento;
        this.tipoEvento = crearTipo(tipo);
    }

    public String nombreEvento() {
        return nombreEvento;
    }

    
    // Le dice al tipo de evento que calcule el monto (Tell Don't Ask).
    public float calcularMonto(int numeroEspectadores) {
        return tipoEvento.calcularMonto(numeroEspectadores);
    }

    
     // Le dice al tipo de evento que calcule los creditos (Tell Don't Ask).
    public float calcularCreditos(int numeroEspectadores) {
        return tipoEvento.calcularCreditos(numeroEspectadores);
    }

    
     // Factory interno: 
     // Si se agrega un nuevo tipo, solo se modifica aca
    private TipoEvento crearTipo(String tipo) {
        return switch (tipo) {
            case "Drama" -> new Drama();
            case "Comedia" -> new Comedia();
            default -> throw new RuntimeException("Tipo de evento no conocido: " + tipo);
        };
    }
}
