class Solution {
    public int climbStairs(int n) {
        int []arr=new int[n];
        arr[0]=1;
        if(n==1)
        {
            return 1;
        }
        arr[1]=2;
        for(int a=2;a<n;a++)
        {
            arr[a]=arr[a-2]+arr[a-1];
        }
        return arr[n-1];
    }
}