package modelos;

public class Motocicleta extends Vehiculo{
    private double cilindrada;

    public Motocicleta() {
    }

    public Motocicleta(String marca, String modelo, int anio, double velocidadMaxima, String tipoCombustible, String tipo_vehiculo, double cilindrada) {
        super(marca, modelo, anio, velocidadMaxima, tipoCombustible, tipo_vehiculo);
        this.cilindrada = cilindrada;
    }

    public double getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(double cilindrada) {
        this.cilindrada = cilindrada;
    }
}
