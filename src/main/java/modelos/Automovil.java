package modelos;

public class Automovil extends Vehiculo{
    private int numero_puertas;

    public Automovil() {
    }
    public Automovil(String marca, String modelo, int anio, double velocidadMaxima, String tipoCombustible, String tipo_vehiculo,int numero_puertas) {
        super(marca, modelo, anio, velocidadMaxima, tipoCombustible, tipo_vehiculo);
    }

    public int getNumero_puertas() {
        return numero_puertas;
    }

    public void setNumero_puertas(int numero_puertas) {
        this.numero_puertas = numero_puertas;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Automovil{");
        sb.append("numero_puertas=").append(numero_puertas);
        sb.append('}');
        return sb.toString();
    }
}
