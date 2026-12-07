class Solution {
    public char repeatedCharacter(String s) {
        int[] freq=new int[26];
        for(int i=0;i<s.length();i++){
            int index=s.charAt(i)-'a';
            freq[index]++;
            if(freq[index]==2){
                return s.charAt(i);
            }
        }
        return ' ';
    }
}