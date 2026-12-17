class Solution {
    public int fib(int n) {
        int st=0;
        return fibno(n);
        
    }
    public int fibno(int n)
    {
        if(n==0)
        {
            return 0;
        }
        else if(n==1)
        {
            return 1;
        }
        int sum=fibno(n-1)+fibno(n-2);
        return sum;
    }
}