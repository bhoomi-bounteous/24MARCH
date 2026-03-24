import java.util.Scanner;

public class QUES2 {
    static int maxSubArray(int[] nums) {
        int sum=nums[0];
        int ans=nums[0];
        for(int i=1;i<nums.length;i++){
            sum=Math.max(nums[i],sum+nums[i]);
            if(ans<=sum){
                ans=sum;
            }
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
        int ans=maxSubArray(arr);
        System.out.println(ans);
    }
}
