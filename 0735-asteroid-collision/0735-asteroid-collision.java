class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> st=new ArrayDeque<>();
        for(int i=0;i<asteroids.length;i++){
           boolean got=true;
            while(!st.isEmpty() && st.peek()>0 && asteroids[i]<0){
                if(Math.abs(asteroids[i])>=st.peek()){
                    int prev = st.pop();

                if (Math.abs(asteroids[i]) == prev) {
                    got = false;
                    break;
                }
                }
                else{
                    got=false;
                    break;
                }
            }
            if(got){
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