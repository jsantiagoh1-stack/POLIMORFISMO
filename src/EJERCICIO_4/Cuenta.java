package EJERCICIO_4;

public class Cuenta {

	protected double saldo;

    public Cuenta(double saldoInicial) {
        saldo = saldoInicial;
    }

    public void depositar(double monto) {
        saldo += monto;
        System.out.println("DEPOSITO NORMAL. SALDO: Q" + saldo);
    }
}