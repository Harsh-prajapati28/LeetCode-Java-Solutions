class Solution {
    public int removeDuplicates(int[] nums) {
       Set<Integer> set=new HashSet<>();
        int i=0;
        int j=0;
        while(j<nums.length){
            if(!set.contains(nums[j])){
                set.add(nums[j]);
                int temp=nums[j];
                nums[j]=nums[i];
                nums[i]=temp;
                i++;
            }
            j++;
        }
        return (i);
    }
}