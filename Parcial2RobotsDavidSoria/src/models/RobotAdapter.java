/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;

/**
 *
 * @author necro
 */
public class RobotAdapter implements JsonSerializer<Robot>, JsonDeserializer<Robot> {
    @Override
public JsonElement serialize(Robot src, Type typeOfSrc, JsonSerializationContext context) {
    System.out.println("SErializando con adapter: " + src.getClass().getSimpleName());
    JsonObject obj = context.serialize(src).getAsJsonObject();
    obj.addProperty("type", src.getClass().getSimpleName());
    return obj;
}


    @Override
    public Robot deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context)
            throws JsonParseException {

        JsonObject obj = json.getAsJsonObject();
        String type = obj.get("type").getAsString();

        switch (type) {
            case "RobotDomestico":
                return context.deserialize(obj, RobotDomestico.class);
            case "RobotIndustrial":
                return context.deserialize(obj, RobotIndustrial.class);
            default:
                throw new JsonParseException("Tipo desconocido: " + type);
        }
    }
}


