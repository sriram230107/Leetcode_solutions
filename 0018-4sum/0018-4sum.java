class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {

        List<List<Integer>> arr=new ArrayList<>();
        Arrays.sort(nums);
        
        for(int i=0;i<nums.length;i++)
        {
            for(int j=i+1;j<nums.length;j++)
            {
                int k=j+1;
                int l=nums.length-1;
                while(k<l)
                {
                        long sum=(long)nums[i]+nums[j]+nums[k]+nums[l];
                        if(i!=j && i!=k && i!=l && j!=k && j!=l && k!=l)
                        {
                            if(sum==target)
                            {
                                List<Integer> ans=new ArrayList<>();
                                ans.add(nums[i]);
                                ans.add(nums[j]);
                                ans.add(nums[k]);
                                ans.add(nums[l]);
                                Collections.sort(ans);
                                if(arr.contains(ans))
                                {
                                }
                                else
                                {
                                    arr.add(ans);
                                }
                                k++;
                                l--;

                            }
                            if(sum<target)
                            {
                                k++;
                            }
                            if(sum>target)
                            {
                                l--;
                            }

                        }
                }
            }
        }

        return arr;
    }
}