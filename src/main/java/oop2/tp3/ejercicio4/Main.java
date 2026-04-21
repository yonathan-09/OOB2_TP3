package oop2.tp3.ejercicio4;

import org.jdbi.v3.core.Jdbi;

public class Main {

    public static void main(String[] args) {

    	Jdbi jdbi = Jdbi.create("jdbc:hsqldb:mem;create=true");
        new SetUpDatabase(jdbi).setUp();

        var repo = new PersonaRepository(jdbi);
        
        //  sacamos el if != null. Si la lista esta vacia, el for no hace nada.
        var personas = repo.buscarPorNombre("Vla");
        for (Persona persona : personas) {
            System.out.println(persona.nombre() + " " + persona.apellido());
        }

        //  Usamos ifPresent del Optional para ejecutar la accion solo si existe la persona.
        repo.buscarId(1L).ifPresent(p -> {
            System.out.println(p.nombre() + " " + p.apellido());
        });
    }
}
