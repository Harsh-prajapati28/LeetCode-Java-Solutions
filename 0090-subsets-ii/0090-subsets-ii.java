class Solution {
       public void getSubSets(int[] nums,int i,List<List<Integer>>ans,List<Integer> list){
        if(i==nums.length){
            ans.add(new ArrayList<>(list));
            return;
        }
        list.add(nums[i]);
       getSubSets(nums,i+1,ans,list);
       list.remove(list.size()-1);
       while(i+1 <nums.length && nums[i]==nums[i+1]){
        i++;
       }
       getSubSets(nums,i+1,ans,list);

    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> list=new ArrayList<>();
        getSubSets(nums,0,ans,list);
        return ans;
    }
}