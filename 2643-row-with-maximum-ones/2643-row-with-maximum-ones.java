class Solution {
    public int[] rowAndMaximumOnes(int[][] mat) {
        int row=mat.length;
        int col=mat[0].length;
        int ansIndex=-1;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<row;i++){
            int count=0;
            for(int j=0;j<col;j++){
                if(mat[i][j]==1){
                    count++;
                }
            }
            if(max<count){
                max=count;
                ansIndex=i;
            }
        }
        int[] ans=new int[2];
        ans[0]=ansIndex;
        ans[1]=max;
        return ans;
    }
}