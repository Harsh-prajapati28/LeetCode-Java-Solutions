class Solution {
    public int lowerBound(int[] nums,int target){
        int s=0;
        int e=nums.length-1;
        int lower=-1;
        while(s<=e){
            int mid=s+(e-s)/2;
            if(nums[mid]==target){
                lower=mid;
                e=mid-1;
            }
            else if(nums[mid]<target){
                s=mid+1;
            }
            else{
                e=mid-1;
            }
        }
        return lower;
    }
    public int upperBound(int[] nums,int target){
         int s=0;
        int e=nums.length-1;
        int upper=-1;
        while(s<=e){
            int mid=s+(e-s)/2;
            if(nums[mid]>target){
                e=mid-1;
            }
            else if(nums[mid]<=target){
                upper=mid;
                s=mid+1;
            }
           
        }
        return upper;
    }
    public List<Integer> targetIndices(int[] nums, int target) {
        Arrays.sort(nums);
        List<Integer> ans=new ArrayList<>();
         int lower=lowerBound(nums,target);
         int upper=upperBound(nums,target);
         if(lower!=-1 && upper!=-1){
             while(lower<=upper){
            ans.add(lower);
            lower++;
         }
         }
        
        return ans;
    }
}