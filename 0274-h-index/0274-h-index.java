class Solution {
    public int hIndex(int[] citations) {
        int count=0;
        int val=1;
        int ans=0;
        for(int i=0;i<citations.length;i++)
        {
            count=0;
            for(int j=0;j<citations.length;j++)
            {
                if(citations[j]>=val)
                {
                    count++;
                }
            }
            if(count>=val)
            {
                ans=val;
            }
            val++;
        }
        return ans;
    }
}