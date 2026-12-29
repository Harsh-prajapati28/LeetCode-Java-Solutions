class Solution {
    
    public int largestRectangleArea(int[] heights) {
        int n=heights.length;
        int[] left=new int[heights.length];
        int[] right=new int[heights.length];
        Arrays.fill(left,-1);
        Arrays.fill(right,n);
        Deque<Integer> st=new ArrayDeque<>();
        for(int i=0;i<heights.length;i++){
            int curr=heights[i];
            while(!st.isEmpty() && heights[st.peek()]>curr){
                right[st.peek()]=i;
                st.pop();
            }
            st.push(i);
        }
        st=new ArrayDeque<>();
        for(int i=heights.length-1;i>=0;i--){
            int curr=heights[i];
            while(!st.isEmpty() && heights[st.peek()]>curr){
                left[st.peek()]=i;
                st.pop();
            }
            st.push(i);
        }
        int maxRectangle=-1;
        for(int i=0;i<heights.length;i++){
            int width=right[i]-left[i]-1;
            int currRectangle=width*heights[i];
            maxRectangle=Math.max(maxRectangle,currRectangle);
        }
        return maxRectangle;
    }
}