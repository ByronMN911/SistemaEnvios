package com.byron.sistemaEnvios;
/*
 * Autor: Byron Melo
 * Fecha: 27/10/2025
 * Versión: 1.0
 * Descripción: Clase Concreta que hereda de la clase padre Paquete, tiene
 * 1 nuevo atributo tipo String llamado Zona, esta clase permite calcular
 * el cost del envío nacional en Ecuador, es decir en las diferentes regiones que son
 * Sierra, Costa, Oriente y Galápagos.
 */

public class PaqueteNacional extends Paquete {
    private String zona;

    // Constructor con validación
    public PaqueteNacional(double peso, double largo, double ancho, double alto, String contenido, String zona) {
        super(peso, largo, ancho, alto, contenido);
        if (!zona.equals("COSTA") && !zona.equals("SIERRA") && !zona.equals("ORIENTE") && !zona.equals("GALAPAGOS"))
            throw new IllegalArgumentException("Zona inválida");
        this.zona = zona;
    }

    // Getter
    public String getZona() {
        return zona;
    }

    /*
    *Sobreescribimos el metodo heredado de la clase padre Paquete el cual tiene una lógica
    * propia diferente de la otra clase hija PaqueteInternacional
     */
    @Override
    public double calcularCosto() {
        double tarifaBase = 3.00 + (1.20 * getPeso());
        double recargoZona = 0.0;

        // Calculamos el valor a imputar dependiendo la zona del envío
        if (zona.equals("ORIENTE")) {
            recargoZona = 2.00;
        } else if (zona.equals("GALAPAGOS")) {
            recargoZona = 6.00;
        }

        // Sumar el recargo volumétrico
        double costoFinal = tarifaBase + recargoZona + recargoVolumetrico();
        return costoFinal;
    }
}
