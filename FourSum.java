import java.util.*;
public class FourSum {
    public static void sort(int nums[],int low,int high){
        if (low>=high){
            return;
        }
        int s=low;
        int end=high;
        int mid=s+(end-s)/2;
        int pivot=nums[mid];
        while(s<=end){
            while(nums[s]<pivot){
                s++;
            }
            while(nums[end]>pivot){
                end--;
            }
            if(s<=end){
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
    public static ArrayList<List<Integer>> fourSum(int[] nums, int target) {
        ArrayList<List<Integer>> result=new ArrayList<>();
        sort(nums,0,nums.length-1);
        int n=nums.length;
        for(int i=0;i<n-3;i++){
            if (i>0 && nums[i]==nums[i-1]){
                continue;
            }
            for (int j=i+1;j<n-2;j++){
                if(j>i+1 && nums[j]==nums[j-1]){
                    continue;
                }
                int left=j+1;
                int right=n-1;
                while(left<right){
                  ArrayList<Integer> ans=new ArrayList<>();
                  long sum= (long)nums[i]+nums[j]+nums[left]+nums[right];
                  if (sum==target){
                     ans.add(nums[i]);
                     ans.add(nums[j]);
                     ans.add(nums[left]);
                     ans.add(nums[right]);
                     result.add(ans);
                     left++;
                     right--;
                     while(right>0 && nums[right]==nums[right+1]){
                          right --;
                        }
                     while(left<n && nums[left]==nums[left-1]){
                         left++;
                        }
                    }
                    else if (sum<target){
                       left++;
                    }else{
                       right--;
                    }
                }
            }
        }
        return result;
    }
    public static void main(String[]args){
        int nums[]={1,0,-1,0,-2,2};
        int target=0;
        System.out.print(fourSum(nums,target));
    }
}

//time complexity=0(n^3);
//space complexity=0(logn);