import java.util.HashMap;
import java.util.Map;

public class MapEjemplo {
    public static void main(String[] args) {
       
        Map<String, Integer> mapa = new HashMap<>();
        
     
        mapa.put("Ana", 25);
        mapa.put("Luis", 30);
        mapa.put("María", 28);
        
        System.out.println("Elementos del mapa:");
        for (Map.Entry<String, Integer> entrada : mapa.entrySet()) {
            System.out.println("Nombre: " + entrada.getKey() + ", Edad: " + entrada.getValue());
        }
        
        System.out.println("\nEdad de Luis: " + mapa.get("Luis"));
        
    }
}