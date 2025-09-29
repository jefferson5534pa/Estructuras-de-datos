public class ArrayBidimensional {
    public static void main(String[] args) {
        
        int[][] array2 = new int[3][4];
        
        
        int numeros = 1;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                array2[i][j] = numeros;
                numeros++;
            }
        }
        
     System.out.println("Array bidimensional:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(array2[i][j] + " ");
            }
            System.out.println(); 
        }
        
       int suma = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                suma += array2[i][j];
            }
        }
        
      System.out.println("\nLa suma de todos los numeros es: " + suma);
        
         System.out.println("el numero en fila 1, columna 2: " + array2[1][2]);
    }
}