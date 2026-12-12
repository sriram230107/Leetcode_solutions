class Solution {
    public int[] twoSum(int[] nums, int tar) {
        int st=0;
        int end=nums.length-1;
        for(int i=0;i<=nums.length;i++)
        {
            int tt=nums[st]+nums[end];
            if(tt>tar)
            {
                end--;
            }
            else if(tt<tar)
            {
                st++;
            }
            else
            {
                return new int[]{st+1,end+1};
            }
        }
        return new int[]{};

    }
}