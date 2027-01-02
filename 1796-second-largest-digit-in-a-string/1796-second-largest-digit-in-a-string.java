class Solution {
    public int secondHighest(String s) {
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<s.length();i++)
        {
            int val=s.charAt(i)-48;
            if(Character.isDigit(s.charAt(i)) && !pq.contains(val))
            {
                pq.add(val);
            }
        }
        if(pq.size()<=1)
        {
            return -1;
        }
        pq.poll();
        return pq.poll();
    }
}