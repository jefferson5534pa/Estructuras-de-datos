import java.util.ArrayList;

public class GraphEjemplo {
    public static void main(String[] args) {
        
        ArrayList<ArrayList<Integer>> grafo = new ArrayList<>();
        
      
        for (int i = 0; i < 4; i++) {
            grafo.add(new ArrayList<>());
        }
        
        
        grafo.get(0).add(1); 
        grafo.get(1).add(0); 
        grafo.get(1).add(2); 
        grafo.get(2).add(1); 
        grafo.get(2).add(3); 
        grafo.get(3).add(2); 
        
        
        System.out.println("Conexiones del grafo:");
        for (int i = 0; i < grafo.size(); i++) {
            System.out.print("Nodo " + i + " está conectado a: ");
            for (int vecino : grafo.get(i)) {
                System.out.print(vecino + " ");
            }
            System.out.println();
        }
        
        
    }
}