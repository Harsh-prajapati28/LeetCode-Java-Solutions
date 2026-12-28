class Solution {
    public String removeKdigits(String num, int k) {
        if(k==num.length()) return"0";
       Deque<Integer> st=new ArrayDeque<>();
       int count=0;
       for(int i=0;i<num.length();i++){
          int ch=num.charAt(i)-'0';
          if(count<k){
             while(!st.isEmpty() && st.peek()> ch && count<k){
                st.pop();
                count++;
             }
          } 
             st.push(ch);
       }
       while(count<k){
          st.pop();
          count++;
       }
       StringBuilder sb=new StringBuilder();
       while(!st.isEmpty()){
          sb.append(st.pop());
       }
       sb.reverse();
       int i = 0;
        while (i < sb.length() && sb.charAt(i) == '0') {
            i++;
        }
        sb = new StringBuilder(sb.substring(i));
       if(sb.length()==0) return "0";
       return sb.toString();

    }
}