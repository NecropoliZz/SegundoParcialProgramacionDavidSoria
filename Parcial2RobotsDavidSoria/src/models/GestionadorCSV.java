/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

/**
 *
 * @author necro
 */
public class GestionadorCSV {
    public static void guardar(String archivo, List<? extends Robot> objetos) {
        File f = new File(archivo);
        if (!f.exists()) {
            try {
                f.createNewFile();
            } catch(IOException e) {
                e.printStackTrace();
            }
        }
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo))) {
            for (Robot objeto : objetos) {
                bw.write(objeto.toCSV());
                bw.newLine();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
}
}