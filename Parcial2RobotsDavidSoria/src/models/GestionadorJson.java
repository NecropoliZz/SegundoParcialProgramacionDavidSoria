/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author necro
 */
public class GestionadorJson {
    private static final Gson gson = new GsonBuilder()
        .registerTypeAdapter(Robot.class, new RobotAdapter())
        .create();;
    
    public static <T> List<T> leerLista(String ruta, Class<T> tipoClase) {
        File f = new File(ruta);
        if (!f.exists()) {
           try{
               f.createNewFile();
               System.out.println("archivo creado con exito");
        } catch(IOException e){
            e.getMessage();
        }
        }
        if(f.length() == 0){
            return new ArrayList<>();
        }

        try (Reader reader = new FileReader(ruta)) {
            Type tipoLista = TypeToken.getParameterized(List.class, tipoClase).getType();
            System.out.println("LEctura exitosa list");
            return gson.fromJson(reader, tipoLista);
        } catch (IOException e) {
            System.err.println("Error leyendo " + ruta + ": " + e.getMessage());
            return new ArrayList<>();
        }
    }

   
    public static <T> void guardarLista(String ruta, List<T> lista) {
        try (Writer writer = new FileWriter(ruta)) {
            Type tipoLista = new TypeToken<List<Robot>>(){}.getType();
            System.out.println("guardado exitoso list");
            gson.toJson(lista,tipoLista,writer);
        } catch (IOException e) {
            System.err.println("Error guardando " + ruta + ": " + e.getMessage());
        }
    }
}
