package EJERCICIO_4;

public class CuentaAhorro extends Cuenta {
    public CuentaAhorro(double saldoInicial) {
        super(saldoInicial);
    }

    @Override
    public void depositar(double monto) {
        double interes = monto * 0.05; // 5% DE INTERES ADICIONAL
        saldo += (monto + interes);
        System.out.println("DEPOSITO + INTERES (Q" + interes + "). SALDO: Q" + saldo);
    }
}