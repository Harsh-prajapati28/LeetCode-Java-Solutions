class Solution {
    public boolean isValid(char[] ham,int mid){
        char[] arr=new char[ham.length];
        for(int k=0;k<ham.length;k++){
            arr[k]=ham[k];
        }
        int bucket=0;
        int i=0;
        while (i < arr.length && bucket < mid) {

    if (arr[i] != 'H') {
        i++;
        continue;
    }

    if (i > 0 && arr[i - 1] == 'b') {
        i++;
        continue;
    }

    if (i < arr.length - 1 && arr[i + 1] == '.') {
        arr[i + 1] = 'b';
        bucket++;
    }
    else if (i > 0 && arr[i - 1] == '.') {
        arr[i - 1] = 'b';
        bucket++;
    }

    i++;
}
        
          
        for (int j = 0; j < arr.length; j++) {
    if (arr[j] == 'H') {
        boolean left = (j > 0 && arr[j - 1] == 'b');
        boolean right = (j < arr.length - 1 && arr[j + 1] == 'b');

        if (!left && !right) {
            return false;
        }
    }
}
        return true;
    }
    public int minimumBuckets(String hamsters) {
        char[] arr=hamsters.toCharArray();
        int e=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]=='.'){
                e++;
            }
        }
        int s=0;
        int ans=-1;
        while(s<=e){
            int mid=s+(e-s)/2;
            if(isValid(arr,mid)){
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