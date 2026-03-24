import java.util.Scanner;

public class QUES3 {
    static void reverse(int start,int end,int[] nums){
        while(start<=end){
            int temp=nums[start];
            nums[start]=nums[end];
            nums[end]=temp;
            start++;
            end--;
        }
    }
    static void rotate(int[] nums, int k) {
        int n=nums.length;
        if(k%n==0) return;
        if(k>n) k%=n;
        reverse(0,n-1,nums);
        reverse(0,k-1,nums);
        reverse(k,n-1,nums);
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the array length");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter the element of array");
        for(int i=0;i<n;i++) arr[i]=sc.nextInt();
        System.out.println("Enter the number of steps you want to rotate array");
        int k=sc.nextInt();
        rotate(arr,k);
        for(int i=0;i<n;i++) System.out.println(arr[i]);
    }
}
