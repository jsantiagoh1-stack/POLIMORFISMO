package EJERCICIO_3;

public class Empleado {

	protected String nombre;

    public Empleado(String nombre) {
        this.nombre = nombre;
    }

    public void resumen() {
        System.out.println("EMPLEADO: " + nombre);
    }
}