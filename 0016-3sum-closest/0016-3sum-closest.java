class Solution {
    public int threeSumClosest(int[] nums, int target) {
        int max=Integer.MAX_VALUE;
        int min=Integer.MIN_VALUE;
        Arrays.sort(nums);
        for(int i=0;i<nums.length;i++)
        {
            int left=i+1;
            int right=nums.length-1;
            while(left<right)
            {
                int sum=nums[i]+nums[left]+nums[right];
                if(sum>target)
                {
                    max=Math.min(max,sum);
                    right--;
                }
                if(sum<target)
                {
                    min=Math.max(min,sum);
                    left++;
                }
                if(sum == target)
                {
                    return target;
                }
            }
        }
        if(max == Integer.MAX_VALUE)
        {
            return min;
        }

        if(min == Integer.MIN_VALUE)
        {
            return max;
        }
        if(max-target>target-min)
        {
            return min;
        }
        else{
            return max;
        }
    }
}