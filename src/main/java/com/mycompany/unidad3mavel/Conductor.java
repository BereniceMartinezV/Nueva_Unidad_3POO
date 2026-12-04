/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.unidad3mavel;

/**
 *
 * @author vidri
 */
public class Conductor {
    private String NumLicencia;
    private String Nombre;
    private String Domicilio;
    private String Telefono;
    private int Tipo;

    public Conductor(String NumLicencia, String Nombre,
                     String Domicilio, String Telefono, int Tipo) {

        this.NumLicencia = NumLicencia;
        this.Nombre = Nombre;
        this.Domicilio = Domicilio;
        this.Telefono = Telefono;
        this.Tipo = Tipo;
    }

    public float CalcularSueldo() {

        float sueldoMensual = 0;

        switch (Tipo) {

            case 1:
                sueldoMensual = 15000;
                break;

            case 2:
                sueldoMensual = 25000;
                break;

            case 3:
                sueldoMensual = 32000;
                break;

            default:
                System.out.println("Tipo de conductor no valido");
        }

        return sueldoMensual * 12;
    }

    public void imprimir() {

        System.out.println("Numero de licencia: " + NumLicencia);
        System.out.println("Nombre: " + Nombre);
        System.out.println("Domicilio: " + Domicilio);
        System.out.println("Telefono: " + Telefono);
        System.out.println("Tipo: " + Tipo);
    }

}
