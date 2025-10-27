package com.byron.sistemaEnvios;

/*
 * Autor: Byron Melo
 * Fecha: 27/10/2025
 * Versión: 1.0
 * Descripción: Clase base abstracta para envíos de paquetes, es la plantilla de las clases hijas
 * la cual tiene atributos y métodos abstractos.
 */

public abstract class Paquete {
    private double peso;
    private double largo;
    private double ancho;
    private double alto;
    private String contenido;

    // Constructor con validación
    public Paquete(double peso, double largo, double ancho, double alto, String contenido) {
        if (peso < 0.01 || peso > 50.0)
            throw new IllegalArgumentException("Peso fuera de rango (0.01 - 50.0 kg)");
        if (largo < 1 || largo > 200)
            throw new IllegalArgumentException("Largo fuera de rango (1 - 200 cm)");
        if (ancho < 1 || ancho > 200)
            throw new IllegalArgumentException("Ancho fuera de rango (1 - 200 cm)");
        if (alto < 1 || alto > 200)
            throw new IllegalArgumentException("Alto fuera de rango (1 - 200 cm)");
        if (contenido == null || contenido.trim().isEmpty())
            throw new IllegalArgumentException("El contenido no puede ser nulo o vacío");

        this.peso = peso;
        this.largo = largo;
        this.ancho = ancho;
        this.alto = alto;
        this.contenido = contenido;
    }

    // Getters
    public double getPeso() {
        return peso; }
    public double getLargo() {
        return largo; }
    public double getAncho() {
        return ancho; }
    public double getAlto() {
        return alto; }
    public String getContenido() {
        return contenido; }

    // setters
    // Setter para el peso con validación
    public void setPeso(double peso) {
        if (peso < 0.01 || peso > 50.0)
            throw new IllegalArgumentException("Peso fuera de rango (0.01 - 50.0 kg)");
        this.peso = peso;
    }
    public void setAlto(double alto) {
        this.alto = alto;
    }

    public void setAncho(double ancho) {
        this.ancho = ancho;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public void setLargo(double largo) {
        this.largo = largo;
    }

    // Cálculo del volumen
    public final double volumenLitros() {
        return (largo * ancho * alto) / 1000.0;
    }

    // Recargo por volumen
    protected double recargoVolumetrico() {
        return volumenLitros() > 100.0 ? 5.0 : 0.0;
    }

    // Metodo abstracto
    public abstract double calcularCosto();

    //Imprime los resultados del envío
    public String resumen() {
        return "Tipo: " + this.getClass().getSimpleName() +
                " | Peso: " + String.format("%.2f", peso) + " kg" +
                " | Volumen: " + String.format("%.2f", volumenLitros()) + " L" +
                " | Costo total: $" + String.format("%.2f", calcularCosto());
    }

}
