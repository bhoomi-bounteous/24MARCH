import java.util.Scanner;

public class QUES11 {
        public static char[][] generateBoard(char[][] board) {
            int m = board.length;
            int n = board[0].length;
            int[][] directions = {{-1, -1}, {-1, 0}, {-1, 1},{0, -1},{0, 1},
                    {1, -1},  {1, 0}, {1, 1}};
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    if (board[i][j] == 'M') continue;
                    int count = 0;
                    for (int[] dir : directions) {
                        int ni = i + dir[0];
                        int nj = j + dir[1];
                        if (ni >= 0 && ni < m && nj >= 0 && nj < n) {
                            if (board[ni][nj] == 'M') {
                                count++;
                            }
                        }
                    }
                    board[i][j] = (char)(count + '0');
                }
            }
            return board;
        }

        public static void printBoard(char[][] board) {
            for (char[] row : board) {
                for (char c : row) {
                    System.out.print(c + " ");
                }
                System.out.println();
            }
        }

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter rows and columns of Board ");
            int m = sc.nextInt();
            int n = sc.nextInt();
            char[][] board = new char[m][n];
            System.out.println("Enter elements of board");
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                   String s = sc.next();
                   board[i][j]=s.charAt(0);
                }
            }
            char[][] result = generateBoard(board);
            System.out.println("Updated Board:");
            printBoard(result);
        }
    }

