package org.example;
import java.util.Random;
/**
 * Clase que representa un sensor de temperatura específico.
 * Hereda de la clase abstracta Sensor.
 * * @author Diego Dario Figueroa Mejia
 * @version 1.0
 */
public class SensorTemperatura extends Sensor {
    /**
     * Constructor para inicializar un sensor de temperatura.
     * Establece automáticamente la unidad de medida a "°C".
     * * @param modelo Identificador del modelo del sensor.
     */
    private double valorActual;

    public SensorTemperatura(String modelo, String fabricante, double consumoEnergia) {
        // Llama al constructor de Sensor definiendo la unidad de medida "°C"
        super(modelo, fabricante, consumoEnergia, "°C");
    }
    /**
     * Simula la lectura de temperatura.
     * Genera y retorna un valor aleatorio entre 20.0 y 35.0.
     * * @return El valor de temperatura simulado.
     */
    @Override
    public double leerValor() {
        System.out.println("Leyendo temperatura...");
        Random rand = new Random();
        // Genera un valor aleatorio entre 20.0 y 35.0
        this.valorActual = 20.0 + (35.0 - 20.0) * rand.nextDouble();
        return this.valorActual;
    }
}
