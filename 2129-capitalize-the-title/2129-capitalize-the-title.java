class Solution {
    public void addCharacters(String title,int i,int j,StringBuilder sb,int word){
          int size=j-i+1;
                 if(word>=1){
                          sb.append(" ");
                  }
                if(size<=2){
                    while(i<=j){
                        sb.append(Character.toLowerCase(title.charAt(i)));
                        i++;
                    }
                }
                else{
                      sb.append(Character.toUpperCase(title.charAt(i)));
                      i++;
                       while(i<=j){
                        sb.append(Character.toLowerCase(title.charAt(i)));
                        i++;
                    }
                }
    }
    public String capitalizeTitle(String title) {
        StringBuilder sb=new StringBuilder();
        int i=0;
        int j=0;
        int word=0;
        while(j<title.length()-1){
            if( title.charAt(j+1)==' '){
                addCharacters(title,i,j,sb,word);
                  word++;
                j+=2;
                i=j;
            }
            else {
                j++;
            }
        }
     
      addCharacters(title,i,j,sb,word);
            return sb.toString();
    }
}