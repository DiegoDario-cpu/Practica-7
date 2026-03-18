package org.example;
import java.util.ArrayList;
/**
 * Clase principal que ejecuta el Sistema de Monitoreo de Hardware Distribuido.
 * Demuestra el uso de herencia y polimorfismo mediante una colección de sensores.
 * * @author Diego Dario Figueroa Mejia
 * @version 1.0
 */
public class SistemaMonitoreo {
    /**
     * Método principal (punto de entrada) del programa.
     * Crea los sensores, los almacena en una lista y procesa sus lecturas utilizando polimorfismo.
     * * @param args Argumentos de la línea de comandos (no utilizados en este programa).
     */
    public static void main(String[] args) {

        ArrayList<Sensor> listaSensores = new ArrayList<>();


        // Sensores de Temperatura
        listaSensores.add(new SensorTemperatura("TEMP-A", "DiegoCorp", 1.2));
        listaSensores.add(new SensorTemperatura("TEMP-B", "DiegoCorp", 1.2));

        // Sensores de Presión
        listaSensores.add(new SensorPresion("PRESION-X", "DiegoCorp", 2.5));
        listaSensores.add(new SensorPresion("PRESION-Y", "DiegoCorp", 2.5));

        // Sensores de Aceleración
        listaSensores.add(new SensorAceleracion("ACE-1", "DiegoCorp", 3.0));
        listaSensores.add(new SensorAceleracion("ACE-2", "DiegoCorp", 3.0));

        System.out.println("--- INICIANDO SISTEMA DE MONITOREO DE HARDWARE DISTRIBUIDO ---");


        for (Sensor sensor : listaSensores) {
            System.out.println("\n--------------------------------------------------");
            System.out.println(sensor.obtenerEstado());

            sensor.encender();
            sensor.calibrar();

            double lectura = sensor.leerValor();


            System.out.printf("Resultado de la medición: %.2f %s\n", lectura, sensor.unidadMedida);
        }

        System.out.println("\n");
        System.out.println("--- FIN DEL MONITOREO ---");
    }
}