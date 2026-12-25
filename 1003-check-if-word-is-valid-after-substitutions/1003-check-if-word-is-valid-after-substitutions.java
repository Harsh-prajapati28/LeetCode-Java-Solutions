class Solution {
    public boolean isValid(String s) {
        Stack<Character> st=new Stack<>();
        int i=0;
        while(i<s.length()){
            char ch=s.charAt(i);
            if(ch=='c'){
                if(!st.isEmpty() && st.peek()=='b'){
                   char c= st.pop();
                   if(!st.isEmpty() && st.peek()=='a'){
                    st.pop();
                   }
                   else{
                    st.push(c);
                    st.push(ch);
                   }

                }
                else{
                    st.push(ch);
                }
            }
            else{
                st.push(ch);
            }
            i++;
        }
        return (st.isEmpty());
    }
}