class Solution {
    public int thirdMax(int[] nums) {
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<nums.length;i++)
        {
            if(!(pq.contains(nums[i]))){

                pq.add(nums[i]);
            }
        }
        if(pq.size()<3)
        {
            return pq.poll();
        }
        for(int i=1;i<3;i++)
        {
            pq.poll();
        }
        return pq.poll();

    }
}