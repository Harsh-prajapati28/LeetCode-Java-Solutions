class Solution {
    public void getSubSets(int[] nums,int i,List<List<Integer>>ans,List<Integer> list){
        if(i==nums.length){
            ans.add(new ArrayList<>(list));
            return;
        }
        list.add(nums[i]);
       getSubSets(nums,i+1,ans,list);
       list.remove(list.size()-1);
       getSubSets(nums,i+1,ans,list);

    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> list=new ArrayList<>();
        getSubSets(nums,0,ans,list);
        return ans;
    }
}