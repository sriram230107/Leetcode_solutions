class Solution {
    public boolean isPowerOfTwo(int n) {
        return pw(n);
    }
    public boolean pw(int n)
    {
       if(n==1)
       {
        return true;
       }
       if(n%2 != 0 || n<1)
       {
        return false;
       }
       return pw(n/2);
    }
}