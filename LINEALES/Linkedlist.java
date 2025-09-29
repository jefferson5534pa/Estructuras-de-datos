import java.util.LinkedList;

public class Linkedlist {
    public static void main(String[] args) {
    
        LinkedList<Integer> lista = new LinkedList<>();
        
    
        lista.add(10);
        lista.add(20);
        lista.add(30);
        

        System.out.println("Elementos de la lista:");
        for (int num : lista) {
            System.out.println(num);
        }
        
    
    }
}