public class Arrayunidimensional {
    public static void main(String[] args) {
        
        int[] numeros = new int[5];
        
        
        for (int i = 0; i < 5; i++) {
            numeros[i] = i * 2; 
        }
        
        
        System.out.println("Elementos del array:");
        for (int i = 0; i < 5; i++) {
            System.out.println("Posición " + i + ": " + numeros[i]);
        }
        
        
        int suma = 0;
        for (int i = 0; i < 5; i++) {
            suma += numeros[i];
        }
        double promedio = (double) suma / 5;
        
    
        System.out.println("\nel promedio de los numeros es: " + promedio);
        
        
        System.out.println("el numero en posición 3 es: " + numeros[3]);
    }
}