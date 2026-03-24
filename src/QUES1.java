import java.util.Scanner;

public class QUES1 {
    static void sortColors(int[] nums) {
        int left=0;
        int mid=0;
        int right=nums.length-1;
        while( mid<=right){
            if(nums[mid]==2){
                nums[mid]=nums[right];
                nums[right]=2;
                right--;
            }else if(nums[mid]==1){
                mid++;
            }else{
                nums[mid]=nums[left];
                nums[left]=0;
                mid++;
                left++;
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the array length");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter the element of array");
        for(int i=0;i<n;i++) arr[i]=sc.nextInt();
        sortColors(arr);
        for(int i : arr) System.out.println(i);
    }
}
