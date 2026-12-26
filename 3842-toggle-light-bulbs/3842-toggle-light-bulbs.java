class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
       boolean[] freq=new boolean[100];
       List<Integer> list=new ArrayList<>();
       for(int i=0;i<bulbs.size();i++){
         int ind=bulbs.get(i)-1;
          freq[ind]=!freq[ind];
       }
       for(int i=0;i<freq.length;i++){
          if(freq[i]){
             list.add(i+1);
          }
       }
       return list;
    }
}