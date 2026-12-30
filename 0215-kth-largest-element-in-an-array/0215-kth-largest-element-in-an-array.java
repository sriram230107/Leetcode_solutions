class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<nums.length;i++)
        {
            pq.add(nums[i]);
        }
        int val=0;
        for(int i=0;i<k;i++)
        {
            val=pq.poll();
        }
        return val;
    }
}