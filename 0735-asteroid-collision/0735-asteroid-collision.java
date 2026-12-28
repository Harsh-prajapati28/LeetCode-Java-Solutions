class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> st=new ArrayDeque<>();
        for(int i=0;i<asteroids.length;i++){
            boolean destroyed=false;
            while(!st.isEmpty() && st.peek()>0 && asteroids[i]<0){
                if(Math.abs(asteroids[i])==st.peek()){
                    st.pop();
                    destroyed=true;
                    break;
                }
                else if(Math.abs(asteroids[i])>st.peek()){
                    st.pop();
                }
                else{
                    destroyed=true;
                    break;
                }
            }
            if(!destroyed){
                st.push(asteroids[i]);
            }
        }
        int[] ans=new int[st.size()];
        for(int i=ans.length-1;i>=0;i--){
            ans[i]=st.pop();
        }
        return ans;

    }
}