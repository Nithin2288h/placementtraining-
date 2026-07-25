package patternprintingjava;

import java.util.Scanner;

public class spriralpattern {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[][] matrix = new int[n][n];

        int value = 1;

        for (int i = 0; i < (n + 1) / 2; i++) {

            // Top
            for (int j = i; j < n - i; j++) {
                matrix[i][j] = value++;
            }

            // Right
            for (int j = i + 1; j < n - i; j++) {
                matrix[j][n - i - 1] = value++;
            }

            if (i < n - i - 1) {

                // Bottom
                for (int j = n - i - 2; j >= i; j--) {
                    matrix[n - i - 1][j] = value++;
                }

                // Left
                for (int j = n - i - 2; j > i; j--) {
                    matrix[j][i] = value++;
                }
            }
        }

        // Print
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
        }
    }
}