/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.unidad3mavel;

/**
 *
 * @author vidri
 */
public class Camion extends Vehiculo{

    private int ToneladasCarga;
    private int NumEjes;
    private Conductor Conductor;

    public Camion(String Serie, String Marca,
                  String Modelo, int Año, float Precio,
                  int ToneladasCarga, int NumEjes,
                  Conductor Conductor) {

        super(Serie, Marca, Modelo, Año, Precio);

        this.ToneladasCarga = ToneladasCarga;
        this.NumEjes = NumEjes;
        this.Conductor = Conductor;
    }

    @Override
    public float PagarImpuestosAnual(int AñoActual) {

        int antiguedad = getAntiguedad(AñoActual);

        if (antiguedad <= 3) {
            return ToneladasCarga * 500.0f;
        } else {
            return Precio * Tasa_Base;
        }
    }

    public float CalcularSueldoConductor() {
        return Conductor.CalcularSueldo();
    }

    public float CalcularISRConductor() {
        return CalcularSueldoConductor() * 0.16f;
    }

    @Override
    public void imprimir() {

        super.imprimir();

        System.out.println("Toneladas de carga: " + ToneladasCarga);
        System.out.println("Numero de ejes: " + NumEjes);

        System.out.println("\n--- Conductor asignado ---");

        Conductor.imprimir();
    }
}

