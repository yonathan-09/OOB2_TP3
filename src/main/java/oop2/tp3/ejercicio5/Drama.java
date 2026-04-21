package oop2.tp3.ejercicio5;

//Logica de calculo para eventos de tipo Drama.
 
public class Drama implements TipoEvento{
	@Override
    public float calcularMonto(int numeroEspectadores) {
        float monto = 40000;
        if (numeroEspectadores > 30) {
            monto += 1000 * (numeroEspectadores - 30);
        }
        return monto;
    }

    @Override
    public float calcularCreditos(int numeroEspectadores) {
        return Math.max(numeroEspectadores - 30, 0);
    }
}
