class Solution {
    public double average(int[] salary) {
        int mini=Integer.MAX_VALUE;
        int maxi=Integer.MIN_VALUE;
        for(int i=0;i<salary.length;i++){
            mini=Math.min(mini,salary[i]);
            maxi=Math.max(maxi,salary[i]);
        }
        double sum=0;
        for(int i=0;i<salary.length;i++){
            if(salary[i]!=maxi && salary[i]!=mini){
                sum+=salary[i];
            }
        }
        return sum/(salary.length-2);
    }
}