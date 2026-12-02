import java.util.*;
public class two_sum_pair{
    public static ArrayList<ArrayList<Integer>> two_sum_pairs(int[] arr,int target) {
        ArrayList<ArrayList<Integer>> result=new ArrayList<>();
        int left=0;
        int right=arr.length-1;
        while(left<right){
            int sum=arr[left]+arr[right];
            if (sum==target){
                ArrayList<Integer> pair=new ArrayList<>();
                pair.add(arr[left]);
                pair.add(arr[right]);
                result.add(pair);
                left++;
                right--;
                while (left < right && arr[left]==arr[left-1]){
                    left++;
                }
                while(left < right && arr[right]==arr[right+1]){
                   right--;
                }
            }
            else if(sum<target){
                left++;
            }
            else{
               right--;
            }
        }
        return result;
    }
    public static void main (String args[]){
       int arr[] = {1,1,1,2,2,3,3,3};
       int target=4;
       System.out.print(two_sum_pairs(arr,target));
    }
}