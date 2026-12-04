/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.unidad3mavel;

/**
 *
 * @author vidri
 */
public class Vehiculo  implements Imprimible, Impuesto{

    protected String Serie;
    protected String Marca;
    protected String Modelo;
    protected int Año;
    protected float Precio;

    public Vehiculo(String Serie, String Marca,
                    String Modelo, int Ano, float Precio) {

        this.Serie = Serie;
        this.Marca = Marca;
        this.Modelo = Modelo;
        this.Año = Año;
        this.Precio = Precio;
    }

    public int getAntiguedad(int anoActual) {
        return anoActual - Año;
    }

    @Override
    public float PagarImpuestosAnual(int AnoActual) {
        return 0;
    }

    @Override
    public void imprimir() {
        System.out.println("Serie: " + Serie);
        System.out.println("Marca: " + Marca);
        System.out.println("Modelo: " + Modelo);
        System.out.println("Año: " + Año);
        System.out.println("Precio: $" + Precio);
    }

}
