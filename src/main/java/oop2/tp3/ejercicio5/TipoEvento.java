package oop2.tp3.ejercicio5;

 //Contrato que cada tipo de evento debe cumplir.
 
public interface TipoEvento {
	float calcularMonto(int numeroEspectadores);
    float calcularCreditos(int numeroEspectadores);
}
