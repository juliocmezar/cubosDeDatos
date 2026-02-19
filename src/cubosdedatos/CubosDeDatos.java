
package cubosdedatos;
import prueba.imprime;


public class CubosDeDatos {

    public static void main(String[] args) {
        int[][][] cubo2 = {
            { {1, 2, 3}, {4, 5, 6}, {7,8,9}},
            { {10, 11, 12}, {13, 14, 15}, {16, 17, 18} },
            { {19, 20, 21}, {22,23,24}, {26,27,28} }
        };
        
imprime p=new imprime();
p.funcion();
   
        int[][][] cubo1=new int[3][4][4];
        int[][][] cubo = {
            { {1, 2, 3}, {4, 5, 6} },     // Matriz 0
            { {7, 8, 9}, {10, 11, 12} },   // Matriz 1
            { {7, 8, 9}, {10, 11, 12} }    // Matriz 2
        };


        for (int i = 0; i < cubo.length; i++) {
            System.out.println("Matriz " + i + ":");
            for (int j = 0; j < cubo[i].length; j++) {
                for (int k = 0; k < cubo[i][j].length; k++) {
                    System.out.print(cubo[i][j][k] + " ");
                }
                System.out.println(); // Salto de línea por cada fila
            }
            System.out.println(); // Salto de línea por cada matriz
        }
    }
    
}
