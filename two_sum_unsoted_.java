import java.util.*;
public class two_sum_unsoted_ {
    public static void main (String[]args){
        int arr[]={3,2,7,1,9,6};
        int target=18;
        System.out.println(Arrays.toString(twoSum(arr,target)));
    }
    public static void sort(int []nums,int low,int high){
        if (low>=high){
            return;
        }
        int s=low;
        int end=high;
        int m=s+(end-s)/2;
        int pivot=nums[m];
        while(s<=end){
            while(nums[s]<pivot){
                s++;
            }
            while(nums[end]>pivot){
                end--;
            }
            if (s<=end){
                int temp=nums[s];
                nums[s]=nums[end];
                nums[end]=temp;
                s++;
                end--;
            }
        }
        sort(nums,low,end);
        sort(nums,s,high);
    }

    public static int[] twoSum(int[] nums, int target) {
        sort(nums,0,nums.length-1);
        int i=0;
        int j=nums.length-1;
        while(i<j){
            if (nums[i]+nums[j]==target){
                return new int[]{nums[i],nums[j]};
            }
            else if (nums[i]+nums[j]>target){
                j--;
            }
            else if (nums[i]+nums[j]<target){
                i++;
            }
        }
        return new int[]{-1,-1};
    }
}


//agr mere ko value return krni hai two sum ko than sort krke two pointer approach laga sakte hai 
//if required index number of the value than two pointer is failed there becouse of there is change the value position after sorting.

//time complexity = quick sort (0(nlogn)+ two pointer (0(n))=0(nlogn); 