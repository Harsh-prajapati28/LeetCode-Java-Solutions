class Solution {
    public int singleNonDuplicate(int[] nums) {
        int s=0;
        int e=nums.length-1;
        while(s<=e){
            int mid=s+(e-s)/2;
           int prev=-1;
           int next=-1;
           if(mid>0){
              prev=nums[mid-1];
           }
           if(mid<nums.length-1){
             next=nums[mid+1];
           }
                 if(prev!=nums[mid] && nums[mid]!=next){
                return nums[mid]; 
            }
            else if(prev==nums[mid] && nums[mid]!=next){
                if(mid%2!=0){
                    s=mid+1;
                }
                else{
                    e=mid-1;
                }
            }
            else if(prev!=nums[mid] && nums[mid]==next){
                if(mid%2==0){
                    s=mid+1;
                }
                else{
                    e=mid-1;
                }
            }
            
           
          
        }
        return -1;
    }
}