/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author necro
 */
public class RobotDomestico extends Robot {
    private int cantidadTareas;

    public RobotDomestico(int cantidadTareas, String nombre, int ValorEnergia, int NumeroSerie) {
        super(nombre, ValorEnergia, NumeroSerie);
        this.cantidadTareas = cantidadTareas;
    }

    public int getCantidadTareas() {
        return cantidadTareas;
    }

    public void setCantidadTareas(int cantidadTareas) {
        this.cantidadTareas = cantidadTareas;
    }

    @Override
    public String toString() {
        return "RobotDomestico(" + super.toString() + "cantidadTareas = " + cantidadTareas + ')';
    } 
   
     @Override
    public String toCSV() {
        return "ROBOT_DOMESTICO;" + nombre + ";" + ValorEnergia + ";" + NumeroSerie + ";" + cantidadTareas;
    }
     public static RobotDomestico fromCSV(String linea) {
        String[] partes = linea.split(";");
        String nombre = partes[1];
        int valorEnergia = Integer.parseInt(partes[2]);
        int numeroSerie = Integer.parseInt(partes[3]);
        int cantidadTareas = Integer.parseInt(partes[4]);
        return new RobotDomestico(cantidadTareas, nombre, valorEnergia, numeroSerie);
    }
}
