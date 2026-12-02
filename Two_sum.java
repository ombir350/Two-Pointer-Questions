import java.util.*;
public class Two_sum {
    public static int[] two_sum(int arr[],int target){
         int i=0;
         int j=arr.length-1;
        while(i<j){
            if (arr[i]+arr[j]==target){
              return new int[]{arr[i],arr [j]};
            }
            else if (arr[i]+arr[j]>target){
                j--;
            }
            else if (arr[i]+arr[j]<target){
                i++;
            }
        }
        return new int[]{-1,-1};
    }
    public static void main (String args[]){
        int [] arr={2,7,9,11,15};
        int target=20;
        System.out.println(Arrays.toString(two_sum(arr,target)));
    }
}

// time complexity=0(n).
// space complexity=0(1).
