package EXPLICACION;

public class MainExplicacion {

	/**
	 * ============================================================================
	 * EXPLICACIÓN 
	 * ============================================================================
	 * * 1. ¿Cómo apliqué la herencia?
	 * Se utilizó la palabra reservada 'extends' en todas las clases hijas (Ej. 
	 * Vendedor extends Empleado, Avion extends Transporte) para heredar el 
	 * comportamiento y los atributos protegidos (protected) de la clase base.
	 * 
	 * * * 2. ¿Qué métodos sobrescribí?
	 * Se utilizó la anotación @Override para modificar el comportamiento original 
	 * de las clases base (Polimorfismo). Se sobrescribieron métodos como:
	 * - hacerSonido() en Perro para dar su ladrido específico.
	 * - area() en Rectangulo para calcular (base * altura).
	 * - depositar() en CuentaAhorro para añadir un 5% de interés.
	 * - presentarse() en Estudiante para incluir carnet y carrera.
	 * - calcularPago() en TrabajadorPorHora multiplicando horas por tarifa.
	 * 
	 * * * 3. Casos de prueba utilizados:
	 * En absolutamente todos los archivos 'Main', se cumplió el objetivo de la clase:
	 * utilizar una REFERENCIA DE SUPERTIPO apuntando a un OBJETO DE SUBTIPO. 
	 * Ejemplos: 
	 * -> Animal miMascota = new Perro();
	 * -> Transporte miTransporte = new Avion();
	 * -> Trabajador t = new TrabajadorPorHora(40, 15.5);
	 * El programa demostró que en tiempo de ejecución, Java ignora el método de la 
	 * variable de referencia (Supertipo) y ejecuta el método sobrescrito del 
	 * objeto instanciado (Subtipo), confirmando el correcto uso del polimorfismo.
	 * ============================================================================
	 */

}
