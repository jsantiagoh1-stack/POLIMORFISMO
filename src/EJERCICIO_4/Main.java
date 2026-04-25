package EJERCICIO_4;

public class Main {

	public static void main(String[] args) {
        // POLIMORFISMO
        Cuenta miCuenta = new CuentaAhorro(100);
        miCuenta.depositar(200);
    }
}
