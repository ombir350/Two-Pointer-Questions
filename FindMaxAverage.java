public class ombir {
    public static double findMaxAverage(int[] nums, int k) {
        int n=nums.length;
        int low=0;
        int result=Integer.MIN_VALUE;
        int sum=0;
        for (int i=low; i<k; i++){
            sum=sum+nums[i];
        }
        while(low+k<=n){
            result=Math.max(result,sum);
            if(low+k==n){
                break;
            }
            low++;
            sum=sum-nums[low-1];
            sum=sum+nums[low+k-1];
        }
        return(double) result/k;     
    }
    public static void main(String []args){
       int []nums = {1,12,-5,-6,50,3};
       int  k = 4;
       System.out.print(findMaxAverage(nums,k));
    } 
}