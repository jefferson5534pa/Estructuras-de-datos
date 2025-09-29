import java.util.ArrayDeque;
import java.util.Deque;

public class DequeEjemplo {
    public static void main(String[] args) {
        
        Deque<String> deque = new ArrayDeque<>();
        
        
        deque.addFirst("Inicio1");
        deque.addLast("Fin1");
        deque.addFirst("Inicio2");
        deque.addLast("Fin2");
        
    
        System.out.println("Elementos del deque:");
        for (String elemento : deque) {
            System.out.println(elemento);
        }
        

        System.out.println("\nQuitado del inicio: " + deque.removeFirst());
        System.out.println("Quitado del final: " + deque.removeLast());
        
    
    }
}