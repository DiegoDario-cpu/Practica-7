package org.example;
import java.util.Random;
/**
 * Clase que representa un sensor de aceleración de tres ejes.
 * Hereda de la clase abstracta Sensor.
 * * @author Diego Dario Figueroa Mejia
 * @version 1.0
 */
public class SensorAceleracion extends Sensor {
    // Atributos adicionales
    private double valorEjeX;
    private double valorEjeY;
    private double valorEjeZ;

    /**
     * Constructor para inicializar un sensor de aceleración.
     * Establece automáticamente la unidad de medida a "m/s^2".
     * * @param modelo Identificador del modelo del sensor.
     */
    public SensorAceleracion(String modelo, String fabricante, double consumoEnergia) {
        // Llama al constructor de Sensor definiendo la unidad "m/s^2"
        super(modelo, fabricante, consumoEnergia, "m/s^2");
    }

    /**
     * Simula la lectura de aceleración en los tres ejes (X, Y, Z).
     * Muestra las lecturas individuales y calcula la magnitud del vector.
     * * @return La magnitud de la aceleración calculada con la fórmula de distancia tridimensional.
     */
    @Override
    public double leerValor() {
        Random rand = new Random();
        // Generamos valores aleatorios para los 3 ejes
        this.valorEjeX = rand.nextDouble() * 10;
        this.valorEjeY = rand.nextDouble() * 10;
        this.valorEjeZ = rand.nextDouble() * 10;

        // Imprime un mensaje con las 3 lecturas simuladas
        System.out.printf("Leyendo aceleración... [X: %.2f, Y: %.2f, Z: %.2f]\n",
                valorEjeX, valorEjeY, valorEjeZ);

        // Retorna la magnitud calculada con la fórmula
        return Math.sqrt(Math.pow(valorEjeX, 2) + Math.pow(valorEjeY, 2) + Math.pow(valorEjeZ, 2));
    }
}
