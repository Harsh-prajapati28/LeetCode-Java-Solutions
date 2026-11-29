class Solution {
    public  boolean isValid(int[] arr,int k,int mid){
        int j=1;
        int sum=0;
        for(int i=0;i<arr.length;i++){
            if(sum+arr[i]<=mid){
                sum+=arr[i];
            }
            else{
                if(j>=k || arr[i]>mid){
                    return false;
                }
                j++;
                sum=0;
                sum+=arr[i];
            }
        }
        return true;
    }
    public int splitArray(int[] nums, int k) {
        if(nums.length<k){
            return -1;
        }
         int s=0;
        int e=0;
        int ans=-1;
        for(int i:nums){
            e+=i;
        }
        while(s<=e){
            int mid=s+(e-s)/2;
            if(isValid(nums,k,mid)){
                ans=mid;
                e=mid-1;
            }
            else{
                s=mid+1;
            }
        }
        return ans;
    }
}