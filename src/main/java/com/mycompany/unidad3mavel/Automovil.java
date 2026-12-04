/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.unidad3mavel;

/**
 *
 * @author vidri
 */
public class Automovil extends Vehiculo{

    private int NumPuertas;
    private String TipoCombustible;

    public Automovil(String Serie, String Marca,
                     String Modelo, int Ano, float Precio,
                     int NumPuertas, String TipoCombustible) {

        super(Serie, Marca, Modelo, Ano, Precio);

        this.NumPuertas = NumPuertas;
        this.TipoCombustible = TipoCombustible;
    }

    @Override
    public float PagarImpuestosAnual(int AnoActual) {

        float PagoBase = Precio * Tasa_Base;
        int antiguedad = getAntiguedad(AnoActual);

        if (antiguedad < 3) {
            return PagoBase * 0.10f;
        } else {
            return PagoBase * 0.02f;
        }
    }

    @Override
    public void imprimir() {

        super.imprimir();

        System.out.println("Numero de puertas: " + NumPuertas);
        System.out.println("Tipo de combustible: " + TipoCombustible);
    }
}
