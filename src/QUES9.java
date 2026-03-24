import java.util.Scanner;

public class QUES9 {
    static void rotate(int[][] matrix) {
        int col=matrix[0].length;
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<i;j++){
                int temp=matrix[i][j];
                matrix[i][j]=matrix[j][i];
                matrix[j][i]=temp;
            }
        }
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<col/2;j++){
                int temp=matrix[i][j];
                matrix[i][j]=matrix[i][col-j-1];
                matrix[i][col-j-1]=temp;
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the row number");
        int m=sc.nextInt();
        System.out.println("Enter the column number");
        int n=sc.nextInt();
        int[][] arr=new int[m][n];
        System.out.println("Enter the element of array");
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++) arr[i][j]=sc.nextInt();
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++) System.out.println(arr[i][j]);
        }
    }
}
