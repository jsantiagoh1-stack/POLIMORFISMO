package EJERCICIO_6;

public class Persona {

	protected String nombre;

    public Persona(String nombre) {
        this.nombre = nombre;
    }

    public void presentarse() {
        System.out.println("HOLA, ME LLAMO: " + nombre);
    }
}