import java.util.PriorityQueue;

public class PriorityQueueEjemplo {
    public static void main(String[] args) {
      
        PriorityQueue<Integer> cola = new PriorityQueue<>();
        

        cola.offer(30);
        cola.offer(10);
        cola.offer(20);
        
     System.out.println("Elementos de la cola de prioridad:");
        while (!cola.isEmpty()) {
            System.out.println(cola.poll());
        }
        
       
    }
}