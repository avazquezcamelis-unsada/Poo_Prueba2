import java.util.Date;

public class Vehiculo implements Frecuencia {
    private final String patente;
    private final int millasRecorridas;
    private final Date fechaUltimoViaje;

    public Vehiculo(String patente, int millasRecorridas, Date fechaUltimoViaje) {
        this.patente = patente;
        this.millasRecorridas = millasRecorridas;
        this.fechaUltimoViaje = fechaUltimoViaje;
    }

    @Override
    public int millas() { return millasRecorridas; }

    @Override
    public Date ultimoViaje() { return fechaUltimoViaje; }

    public String getPatente() { return patente; }
}
