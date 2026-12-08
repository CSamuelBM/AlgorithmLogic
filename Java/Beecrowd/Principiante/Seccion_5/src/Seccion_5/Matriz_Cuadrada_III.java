/* * * * * * * *
 *  Caramelos  *
 *             *
 *  1557       *
 * * * * * * * */

import java.util.Scanner;

public class Matriz_Cuadrada_III {
    private static final Scanner cs = new Scanner(System.in);

    private static int square(int i, int j) {
        int sum = i + j;
        return (int) Math.pow(2, sum);
    }

    private static int[][] matrixIn(int n) {
        int[][] matSquares = new int[n][n];
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                matSquares[i][j] = square(i, j);
            }
        }
        return matSquares;
    }

    private static void matrixOut(int n, String format, int[][] mat) {
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                if (j > 0) {
                    System.out.print(" ");
                }
                System.out.printf(format, mat[i][j]);
            }
            System.out.println();
        }
        System.out.println();
    }

    private static void dataOut(int n) {
        int m = n - 1;
        int[][] mat = matrixIn(n);
        int maxValue = mat[m][m];
        int t = String.valueOf(maxValue).length();
        String format = "%" + t + "d";
        matrixOut(n, format, mat);
    }

    private static void dataIn() {
        int n;
        while(true) {
            n = cs.nextInt();
            if (n == 0) {
                return;
            }
            dataOut(n);
        }
    }

    public static void main(String[] args) {
        dataIn();
    }
}
