class Solution {
    public void solve(String digits,StringBuilder sb,List<String> ans,HashMap<Integer,String> map ,int i){
        if(i==digits.length()){
            ans.add(sb.toString());
            return;
        }
        if(i==digits.length()){
            return;
        }
        String s= map.get(digits.charAt(i)-'0');
        for(int j=0;j<s.length();j++){
             sb.append(s.charAt(j));
             solve(digits,sb,ans,map,i+1);
             sb.deleteCharAt(sb.length()-1);
        }
       
    }
    public List<String> letterCombinations(String digits) {
        List<String> ans=new ArrayList<>();
        StringBuilder sb=new StringBuilder();
        HashMap<Integer,String> map=new HashMap<>();
        map.put(2,"abc");
        map.put(3,"def");
        map.put(4,"ghi");
        map.put(5,"jkl");
        map.put(6,"mno");
        map.put(7,"pqrs");
        map.put(8,"tuv");
        map.put(9,"wxyz");
        solve(digits,sb,ans,map,0);
        return ans;

    }
}