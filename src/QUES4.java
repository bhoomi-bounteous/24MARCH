import java.util.Scanner;

public class QUES4 {
    static int trap(int[] height) {
        int left=0;
        int right=0;
        int total=0;
        int i=0;
        int j=height.length-1;
        while(i<=j){
            if(height[i]<=height[j]){
                if(height[i]<left){
                    total+=(left-height[i]);
                }else{
                    left=height[i];
                }
                i++;
            }else{
                if(height[j]<right){
                    total+=(right-height[j]);
                }else{
                    right=height[j];
                }
                j--;
            }
        }
        return total;
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the array length");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter the element of array");
        for(int i=0;i<n;i++) arr[i]=sc.nextInt();
        int ans=trap(arr);
        System.out.println(ans);
    }
}
