class Solution {
    public String simplifyPath(String path) {
        Stack<String> st=new Stack<>();
        String[] s=path.split("/");
        for(String part:s){
            if(part.isEmpty()){
                continue;
            }
            if(part.equals(".")){
                continue;
            }
            if(part.equals("..") ){
                if(!st.isEmpty()){
                    st.pop();
                }
                
            }
            else{
                st.push(part);
            }
        }
      
        if(st.isEmpty()){
            return "/";
        }
        StringBuilder sb=new StringBuilder();
        for(String str:st){
            sb.append("/");
            sb.append(str);
        }
        return sb.toString();
        
    }
}