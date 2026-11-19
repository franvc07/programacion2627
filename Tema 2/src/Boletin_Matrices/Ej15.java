package Boletin_Matrices;

//Crear un método que devuelva el número de casilla a la que corresponden unas
//coordenadas. Es decir, el número de casilla empezando por la casilla [0,0], y recorriendo
//primero por filas y luego por columnas. Por ejemplo, la casilla [1,5] en una matriz de 6x6
//ocuparía el número 12. En la misma matriz, la casilla [4,0] ocuparía el número 25.
//1 2 3 4 5 6
//7 8 9 10 11 12
//13 14 15 16 17 18
//19 20 21 25 23 24
//25 26 27 28 29 30

public class Ej15 {

    public static void main(String[] args) {

        // Calculamos el número de casilla de la posición [1,5] en una matriz de 6 columnas
        int casilla1 = numeroCasilla(1, 5, 6);

        // Calculamos el número de casilla de la posición [4,0] en una matriz de 6 columnas
        int casilla2 = numeroCasilla(4, 0, 6);

        // Mostramos el resultado de la primera posición
        System.out.println("La casilla [1,5] es la número: " + casilla1);

        // Mostramos el resultado de la segunda posición
        System.out.println("La casilla [4,0] es la número: " + casilla2);

    }

    // Método que calcula el número de casilla a partir de sus coordenadas
    static int numeroCasilla(int fila, int columna, int numColumnas) {

        // Multiplicamos la fila por el número de columnas
        // Sumamos la columna y 1 para que la numeración empiece en 1
        return fila * numColumnas + columna + 1;

    }

}
