class Solution {
    public String removeDuplicates(String s, int k) {
        Stack<Integer> count=new Stack<>();
        Stack<Character> st=new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(st.isEmpty()){
                st.push(ch);
                count.push(1);
            }
            else{
                if(st.peek()==ch){
                    if(count.peek()==k-1){
                        count.pop();
                        for(int j=1;j<k;j++){
                            st.pop();
                        }
                    }
                    else{
                        st.push(ch);
                        count.push(count.pop()+1);
                    }
                }
                else{
                    st.push(ch);
                    count.push(1);
                }
            }
        }
        StringBuilder sb=new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        return sb.reverse().toString();
    }
}