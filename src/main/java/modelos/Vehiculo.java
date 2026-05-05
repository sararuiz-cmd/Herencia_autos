package modelos;

import javax.swing.*;

public class Vehiculo {
    private String marca;
    private String modelo;
    private int anio;
    private double velocidadMaxima;
    private String tipoCombustible;
    private String tipo_vehiculo;

    public Vehiculo() {
    }

    public Vehiculo(String marca, String modelo, int anio, double velocidadMaxima,String tipoCombustible,String tipo_vehiculo) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.velocidadMaxima = velocidadMaxima;
        this.tipoCombustible=tipoCombustible;
        this.tipo_vehiculo=tipo_vehiculo;

    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public double getVelocidadMaxima() {
        return velocidadMaxima;
    }

    public String getTipoCombustible() {
        return tipoCombustible;
    }

    public void setTipoCombustible(String tipoCombustible) {
        this.tipoCombustible = tipoCombustible;
    }

    public void setVelocidadMaxima(double velocidadMaxima) {
        this.velocidadMaxima = velocidadMaxima;
    }

    public String getTipo_vehiculo() {
        return tipo_vehiculo;
    }

    public void setTipo_vehiculo(String tipo_vehiculo) {
        this.tipo_vehiculo = tipo_vehiculo;
    }


    public boolean encenderVehiculo(){
        JOptionPane.showMessageDialog(null,"EL vehiculo esta encendido");
        return true;
    }
    public boolean apagarVehiculo(){
        JOptionPane.showMessageDialog(null,"Vehiculo esta apagado");
        return false;
    }
    public void mostrarInformacion(){
        StringBuilder sb=new StringBuilder();
        sb.append("Marca: "+getMarca()+"\nModelo: "+getModelo()+"\nAño: "+getAnio()+"\nVelocidad MAX: "+getVelocidadMaxima()+"\nTipo de combustible: "+getTipoCombustible()+"\nTipo vehiculo: "+getTipo_vehiculo()).append("\n");
        JOptionPane.showMessageDialog(null,"====Informacion===\n" +
        sb);
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Vehiculo{");
        sb.append("marca='").append(marca).append('\'');
        sb.append(", modelo='").append(modelo).append('\'');
        sb.append(", anio=").append(anio);
        sb.append(", velocidadMaxima=").append(velocidadMaxima);
        sb.append(", tipoCombustible='").append(tipoCombustible).append('\'');
        sb.append(", tipo_vehiculo='").append(tipo_vehiculo).append('\'');
        sb.append('}');
        return sb.toString();
    }
}
