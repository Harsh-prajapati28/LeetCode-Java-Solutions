class Solution {
    public char bracket(char c){
        if(c==']') return '[';
        if(c=='}') return '{';
        else return '(';
       
    }
    public boolean isValid(String s) {
        char c=s.charAt(0);
        if(c==']' || c=='}' || c==')') return false;
        Stack<Character> st=new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='[' || ch=='{' || ch=='('){
                st.push(ch);
            }
            else if(!st.isEmpty() && st.peek()==bracket(ch)){
               st.pop(); 
            }
            else{
                st.push(ch);
            }
        }
        return st.isEmpty();
    }
}