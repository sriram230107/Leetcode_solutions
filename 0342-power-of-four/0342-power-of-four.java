class Solution {
    public boolean isPowerOfFour(int n) {
        
        return pf(n);
    }
    public boolean pf(int n)
    {
        if(n==1)
        {
            return true;
        }
        if(n%4!=0 || n<1)
        {
            return false;
        }
        return pf(n/4);
    }
}