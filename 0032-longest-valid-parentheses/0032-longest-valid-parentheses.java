class Solution {
    public int longestValidParentheses(String s) {
        Stack<Integer> st=new Stack<>();
        st.push(-1);
        int i=0;
        int maxLen=0;
        int currLen=0;
        while(i<s.length()){
            char ch=s.charAt(i);
            if(ch=='('){
                st.push(i);
            }
            else{
                
                st.pop();

                if(!st.isEmpty()){
                    currLen=i-st.peek();
                    maxLen=Math.max(currLen,maxLen);
                }
                else{
                    currLen=0;
                    st.push(i);
                }
            }
            i++;
        }
        return maxLen;
    }
}