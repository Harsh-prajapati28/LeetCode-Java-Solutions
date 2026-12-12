class Solution {
     public void solve(int target,int i,int k,List<Integer> list,List<List<Integer>> ans){
        if(target==0 && list.size()==k){
            ans.add(new ArrayList<>(list));
            return;
        }
        if(i>9 || target<0 || list.size()>k){
            return ;
        }
        list.add(i);
        solve(target-i,i+1,k,list,ans);
        list.remove(list.size()-1);
        solve(target,i+1,k,list,ans);
        
    }
    public List<List<Integer>> combinationSum3(int k, int n) {
          List<List<Integer>> ans=new ArrayList<>();
        List<Integer> list=new ArrayList<>();
         solve(n,1,k,list,ans);
         return ans;
    }
}