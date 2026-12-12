class Solution {
      public void solve(int[] candidates,int target,int i,List<Integer> list,List<List<Integer>> ans){
        if(target==0){
            ans.add(new ArrayList<>(list));
            return;
        }
        if(i==candidates.length || target<0){
            return ;
        }
        list.add(candidates[i]);
        solve(candidates,target-candidates[i],i+1,list,ans);
        list.remove(list.size()-1);
        while(i+1<candidates.length && candidates[i]==candidates[i+1]){
            i++;
        }
        solve(candidates,target,i+1,list,ans);
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans=new ArrayList<>();
        Arrays.sort(candidates);
        List<Integer> list=new ArrayList<>();
         solve(candidates,target,0,list,ans);
         return ans;
    }
}