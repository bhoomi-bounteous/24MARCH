import java.util.Scanner;

public class QUES10 {
     public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter rows and columns of Matrix A: ");
            int m = sc.nextInt();
            int n = sc.nextInt();
            int[][] A = new int[m][n];
            System.out.println("Enter elements of Matrix A:");
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    A[i][j] = sc.nextInt();
                }
            }
            System.out.print("Enter rows and columns of Matrix B: ");
            int n2 = sc.nextInt();
            int p = sc.nextInt();
            if (n != n2) {
                System.out.println("Matrix multiplication not possible: columns of A must equal rows of B.");
                return;
            }
            int[][] B = new int[n2][p];
            System.out.println("Enter elements of Matrix B:");
            for (int i = 0; i < n2; i++) {
                for (int j = 0; j < p; j++) {
                    B[i][j] = sc.nextInt();
                }
            }
            int[][] C = new int[m][p];
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < p; j++) {
                    for (int k = 0; k < n; k++) {
                        C[i][j] += A[i][k] * B[k][j];
                    }
                }
            }
            System.out.println("Result Matrix:");
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < p; j++) {
                    System.out.print(C[i][j] + " ");
                }
                System.out.println();
            }

            sc.close();
        }
    }

