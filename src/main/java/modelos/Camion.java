package modelos;

public class Camion extends Vehiculo{
    private double capacidad_carga;
    private int numero_ejes;

    public Camion() {
    }

    public Camion(double capacidad_carga, int numero_ejes) {
        this.capacidad_carga = capacidad_carga;
        this.numero_ejes = numero_ejes;
    }

    public Camion(String marca, String modelo, int anio, double velocidadMaxima, String tipoCombustible, String tipo_vehiculo, double capacidad_carga, int numero_ejes) {
        super(marca, modelo, anio, velocidadMaxima, tipoCombustible, tipo_vehiculo);
        this.capacidad_carga = capacidad_carga;
        this.numero_ejes = numero_ejes;
    }

    public double getCapacidad_carga() {
        return capacidad_carga;
    }

    public void setCapacidad_carga(double capacidad_carga) {
        this.capacidad_carga = capacidad_carga;
    }

    public int getNumero_ejes() {
        return numero_ejes;
    }

    public void setNumero_ejes(int numero_ejes) {
        this.numero_ejes = numero_ejes;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Camion{");
        sb.append("capacidad_carga=").append(capacidad_carga);
        sb.append(", numero_ejes=").append(numero_ejes);
        sb.append('}');
        return sb.toString();
    }
}
