package EJERCICIO_10;

public class Main {

	public static void main(String[] args) {
        // POLIMORFISMO: Referencia tipo base, objeto tipo subtipo
        Trabajador empleadoTemporal = new TrabajadorPorHora(40, 15.50);
        
        System.out.println("EL PAGO CALCULADO PARA EL TRABAJADOR POR HORA ES: Q" + empleadoTemporal.calcularPago());
    }
}