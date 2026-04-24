package EJERCICIO_2;

public class Main {

	public static void main(String[] args) {
        // POLIMORFISMO
        Figura miForma = new Rectangulo(10, 5);
        System.out.println("EL AREA DEL RECTANGULO ES: " + miForma.area());
    }
}