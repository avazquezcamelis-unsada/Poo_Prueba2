import java.util.Date;

public class Main {
    public static void main(String[] args) {
        Pasajero p1 = new Pasajero("Juan Perez", 12000, new Date());
        System.out.println("Pasajero: " + p1.getNombre());
        System.out.println("Millas acumuladas: " + p1.millas());
        System.out.println("Último viaje: " + p1.ultimoViaje());

        System.out.println("-------------------------");

        Vehiculo v1 = new Vehiculo("AB123CD", 45000, new Date());
        System.out.println("Vehículo (patente): " + v1.getPatente());
        System.out.println("Millas recorridas: " + v1.millas());
        System.out.println("Último viaje: " + v1.ultimoViaje());
    }
}
