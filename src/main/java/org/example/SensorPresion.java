package org.example;
import java.util.Random;
/**
 * Clase que representa un sensor de presión atmosférica específico.
 * Hereda de la clase abstracta Sensor.
 * * @author Diego Dario Figueroa Mejia
 * @version 1.0
 */
public class SensorPresion extends Sensor {

    private double valorActual;
    /**
     * Constructor para inicializar un sensor de presión.
     * Establece automáticamente la unidad de medida a "hPa".
     * * @param modelo Identificador del modelo del sensor.
     */
    public SensorPresion(String modelo, String fabricante, double consumoEnergia) {
        // Llama al constructor de Sensor definiendo la unidad "hPa"
        super(modelo, fabricante, consumoEnergia, "hPa");
    }
    /**
     * Simula la lectura de presión atmosférica.
     * Genera y retorna un valor aleatorio entre 900.0 y 1100.0.
     * * @return El valor de presión simulado.
     */
    @Override
    public double leerValor() {
        System.out.println("Leyendo presión atmosférica...");
        Random rand = new Random();
        this.valorActual = 900.0 + (1100.0 - 900.0) * rand.nextDouble();
        return this.valorActual;
    }
}
