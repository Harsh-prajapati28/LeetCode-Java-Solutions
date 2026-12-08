class Solution {
    public int compress(char[] chars) {
        int n=chars.length;
        int i=0;
         int index=0;
        while(i<chars.length){
            int count=1;
            int j=i+1;
            while(j<n && chars[j]==chars[i]){
                count++;
                j++;
            }
             chars[index++] = chars[i];
            if(count>1){
               
               
                String str = String.valueOf(count);

                for (int k = 0; k < str.length(); k++) {
                    chars[index++] = str.charAt(k);
                
                }
            }
            i=j;
          
    
        }
          return index;
        
   }
}