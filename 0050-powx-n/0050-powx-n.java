class Solution {
    public double myPow(double x, int n) {
        double ans=1;
        boolean ned=false;
        if(n==0)
        {
            return 1;
        }
        long a=(long)n;
        if(a<0)
        {
            a=a*-1;
            ned=true;
        }
        while(a>0)
        {
            if(a%2==1)
            {
                ans=ans*x;
            }
            x=x*x;
            a=a/2;
        }
        if(ned)
        {
            return 1/ans;
        }
        return ans;
    }
}