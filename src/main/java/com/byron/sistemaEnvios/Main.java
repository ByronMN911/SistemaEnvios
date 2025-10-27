package com.byron.sistemaEnvios;
/*
 * Autor: Byron Melo
 * Fecha: 27/10/2025
 * Versión: 1.0
 * Descripción: Clase main que crea objetos PaqueteInternacional, PaqueteNacional y
 * la clase padre Paquete.
 */
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion = 0;

        //bucle do que tiene el menú para seleccionar envío e ingresar datos por teclado
        do {
            System.out.println("\nSeleccione una opción:");
            System.out.println("1. Enviar Paquete Nacional");
            System.out.println("2. Enviar Paquete Internacional");
            System.out.println("3. Salir");
            System.out.print("Opción: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1: {
                    // Paquete Nacional
                    System.out.println("\nIngrese los datos para el Paquete Nacional:");
                    System.out.print("Peso: ");
                    double pesoNacional = scanner.nextDouble();
                    System.out.print("Largo: ");
                    double largoNacional = scanner.nextDouble();
                    System.out.print("Ancho: ");
                    double anchoNacional = scanner.nextDouble();
                    System.out.print("Alto: ");
                    double altoNacional = scanner.nextDouble();
                    scanner.nextLine(); // Para consumir el salto de línea
                    System.out.print("Contenido: ");
                    String contenidoNacional = scanner.nextLine();
                    System.out.print("Zona (COSTA, SIERRA, ORIENTE, GALAPAGOS): ");
                    String zonaNacional = scanner.nextLine();

                    try {
                        PaqueteNacional paqueteNacional = new PaqueteNacional(pesoNacional, largoNacional, anchoNacional, altoNacional, contenidoNacional, zonaNacional);
                        System.out.println("\nResumen Paquete Nacional:");
                        System.out.println(paqueteNacional.resumen());
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error al crear el paquete: " + e.getMessage());
                    }
                    break;
                }

                case 2: {
                    // Paquete Internacional
                    System.out.println("\nIngrese los datos para el Paquete Internacional:");
                    System.out.print("Peso: ");
                    double pesoInternacional = scanner.nextDouble();
                    System.out.print("Largo: ");
                    double largoInternacional = scanner.nextDouble();
                    System.out.print("Ancho: ");
                    double anchoInternacional = scanner.nextDouble();
                    System.out.print("Alto: ");
                    double altoInternacional = scanner.nextDouble();
                    scanner.nextLine(); // Para consumir el salto de línea
                    System.out.print("Contenido: ");
                    String contenidoInternacional = scanner.nextLine();
                    System.out.print("Región (LATAM, NORTH_AMERICA, EUROPE, ASIA, AFRICA, OCEANIA): ");
                    String regionInternacional = scanner.nextLine();

                    try {
                        PaqueteInternacional paqueteInternacional = new PaqueteInternacional(pesoInternacional, largoInternacional, anchoInternacional, altoInternacional, contenidoInternacional, regionInternacional);
                        System.out.println("\nResumen Paquete Internacional:");
                        System.out.println(paqueteInternacional.resumen());
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error al crear el paquete: " + e.getMessage());
                    }
                    break;
                }

                case 3:
                    System.out.println("¡Hasta luego!");
                    break;

                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
                    break;
            }

        } while (opcion != 3);

        scanner.close();
    }
}
