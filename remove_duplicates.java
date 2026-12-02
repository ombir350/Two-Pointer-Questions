import java.util.*;
public class remove_duplicates{
    public static int[] remove_duplicate(int []arr){
        int i=0;
        int j=1;
        int n=arr.length-1;
        while(n>=j){
            if (arr[j]==arr[j-1]){
                j++;
                continue;
            }else{
                i++;
                arr[i]=arr[j];
                j++;
            }
        }   
        return Arrays.copyOf(arr,i+1);
    }
    public static void main (String[]args){
        int arr[]={1,1,1,3,3,5,7,7,9,10};
        System.out.println(Arrays.toString(remove_duplicate(arr)));
    }
}

