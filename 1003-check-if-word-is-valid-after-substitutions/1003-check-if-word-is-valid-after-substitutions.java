class Solution {
    public boolean isValid(String s) {
        Stack<Character> st=new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='c'){
                if(st.size()<2){
                    return false;
                }
                if(st.peek()!='b'){
                    return false;
                }
                st.pop();
                if(st.peek()!='a'){
                    return false;
                }
                st.pop();
            }
            else{
                st.push(ch);
            }
        }
        return st.isEmpty();
    }
}