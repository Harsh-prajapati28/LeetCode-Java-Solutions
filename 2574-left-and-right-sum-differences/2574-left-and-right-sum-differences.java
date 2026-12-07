class Solution {
    public int[] leftRightDifference(int[] nums) {
        int n=nums.length;
        int[] ans=new int[n];
        int sum=0;
        for(int k=0;k<nums.length;k++){
            sum+=nums[k];
        }
        int leftSum=0;
        for(int i=0;i<nums.length;i++){
            int rightSum=sum-leftSum-nums[i];
            ans[i]=Math.abs(leftSum-rightSum);
            leftSum+=nums[i];
        }
        return ans;
    }
}