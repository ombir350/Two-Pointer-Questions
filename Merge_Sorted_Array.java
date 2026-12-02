import java.util.*;
public class Merge_Sorted_Array{
    public static int[] merge(int[] nums1, int m, int[] nums2, int n) {
        int result[]=new int[m+n];
        int i=0;
        int j=0;
        int index=0;
        while(i<m && j<n){
            if (nums1[i]<=nums2[j]){
                result[index]=nums1[i];
                i++;
                index++;
            }else{
                result[index]=nums2[j];
                j++;
                index++;
            }
        }
        while(i<m){
            result[index]=nums1[i];
            i++;
            index++;
        }
        while(j<n){
            result[index]=nums2[j];
            j++;
            index++;
        }
        //copy of new array into the nums1 becouse problem is expected from me to modify result in nums1 array.
        for (int k=0;k<m+n;k++){
            nums1[k]=result[k];
        }
        return result;
    }
    public static void main (String args[]){
       int nums1[] = {1,2,3,0,0,0};
       int nums2[] = {2,5,6};
       int m=3;
       int n=3;
       System.out.println(Arrays.toString(merge(nums1,m,nums2,n)));
    }
}