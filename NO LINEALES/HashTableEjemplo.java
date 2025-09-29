import java.util.Hashtable;

public class HashTableEjemplo {
    public static void main(String[] args) {
   
        Hashtable<String, String> tabla = new Hashtable<>();
        
     
        tabla.put("Clave1", "Valor1");
        tabla.put("Clave2", "Valor2");
        tabla.put("Clave3", "Valor3");

        System.out.println("Elementos de la HashTable:");
        for (String clave : tabla.keySet()) {
            System.out.println("Clave: " + clave + ", Valor: " + tabla.get(clave));
        }
        

    }
}