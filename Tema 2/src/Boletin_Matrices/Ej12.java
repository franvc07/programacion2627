package Boletin_Matrices;

//Crea un método que transforme una matriz CUADRADA (tienes que realizar dicha
//comprobación) que recibe por parámetro, en otra, que debe ser su reflejo en diagonal (de
//arriba a la izquierda a abajo a la derecha):
//1 2 3 4 5                 1 6 3 9 0
//6 7 8 9 0                 2 7 2 5 9
//3 2 1 4 5        -->      3 8 1 8 8
//9 5 8 6 7                 4 9 4 6 5
//0 9 8 5 4                 5 0 5 7 4

public class Ej12 {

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
        int[][] reflejo = reflejarDiagonal(matriz);

        // Comprobamos si el método ha devuelto null (si la matriz no es cuadrada)
        if (reflejo == null) {
            System.out.println("La matriz no es cuadrada.");
        } else {

            // Si la matriz es cuadrada, mostramos el resultado
            System.out.println("Matriz reflejada:");

            // Recorremos las filas de la matriz reflejada
            for (int i = 0; i < reflejo.length; i++) {

                // Recorremos las columnas de cada fila
                for (int j = 0; j < reflejo[i].length; j++) {

                    // Imprimimos cada elemento de la matriz seguido de un espacio
                    System.out.print(reflejo[i][j] + " ");
                }

                // Saltamos a la siguiente línea al terminar una fila
                System.out.println();
            }
        }

    }

    // Método que recibe una matriz y devuelve su reflejo en la diagonal principal
    static int[][] reflejarDiagonal(int[][] matriz) {

        // Comprobamos si la matriz tiene el mismo número de filas que de columnas
        // Si son diferentes, la matriz no es cuadrada y devolvemos null
        if (matriz.length != matriz[0].length) {
            return null;
        }

        // Creamos una matriz nueva con las mismas dimensiones que la original
        int[][] reflejo = new int[matriz.length][matriz.length];

        // Recorremos todas las filas de la matriz original
        for (int i = 0; i < matriz.length; i++) {

            // Recorremos todas las columnas de la fila actual
            for (int j = 0; j < matriz[i].length; j++) {

                // Colocamos el elemento en la posición intercambiada
                // Cambiamos la fila por la columna y la columna por la fila
                reflejo[j][i] = matriz[i][j];

            }

        }

        // Devolvemos la nueva matriz con el reflejo realizado
        return reflejo;
    }

}
