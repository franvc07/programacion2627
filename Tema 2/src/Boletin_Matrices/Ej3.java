package Boletin_Matrices;
//Crea un metodo que reciba una matriz e imprima, en una sola línea, los elementos de la
//misma, leídos por filas:
//1 3 5 --> La salida es: 1 3 5 0 2 7
//0 2 7


public class Ej3 {

    static void main(String[] args) {
        int [][] matriz = {{1, 1, 1, 1, 1}, {3, 3, 3, 3, 3}, {7, 7, 7, 7, 7}};
        imprimirMatriz(matriz);
    }


    public static void imprimirMatriz (int [][] matriz) {
        for (int fila = 0; fila < matriz.length; fila++) {
            for (int columna = 0; columna < matriz[fila].length; columna++) {
                System.out.print(matriz [fila][columna]);
            }
        }
    }
}
