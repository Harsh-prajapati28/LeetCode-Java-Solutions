class Solution {
    public int pivot(int[] arr){
        int n=arr.length;
        int s=0;
        int e=n-1;
        int ans=-1;
        while(s<=e){
            int mid=s+(e-s)/2;
            if(arr[mid]>arr[n-1]){
                ans=mid;
                s=mid+1;
            }
            else{
                e=mid-1;
            }
        }
        return ans;
    }
    public int binarySearch(int[] arr,int target,int s,int e){
        while(s<=e){
            int mid=s+(e-s)/2;
            if(arr[mid]==target){
                return mid;
            }
            else if(arr[mid]>target){
                e=mid-1;
            }
            else{
                s=mid+1;
            }
        }
        return -1;
    }
    public int search(int[] nums, int target) {
        int pivotIndex=pivot(nums);
      int ans1=binarySearch(nums,target,0,pivotIndex);
       int ans2=binarySearch(nums,target,pivotIndex+1,nums.length-1);
       if(ans1!=-1){
        return ans1;
       }
       if(ans2!=-1){
        return ans2;
       }
       return -1;
    }
}