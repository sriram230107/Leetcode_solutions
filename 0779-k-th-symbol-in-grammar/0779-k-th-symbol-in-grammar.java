class Solution {
    public int kthGrammar(int n, int k) {
        int inv=-1;
        int val=0;
        return fnd(n,k,inv,val);
    }
    public int fnd(int n,int k,int inv,int val)
    {
        if(n==1 && inv==1)
        {
            return 1;
        }
        if(n==1 && inv==-1)
        {
            return 0;
        }
        if(k<=Math.pow(2,n-1)/2)
        {
            n-=1;
            return fnd(n,k,inv,val);
        }
        else
        {
            k-=(Math.pow(2,n-1)/2);
            n-=1;
            inv*=-1;
            return fnd(n,k,inv,val);
        }
    }
    
}