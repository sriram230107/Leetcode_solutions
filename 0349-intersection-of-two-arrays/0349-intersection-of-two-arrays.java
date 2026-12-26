class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> set=new HashSet<>();
        for(int i=0;i<nums1.length;i++)
        {
            for(int j=0;j<nums2.length;j++)
            {
                if(nums1[i]==nums2[j])
                {
                    if(!set.contains(nums1[i]))
                    {
                        set.add(nums1[i]);
                    }
                }
            }
        }
        int a=set.size();
        int []arr=new int[a];
        int i=0;
        for(int s:set)
        {
            arr[i]=s;
            i++;
        }
        return arr;
    }
}