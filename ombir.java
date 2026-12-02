import java.util.*;
public class ombir {
    public static void sort (int nums[],int low,int high){
        if (low>=high){
            return;
        }
        int s=low;
        int end=high;
        int mid=s+(end-s)/2;
        int pivot=nums[mid];
        while(s<end){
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
    public static int threeSumClosest(int[] nums, int target) {
        sort(nums,0,nums.length-1);
        int result=nums[0]+nums[1]+nums[2];
        int n=nums.length;
        for (int i=0;i<n-2;i++){
            int left=i+1;
            int right=n-1;
            while(left<right){
                int sum=nums[i]+nums[left]+nums[right];
                if (Math.abs(target-sum)<Math.abs(target-result)){
                    result=sum;
                }
                if (sum==target){
                    return target;
                }      
                else if (sum<target){
                    left++;
                }else{
                    right--;
                }
            }
        }
        return result;
    }
    public static void main (String[] args){
       int nums[]={-1,2,1,-4};
       int target =1;
       System.out.print(threeSumClosest(nums,target));
    }
    
}

//time complexity =0(n^2);
//space complexity=0(1);