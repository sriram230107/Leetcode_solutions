class Solution {
    public void sortColors(int[] nums) {
        int a=0;
        int b=nums.length-1;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]<1 && i<=b)
            {
                int temp=nums[i];
                nums[i]=nums[a];
                nums[a]=temp;
                a++;
            }
            else if(nums[i]>1 && i<=b)
            {
                int temp=nums[i];
                nums[i]=nums[b];
                nums[b]=temp;
                b--;
                i--;
            }
        }

    }
}