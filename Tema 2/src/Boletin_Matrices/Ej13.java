package Boletin_Matrices;

//Crea un método que transforme una matriz CUADRADA (tienes que realizar dicha
//comprobación) que recibe por parámetro, en otra, que debe ser su reflejo en diagonal (de
//abajo a la derecha a arriba a la izquierda):
//1 2 3 4 5               4 7 5 0 5
//6 7 8 9 0               5 6 4 9 4
//3 2 1 4 5     -->       8 8 1 8 3
//9 5 8 6 7               9 5 2 7 2
//0 9 8 5 4               0 9 3 6 1

public class Ej13 {

    public static void main(String[] args) {

        // Creamos la matriz original
        int[][] matriz = {
                {1, 2, 3, 4, 5},
                {6, 7, 8, 9, 0},
                {3, 2, 1, 4, 5},
                {9, 5, 8, 6, 7},
                {0, 9, 8, 5, 4}
        };

        // Llamamos al método y guardamos la matriz reflejada que devuelve
        int[][] reflejo = reflejarDiagonalSecundaria(matriz);

        // Comprobamos si la matriz no es cuadrada
        if (reflejo == null) {
            System.out.println("La matriz no es cuadrada.");
        } else {

            // Si es cuadrada, mostramos la matriz reflejada
            System.out.println("Matriz reflejada:");

            // Recorremos las filas de la matriz reflejada
            for (int i = 0; i < reflejo.length; i++) {

                // Recorremos las columnas de cada fila
                for (int j = 0; j < reflejo[i].length; j++) {

                    // Imprimimos cada elemento seguido de un espacio
                    System.out.print(reflejo[i][j] + " ");
                }

                // Saltamos a la siguiente línea al terminar una fila
                System.out.println();
            }
        }

    }

    // Método que recibe una matriz y devuelve su reflejo respecto a la diagonal secundaria
    static int[][] reflejarDiagonalSecundaria(int[][] matriz) {

        // Comprobamos si la matriz tiene el mismo número de filas que de columnas
        // Si no es cuadrada, devolvemos null
        if (matriz.length != matriz[0].length) {
            return null;
        }

        // Creamos una nueva matriz con las mismas dimensiones que la original
        int[][] reflejo = new int[matriz.length][matriz.length];

        // Recorremos todas las filas de la matriz original
        for (int i = 0; i < matriz.length; i++) {

            // Recorremos todas las columnas de cada fila
            for (int j = 0; j < matriz[i].length; j++) {

                // Colocamos el elemento en su posición reflejada
                // Invertimos los índices para reflejar respecto a la diagonal secundaria
                reflejo[matriz.length - 1 - j][matriz.length - 1 - i] = matriz[i][j];

            }

        }

        // Devolvemos la matriz reflejada
        return reflejo;
    }

}
