class Solution {
    public int search(int[] nums, int target) {
        int l=0;
        int r=nums.length-1;
        int mid=l+(r-l)/2;
        while(l<=r)
        {
            mid=l+(r-l)/2;
            if(nums[mid]==target)
            {
                return mid;
            }
            if(nums[mid]>=nums[l])
            {
                if(target<nums[mid] && target>=nums[l])
                {
                    r=mid-1;
                    continue;
                }else
                {
                    l=mid+1;
                    continue;
                }
            }
            else
            {
                if(target>nums[mid] && target<=nums[r])
                {
                    l=mid+1;
                    continue;
                }
                else
                {
                    r=mid-1;
                    continue;
                }

            }
        }
        return -1;
    }
}