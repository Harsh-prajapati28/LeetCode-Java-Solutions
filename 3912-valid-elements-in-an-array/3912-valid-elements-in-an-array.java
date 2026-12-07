class Solution {
    public List<Integer> findValidElements(int[] nums) {
        List<Integer> ans=new ArrayList<>();
        int n=nums.length;
        int[] rightMax=new int[n];
        rightMax[n-1]=nums[n-1];
        int max=rightMax[n-1];
        for(int i=n-2;i>=0;i--){
            rightMax[i]=max;
             max=Math.max(max,nums[i]);
        }
        int leftMax=nums[0];
        
        for(int i=0;i<n;i++){
            if(i==0 || i==n-1){
                ans.add(nums[i]);
            }
           else  if(nums[i]>rightMax[i] || nums[i]>leftMax){
                ans.add(nums[i]);
            }
            leftMax=Math.max(leftMax,nums[i]);
        }
        return ans;

    }
}