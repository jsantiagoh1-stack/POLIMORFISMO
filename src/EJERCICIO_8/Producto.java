package EJERCICIO_8;

public class Producto {

	protected String nombre;
    protected double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public void mostrarDescripcion() {
        System.out.println("PRODUCTO: " + nombre + " | PRECIO: Q" + precio);
    }
}
