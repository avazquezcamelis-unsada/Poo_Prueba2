import java.util.Date;

public class Pasajero implements Frecuencia {
    private final String nombre;
    private final int millasAcumuladas;
    private final Date fechaUltimoViaje;

    public Pasajero(String nombre, int millasAcumuladas, Date fechaUltimoViaje) {
        this.nombre = nombre;
        this.millasAcumuladas = millasAcumuladas;
        this.fechaUltimoViaje = fechaUltimoViaje;
    }

    @Override
    public int millas() { return millasAcumuladas; }

    @Override
    public Date ultimoViaje() { return fechaUltimoViaje; }

    public String getNombre() { return nombre; }
}
