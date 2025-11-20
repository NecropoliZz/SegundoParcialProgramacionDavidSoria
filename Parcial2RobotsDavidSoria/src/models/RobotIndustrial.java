/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author necro
 */
public class RobotIndustrial extends Robot {
    private double CapacidadCarga;

    public RobotIndustrial(double CapacidadCarga, String nombre, int ValorEnergia, int NumeroSerie) {
        super(nombre, ValorEnergia, NumeroSerie);
        this.CapacidadCarga = CapacidadCarga;
    }

    public double getCapacidadCarga() {
        return CapacidadCarga;
    }

    public void setCapacidadCarga(double CapacidadCarga) {
        this.CapacidadCarga = CapacidadCarga;
    }

    @Override
    public String toString() {
        return "RobotIndustrial(" + super.toString() + "CapacidadCarga = " + CapacidadCarga + ')';
    }
    
    @Override
    public String toCSV() {
        return "ROBOT_INDUSTRIAL;" + nombre + ";" + ValorEnergia + ";" + NumeroSerie + ";" + CapacidadCarga;
    }
    
    public static RobotIndustrial fromCSV(String linea) {
        String[] partes = linea.split(";");
        String nombre = partes[1];
        int valorEnergia = Integer.parseInt(partes[2]);
        int numeroSerie = Integer.parseInt(partes[3]);
        double capacidadCarga = Double.parseDouble(partes[4]);
        return new RobotIndustrial(capacidadCarga, nombre, valorEnergia, numeroSerie);
    }
    
}
