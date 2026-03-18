package org.example;
/**
 * Clase base que representa un dispositivo electrónico genérico.
 * Contiene los atributos y comportamientos comunes de todos los dispositivos del sistema.
 * * @author Tu Nombre
 * @version 1.0
 */
public class DispositivoElectronico {
    protected String modelo;
    protected String fabricante;
    protected double consumoEnergia;
    protected boolean encendido;

    public DispositivoElectronico(String modelo, String fabricante, double consumoEnergia) {
        this.modelo = modelo;
        this.fabricante = fabricante;
        this.consumoEnergia = consumoEnergia;
        this.encendido = false; // Por defecto apagado
    }

    public void encender() {
        this.encendido = true;
        System.out.println("Dispositivo " + modelo + " encendido.");
    }

    public void apagar() {
        this.encendido = false;
        System.out.println("Dispositivo " + modelo + " apagado.");
    }

    public String obtenerEstado() {
        String estado = encendido ? "Encendido" : "Apagado";
        return "Modelo: " + modelo + " | Fabricante: " + fabricante + " | Estado: " + estado;
    }
}
