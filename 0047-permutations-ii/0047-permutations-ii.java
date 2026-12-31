class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        HashSet<List<Integer>> set=new HashSet<>();
        solve(0,nums,set);
        return new ArrayList<>(set);
    }
    public void solve(int index,int[] nums,HashSet<List<Integer>> set)
    {
        if(index==nums.length)
        {
            List<Integer> lst=new ArrayList<>();
            for(int num:nums)
            {
                lst.add(num);
            }
            if(!(set.contains(lst)))
            {
                set.add(lst);
            }
            return;
        }
        for(int i=index;i<nums.length;i++)
        {
            swap(nums,index,i);
            solve(index+1,nums,set);
            swap(nums,index,i);
        }
    }
    public void swap(int []nums ,int i,int j)
    {
        int temp=nums[i];
        nums[i]=nums[j];
        nums[j]=temp;
    }
}