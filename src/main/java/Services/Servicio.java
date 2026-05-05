package Services;

import interfaces.Vehiculo_interface;
import modelos.Automovil;
import modelos.Camion;
import modelos.Motocicleta;

import java.util.ArrayList;
import java.util.List;

public class Servicio implements Vehiculo_interface {
    List<Motocicleta>motos=new ArrayList<>();
    List<Automovil>carros=new ArrayList<>();
    List<Camion>camiones=new ArrayList<>();
    @Override
    public boolean agregarCarro(String marca, String modelo, int anio, double velocidadMaxima, String tipoCombustible, String tipo_vehiculo, int numero_puertas) {
        carros.add(new Automovil(marca,modelo,anio,velocidadMaxima,tipoCombustible,tipo_vehiculo,numero_puertas));
        return true;
    }

    @Override
    public boolean agregarMotocicleta(String marca, String modelo, int anio, double velocidadMaxima, String tipoCombustible, String tipo_vehiculo, double cilindrada) {
        motos.add(new Motocicleta(marca,modelo,anio,velocidadMaxima,tipoCombustible,tipo_vehiculo,cilindrada));
        return true;
    }

    @Override
    public boolean agregarCamion(String marca, String modelo, int anio, double velocidadMaxima, String tipoCombustible, String tipo_vehiculo, double capacidad_carga, int numero_ejes) {
        camiones.add(new Camion(marca,modelo,anio,velocidadMaxima,tipoCombustible,tipo_vehiculo,capacidad_carga,numero_ejes));
        return true;
    }

    @Override
    public boolean encenderVehiculo(String nombre, String marca, String modelo) {
        if(nombre.equalsIgnoreCase("carro")){
            for(Automovil carro:carros){
                if(carro.getMarca().equalsIgnoreCase(marca)&&carro.getModelo().equalsIgnoreCase(modelo)){
                    carro.encenderVehiculo();
                }
            }
        } else if (nombre.equalsIgnoreCase("moto")) {
            for(Motocicleta moto:motos){
                if(moto.getMarca().equalsIgnoreCase(marca)&&moto.getModelo().equalsIgnoreCase(modelo)){
                    moto.encenderVehiculo();
                }
            }
        } else if (nombre.equalsIgnoreCase("camion")) {
            for(Camion camion1:camiones){
                if(camion1.getMarca().equalsIgnoreCase(marca)&&camion1.getModelo().equalsIgnoreCase(modelo)){
                    camion1.encenderVehiculo();
                }
            }
        }
        return true;

    }

    @Override
    public boolean apagarVehiculo(String nombre, String marca, String modelo) {
        if(nombre.equalsIgnoreCase("carro")){
            for(Automovil carro:carros){
                if(carro.getMarca().equalsIgnoreCase(marca)&&carro.getModelo().equalsIgnoreCase(modelo)){
                    carro.apagarVehiculo();
                }
            }
        } else if (nombre.equalsIgnoreCase("moto")) {
            for(Motocicleta moto:motos){
                if(moto.getMarca().equalsIgnoreCase(marca)&&moto.getModelo().equalsIgnoreCase(modelo)){
                    moto.apagarVehiculo();
                }
            }
        } else if (nombre.equalsIgnoreCase("camion")) {
            for(Camion camion1:camiones){
                if(camion1.getMarca().equalsIgnoreCase(marca)&&camion1.getModelo().equalsIgnoreCase(modelo)){
                    camion1.apagarVehiculo();
                }
            }
        }
        return true;
    }

    @Override
    public void mostrarinfo(String vehiculo) {
        if(vehiculo.equalsIgnoreCase("automovil")){
            for(Automovil carro:carros){
                carro.mostrarInformacion();
            }
        }else if(vehiculo.equalsIgnoreCase("moto")){
            for(Motocicleta moto:motos){
                moto.mostrarInformacion();
            }
        }else if(vehiculo.equalsIgnoreCase("camion")){
            for(Camion camion1:camiones){
                camion1.mostrarInformacion();
            }
        }
    }
}
