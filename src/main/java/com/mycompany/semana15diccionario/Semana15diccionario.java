
package com.mycompany.semana15diccionario;

import java.util.HashMap;

public class Semana15Diccionario{
    public static void main(String[] args) {

        HashMap<String, String> informacion_personal = new HashMap<>();
        
        informacion_personal.put("nombre", "Angelica Salinas");
        informacion_personal.put("ciudad", "Cuenca");
        informacion_personal.put("edad", "28");
        informacion_personal.put("profesion", "estudiante");
        
        
        System.out.print("ciudad original:" + informacion_personal.get("ciudad"));
        informacion_personal.put("ciudad", "cuenca");
        System.out.print("ciudad modificada:" + informacion_personal.get("ciudad"));
     
        if (!informacion_personal.containsKey("telefono")) {
            informacion_personal.put("telefono", "0984010019");
            System.out.print("telefono agregado:" + informacion_personal.get("telefono"));
            informacion_personal.remove("edad");
            
            
            System.out.print("clave 'edad' eliminada.");
            System.out.print("n/diccionario final:");
            for (String key : informacion_personal.keySet()) {
                System.out.print(key + ":" + informacion_personal.get(key) );
            }
        }
    }
}