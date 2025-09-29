import java.util.HashSet;
import java.util.Set;

public class SetEjemplo {
    public static void main(String[] args) {
     
     
        Set<String> conjunto = new HashSet<>();
        
        conjunto.add("Manzana");
        conjunto.add("Banana");
        conjunto.add("Manzana"); 
        conjunto.add("Naranja");
        
     System.out.println("Elementos del conjunto:");
        for (String fruta : conjunto) {
            System.out.println(fruta);
        }
        
         System.out.println("\n¿Contiene 'Banana'? " + conjunto.contains("Banana"));
        
         }
}