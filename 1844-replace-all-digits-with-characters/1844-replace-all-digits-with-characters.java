class Solution {
    public char shift(char c,int x){
        return (char) (c+x);
    }
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder();
        sb.append(s.charAt(0));
        for(int i=1;i<s.length();i++){
            if(i%2 !=0){
                int x=s.charAt(i)-'0';
                 char ch=shift(s.charAt(i-1),x);
                 sb.append(ch);
            }
            else{
                sb.append(s.charAt(i));
            }
           
        }
        return sb.toString();
    }
}