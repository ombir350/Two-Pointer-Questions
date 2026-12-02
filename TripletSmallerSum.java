public class ombir{
    //if array is not sort than need to sort array first.
    public static int TripletSmaller_Sum(int[] nums,int target){
        int n=nums.length;
        int ans=0;
        for (int i=0;i<n-2;i++){
            int left=i+1;
            int right=n-1;
            while(left<right){
                int sum=nums[i]+nums[left]+nums[right];
                if (sum>=target){
                    right--;
                }
                else{
                    ans=ans+(right-left);
                    left++;
                }
            }
        }
        return ans;
    }
    public static void main (String[]args){
      int nums[]={-2,0,1,3};
      int target=2;
      System.out.print(TripletSmaller_Sum(nums,target));
    }
}