package main;

import modelos.Automovil;
import Services.Servicio;
import modelos.Camion;
import modelos.Motocicleta;

import javax.swing.*;

public class main {
    public static void main(String[] args) {
        Automovil carro=new Automovil();
        Motocicleta moto=new Motocicleta();
        Camion ca=new Camion();
        Servicio servicios=new Servicio();
        String marca,modelo,combustible,tipo_vehiculo,nombre;
        int opcion=0;
        int anio, puertas,numero_ejes;
        double velocidad_maxima=0,cilindrada=0,capacidad_carga=0;
        do{
            opcion=Integer.parseInt(JOptionPane.showInputDialog(null,"====Menu de opciones====\n" +
                    "1. Agregar Automovil\n" +
                    "2. Agregar Motocicletas\n" +
                    "3. Agregar Camiones\n" +
                    "4. Mostrar informacion\n" +
                    "5. Encender vehiculo\n" +
                    "6. Apagar vehiculo\n" +
                    "7. Salir"));
            switch (opcion){
                case 1:
                    marca=JOptionPane.showInputDialog(null,"----Ingrese los datos del automovil------\n" +
                            "Marca: ");
                    modelo=JOptionPane.showInputDialog(null,"Modelo: ");
                    anio=Integer.parseInt(JOptionPane.showInputDialog(null,"Año: "));
                    velocidad_maxima=Double.parseDouble(JOptionPane.showInputDialog(null,"Velocidad maxima: "));
                    combustible=JOptionPane.showInputDialog(null,"Tipo combustible: ");
                    tipo_vehiculo=JOptionPane.showInputDialog(null,"Tipo de vehiculo: ");
                    puertas=Integer.parseInt(JOptionPane.showInputDialog(null,"Numeor puertas: "));
                    carro.setMarca(marca);
                    carro.setModelo(modelo);
                    carro.setAnio(anio);
                    carro.setVelocidadMaxima(velocidad_maxima);
                    carro.setTipoCombustible(combustible);
                    carro.setTipo_vehiculo(tipo_vehiculo);
                    carro.setNumero_puertas(puertas);
                    if(servicios.agregarCarro(marca,modelo,anio,velocidad_maxima,combustible,tipo_vehiculo,puertas)){
                        JOptionPane.showMessageDialog(null,"Automovil agregado con exito");
                    }else {
                        JOptionPane.showMessageDialog(null,"Problemas al agregar");
                    }
                    break;
                case 2:
                    marca=JOptionPane.showInputDialog(null,"----Ingrese los datos de la motocicleta------\n" +
                            "Marca: ");
                    modelo=JOptionPane.showInputDialog(null,"Modelo: ");
                    anio=Integer.parseInt(JOptionPane.showInputDialog(null,"Año: "));
                    velocidad_maxima=Double.parseDouble(JOptionPane.showInputDialog(null,"Velocidad maxima: "));
                    combustible=JOptionPane.showInputDialog(null,"Tipo combustible: ");
                    tipo_vehiculo=JOptionPane.showInputDialog(null,"Tipo de vehiculo: ");

                    moto.setMarca(marca);
                    moto.setModelo(modelo);
                    moto.setAnio(anio);
                    moto.setVelocidadMaxima(velocidad_maxima);
                    moto.setTipoCombustible(combustible);
                    moto.setTipo_vehiculo(tipo_vehiculo);
                    moto.setCilindrada(cilindrada);
                    if(servicios.agregarMotocicleta(marca,modelo,anio,velocidad_maxima,combustible,tipo_vehiculo,cilindrada)){
                        JOptionPane.showMessageDialog(null,"Moto agregada con exito");
                    }else {
                        JOptionPane.showMessageDialog(null,"Problemas al agregar...");
                    }
                    break;
                case 3:
                    marca=JOptionPane.showInputDialog(null,"----Ingrese los datos del camion------\n" +
                            "Marca: ");
                    modelo=JOptionPane.showInputDialog(null,"Modelo: ");
                    anio=Integer.parseInt(JOptionPane.showInputDialog(null,"Año: "));
                    velocidad_maxima=Double.parseDouble(JOptionPane.showInputDialog(null,"Velocidad maxima: "));
                    combustible=JOptionPane.showInputDialog(null,"Tipo combustible: ");
                    tipo_vehiculo=JOptionPane.showInputDialog(null,"Tipo de vehiculo: ");
                    capacidad_carga=Double.parseDouble(JOptionPane.showInputDialog(null,"Capacidad de carga: "));
                    numero_ejes=Integer.parseInt(JOptionPane.showInputDialog(null,"Numero ejes: "));
                    ca.setMarca(marca);
                    ca.setModelo(modelo);
                    ca.setAnio(anio);
                    ca.setVelocidadMaxima(velocidad_maxima);
                    ca.setTipoCombustible(combustible);
                    ca.setTipo_vehiculo(tipo_vehiculo);
                    ca.setCapacidad_carga(capacidad_carga);
                    ca.setNumero_ejes(numero_ejes);
                    if(servicios.agregarCamion(marca,modelo,anio,velocidad_maxima,combustible,tipo_vehiculo,capacidad_carga,numero_ejes)){
                        JOptionPane.showMessageDialog(null,"camion agregado con exito");
                    }else {
                        JOptionPane.showMessageDialog(null,"Problemas al agregar...");
                    }
                    break;
                case 4:
                    nombre=JOptionPane.showInputDialog(null,"Nombre del tipo de vehiculo(automovil/moto/camion): ");
                    servicios.mostrarinfo(nombre);
                    break;
                case 5:
                    nombre=JOptionPane.showInputDialog(null,"Tipo de vehiculo (carro/moto/camion): ");
                    marca=JOptionPane.showInputDialog(null,"Marca: ");
                    modelo=JOptionPane.showInputDialog(null,"Modelo: ");
                    servicios.encenderVehiculo(nombre,marca,modelo);
                    break;
                case 6:
                    nombre=JOptionPane.showInputDialog(null,"Tipo de vehiculo (carro/moto/camion): ");
                    marca=JOptionPane.showInputDialog(null,"Marca: ");
                    modelo=JOptionPane.showInputDialog(null,"Modelo: ");
                    servicios.apagarVehiculo(nombre,marca,modelo);
                    break;
                case 7:
                    JOptionPane.showMessageDialog(null,"Saliendo del sistema...");
                    break;
                default:
                    JOptionPane.showMessageDialog(null,"Opcion no valida");
            }
        }while (opcion!=7);

    }
}
