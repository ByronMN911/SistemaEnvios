package com.byron.sistemaEnvios;
/*
 * Autor: Byron Melo
 * Fecha: 27/10/2025
 * Versión: 1.0
 * Descripción: Clase concreta que hereda los atributos y métodos de la clase Padre
 * Paquete, tiene 1 atributo específico aparte de los heredados, el cual es de tipo String y se
 * llama region, representa las regiones a las se hace el envío.
 * Esta clase representa los envíos fuera del país
 */
public class PaqueteInternacional extends Paquete {
    private String region;

    // Constructor con validación
    public PaqueteInternacional(double peso, double largo, double ancho, double alto, String contenido, String region) {
        super(peso, largo, ancho, alto, contenido);
        if (peso > 30.0) {
            throw new IllegalArgumentException("Peso máximo permitido es 30 kg");
        }
        if (!region.equals("LATAM") && !region.equals("NORTH_AMERICA") && !region.equals("EUROPE") && !region.equals("ASIA") && !region.equals("AFRICA") && !region.equals("OCEANIA")) {
            throw new IllegalArgumentException("Región inválida");
        }
        this.region = region;
    }

    // Getter
    public String getRegion() {
        return region;
    }

    /* Metodo heredado para calcular el costo del envío
    * No tiene parámetros pero este metodo contiene toda la lógica del negocio
    * para calcular el costo del envío en base a tarifas y aranceles.
     */

    @Override
    public double calcularCosto() {
        double tarifaBase = 10.00 + (2.50 * getPeso());
        double arancel = 0.0;

        /* Arancel se calcula segun el valor de la variable Contenido que heredamos
        *de la clase padre Paquete
        * */
        if (getContenido().equals("DOCUMENTOS")) {
            arancel = 0.0;
        } else if (getContenido().equals("ELECTRONICA")) {
            arancel = 8.00;
        } else if (getContenido().equals("TEXTILES")) {
            arancel = 4.00;
        } else {
            arancel = 6.00;
        }

        /* Este valor de recargo se calcula dependiendo de la región hacia donde
        *se hace el envío
        */
        double recargoRegion = 0.0;
        switch (region) {
            case "LATAM":
                recargoRegion = 5.00;
                break;
            case "EUROPE":
            case "NORTH_AMERICA":
                recargoRegion = 8.00;
                break;
            case "ASIA":
            case "AFRICA":
            case "OCEANIA":
                recargoRegion = 12.00;
                break;
        }

        /*Sumar el recargo volumétrico el cual se calcula mediante el metodo heredado
        *de la clase padre Paquete que nos permite insertar una tarifa con base al volumen
        *del paquete
         */
        double costoFinal = tarifaBase + arancel + recargoRegion + recargoVolumetrico();
        return costoFinal;
    }
}
