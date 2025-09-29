import java.util.LinkedList;
import java.util.Queue;

public class QueueEjemplo {
    public static void main(String[] args) {
        
        Queue<String> cola = new LinkedList<>();
        
    
        cola.offer("Persona1");
        cola.offer("Persona2");
        cola.offer("Persona3");
        
        
        System.out.println("Elementos de la cola (FIFO):");
        while (!cola.isEmpty()) {
            System.out.println(cola.poll());
        }
        
        
    }
}