import java.util.Scanner;

public class QUES7 {
    static int findMaxSum(int[] nums, int k) {
        int left=0;
        int right=0;
        int sum=0;
        int ans=Integer.MIN_VALUE;
        while(right<nums.length){
            sum+=nums[right];
            if((right-left+1)>k){
                sum-=nums[left];
                left++;
            }
            if((right-left+1)==k){
                ans=Math.max(ans,sum);
            }
            right++;
        }
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the array length");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter the element of array");
        for(int i=0;i<n;i++) arr[i]=sc.nextInt();
        System.out.println("Enter the size of subarray");
        int k=sc.nextInt();
        int ans=findMaxSum(arr,k);
    }
}
