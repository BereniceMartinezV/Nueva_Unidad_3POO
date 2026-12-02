/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.unidad3mavel;

/**
 *
 * @author vidri
 */
import java.text.DecimalFormat;
public class Terreno {
    private int numLote;
    private float ancho;
    private float largo;

    // Constructor por omision
    public Terreno(){
        this.numLote = 0;
        this.ancho = 0.0f;
        this.largo = 0.0f;
    }

    // Constructor por argumento
    public Terreno(int numLote, float ancho, float largo){
        this.numLote = numLote;
        this.ancho = ancho;
        this.largo = largo;
    }

    // Constructor por copia
    public Terreno(Terreno x){
        this.numLote = x.numLote;
        this.ancho = x.ancho;
        this.largo = x.largo;
    }

    // Metodos set/get
    public void setNumLote(int numLote){
        this.numLote = numLote;
    }

    public int getNumLote(){
        return this.numLote;
    }

    public void setAncho(float ancho){
        this.ancho = ancho;
    }

    public float getAncho(){
        return this.ancho;
    }

    public void setLargo(float largo){
        this.largo = largo;
    }

    public float getLargo(){
        return this.largo;
    }

    // Metodo de comportamiento
    public float calcularPerimetro(){
        float perimetro = 0.0f;
        perimetro = this.ancho * 2 + this.largo * 2;
        return perimetro;
    }

    public float calcularArea(){
        float area = 0.0f;
        area = this.ancho * this.largo;
        return area;
    }

    // Imprimir datos
    public void imprimir(){
        DecimalFormat df = new DecimalFormat("0.00");
        System.out.println("Num. Lote: " + this.numLote);
        System.out.println("Ancho: " + df.format(this.ancho));
        System.out.println("Largo: " + df.format(this.largo));
        System.out.println("Area: " + df.format(this.calcularArea()));
        System.out.println("Perimetro: " + df.format(this.calcularPerimetro()));
    }
}
