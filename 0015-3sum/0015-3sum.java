class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> answer=new ArrayList<>();
        Arrays.sort(nums);
        int left=0;
        int right=nums.length-1;
        int st=0;
        for(int i=0;i<nums.length-2;i++)
        {
            if(i>0 && nums[i]==nums[i-1])
            {
                continue;
            }
             left=i+1;
             right=nums.length-1;
            while(left<right)
            {
                if(i!=left && i!=right && left!=right)
                {
                    if(nums[i]+nums[left]+nums[right]==0)
                    {
                        List<Integer> ans=new ArrayList<>();
                        ans.add(nums[i]);
                        ans.add(nums[left]);
                        ans.add(nums[right]);
                        answer.add(ans);
                        while(left<right && nums[left]==nums[left+1])
                        {
                            left++;
                        }
                        while(left<right && nums[right]==nums[right-1])
                        {
                            right--;
                        }
                        left++;
                        right--;
                    }
                    else if(nums[i]+nums[left]+nums[right]>0)
                    {
                        right--;
                    }
                    else if(nums[i]+nums[left]+nums[right]<0)
                    {
                        left++;

                    }
                }
                
            }
        }
        return answer;
    }
}