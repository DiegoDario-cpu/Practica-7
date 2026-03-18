package org.example;
/**
 * Clase abstracta que representa un sensor genérico.
 * Hereda de DispositivoElectronico y define el comportamiento base para cualquier sensor.
 * * @author Diego Dario Figueroa Mejia
 * @version 1.0
 */
public abstract class Sensor extends DispositivoElectronico {
        protected String unidadMedida;
        protected boolean estaCalibrado;
    /**
     * Constructor para inicializar un nuevo sensor.
     * * @param modelo Identificador del modelo del sensor.
     */
        public Sensor(String modelo, String fabricante, double consumoEnergia, String unidadMedida) {
            super(modelo, fabricante, consumoEnergia);
            this.unidadMedida = unidadMedida;
            this.estaCalibrado = false;
        }
    /**
     * Simula el proceso de calibración del sensor.
     * Cambia el estado de calibración a verdadero y muestra un mensaje.
     */
        public void calibrar() {
            this.estaCalibrado = true;
            System.out.println("El sensor " + modelo + " ha sido calibrado.");
        }

    /**
     * Método abstracto que define la operación principal de lectura del sensor.
     * Cada tipo de sensor específico debe implementar su propia forma de leer un valor.
     * * @return El valor leído por el sensor en formato decimal (double).
     */
        public abstract double leerValor();
    }

