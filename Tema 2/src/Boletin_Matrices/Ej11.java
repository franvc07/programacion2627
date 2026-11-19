package Boletin_Matrices;
//11. Crea un método que reciba dos matrices, y compruebe si son matrices inversas, es decir,
//si tienen los mismos valores en los índices inversos:
//5 8 9 0               2 3 7 1
//4 7 5 2       y       2 5 7 4
//1 7 3 2               0 9 8 5

public class Ej11 {
    public static void main(String[] args) {

        int[][] matriz1 = {
                {5, 8, 9, 0},
                {4, 7, 5, 2},
                {1, 7, 3, 2}
        };

        int[][] matriz2 = {
                {2, 3, 7, 1},
                {2, 5, 7, 4},
                {0, 9, 8, 5}
        };

        if (sonInversas(matriz1, matriz2)) {
            System.out.println("Las matrices son inversas.");
        } else {
            System.out.println("Las matrices no son inversas.");
        }

    }

    static boolean sonInversas(int[][] matriz1, int[][] matriz2) {

        if (matriz1.length != matriz2.length) {
            return false;
        }

        if (matriz1[0].length != matriz2[0].length) {
            return false;
        }

        for (int i = 0; i < matriz1.length; i++) {

            for (int j = 0; j < matriz1[i].length; j++) {

                if (matriz1[i][j] != matriz2[matriz2.length - 1 - i][matriz2[0].length - 1 - j]) {
                    return false;
                }

            }

        }

        return true;

    }
}