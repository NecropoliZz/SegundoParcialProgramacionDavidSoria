/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author necro
 */
public abstract class Robot {
    protected String nombre;
    protected int ValorEnergia;
    protected int NumeroSerie;

    public Robot(String nombre, int ValorEnergia, int NumeroSerie) {
        this.nombre = nombre;
        this.ValorEnergia = ValorEnergia;
        this.NumeroSerie = NumeroSerie;
    }

    public Robot() {
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getValorEnergia() {
        return ValorEnergia;
    }

    public void setValorEnergia(int ValorEnergia) {
        this.ValorEnergia = ValorEnergia;
    }

    public int getNumeroSerie() {
        return NumeroSerie;
    }

    public void setNumeroSerie(int NumeroSerie) {
        this.NumeroSerie = NumeroSerie;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 13 * hash + this.NumeroSerie;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof Robot)) {
            return false;
        }
        final Robot other = (Robot) obj;
        return this.NumeroSerie == other.NumeroSerie;
    }

    @Override
    public String toString() {
        return  "nombre = " + nombre + ", ValorEnergia = " + ValorEnergia + ", NumeroSerie = " + NumeroSerie + ", ";
    }
    
    public abstract String toCSV();
}
