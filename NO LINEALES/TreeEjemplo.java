public class TreeEjemplo {
   
    static class Nodo {
        int dato;
        Nodo izquierda, derecha;
        
        public Nodo(int dato) {
            this.dato = dato;
            izquierda = derecha = null;
        }
    }
    
    public static void main(String[] args) {
    
        Nodo raiz = new Nodo(1);
        raiz.izquierda = new Nodo(2);
        raiz.derecha = new Nodo(3);
        raiz.izquierda.izquierda = new Nodo(4);
        raiz.izquierda.derecha = new Nodo(5);
        
      
        System.out.println("Árbol binario (raíz e hijos):");
        System.out.println("Raíz: " + raiz.dato);
        System.out.println("Hijo izquierdo: " + raiz.izquierda.dato);
        System.out.println("Hijo derecho: " + raiz.derecha.dato);
        System.out.println("Hijo izquierdo de 2: " + raiz.izquierda.izquierda.dato);
        System.out.println("Hijo derecho de 2: " + raiz.izquierda.derecha.dato);
        

    }
}