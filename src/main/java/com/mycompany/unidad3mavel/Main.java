/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.unidad3mavel;

/**
 *
 * @author vidri
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        int AñoActual = 2025;

        // CREAR AUTOMOVIL
        Automovil auto = new Automovil(
                "AUTO123",
                "Toyota",
                "Corolla",
                2024,
                350000.0f,
                4,
                "Gasolina"
        );

        // CREAR CONDUCTOR
        Conductor conductor = new Conductor(
                "LIC789",
                "Juan Perez",
                "Calle Ficticia 123, CDMX",
                "55-1234-5678",
                2
        );

        // CREAR CAMION
        Camion camion = new Camion(
                "CAM456",
                "Volvo",
                "FH16",
                2022,
                950000.0f,
                12,
                2,
                conductor
        );

        // RESULTADOS DEL AUTOMOVIL
        System.out.println("===== AUTOMOVIL =====");

        auto.imprimir();

        System.out.printf("Pago base: $%.2f%n",
                (350000.0f * Impuesto.Tasa_Base));

        System.out.printf("Impuesto anual: $%.2f%n",
                auto.PagarImpuestosAnual(AñoActual));


        // RESULTADOS DEL CAMION
        System.out.println("\n===== CAMION =====");

        camion.imprimir();

        System.out.printf("Pago por tonelada: $%.2f%n",
                (12 * 500.0f));

        System.out.printf("Impuesto anual: $%.2f%n",
                camion.PagarImpuestosAnual(AñoActual));


        // RESULTADOS DEL CONDUCTOR
        System.out.println("\n===== CONDUCTOR =====");

        System.out.printf("Sueldo anual: $%.2f%n",
                camion.CalcularSueldoConductor());

        System.out.printf("ISR anual: $%.2f%n",
                camion.CalcularISRConductor());

    }

}
 
    

