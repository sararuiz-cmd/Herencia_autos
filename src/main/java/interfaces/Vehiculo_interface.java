package interfaces;

public interface Vehiculo_interface {
    boolean agregarCarro(String marca, String modelo, int anio, double velocidadMaxima, String tipoCombustible, String tipo_vehiculo,int numero_puertas);
    boolean agregarMotocicleta(String marca, String modelo, int anio, double velocidadMaxima, String tipoCombustible, String tipo_vehiculo, double cilindrada);
    boolean agregarCamion(String marca, String modelo, int anio, double velocidadMaxima, String tipoCombustible, String tipo_vehiculo, double capacidad_carga, int numero_ejes);
    boolean encenderVehiculo(String nombre,String marca,String modelo);
    boolean apagarVehiculo(String nombre,String marca,String modelo);
    void mostrarinfo(String vehiculo);
}
