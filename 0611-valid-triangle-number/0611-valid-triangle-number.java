class Solution {
    public int triangleNumber(int[] nums) {
        int count=0;
        Arrays.sort(nums);
        int k=nums.length-1;
        int i=0;
        if(nums.length<3)
        {
            return 0;
        }
        while(k!=i+1)
        {
            int j=k-1;
            while(i<j)
            {
                if(nums[i]+nums[j]>nums[k])
                {
                    count+=j-i;
                    j--;
                }
                else
                {
                    i++;
                }
            }
            i=0;
            k--;
        }
        return count;
    }
}