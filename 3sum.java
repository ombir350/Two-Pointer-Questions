import java.util.*;

public class 3sum{
     public static void sort(int []nums, int low,int high){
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
    public static ArrayList<List<Integer>> threeSum(int[] nums) {
        ArrayList<List<Integer>> result=new ArrayList<>();
        sort(nums,0,nums.length-1);
        int n=nums.length;
        for (int i=0;i<n-2;i++){
           if (i>0 && nums[i]==nums[i-1]){
              continue;
           }
           int left=i+1;
           int right=n-1;
           int sum=(-1)*nums[i];
           while(left<right){
            ArrayList<Integer> ans = new ArrayList<>();
            int s=nums[left]+nums[right];
              if (s==sum && i !=left && left != right && i !=right){
                  ans.add(nums[i]);
                  ans.add(nums[left]);
                  ans.add(nums[right]);
                  result.add(ans);
                  left++;
                  right--;
                  while(right>=0 && nums[right]==nums[right+1]){
                    right--;
                  }
                  while(left<n && nums[left]==nums[left-1]){
                    left++;
                  }
                }   
                else if (s>sum){
                    right--;
                }else{
                    left++;
                }
            }  
        } 
        return result;   
    }  
    public static void main (String[]args){
        int nums[]={-1,0,1,2,-1,-4};
        System.out.print(threeSum(nums));

    }
}