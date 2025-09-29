import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMapEjemplo {
    public static void main(String[] args) {
     
        ConcurrentHashMap<String, Integer> mapa = new ConcurrentHashMap<>();
        
    
        mapa.put("Producto1", 100);
        mapa.put("Producto2", 200);
        mapa.put("Producto3", 300);
        
        
        System.out.println("Elementos del ConcurrentHashMap:");
        for (String clave : mapa.keySet()) {
            System.out.println("Clave: " + clave + ", Valor: " + mapa.get(clave));
        }
        
        
    }
}