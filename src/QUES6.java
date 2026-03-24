import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class QUES6 {
    static List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        Arrays.sort(nums);
        int i=0;
        while(i<nums.length-2){
            if(i>0 && nums[i]==nums[i-1]) {i++;
                continue;
            }
            int j=i+1;
            int k=nums.length-1;
            while(j<k){
                int sum=nums[i]+nums[j]+nums[k];
                if(sum==0){
                    ans.add(Arrays.asList(nums[i],nums[j],nums[k]));
                    j++;
                    k--;
                    while (j < k && nums[j] == nums[j - 1]) j++;
                    while (j < k && nums[k] == nums[k + 1]) k--;
                }else if(sum<0){
                    j++;
                }else if(sum>0){
                    k--;
                }
            }
            i++;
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
        List<List<Integer>> ans=threeSum(arr);
        System.out.println(ans);
    }
}
