package EJERCICIO_3;

public class Vendedor extends Empleado {
    private double comision;

    public Vendedor(String nombre, double comision) {
        super(nombre);
        this.comision = comision;
    }

    @Override
    public void resumen() {
        super.resumen();
        System.out.println("ROL: VENDEDOR | COMISION: Q" + comision);
    }
}
