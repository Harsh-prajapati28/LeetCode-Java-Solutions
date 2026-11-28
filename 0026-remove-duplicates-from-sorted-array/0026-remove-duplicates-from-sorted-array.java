class Solution {
    public int removeDuplicates(int[] nums) {
       int i=0;
       int j=1;
       int n=nums.length;
       while(j<n){
         if(nums[j-1]!=nums[j]){
            i++;
            nums[i]=nums[j];     
         }
         j++;
       }
        return i+1;
    }
}