package oop2.tp3.ejercicio5;

//Logica de calculo para eventos de tipo Comedia.

public class Comedia implements TipoEvento{
	@Override
    public float calcularMonto(int numeroEspectadores) {
        float monto = 30000 + 300 * numeroEspectadores;
        if (numeroEspectadores > 20) {
            monto += 10000 + 500 * (numeroEspectadores - 20);
        }
        return monto;
    }

    @Override
    public float calcularCreditos(int numeroEspectadores) {
        float creditos = Math.max(numeroEspectadores - 30, 0);
        creditos += Math.floor(numeroEspectadores / 5.0);
        return creditos;
    }
}
