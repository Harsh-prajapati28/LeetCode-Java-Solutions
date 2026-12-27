class Solution {
    public String decodeString(String s) {
        Stack<Integer> count=new Stack<>();
        Stack<StringBuilder> prev=new Stack<>();
        StringBuilder curr=new StringBuilder();
        int number=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
              number=number*10+(ch-'0');
            }
            else if(ch=='['){
                count.push(number);
                number=0;
                prev.push(curr);
                curr=new StringBuilder();
            }
            else if(ch==']'){
                int repeat=count.pop();
                StringBuilder temp=new StringBuilder(curr);
                for(int j=1;j<repeat;j++){
                    curr.append(temp);
                }
               curr= prev.pop().append(curr);
            }
            else{
                curr.append(ch);
            }
        }
         return curr.toString();
    }
}