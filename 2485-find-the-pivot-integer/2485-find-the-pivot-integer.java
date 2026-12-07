class Solution {
    public int pivotInteger(int n) {
        int s=0;
        int e=n;
        int totalSum=(n*(n+1))/2;
        while(s<=e){
            int mid=s+(e-s)/2;
            int leftSum=(mid*(mid+1))/2;
            int rightSum=totalSum-leftSum+mid;
            if(leftSum==rightSum){
                return mid;
            }
            else if(leftSum<rightSum){
                s=mid+1;
            }
            else{
                e=mid-1;
            }
        }
        return -1;
    }
}