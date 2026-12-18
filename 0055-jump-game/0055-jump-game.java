class Solution {
    public boolean canJump(int[] nums) {
        int count=0;
        for(int j=0;j<nums.length;j++)
        {
            if(j>count)
            {
                return false;
            }
            if(count<j+nums[j])
            {
                count=j+nums[j];
            }
            if(count>=nums.length-1)
            {
                return true;
            }
           
        }
        return false;
    }
}