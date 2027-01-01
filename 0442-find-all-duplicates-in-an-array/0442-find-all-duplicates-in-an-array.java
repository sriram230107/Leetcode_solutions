class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> lst=new ArrayList<>();
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<nums.length;i++)
        {
            if(set.contains(nums[i]))
            {
                lst.add(nums[i]);
            }
            else
            {
                set.add(nums[i]);
            }
        }
        return lst;
        
        }
}