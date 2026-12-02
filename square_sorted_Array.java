import java.util.*;
public class square_sorted_Array{
    public static int[] sortedSquares(int[] nums) {
        int result[]=new int [nums.length];
        int left=0;
        int right=nums.length-1;
        int position=nums.length-1;
        for (int i=0;i<=nums.length-1;i++){
            nums[i]=nums[i]*nums[i];
        }
        while(left<=right){
            if (nums[left]>nums[right]){
                result[position]=nums[left];
                left++; 
            }
            else{
                result[position]=nums[right];
                right--;   
            }
            position--;
        }
        return result;
    }
    public static void main (String args[]){
       int nums[] = {-7,-3,2,3,11};
       System.out.println(Arrays.toString(sortedSquares(nums)));
    }
}