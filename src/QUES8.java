import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class QUES8 {
    static List<Integer> spiralOrder(int[][] matrix) {
        int top=0;
        int right=matrix[0].length-1;
        int left=0;
        int down=matrix.length-1;
        List<Integer> ans=new ArrayList<>();
        while(top<=down && right>=left){
            for(int i=left;i<=right;i++){
                ans.add(matrix[top][i]);
            }
            top++;
            for(int i=top;i<=down;i++){
                ans.add(matrix[i][right]);
            }
            right--;
            if(top<=down){
                for(int i=right;i>=left;i--){
                    ans.add(matrix[down][i]);
                }
                down--;
            }
            if(left<=right){
                for(int i=down;i>=top;i--){
                    ans.add(matrix[i][left]);
                }
                left++;
            }
        }
        return ans;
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
        List<Integer> ans=spiralOrder(arr);
        System.out.println(ans);
    }
}
