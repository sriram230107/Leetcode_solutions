class Solution {
    public void sortColors(int[] nums) {
        int a=0;
        int b=nums.length-1;
        boolean c=true;
        while(c)
        {
            c=false;
            for(int i=0;i<nums.length-1;i++)
            {
                if(nums[i]>nums[i+1])
                {
                    int temp=nums[i];
                    nums[i]=nums[i+1];
                    nums[i+1]=temp;
                    c=true;
                }
            }
        }

    }
}