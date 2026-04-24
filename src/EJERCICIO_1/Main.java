package EJERCICIO_1;

public class Main {
	public static void main(String[] args) {
        // POLIMORFISMO: Referencia base apuntando a objeto subtipo
        Animal miMascota = new Perro();
        miMascota.hacerSonido();
    }
}